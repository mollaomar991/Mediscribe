package com.example.mediscribe;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.sql.*;

public class MessageHandler {

    private DataInputStream inputFromClient;
    private DataOutputStream outputToClient;
    private TextArea chatArea;
    private Label statusLabel;
    private String senderEmail;
    private String receiverEmail;

    // Constructor for Doctor's side (Server)
    public MessageHandler(TextArea chatArea, Label statusLabel, String senderEmail, String receiverEmail) {
        this.chatArea = chatArea;
        this.statusLabel = statusLabel;
        this.senderEmail = senderEmail;
        this.receiverEmail = receiverEmail;
    }

    // Accept a patient connection (Server side)
    public void acceptConnection(Socket socket) {
        new Thread(() -> {
            try {
                // Initialize input and output streams
                inputFromClient = new DataInputStream(socket.getInputStream());
                outputToClient = new DataOutputStream(socket.getOutputStream());

                Platform.runLater(() -> statusLabel.setText("Patient connected"));
                listenForMessages();
            } catch (IOException e) {
                Platform.runLater(() -> statusLabel.setText("Error: " + e.getMessage()));
            }
        }).start();
    }

    // Listen for incoming messages (for both doctor and patient)
    private void listenForMessages() {
        try {
            while (true) {
                String message = inputFromClient.readUTF();
                storeMessage(receiverEmail, senderEmail, message, false);
                Platform.runLater(() -> chatArea.appendText("Received: " + message + "\n"));
            }
        } catch (IOException e) {
            Platform.runLater(() -> statusLabel.setText("Error: " + e.getMessage()));
        }
    }

    // Send a message to the patient
    public void sendMessage(String message) {
        if (message.isEmpty()) return;

        try {
            outputToClient.writeUTF(message);
            storeMessage(senderEmail, receiverEmail, message, true);
            Platform.runLater(() -> chatArea.appendText("You: " + message + "\n"));
        } catch (IOException e) {
            Platform.runLater(() -> statusLabel.setText("Error sending message"));
        }
    }

    // Store message in the database
    private void storeMessage(String sender, String receiver, String message, boolean isDoctor) {
        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "")) {
            String query = "INSERT INTO chat (patient, message, sender, receiver, is_doctor) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, sender);
            statement.setString(2, message);
            statement.setString(3, isDoctor ? "doctor" : "patient");
            statement.setString(4, receiver);
            statement.setBoolean(5, isDoctor);
            statement.executeUpdate();
        } catch (SQLException e) {
            Platform.runLater(() -> chatArea.appendText("Error saving message: " + e.getMessage() + "\n"));
        }
    }

    // Load chat history
    public void loadChatHistory() {
        String dbUrl = "jdbc:mysql://localhost:3306/Mediscribe";
        String dbUser = "root";
        String dbPassword = "";

        try (Connection connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword)) {
            String query = "SELECT sender, message, is_doctor FROM chat WHERE (patient = ? AND receiver = ?) OR (patient = ? AND receiver = ?) ORDER BY timestamp ASC";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, receiverEmail);
            statement.setString(2, senderEmail);
            statement.setString(3, senderEmail);
            statement.setString(4, receiverEmail);

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String sender = resultSet.getString("sender");
                String message = resultSet.getString("message");
                boolean isDoctor = resultSet.getBoolean("is_doctor");

                String displayMessage = (isDoctor ? "Doctor: " : "You: ") + message + "\n";
                Platform.runLater(() -> chatArea.appendText(displayMessage));
            }
        } catch (SQLException e) {
            Platform.runLater(() -> chatArea.appendText("Error loading chat history: " + e.getMessage() + "\n"));
        }
    }
}
