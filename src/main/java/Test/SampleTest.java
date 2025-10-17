package Test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.AfterClass;

public class SampleTest {

    @BeforeClass
    public void setup() {
        System.out.println("Setup before class");
    }

    @Test
    public void testMethod() {
        System.out.println("Test method");
    }

    @AfterClass
    public void teardown() {
        System.out.println("Teardown after class");
    }
}
