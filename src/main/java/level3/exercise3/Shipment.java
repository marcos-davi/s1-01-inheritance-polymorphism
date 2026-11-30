package level3.exercise3;

public abstract class Shipment {
    private final String tackingCode;
    private String destination;
    private double shippingCost;
    private int estimatedDay;

    public Shipment(String tackingCode) {
        this.tackingCode = tackingCode;
    }

    public String getTackingCode() {
        return tackingCode;
    }

    public String getDestination() {
        return destination;
    }

    public double getShippingCost() {
        return shippingCost;
    }

    protected void setShippingCost(double shippingCost) {
        this.shippingCost = shippingCost;
    }

    public int getEstimatedDay() {
        return estimatedDay;
    }

    protected void setEstimatedDay(int estimatedDay) {
        this.estimatedDay = estimatedDay;
    }

    public abstract double calculateShippingCost();
    public abstract int calculateEstimatedDays();
}
