package level3.exercise3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LogisticsManager {
    private static final double COST_NOT_FOUND = -1.0;
    private static final int DAYS_NOT_FOUND = -1;
    private final List<Driver> drivers = new ArrayList<>();


    public boolean addDriver(String name, String licenseId) {
        if (isBlank(name) || isBlank(licenseId)) {
            return false;
        }
        for (Driver driveExists : drivers) {
            if (driveExists.getLicenseId().equalsIgnoreCase(licenseId)) {
                return false;
            }
        }
        Driver driveExists = new Driver(name.trim(), licenseId.trim());
        return drivers.add(driveExists);

    }

    public boolean removeDriver(String licenseId) {
        if (licenseId == null) {
            return false;
        }
        return drivers.removeIf(driver -> driver.getLicenseId().equalsIgnoreCase(licenseId));
    }

    public boolean assignShipmentToDriver(String licenseId, Shipment shipment) {
        // 1. Validar que el envío y su código no sean nulos ni vacíos
        if (shipment == null || isBlank(shipment.getTrackingCode())) {
            return false;
        }

        // 2. Buscar al conductor; si no existe, abortar
        Driver driver = findDriverById(licenseId);
        if (driver == null) {
            return false;
        }

        // 3. Comprobar que el trackingCode no exista ya en NINGÚN conductor de la flota
        if (trackingCodeExists(shipment.getTrackingCode())) {
            return false;
        }

        // 4. Todo correcto: delegar en Driver para guardar el envío
        driver.addShipment(shipment);
        return true;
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
            return null;
        }

        for (Driver driver : drivers) {
            if (driver.getLicenseId().equalsIgnoreCase(licenseId)) {
                return driver.getAssignedShipments();
            }
        }

        return null;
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

    private Driver findDriverById(String licenseId) {
        if (isBlank(licenseId)) {
            return null;
        }
        String id = licenseId.trim();
        for (Driver driver : drivers) {
            if (driver.getLicenseId().equalsIgnoreCase(id)) {
                return driver;
            }
        }
        return null;
    }

    private Shipment findShipmentByCode(Driver driver, String trackingCode) {
        if (driver == null || isBlank(trackingCode)) {
            return null;
        }
        String code = trackingCode.trim();
        for (Shipment shipment : driver.getAssignedShipments()) {
            String storedCode = shipment.getTrackingCode();
            if (storedCode != null && code.equalsIgnoreCase(storedCode.trim())) {
                return shipment;
            }
        }
        return null;
    }

    private boolean trackingCodeExists(String trackingCode) {
        for (Driver driver : drivers) {
            if (findShipmentByCode(driver, trackingCode) != null) {
                return true;
            }
        }
        return false;
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

}
