
package computersystem;


public class RAM {

    
    private double totalCapacity;
    private double usedMemory;

    
    public RAM(double totalCapacity) {
        if (totalCapacity > 0) {
            this.totalCapacity = totalCapacity;
            this.usedMemory = 0;
        } else {
            throw new IllegalArgumentException(
                "RAM capacity must be positive."
            );
        }
    }

    
    public void displayMemory() {
        System.out.println("Total Memory: " + totalCapacity + " GB");
        System.out.println("Used Memory: " + usedMemory + " GB");
        System.out.println("Available Memory: " + getAvailableMemory() + " GB");
    }

    
    public double getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

   
    public boolean allocateMemory(double amount) {

        if (amount <= 0 || amount > getAvailableMemory()) {
            System.out.println("Invalid memory allocation!");
            return false;
        }

        usedMemory += amount;
        System.out.println(amount + " GB allocated successfully.");
        return true;
    }

    
    public boolean releaseMemory(double amount) {

        if (amount <= 0 || amount > usedMemory) {
            System.out.println("Invalid memory release!");
            return false;
        }

        usedMemory -= amount;
        System.out.println(amount + " GB released successfully.");
        return true;
    }
}
