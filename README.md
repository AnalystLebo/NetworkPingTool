# NetworkPingTool

package networkpingtool;

import java.net.InetAddress;
import java.util.Scanner;

public class NetworkPingTool {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Network Scanner ===");

        System.out.print("Enter network base (example 192.168.1): ");
        String baseIP = scanner.nextLine();

        System.out.println("Scanning network...");

        for (int i = 1; i <= 10; i++) {

            String host = baseIP + "." + i;

            try {
                InetAddress address = InetAddress.getByName(host);

                boolean reachable = address.isReachable(1000);

                if (reachable) {
                    System.out.println(host + " is ONLINE");
                }

            } catch (Exception e) {
                System.out.println("Error scanning " + host);
            }
        }

        System.out.println("Scan complete.");
    }
}
