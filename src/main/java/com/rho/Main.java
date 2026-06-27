package com.rho;


import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) {

        WebSocket webSocket = new WebSocket(new InetSocketAddress("0.0.0.0", 2000));
        webSocket.start();
    }
}