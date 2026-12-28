package com.socialhike.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Data-Driven Testing helper: reads a JSON file into a list of row maps.
 * Supports either a top-level array, or an object with a named array field.
 */
public final class JsonReader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonReader() {
    }

    public static List<Map<String, String>> readRows(String filePath, String arrayField) {
        try {
            JsonNode root = MAPPER.readTree(new File(filePath));
            JsonNode array = (arrayField == null || arrayField.isBlank()) ? root : root.get(arrayField);
            if (array == null || !array.isArray()) {
                throw new RuntimeException("Expected a JSON array at '" + arrayField + "' in " + filePath);
            }

            List<Map<String, String>> rows = new ArrayList<>();
            for (JsonNode node : array) {
                Map<String, String> row = new LinkedHashMap<>();
                node.fields().forEachRemaining(e -> row.put(e.getKey(), e.getValue().asText()));
                rows.add(row);
            }
            return rows;
        } catch (Exception e) {
            throw new RuntimeException("Failed to read JSON test data: " + e.getMessage(), e);
        }
    }

    /** Converts rows to Object[][] for a TestNG @DataProvider. */
    public static Object[][] toDataProvider(String filePath, String arrayField) {
        List<Map<String, String>> rows = readRows(filePath, arrayField);
        Object[][] data = new Object[rows.size()][1];
        for (int i = 0; i < rows.size(); i++) {
            data[i][0] = rows.get(i);
        }
        return data;
    }
}
