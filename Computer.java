

package computersystem;


public class Computer {

    
    private String computerName;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean powerState;

    
    public Computer(String computerName, CPU cpu, RAM ram, Storage storage) {
        this.computerName = computerName;
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
        this.powerState = false;
    }

    
    public void powerOn() {
        if (!powerState) {
            powerState = true;
            System.out.println("Computer is now ON.");
        } else {
            System.out.println("Computer is already ON.");
        }
    }

    
    public void shutDown() {
        if (powerState) {
            powerState = false;
            System.out.println("Computer is now OFF.");
        } else {
            System.out.println("Computer is already OFF.");
        }
    }

    
    public void displaySpecifications() {
        System.out.println("\n===== COMPUTER SPECIFICATIONS =====");
        System.out.println("Computer Name: " + computerName);

        System.out.println("\n--- CPU Information ---");
        cpu.displaySpecifications();

        System.out.println("\n--- RAM Information ---");
        ram.displayMemory();

        System.out.println("\n--- Storage Information ---");
        storage.displaySpecifications();

        displayPowerStatus();
    }

    
    public void displayPowerStatus() {
        System.out.println("Power Status: "
                + (powerState ? "ON" : "OFF"));
    }

    
    public CPU getCPU() {
        return cpu;
    }

    public RAM getRAM() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }
}
