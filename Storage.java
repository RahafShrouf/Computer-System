
package computersystem;


public class Storage {

   
    private String deviceName;
    private double totalCapacity;
    private double usedCapacity;

  
    public Storage(String deviceName, double totalCapacity) {
        if (deviceName == null || deviceName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Device name cannot be empty."
            );
        }

        if (totalCapacity <= 0) {
            throw new IllegalArgumentException(
                "Storage capacity must be positive."
            );
        }

        this.deviceName = deviceName;
        this.totalCapacity = totalCapacity;
        this.usedCapacity = 0;
    }

    
    public void displaySpecifications() {
        System.out.println("Device Name: " + deviceName);
        System.out.println("Total Capacity: " + totalCapacity + " GB");
        System.out.println("Used Capacity: " + usedCapacity + " GB");
        System.out.println("Available Space: "
                + getAvailableSpace() + " GB");
    }

    
    public double getAvailableSpace() {
        return totalCapacity - usedCapacity;
    }

    
    public boolean storeData(double amount) {

        if (amount <= 0 || amount > getAvailableSpace()) {
            System.out.println("Invalid storage operation!");
            return false;
        }

        usedCapacity += amount;
        System.out.println(amount + " GB stored successfully.");
        return true;
    }

    
    public boolean removeData(double amount) {

        if (amount <= 0 || amount > usedCapacity) {
            System.out.println("Invalid removal operation!");
            return false;
        }

        usedCapacity -= amount;
        System.out.println(amount + " GB removed successfully.");
        return true;
    }
}
