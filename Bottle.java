public class Bottle {
    private double maxCapacity;
    private double currentAmt;

    public Bottle (double capacity) {
        maxCapacity = capacity;
        currentAmt = capacity;
    }

    public double updateAmount (double remove) {
        currentAmt -= remove;
        if (currentAmt < maxCapacity * 0.25) {
            currentAmt = maxCapacity;
        }
        return currentAmt;
    }
}