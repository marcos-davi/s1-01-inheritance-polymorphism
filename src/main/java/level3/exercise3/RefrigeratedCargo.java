package level3.exercise3;

public class RefrigeratedCargo extends Shipment {
    private final String cargoType;
    private final boolean deepFreeze;

    public RefrigeratedCargo(String tackingCode, String cargoType, boolean deepFreeze) {
        super(tackingCode);
        this.cargoType = cargoType;
        this.deepFreeze = deepFreeze;
        this.setEstimatedDay(calculateEstimatedDays());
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
        double totalCost = 95.0;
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
        int totalDays = 2;
        if (isDeepFreeze()){
            totalDays += 2;

        }
        return totalDays;
    }
}
