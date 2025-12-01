

package parameterExampleTestPackage;


import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import utility.BaseTest;

public class ParameterTestExample extends BaseTest {

  /*  @Parameters("env")
    @Test
    public void runTest(String env) {

        System.out.println("Environment from CMD = " + env);

        String url = "";

        switch (env.toLowerCase()) {
            case "qa":
                url = "https://qa.example.com";
                break;
            case "dev":
                url = "https://dev.example.com";
                break;
            case "prod":
                url = "https://prod.example.com";
                break;
            default:
                throw new RuntimeException("Invalid environment: " + env);
        }

        System.out.println("Opening URL: " + url);

        driver.get(url);
    }
    */
}

