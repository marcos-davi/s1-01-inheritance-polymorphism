package level3.exercise3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Driver {
    private final String name;
    private final String licenseId;
    private final List<Shipment> assignedShipments = new ArrayList<>();

    public Driver(String name, String licenseId) {
        this.name = name;
        this.licenseId = licenseId;
    }

    public String getName() {
        return name;
    }

    public String getLicenseId() {
        return licenseId;
    }

    public List<Shipment> getAssignedShipments() {
        return Collections.unmodifiableList(assignedShipments);
    }

    public boolean addShipment(Shipment shipment) {
        if (shipment == null) {
            return false;
        }
        for (Shipment shipmentExists : assignedShipments) {
            if (shipmentExists.getTrackingCode().equalsIgnoreCase(shipment.getTrackingCode())) {
                return false;
            }
        }
        return assignedShipments.add(shipment);
    }
    public boolean removeShipment(String trackingCode){
        if(trackingCode == null){
            return false;
        }
        return assignedShipments.removeIf(shipment -> shipment.getTrackingCode().equalsIgnoreCase(trackingCode));
    }
}
