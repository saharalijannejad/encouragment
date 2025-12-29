package test;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.*;

public class JsonExample {
    public static void main(String[] args) throws IOException {

        Map<String, Long> map = new TreeMap<>(Comparator.reverseOrder());
        map.put("A", 50L);
        map.put("B", 100L);
        map.put("C", 75L);


        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.writeValue(new File("data.json"), map);


        Map<String, Long> readMap = objectMapper.readValue(new File("data.json"), Map.class);
        System.out.println("Data from JSON: " + readMap);
    }
}
