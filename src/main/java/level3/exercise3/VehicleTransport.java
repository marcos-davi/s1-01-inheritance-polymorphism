package level3.exercise3;

public class VehicleTransport extends Shipment{
    private final String vehicleType;
    private final boolean enclosedTrailer;

    public VehicleTransport(String trackingCode, String vehicleType, boolean enclosedTrailer) {
        super(trackingCode);
        this.vehicleType = vehicleType;
        this.enclosedTrailer = enclosedTrailer;
        this.setEstimatedDays(calculateEstimatedDays());
        this.setShippingCost(calculateShippingCost());
    }

    @Override
    public double calculateShippingCost() {
        double totalCost = 250.0;
        if("Luxury".equalsIgnoreCase(vehicleType)){
            totalCost += 90.0;
        }
        if(enclosedTrailer){
            totalCost += 60.0;
        }
        return totalCost;
    }

    @Override
    public int calculateEstimatedDays() {
        int totalDays = 5;
        if(enclosedTrailer){
            totalDays -= 1;
        }
        return totalDays;
    }
}
