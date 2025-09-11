package com.solvd.util.xml;

import com.solvd.model.CargoType;
import com.solvd.model.jaxb.CargoTypeJAXB;
import com.solvd.model.jaxb.CargoTypes;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import javax.xml.XMLConstants;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CargoTypeJAXBParser implements XMLParser<CargoType> {

    private static final String SCHEMA_PATH = "src/main/resources/schema/cargo_types.xsd";

    @Override
    public List<CargoType> parse(String xmlFilePath) {
        try {
            // Create JAXB context and unmarshaller
            JAXBContext context = JAXBContext.newInstance(CargoTypes.class);
            Unmarshaller unmarshaller = context.createUnmarshaller();

            // Add schema validation
            SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = schemaFactory.newSchema(new File(SCHEMA_PATH));
            unmarshaller.setSchema(schema);
            unmarshaller.setEventHandler(new JAXBValidationEventHandler());

            // Unmarshal XML to Java objects
            CargoTypes cargoTypes = (CargoTypes) unmarshaller.unmarshal(new File(xmlFilePath));

            // Convert JAXB model to domain model
            return cargoTypes.getCargoTypes().stream()
                    .map(this::convertToModel)
                    .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("JAXB Parser error: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    @Override
    public void export(List<CargoType> data, String xmlFilePath) {
        try {
            // Convert domain model to JAXB model
            List<CargoTypeJAXB> jaxbCargoTypes = data.stream()
                    .map(this::convertToJAXB)
                    .collect(Collectors.toList());

            CargoTypes cargoTypes = new CargoTypes();
            cargoTypes.setCargoTypes(jaxbCargoTypes);

            // Create JAXB context and marshaller
            JAXBContext context = JAXBContext.newInstance(CargoTypes.class);
            Marshaller marshaller = context.createMarshaller();

            // Configure marshaller
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            // Add schema validation
            SchemaFactory schemaFactory = SchemaFactory.newInstance(XMLConstants.W3C_XML_SCHEMA_NS_URI);
            Schema schema = schemaFactory.newSchema(new File(SCHEMA_PATH));
            marshaller.setSchema(schema);
            marshaller.setEventHandler(new JAXBValidationEventHandler());

            // Marshal Java objects to XML
            marshaller.marshal(cargoTypes, new File(xmlFilePath));
        } catch (Exception e) {
            System.err.println("JAXB Export error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private CargoType convertToModel(CargoTypeJAXB jaxbCargoType) {
        return new CargoType(
                jaxbCargoType.getId(),
                jaxbCargoType.getName(),
                jaxbCargoType.getDescription(),
                jaxbCargoType.isHazardous()
        );
    }

    private CargoTypeJAXB convertToJAXB(CargoType cargoType) {
        return new CargoTypeJAXB(
                cargoType.getId(),
                cargoType.getName(),
                cargoType.getDescription(),
                cargoType.isHazardous()
        );
    }
}
