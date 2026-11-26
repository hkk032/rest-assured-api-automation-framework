package base;

import config.ConfigReader;
import org.testng.annotations.BeforeSuite;

public class BaseApiTest {
    @BeforeSuite
    public void setup() {
        ConfigReader.loadProperties("config.properties");
    }
}
