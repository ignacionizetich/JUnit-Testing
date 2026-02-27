import com.LeetcodeJava.classes.Calculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class calculatorTest {


    @Test
    void testSum(){
        /// arrange
        Calculator calculator = new Calculator();

        /// act
        int result = calculator.suma(2,3);
        /// assert
        assertEquals(5,result);

    }


}
