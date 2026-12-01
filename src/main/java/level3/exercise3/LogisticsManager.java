package level3.exercise3;

import java.util.ArrayList;
import java.util.List;

public class LogisticsManager {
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
        if ((licenseId == null)) {
            return false;
        }
        return drivers.removeIf(driver -> driver.getLicenseId().equalsIgnoreCase(licenseId));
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
