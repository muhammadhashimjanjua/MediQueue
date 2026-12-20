package mediqueue.chat;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * JUnit 4 tests for FAQServer (fixed answers + socket communication).
 */
public class FAQServerTest {

    @Test
    public void testFixedAnswers() {
        assertTrue(FAQServer.getAnswer("hours").contains("9:00 AM"));
        assertTrue(FAQServer.getAnswer("2").contains("Booking"));
        assertTrue(FAQServer.getAnswer("triage").contains("Manchester Triage"));
        assertTrue(FAQServer.getAnswer("emergency").contains("1122"));
        assertTrue(FAQServer.getAnswer("unknown question").contains("fixed FAQ"));
    }

    @Test
    public void testSocketCommunication() throws Exception {
        try (ServerSocket server = new ServerSocket(0)) {
            int port = server.getLocalPort();

            Thread serverThread = new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        FAQServer.handleClient(server.accept());
                    } catch (Exception ignored) {
                    }
                }
            });
            serverThread.start();

            try (Socket client = new Socket("localhost", port);
                 BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                 PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {

                assertTrue(in.readLine().contains("Welcome"));

                out.println("hours");
                assertTrue(in.readLine().contains("9:00 AM"));

                out.println("exit");
                assertTrue(in.readLine().contains("Goodbye"));
            }
            serverThread.join(2000);
        }
    }
}
