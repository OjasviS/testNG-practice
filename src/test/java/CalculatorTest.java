import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CalculatorTest {

    private int a;
    private int b;
    private final Double param1Min = 0.0;
    private final Double param2Min = 0.0;

    @BeforeClass
    public void setup() throws SkipException {
        a = 10;
        b = 5;
        Double param1 = Double.parseDouble(System.getProperty("param1"));
        Double param2 = Double.parseDouble(System.getProperty("param1"));
        System.out.println("Setup executed");
        if(param1 < param1Min || param2 < param2Min)
        {
            System.out.println("skipping tests");
            throw new SkipException("Skipping tests");
        }
        System.out.println("executing tests");

    }

    @Test
    public void additionTest() {
        int result = a + b;
        System.out.println("Running first test");
        Assert.assertEquals(result, 15);
    }

    @Test
    public void subtractionTest() {
        int result = a - b;
        System.out.println("Running second test");
        Assert.assertEquals(result, 5);
    }
}
