package level3.exercise3;

public class StandardParcel extends Shipment{
    private final String zone;
    private final boolean isFragile;
    private static final double BASE_COST = 12.0;
    private static final int BASE_DAYS = 3;


    public StandardParcel(String trackingCode, String zone, boolean isFragile) {
        super(trackingCode);
        this.zone = zone;
        this.isFragile = isFragile;
        setEstimatedDays(calculateEstimatedDays());
        setShippingCost(calculateShippingCost());
    }

    @Override
    public double calculateShippingCost() {
        double totalCost = BASE_COST;
        if("International".equalsIgnoreCase(zone)){
            totalCost += 8.0;
        }
        if(isFragile){
            totalCost += 5.0;
        }
        return totalCost;
    }

    @Override
    public int calculateEstimatedDays() {
        int totalDays = BASE_DAYS;
        if("International".equalsIgnoreCase(zone)){
            totalDays += 4;
        }
        return totalDays;
    }
}
