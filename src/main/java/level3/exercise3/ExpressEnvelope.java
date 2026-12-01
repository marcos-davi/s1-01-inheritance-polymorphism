package level3.exercise3;

public class ExpressEnvelope extends Shipment {
    private final String city;
    private final boolean urgentMorning;

    public ExpressEnvelope(String trackingCode, String city, boolean isFragile) {
        super(trackingCode);
        this.city = city;
        this.urgentMorning = isFragile;
        this.setEstimatedDays(calculateEstimatedDays());
        this.setShippingCost(calculateShippingCost());
    }

    public String getCity() {
        return city;
    }

    public boolean isUrgentMorning() {
        return urgentMorning;
    }

    @Override
    public double calculateShippingCost() {
        double totalCost = 18.0;
        if ("Madrid".equalsIgnoreCase(city) || "Barcelona".equalsIgnoreCase(city)) {
            totalCost += 10.0;
        }
        if (urgentMorning) {
            totalCost += 7.0;
        }
        return totalCost;
    }

    @Override
    public int calculateEstimatedDays() {
        return 0;
    }
}
