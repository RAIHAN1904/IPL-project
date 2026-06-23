package com.example.ipl;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class PlayerService {

    public void serve(Socket socket) {
        try (ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
             ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream())) {

            Object op = ois.readObject();
            if (op instanceof Player) {
                Player player = (Player) op;
                System.out.println("Received player: " + player);

                // Send the player object back to the client
                oos.writeObject(player);
                oos.flush();
                System.out.println("Player object sent back to the client.");
            } else {
                System.out.println("Received an unknown object.");
            }
        } catch (Exception e) {
            System.out.println("Error handling client data: " + e.getMessage());
        }
    }
}
