package domain;

import java.util.UUID;

public class Vehicle {
    private UUID id;
    private String licensePlate;
    private VechileType vechileType;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public VechileType getVechileType() {
        return vechileType;
    }

    public void setVechileType(VechileType vechileType) {
        this.vechileType = vechileType;
    }
    public String getDetails(){
        return ("{ Vehicle id is {}" +  id + " " + "license plate is {}"  + licensePlate + "vehicleType {}" + vechileType );
    }


}
