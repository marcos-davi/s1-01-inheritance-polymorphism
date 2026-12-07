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
        String normalizedLicenseId = licenseId.trim();
        if (findDriverById(normalizedLicenseId) != null) {
            return false;
        }
        drivers.add(new Driver(name.trim(), normalizedLicenseId));
        return true;
    }

    public boolean removeDriver(String licenseId) {
        Driver driver = findDriverById(licenseId);
        return driver != null && drivers.remove(driver);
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
        Driver driver = findDriverById(licenseId);
        return driver != null && driver.removeShipment(trackingCode);
    }

    public List<Shipment> getShipmentsByDriver(String licenseId) {
        Driver driver = findDriverById(licenseId);
        return driver == null ? null : driver.getAssignedShipments();
    }

    public double calculateShipmentCost(String licenseId, String trackingCode) {
        Driver driver = findDriverById(licenseId);
        if (driver == null || isBlank(trackingCode)) {
            return COST_NOT_FOUND;
        }
        Shipment shipment = findShipmentByCode(driver, trackingCode);
        return shipment == null ? COST_NOT_FOUND : shipment.getShippingCost();
    }

    public int calculateShipmentDays(String licenseId, String trackingCode) {
        Driver driver = findDriverById(licenseId);
        if (driver == null || isBlank(trackingCode)) {
            return DAYS_NOT_FOUND;
        }
        Shipment shipment = findShipmentByCode(driver, trackingCode);
        return shipment == null ? DAYS_NOT_FOUND : shipment.getEstimatedDays();
    }

    public boolean hasDriver(String licenseId) {
        return findDriverById(licenseId) != null;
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
