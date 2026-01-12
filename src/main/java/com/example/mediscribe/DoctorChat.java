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

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class DoctorChat extends Application {

    private MessageHandler messageHandler;
    private TextArea chatArea;
    private TextField inputField;
    private Label statusLabel;

    private String patientEmail = "patient1@example.com";
    private String doctorEmail = "doctor1@example.com";

    private ServerSocket serverSocket;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        // Chat area
        chatArea = new TextArea();
        chatArea.setEditable(false);
        chatArea.setWrapText(true);
        chatArea.setFont(Font.font("Arial", 14));

        // Input field
        inputField = new TextField();
        inputField.setFont(Font.font("Arial", 14));
        inputField.setPromptText("Type your message here...");

        // Send button
        Button sendButton = new Button("Send");
        sendButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");
        sendButton.setOnAction(event -> sendMessage());

        // Input area
        HBox inputArea = new HBox(10, inputField, sendButton);
        inputArea.setPadding(new Insets(10));
        inputArea.setAlignment(Pos.CENTER);

        // Status label
        statusLabel = new Label("Waiting for patient to connect...");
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
        primaryStage.setTitle("Doctor Chat");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Initialize MessageHandler for Doctor's side
        messageHandler = new MessageHandler(chatArea, statusLabel, doctorEmail, patientEmail);

        // Start the server and wait for a patient to connect
        startServer();

        // Load previous chat history
        messageHandler.loadChatHistory();
    }

    // Start the server
    private void startServer() {
        new Thread(() -> {
            try {
                // Create a ServerSocket
                serverSocket = new ServerSocket(8080);
                Platform.runLater(() -> statusLabel.setText("Waiting for patient to connect..."));

                // Accept incoming patient connections
                Socket patientSocket = serverSocket.accept();
                Platform.runLater(() -> statusLabel.setText("Patient connected"));
                statusLabel.setTextFill(Color.web("#4CAF50"));

                // Initialize the message handler with the accepted patient socket
                messageHandler.acceptConnection(patientSocket);

            } catch (IOException e) {
                Platform.runLater(() -> statusLabel.setText("Error: " + e.getMessage()));
            }
        }).start();
    }

    // Send message
    private void sendMessage() {
        String message = inputField.getText().trim();
        if (!message.isEmpty()) {
            messageHandler.sendMessage(message);
            inputField.clear();
        }
    }

    @Override
    public void stop() throws Exception {
        super.stop();
        if (serverSocket != null && !serverSocket.isClosed()) {
            serverSocket.close();
        }
    }
}
