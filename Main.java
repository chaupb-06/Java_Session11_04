package hwss1104;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng thiết bị trong danh sách: ");
        int n = Integer.parseInt(sc.nextLine());
        Device[] devices = new Device[n];
        for (int i = 0; i < n; i++) {
            System.out.println("===== DEVICE INFO =====");
            System.out.println("1. SmartPhone");
            System.out.println("2. Laptop");
            System.out.println("3. Television");
            System.out.print("Your choice: ");
            boolean validChoice = false;
            while (!validChoice) {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1:
                        System.out.println("SmartPhone Info:");
                        System.out.print("id: ");
                        int id1 = Integer.parseInt(sc.nextLine());
                        System.out.print("name: ");
                        String name1 = sc.nextLine();
                        devices[i] = new SmartPhone(id1, name1);
                        validChoice = true;
                        break;
                    case 2:
                        System.out.println("Laptop Info:");
                        System.out.print("id: ");
                        int id2 = Integer.parseInt(sc.nextLine());
                        System.out.print("name: ");
                        String name2 = sc.nextLine();
                        devices[i] = new Laptop(id2, name2);
                        validChoice = true;
                        break;
                    case 3:
                        System.out.println("Television Info:");
                        System.out.print("id: ");
                        int id3 = Integer.parseInt(sc.nextLine());
                        System.out.print("name: ");
                        String name3 = sc.nextLine();
                        devices[i] = new Television(id3, name3);
                        validChoice = true;
                        break;
                    default:
                        System.out.print("Retry: ");
                }
            }
        }
        for (Device d : devices) {
            System.out.println("=========================================");
            d.turnOn();
            if (d instanceof Connectable) {
                ((Connectable) d).connectWifi();
            }
            if (d instanceof Chargeable) {
                ((Chargeable) d).charge();
            }
            d.turnOff();
        }
    }
}
