package mediqueue.chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Simple TCP Socket Server for the MediQueue FAQ Chatbot.
 * Run this file first, then run FAQClient.
 */
public class FAQServer {

    public static final int PORT = 5000;

    public static void main(String[] args) throws IOException {
        System.out.println("MediQueue FAQ Server started on port " + PORT + "...");
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket client = serverSocket.accept();
                System.out.println("Client connected: " + client.getRemoteSocketAddress());
                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        handleClient(client);
                    }
                }).start();
            }
        }
    }

    public static void handleClient(Socket socket) {
        try (Socket s = socket;
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
             PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {

            out.println("Welcome to MediQueue FAQ Bot! Type 'help' for questions or 'exit' to quit.");

            String question;
            while ((question = in.readLine()) != null) {
                String q = question.trim();
                if (q.equalsIgnoreCase("exit") || q.equalsIgnoreCase("bye")) {
                    out.println("Goodbye! Take care.");
                    break;
                }
                out.println(getAnswer(q));
            }
        } catch (IOException e) {
            System.out.println("Client disconnected.");
        }
    }

    public static String getAnswer(String question) {
        if (question == null || question.trim().isEmpty()) {
            return "Please type a question or 'help' to see FAQs.";
        }
        String q = question.trim().toLowerCase();

        if (q.equals("1") || q.contains("hour") || q.contains("time") || q.contains("open")) {
            return "Clinic hours: Monday to Saturday, 9:00 AM - 8:00 PM.";
        } else if (q.equals("2") || q.contains("book") || q.contains("appointment") || q.contains("slot")) {
            return "To book an appointment, log in and go to the Booking tab.";
        } else if (q.equals("3") || q.contains("triage") || q.contains("priority") || q.contains("queue")) {
            return "Manchester Triage ranks patients from 1 (Immediate) to 5 (Non-Urgent).";
        } else if (q.equals("4") || q.contains("emergency") || q.contains("urgent")) {
            return "For emergencies, go straight to Reception (Category 1) or call 1122.";
        } else if (q.equals("5") || q.contains("doctor")) {
            return "Available doctors and room numbers are listed in the Booking tab.";
        } else if (q.equals("6") || q.contains("login") || q.contains("password") || q.contains("signup")) {
            return "Passwords must be at least 6 characters with both letters and numbers.";
        } else if (q.contains("hi") || q.contains("hello")) {
            return "Hello! Type 'help' to see the list of FAQ questions.";
        } else if (q.contains("help") || q.contains("faq")) {
            return "FAQs: 1=Hours | 2=Booking | 3=Triage | 4=Emergency | 5=Doctors | 6=Login/Password";
        }
        return "Sorry, I only have fixed FAQ answers. Type 'help' to see options.";
    }
}
