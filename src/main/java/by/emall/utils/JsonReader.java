package by.emall.utils;

import by.emall.models.TestData;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.DataProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

public class JsonReader {

    private static final String FILE_PATH = "src/test/resources/test-data/testData.json";

    @DataProvider(name = "regData")
    public Object[][] getRegData() throws IOException {
        List<TestData> testDataList = readTestDataFromJson(FILE_PATH);
        return testDataList.stream()
                .filter(data -> data.getRegData() != null)
                .map(data -> new Object[]{data})
                .toArray(Object[][]::new);
    }

    @DataProvider(name = "sizeOfTireData")
    public Object[][] getSizeOfTireData() throws IOException {
        List<TestData> testDataList = readTestDataFromJson(FILE_PATH);
        return testDataList.stream()
                .filter(data -> data.getSizeOfTireData() != null)
                .map(data -> new Object[]{data})
                .toArray(Object[][]::new);
    }

    private List<TestData> readTestDataFromJson(String filePath) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        File file = new File(filePath);
        try (FileInputStream fis = new FileInputStream(file)) {
            return objectMapper.readValue(
                    fis,
                    new TypeReference<List<TestData>>() {}
            );
        }
    }
}