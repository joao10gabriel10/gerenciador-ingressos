import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.*;

public class ClienteIngresso {

    static AtomicInteger confirmadas = new AtomicInteger(0);
    static AtomicInteger esgotadas   = new AtomicInteger(0);

    public static void main(String[] args) throws InterruptedException {
        String host = System.getenv("SERVIDOR_HOST") != null
                      ? System.getenv("SERVIDOR_HOST")
                      : "localhost";
        int porta = 8080;
        int numClientes = 40;

        Thread[] threads = new Thread[numClientes];

        for (int i = 0; i < numClientes; i++) {
            final int id = i;
            threads[i] = new Thread(() -> {
                try (Socket socket = new Socket(host, porta)) {
                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));

                    out.println("COMPRAR");
                    String resposta = in.readLine();
                    System.out.println("Cliente " + id + " -> " + resposta);

                    if ("Reserva Confirmada".equals(resposta)) confirmadas.incrementAndGet();
                    else esgotadas.incrementAndGet();

                } catch (IOException e) {
                    System.err.println("Erro cliente " + id + ": " + e.getMessage());
                }
            });
        }

        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();

        System.out.println("\n=== RESUMO ===");
        System.out.println("Reservas confirmadas: " + confirmadas.get());
        System.out.println("Ingressos esgotados:  " + esgotadas.get());
    }
}