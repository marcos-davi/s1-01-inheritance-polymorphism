package level3.exercise3;

public class HeavyPallet extends Shipment{
    private final String weightCategory;


    public HeavyPallet(String trackingCode, String weightCategory) {
        super(trackingCode);
        this.weightCategory = weightCategory;
        this.setEstimatedDays(calculateEstimatedDays());
        this.setShippingCost(calculateShippingCost());
    }

    @Override
    public double calculateShippingCost() {
        double totalCost = 140.0;
        if ("Overweight".equalsIgnoreCase(weightCategory)) {
            totalCost += 65.0;
        }
        return totalCost;
    }


    @Override
    public int calculateEstimatedDays() {
        int totalDays = 4;
        if("Overweight".equalsIgnoreCase(weightCategory)){
            totalDays += 2;
        }
        return totalDays;
    }
}
