package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class MioThread extends Thread {
    
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public MioThread(Socket s) throws IOException {
        socket = s;
        
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
        
    }
    
    
    @Override
    public void run() {

        String httpResponse = "";




        String content = "<html>" +
                            "<body>" + 
                                "<h1>Ciao Yang</h1>" +
                                "<p>Quanto sei bello</p>" + 
                            "</body>" +
                         "</html>";

        String httpConTyp = "Content-Type: text/html\r\n";
        String httpConLen = "Content-Length: " + content.length() + "\r\n";
        String httpSeparator = "\r\n" + content;


        try {
            String[] line = in.readLine().split(" ", 3);
            //check first line
            if (line[1].equals("/ciao.html")) {
                out.write("HTTP/1.1 200 OK\r\n" + httpConTyp + httpConLen + httpSeparator);
                out.flush();
            }
            else if(line[1].equals("/ciao")) {
                out.println("HTTP/1.1 301 Moved Permanently");
                out.println("Location: ciao.html\r\n");
                out.println();
                out.flush();
            }
            else{
                //not found wont write content
                out.println("HTTP/1.1 404 Not Found");
                out.println();
                out.flush();
                socket.close();
                return;
            }
            System.out.println(line);
            
            String linea;
            while (!(linea = in.readLine()).isEmpty()) {
                System.out.println(linea);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
