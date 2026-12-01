package level3.exercise3;

public class HeavyPallet extends Shipment{
    private final String weightCategory;
    private static final double BASE_COST = 140.0;
    private static final int BASE_DAYS = 4;


    public HeavyPallet(String trackingCode, String weightCategory) {
        super(trackingCode);
        this.weightCategory = weightCategory;
        this.setEstimatedDays(calculateEstimatedDays());
        this.setShippingCost(calculateShippingCost());
    }

    @Override
    public double calculateShippingCost() {
        double totalCost = BASE_COST;
        if ("Overweight".equalsIgnoreCase(weightCategory)) {
            totalCost += 65.0;
        }
        return totalCost;
    }


    @Override
    public int calculateEstimatedDays() {
        int totalDays = BASE_DAYS;
        if("Overweight".equalsIgnoreCase(weightCategory)){
            totalDays += 2;
        }
        return totalDays;
    }
}
