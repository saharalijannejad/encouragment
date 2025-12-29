package test;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamProcessing {
    public static void main(String[] args) {

        Stream<String> dataStream = Stream.of("Data1", "Data2", "Data3", "Data4");


        List<String> processedData = dataStream
                .parallel()
                .map(String::toUpperCase) 
                .collect(Collectors.toList());

        System.out.println("Processed Data: " + processedData);
    }
}
