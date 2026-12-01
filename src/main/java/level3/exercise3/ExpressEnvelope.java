package level3.exercise3;

public class ExpressEnvelope extends Shipment {
    private final String city;
    private final boolean urgentMorning;
    private static final double BASE_COST = 18.0;
    private static final int BASE_DAYS = 1;

    public ExpressEnvelope(String trackingCode, String city, boolean urgentMorning) {
        super(trackingCode);
        this.city = city;
        this.urgentMorning = urgentMorning;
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
        double totalCost = BASE_COST;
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
        return BASE_DAYS;
    }
}
