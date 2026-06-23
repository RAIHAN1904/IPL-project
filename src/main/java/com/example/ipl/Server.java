package com.example.ipl;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentLinkedQueue;

public class Server {
    private final ConcurrentLinkedQueue<Player> playerQueue = new ConcurrentLinkedQueue<>();

    public Server() {
        try (ServerSocket serverSocket = new ServerSocket(2222)) {
            System.out.println("Server is running on port 2222...");
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Client connected: " + socket.getInetAddress());
                new ClientHandler(socket, playerQueue).start();
            }
        } catch (IOException e) {
            System.out.println("Server socket error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Server();
    }
}

class ClientHandler extends Thread {
    private final Socket socket;
    private final ConcurrentLinkedQueue<Player> playerQueue;

    public ClientHandler(Socket socket, ConcurrentLinkedQueue<Player> playerQueue) {
        this.socket = socket;
        this.playerQueue = playerQueue;
    }

    @Override
    public void run() {
        try (ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream())) {

            String command = (String) ois.readObject();
            if ("sendPlayer".equals(command)) {
                // Handle sending player data from Client A
                Player player = (Player) ois.readObject();
                System.out.println("Received player from client: " + player.getName());
                playerQueue.add(player);
                oos.writeObject("Player added to the queue.");
            }
            else if ("getPlayers".equals(command)) {
                // Handle fetching player data for Client B
                while (!playerQueue.isEmpty()) {
                    Player player = playerQueue.poll();
                    oos.writeObject(player);
                }
                oos.writeObject(null); // Indicate end of stream
            } else {
                oos.writeObject("Unknown command.");
            }
        } catch (Exception e) {
            System.out.println("Client handler error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
