package level3.exercise3;

public class HeavyPallet extends Shipment{
    private final String weightCategory;


    public HeavyPallet(String tackingCode, String weightCategory) {
        super(tackingCode);
        this.weightCategory = weightCategory;
        this.setEstimatedDay(calculateEstimatedDays());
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
