package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import models.TestDataPOJO;

import java.io.IOException;
import java.io.InputStream;

public class TestDataReader {

    public static TestDataPOJO loadTestData() {
        ObjectMapper mapper = new ObjectMapper();

        try (InputStream input = TestDataReader.class
                .getClassLoader()
                .getResourceAsStream("testdata.json")) {

            if (input == null) {
                throw new RuntimeException("testdata.json not found");
            }

            TestDataPOJO data = mapper.readValue(input, TestDataPOJO.class);
            return data;
        } catch (IOException e) {
            throw new RuntimeException("Unable to read test data", e);
        }
    }
}
