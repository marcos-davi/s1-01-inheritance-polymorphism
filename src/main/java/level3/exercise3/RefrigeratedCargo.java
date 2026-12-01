package level3.exercise3;

public class RefrigeratedCargo extends Shipment {
    private final String cargoType;
    private final boolean deepFreeze;
    private static final double BASE_COST = 95.0;
    private static final int BASE_DAYS = 2;

    public RefrigeratedCargo(String trackingCode, String cargoType, boolean deepFreeze) {
        super(trackingCode);
        this.cargoType = cargoType;
        this.deepFreeze = deepFreeze;
        this.setEstimatedDays(calculateEstimatedDays());
        this.setShippingCost(calculateShippingCost());
    }

    public String getCargoType() {
        return cargoType;
    }

    public boolean isDeepFreeze() {
        return deepFreeze;
    }

    @Override
    public double calculateShippingCost() {
        double totalCost = BASE_COST;
        if ("Pharma".equalsIgnoreCase(cargoType)) {
            totalCost += 40.0;
        }
        if (deepFreeze) {
            totalCost += 25.0;
        }
        return totalCost;
    }

    @Override
    public int calculateEstimatedDays() {
        int totalDays = BASE_DAYS;
        if (isDeepFreeze()){
            totalDays += 1;

        }
        return totalDays;
    }
}
