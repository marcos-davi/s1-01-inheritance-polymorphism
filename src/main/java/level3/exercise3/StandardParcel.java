package level3.exercise3;

public class StandardParcel extends Shipment{
    private final String zone;
    private final boolean isFragile;

    public StandardParcel(String trackingCode, String zone, boolean isFragile) {
        super(trackingCode);
        this.zone = zone;
        this.isFragile = isFragile;
        this.setEstimatedDays(calculateEstimatedDays());
        this.setShippingCost(calculateShippingCost());
    }

    @Override
    public double calculateShippingCost() {
        double totalCost = 12.0;
        if("Internacional".equalsIgnoreCase(zone)){
            totalCost += 8.0;
        }
        if(isFragile){
            totalCost += 5.0;
        }
        return totalCost;
    }

    @Override
    public int calculateEstimatedDays() {
        int totalDays = 3;
        if("Internacional".equalsIgnoreCase(zone)){
            totalDays += 4;
        }
        return totalDays;
    }
}
