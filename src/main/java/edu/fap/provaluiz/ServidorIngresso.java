package edu.fap.provaluiz;

import java.io.*;
import java.net.*;
import java.util.concurrent.locks.*;


public class ServidorIngresso {

    private static int ingressos_disponiveis = 100;
    private static final Lock mutex = new ReentrantLock();

    public static void main(String[] args) throws IOException {
        int porta = 8080;
        ServerSocket serverSocket = new ServerSocket(porta);
        System.out.println("Servidor rodando na porta " + porta);

        while (true) {
            Socket clienteSocket = serverSocket.accept();
            // Nova Thread para cada requisição
            new Thread(new ClienteHandler(clienteSocket)).start();
        }
    }

    static class ClienteHandler implements Runnable {
        private Socket socket;

        public ClienteHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
            ) {
                String mensagem = in.readLine();

                if ("COMPRAR".equalsIgnoreCase(mensagem)) {
                    out.println(tentarComprar());
                } else {
                    out.println("Comando inválido.");
                }

            } catch (IOException e) {
                System.err.println("Erro: " + e.getMessage());
            } finally {
                try { socket.close(); } catch (IOException e) {}
            }
        }

        // SEÇÃO CRÍTICA
        private String tentarComprar() {
            mutex.lock();
            try {
                if (ingressos_disponiveis > 0) {
                    ingressos_disponiveis--;
                    System.out.println("Ingresso vendido! Restam: " + ingressos_disponiveis);
                    return "Reserva Confirmada";   // <- mensagem exata da prova
                } else {
                    return "Ingressos Esgotados";  // <- mensagem exata da prova
                }
            } finally {
                mutex.unlock();
            }
        }
    }
}