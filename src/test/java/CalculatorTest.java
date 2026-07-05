import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
    Calculator cal=new Calculator();

    @Test void testAdd(){assertEquals(30,cal.add(20,10));}
    @Test void testSub(){assertEquals(10,cal.subtract(20,10));}
    @Test void testMul(){assertEquals(200,cal.multiply(20,10));}
    @Test void testDiv(){assertEquals(2,cal.divide(20,10));}
}
