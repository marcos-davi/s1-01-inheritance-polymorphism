package level3.exercise3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LogisticsManager {
    private static final double COST_NOT_FOUND = -0.1;
    private static final int DAYS_NOT_FOUND = -1;
    private final List<Driver> drivers = new ArrayList<>();


    public boolean addDriver(Driver driver) {
        if (driver == null) {
            return false;
        }
        for (Driver driveExists : drivers) {
            if (driver.getLicenseId().equalsIgnoreCase(driveExists.getLicenseId())) {
                return false;
            }
        }
        return drivers.add(driver);
    }

    public boolean removeDriver(String licenseId) {
        if (licenseId == null) {
            return false;
        }
        return drivers.removeIf(driver -> driver.getLicenseId().equalsIgnoreCase(licenseId));
    }

    public boolean assignShipmentToDriver(String licenseId, Shipment shipment) {
        if (licenseId == null || shipment == null) {
            return false;
        }
        for (Driver driver : drivers) {
            if (driver.getLicenseId().equalsIgnoreCase(licenseId)) {
                return driver.addShipment(shipment);
            }
        }
        return false;
    }

    public boolean removeShipmentFromDriver(String licenseId, String trackingCode) {
        if (licenseId == null || trackingCode == null) {
            return false;
        }
        for (Driver driver : drivers) {
            if (driver.getLicenseId().equalsIgnoreCase(licenseId)) {
                return driver.removeShipment(trackingCode);
            }
        }
        return false;
    }

    public List<Shipment> getShipmentsByDriver(String licenseId) {
        if (licenseId == null) {
            return Collections.emptyList();
        }

        for (Driver driver : drivers) {
            if (driver.getLicenseId().equalsIgnoreCase(licenseId)) {
                return driver.getAssignedShipments();
            }
        }

        return Collections.emptyList();
    }

    public double calculateShipmentCost(String trackingCode) {
        if (trackingCode == null) {
            return COST_NOT_FOUND;
        }
        for (Driver driver : drivers) {
            for (Shipment shipment : driver.getAssignedShipments()) {
                if (shipment.getTrackingCode().equalsIgnoreCase(trackingCode)) {
                    return shipment.getShippingCost();
                }
            }
        }
        return COST_NOT_FOUND;
    }

    public int calculateShipmentDays(String trackingCode) {
        if (trackingCode == null) {
            return DAYS_NOT_FOUND;
        }
        for (Driver driver : drivers) {
            for (Shipment shipment : driver.getAssignedShipments()) {
                if (shipment.getTrackingCode().equalsIgnoreCase(trackingCode)) {
                    return shipment.getEstimatedDays();
                }
            }
        }
        return DAYS_NOT_FOUND;
    }

    public boolean hasDriver(String licenseId) {
        if (licenseId == null) {
            return false;
        }
        for (Driver driverHas : drivers) {
            if (driverHas.getLicenseId().equalsIgnoreCase(licenseId)) {
                return true;
            }
        }
        return false;
    }
}
