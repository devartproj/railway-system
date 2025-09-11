package com.solvd.model.jaxb;

import jakarta.xml.bind.annotation.*;
import java.util.List;

@XmlRootElement(name = "cargoTypes")
@XmlAccessorType(XmlAccessType.FIELD)
public class CargoTypes {

    @XmlElement(name = "cargoType")
    private List<CargoTypeJAXB> cargoTypes;

    public CargoTypes() {
    }

    public List<CargoTypeJAXB> getCargoTypes() {
        return cargoTypes;
    }

    public void setCargoTypes(List<CargoTypeJAXB> cargoTypes) {
        this.cargoTypes = cargoTypes;
    }
}
