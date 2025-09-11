package com.solvd.util.json;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonUtil {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    static {
        // Configure object mapper
        objectMapper.registerModule(new JavaTimeModule()); // Support for Java 8 date/time types
        objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT); // Pretty print
    }

    // Read single object from JSON file
    public static <T> T readValue(String jsonFilePath, Class<T> valueType) throws IOException {
        return objectMapper.readValue(new File(jsonFilePath), valueType);
    }

    // Read list of objects from JSON file
    public static <T> List<T> readList(String jsonFilePath, Class<T> elementType) throws IOException {
        CollectionType listType = objectMapper.getTypeFactory()
                .constructCollectionType(ArrayList.class, elementType);
        return objectMapper.readValue(new File(jsonFilePath), listType);
    }

    // Write object to JSON file
    public static void writeValue(String jsonFilePath, Object value) throws IOException {
        objectMapper.writeValue(new File(jsonFilePath), value);
    }
}
