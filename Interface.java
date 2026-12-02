interface ParkingCharges {
    void calculateCharge();
    void displayParkingDetails();
}

class VehicleParking {
    String vehicleNo, vehicleType;
    double parkingHrs;

    VehicleParking(String no, String type, double hrs) {
        vehicleNo = no;
        vehicleType = type;
        parkingHrs = hrs;
    }
}

class TwoWheeler extends VehicleParking implements ParkingCharges {
    double totalCharge;

    TwoWheeler(String no, double hrs) {
        super(no, "Two Wheeler", hrs);
    }

    public void calculateCharge() {
        totalCharge = (parkingHrs <= 2) ? 20* parkingHrs : (20 * 2) + (parkingHrs - 2) * 10;
    }

    public void displayParkingDetails() {
        System.out.println(vehicleType + " [" + vehicleNo + "] for " + parkingHrs + " hrs. Charge: Rs. " + totalCharge);
    }
}

class FourWheeler extends VehicleParking implements ParkingCharges {
    double totalCharge;

    FourWheeler(String no, double hrs) {
        super(no, "Four Wheeler", hrs);
    }

    public void calculateCharge() {
        totalCharge = (parkingHrs <= 2) ? 50 * parkingHrs : (50 * 2) + (parkingHrs - 2) * 30;
    }

    public void displayParkingDetails() {
        System.out.println(vehicleType + " [" + vehicleNo + "] for " + parkingHrs + " hrs. Charge: Rs. " + totalCharge);
    }
}

public class Interface {
    public static void main(String[] args) {
        ParkingCharges p;

        p = new TwoWheeler("KA-01-1234", 4);
        p.calculateCharge();
        p.displayParkingDetails();

        p = new FourWheeler("KA-02-5678", 3);
        p.calculateCharge();
        p.displayParkingDetails();
    }
}
