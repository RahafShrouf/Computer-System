
package computersystem;

public class CPU {

    private String model;
    private int numberOfCores;
    private double clockSpeed;
    private long accumulatorRegister;
    private int programCounter;

 
    public CPU(String model, int numberOfCores, double clockSpeed) {
        this.model = model;
        this.numberOfCores = numberOfCores;
        this.clockSpeed = clockSpeed;
        this.accumulatorRegister = 0;
        this.programCounter = 0;
    }

    public void displaySpecifications() {
        System.out.println("CPU Model: " + model);
        System.out.println("Number of Cores: " + numberOfCores);
        System.out.println("Clock Speed: " + clockSpeed + " GHz");
    }

    
    public long getAccumulatorRegister() {
        return accumulatorRegister;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    
    public void resetRegisters() {
        accumulatorRegister = 0;
        programCounter = 0;
        System.out.println("CPU registers have been reset.");
    }
}

