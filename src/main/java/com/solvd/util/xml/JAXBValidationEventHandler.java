package com.solvd.util.xml;

import jakarta.xml.bind.ValidationEvent;
import jakarta.xml.bind.ValidationEventHandler;

public class JAXBValidationEventHandler implements ValidationEventHandler {
    @Override
    public boolean handleEvent(ValidationEvent event) {
        System.out.println("XML Validation Event: " + event.getMessage());

        // Severity levels: 0=warning, 1=error, 2=fatal error
        if (event.getSeverity() > ValidationEvent.ERROR) {
            System.err.println("Fatal XML Schema validation error: " + event.getMessage());
            return false; // Will stop the unmarshalling
        }

        if (event.getSeverity() == ValidationEvent.ERROR) {
            System.err.println("XML Schema validation error: " + event.getMessage());
        } else {
            System.out.println("XML Schema validation warning: " + event.getMessage());
        }

        return true; // Continue validation
    }
}
