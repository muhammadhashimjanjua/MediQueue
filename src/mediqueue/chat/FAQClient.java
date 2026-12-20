package mediqueue.chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * Simple TCP Socket Client for the MediQueue FAQ Chatbot.
 * Make sure FAQServer is already running before starting this file.
 */
public class FAQClient {

    public static void main(String[] args) {
        String host = "localhost";

        try (Socket socket = new Socket(host, FAQServer.PORT);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Bot: " + in.readLine());

            while (true) {
                System.out.print("You: ");
                String msg = scanner.nextLine();
                out.println(msg);

                String reply = in.readLine();
                if (reply == null) {
                    break;
                }
                System.out.println("Bot: " + reply);

                if (msg.trim().equalsIgnoreCase("exit") || msg.trim().equalsIgnoreCase("bye")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println("Could not connect to FAQServer on port " + FAQServer.PORT + ". Start FAQServer first.");
        }
    }
}
