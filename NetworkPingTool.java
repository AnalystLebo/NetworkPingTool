package networkpingtool;

import java.net.InetAddress;
import java.util.Scanner;

public class NetworkPingTool {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Network Scanner ===");
        System.out.print("Enter network base (example 192.168.1): ");
        String baseIP = scanner.nextLine();

        System.out.print("Enter start of range (1-254): ");
        int start = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter end of range (1-254): ");
        int end = Integer.parseInt(scanner.nextLine().trim());

        // Basic validation
        if (start < 1 || end > 254 || start > end) {
            System.out.println("Invalid range. Please enter values between 1 and 254.");
            return;
        }

        System.out.println("\nScanning " + baseIP + "." + start + " - " + baseIP + "." + end + " ...\n");

        int onlineCount = 0;

        for (int i = start; i <= end; i++) {

            String host = baseIP + "." + i;

            try {
                InetAddress address = InetAddress.getByName(host);
                boolean reachable = address.isReachable(1000); // 1 second timeout

                if (reachable) {
                    String hostname = address.getHostName();
                    // If hostname equals the IP, resolution failed
                    String hostLabel = hostname.equals(host) ? "unknown" : hostname;
                    System.out.printf("%-18s is ONLINE  (Host: %s)%n", host, hostLabel);
                    onlineCount++;
                }

            } catch (Exception e) {
                System.out.println("Error scanning " + host + ": " + e.getMessage());
            }
        }

        System.out.println("\nScan complete. " + onlineCount + " host(s) found online.");
        scanner.close();
    }
}