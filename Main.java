

package computersystem;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

       
        CPU cpu = new CPU("Intel Core i7", 8, 3.5);
        RAM ram = new RAM(16);
        Storage storage = new Storage("SSD", 512);

        Computer computer = new Computer(
                "My Computer", cpu, ram, storage
        );

        int choice;

        do {
            System.out.println("\n===== COMPUTER SYSTEM MENU =====");
            System.out.println("1. Power On Computer");
            System.out.println("2. Shut Down Computer");
            System.out.println("3. Display Computer Specifications");
            System.out.println("4. Display CPU Information");
            System.out.println("5. Display RAM Information");
            System.out.println("6. Allocate RAM");
            System.out.println("7. Release RAM");
            System.out.println("8. Display Storage Information");
            System.out.println("9. Store Data");
            System.out.println("10. Remove Data");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    computer.powerOn();
                    break;

                case 2:
                    computer.shutDown();
                    break;

                case 3:
                    computer.displaySpecifications();
                    break;

                case 4:
                    cpu.displaySpecifications();
                    break;

                case 5:
                    ram.displayMemory();
                    break;

                case 6:
                    System.out.print("Enter memory amount (GB): ");
                    double allocate = input.nextDouble();
                    ram.allocateMemory(allocate);
                    break;

                case 7:
                    System.out.print("Enter memory amount to release (GB): ");
                    double release = input.nextDouble();
                    ram.releaseMemory(release);
                    break;

                case 8:
                    storage.displaySpecifications();
                    break;

                case 9:
                    System.out.print("Enter data size (GB): ");
                    double store = input.nextDouble();
                    storage.storeData(store);
                    break;

                case 10:
                    System.out.print("Enter data size to remove (GB): ");
                    double remove = input.nextDouble();
                    storage.removeData(remove);
                    break;

                case 0:
                    System.out.println("Exiting Computer System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
