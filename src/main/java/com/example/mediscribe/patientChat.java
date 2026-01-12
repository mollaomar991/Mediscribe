package com.example.mediscribe;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.sql.*;

public class patientChat extends Application {

    private Socket socket;
    private DataInputStream inputFromServer;
    private DataOutputStream outputToServer;

    private TextArea chatArea;
    private TextField inputField;
    private Label statusLabel;

    private String patientEmail = "patient1@example.com"; // Replace with dynamic login info
    private String doctorEmail = "doctor1@example.com"; // Replace with dynamic selection

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // Chat area (non-editable)
        chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);
        chatArea.setFont(Font.font("Arial", 14));
        chatArea.setStyle("-fx-background-color: #f5f5f5; -fx-font-size: 14px;");

        // Input field for typing messages
        inputField = new TextField();
        inputField.setFont(Font.font("Arial", 14));
        inputField.setPromptText("Type your message here...");

        // Send button
        Button sendButton = new Button("Send");
        sendButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");
        sendButton.setOnAction(event -> sendMessage());

        // Input area (HBox containing input field and send button)
        HBox inputArea = new HBox(10, inputField, sendButton);
        inputArea.setPadding(new Insets(10));
        inputArea.setAlignment(Pos.CENTER);

        // Status label
        statusLabel = new Label("Connecting to the doctor...");
        statusLabel.setFont(Font.font("Arial", 14));
        statusLabel.setTextFill(Color.web("#FF5722"));

        // Root layout (BorderPane)
        BorderPane root = new BorderPane();
        root.setCenter(chatArea);
        root.setBottom(inputArea);
        root.setTop(statusLabel);
        root.setPadding(new Insets(10));
        root.setBackground(new Background(new BackgroundFill(Color.web("#FFFFFF"), CornerRadii.EMPTY, Insets.EMPTY)));

        // Scene and stage setup
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setTitle("Patient Chat");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Connect to the server
        connectToServer("localhost", 8080);

        // Load previous chat history
        loadChatHistory();
    }

    private void connectToServer(String host, int port) {
        new Thread(() -> {
            try {
                socket = new Socket(host, port);
                inputFromServer = new DataInputStream(socket.getInputStream());
                outputToServer = new DataOutputStream(socket.getOutputStream());

                Platform.runLater(() -> {
                    statusLabel.setText("Doctor Connected");
                    statusLabel.setTextFill(Color.web("#4CAF50"));
                });
                System.out.println("Connected to server");  // Debug log
                listenForMessages();
            } catch (IOException e) {
                Platform.runLater(() -> statusLabel.setText("Error: " + e.getMessage()));
                System.out.println("Error connecting to server: " + e.getMessage());
            }
        }).start();
    }

    private void listenForMessages() {
        try {
            while (true) {
                String message = inputFromServer.readUTF();
                storeMessage(doctorEmail, patientEmail, message, true); // false means doctor sent
                Platform.runLater(() -> chatArea.appendText("Doctor: " + message + "\n"));
            }
        } catch (IOException e) {
            Platform.runLater(() -> statusLabel.setText("Error receiving message"));
            System.out.println("Error listening for messages: " + e.getMessage());
        }
    }

    private void sendMessage() {
        String message = inputField.getText().trim();
        if (message.isEmpty()) {
            return;
        }

        System.out.println("Sending message: " + message);  // Debug log
        try {
            outputToServer.writeUTF(message);  // Sending message to server
            storeMessage(patientEmail, doctorEmail, message, true); // Store message locally
            chatArea.appendText("You: " + message + "\n"); // Display message locally
            inputField.clear();
        } catch (IOException e) {
            Platform.runLater(() -> statusLabel.setText("Error sending message"));
            System.out.println("Error sending message: " + e.getMessage());
        }
    }

    private void loadChatHistory() {
        String dbUrl = "jdbc:mysql://localhost:3306/Mediscribe";
        String dbUser = "root";
        String dbPassword = "";

        try (Connection connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword)) {
            // Update query to use receiver and is_doctor columns
            String query = "SELECT sender, message, is_doctor FROM chat WHERE (patient = ? AND receiver = ?) OR (patient = ? AND receiver = ?) ORDER BY timestamp ASC";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, doctorEmail);
            statement.setString(2, patientEmail);
            statement.setString(3, patientEmail);
            statement.setString(4, doctorEmail);

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String sender = resultSet.getString("sender");
                String message = resultSet.getString("message");
                boolean isDoctor = resultSet.getBoolean("is_doctor");

                String displayMessage = (isDoctor ? "Doctor: " : "You: ") + message + "\n";
                chatArea.appendText(displayMessage);
            }
        } catch (SQLException e) {
            Platform.runLater(() -> chatArea.appendText("Error loading chat history: " + e.getMessage() + "\n"));
            System.out.println("Error loading chat history: " + e.getMessage());
        }
    }

    private void storeMessage(String sender, String receiver, String message, boolean isDoctor) {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Mediscribe", "root", "");
            if (connection == null) {
                System.out.println("Failed to establish connection to the database.");
                return;
            }

            // Insert message into the database
            String query = "INSERT INTO chat (patient, message, sender, receiver, is_doctor) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(query);
            statement.setString(1, sender);  // This will store the patient email (sender)
            statement.setString(2, message); // The message text
            statement.setString(3, isDoctor ? "doctor" : "patient");  // 'doctor' or 'patient' as sender
            statement.setString(4, receiver); // The receiver email (doctor or patient)
            statement.setBoolean(5, isDoctor); // Store whether the sender is a doctor or not

            statement.executeUpdate();
            System.out.println("Message saved: " + message);  // Debug log
        } catch (SQLException e) {
            Platform.runLater(() -> chatArea.appendText("Error saving message: " + e.getMessage() + "\n"));
            System.out.println("Error saving message: " + e.getMessage());
        } finally {
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    Platform.runLater(() -> chatArea.appendText("Error closing connection: " + e.getMessage() + "\n"));
                    System.out.println("Error closing connection: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void stop() throws Exception {
        super.stop();
        if (socket != null && !socket.isClosed()) {
            socket.close();
            System.out.println("Socket closed");  // Debug log
        }
    }
}
