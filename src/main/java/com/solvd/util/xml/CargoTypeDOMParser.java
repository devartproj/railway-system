package com.solvd.util.xml;

import com.solvd.model.CargoType;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class CargoTypeDOMParser implements XMLParser<CargoType> {

    @Override
    public List<CargoType> parse(String xmlFilePath) {
        List<CargoType> cargoTypes = new ArrayList<>();

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(new File(xmlFilePath));

            NodeList nodeList = document.getElementsByTagName("cargoType");

            for (int i = 0; i < nodeList.getLength(); i++) {
                Element element = (Element) nodeList.item(i);

                CargoType cargoType = new CargoType();
                cargoType.setId(Integer.parseInt(getTextContent(element, "id")));
                cargoType.setName(getTextContent(element, "name"));
                cargoType.setDescription(getTextContent(element, "description"));
                cargoType.setHazardous(Boolean.parseBoolean(getTextContent(element, "hazardous")));

                cargoTypes.add(cargoType);
            }

        } catch (Exception e) {
            System.err.println("DOM Parser error: " + e.getMessage());
        }

        return cargoTypes;
    }

    @Override
    public void export(List<CargoType> data, String xmlFilePath) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.newDocument();

            Element rootElement = document.createElement("cargoTypes");
            document.appendChild(rootElement);

            for (CargoType cargoType : data) {
                Element cargoElement = document.createElement("cargoType");

                cargoElement.appendChild(createElement(document, "id", String.valueOf(cargoType.getId())));
                cargoElement.appendChild(createElement(document, "name", cargoType.getName()));
                cargoElement.appendChild(createElement(document, "description", cargoType.getDescription()));
                cargoElement.appendChild(createElement(document, "hazardous", String.valueOf(cargoType.isHazardous())));

                rootElement.appendChild(cargoElement);
            }

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            DOMSource source = newDOMSource(document);
            StreamResult result = new StreamResult(new File(xmlFilePath));
            transformer.transform(source, result);

        } catch (Exception e) {
            System.err.println("DOM Export error: " + e.getMessage());
        }
    }
    /// to check
    private DOMSource newDOMSource(Document document) {
        return new DOMSource(document, "UTF-8");
    }

    private String getTextContent(Element element, String tagName) {
        return element.getElementsByTagName(tagName).item(0).getTextContent();
    }

    private Element createElement(Document document, String name, String value) {
        Element element = document.createElement(name);
        element.appendChild(document.createTextNode(value));
        return element;
    }
}
