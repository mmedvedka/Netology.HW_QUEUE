import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> firstClients = List.of("Anya", "Sveta", "Olya", "Alexandra", "Ruslana", "Olesya", "Vika");

        Queue<String> clientsQueue = new LinkedList<>(firstClients);

        while (!clientsQueue.isEmpty()) {
            String currentClient = clientsQueue.poll();

            System.out.println(currentClient + " сделал новый маникюр");

            String friend = "a friend of " + currentClient;
            if (Math.random() < 0.5) {
                if (clientsQueue.offer(friend))
                    System.out.println("  -> " + friend + " записался в очередь");
                else
                    System.out.println("  -> " + friend + " не записался в очередь");
            }
            else {
                System.out.println("  -> " + friend + " не записался в очередь");
            }
        }

        System.out.println("Все клиенты обслужены!");
    }
}