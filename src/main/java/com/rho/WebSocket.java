package com.rho;

import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

import java.net.InetSocketAddress;

public class WebSocket extends WebSocketServer {

    public WebSocket(InetSocketAddress address){
        super(address);
    }

    @Override
    public void onOpen(org.java_websocket.WebSocket webSocket, ClientHandshake clientHandshake) {
        System.out.println("Server is open");

    }

    @Override
    public void onClose(org.java_websocket.WebSocket webSocket, int i, String s, boolean b) {
        System.out.println("Server is closed");

    }

    @Override
    public void onMessage(org.java_websocket.WebSocket webSocket, String s) {
        System.out.println(s);

    }

    @Override
    public void onError(org.java_websocket.WebSocket webSocket, Exception e) {

        System.out.println("Error: " + e.getMessage());

    }

    @Override
    public void onStart() {

        System.out.println("Server started");

    }


}
