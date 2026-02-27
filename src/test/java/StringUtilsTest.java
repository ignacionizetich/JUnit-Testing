import com.LeetcodeJava.classes.StringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;
import org.junit.jupiter.params.shadow.com.univocity.parsers.csv.Csv;

import java.util.stream.Stream;

public class StringUtilsTest {
    private StringUtils stringUtils;

    @BeforeEach
    void setup(){
        stringUtils = new StringUtils();
    }


//    @Test
//    void shouldReturnTrueWhenValueIsNull(){
//        //act
//        boolean result = stringUtils.isEmpty(null);
//
//        //assert
//        Assertions.assertTrue(result);
//    }
//
//
//    @Test
//    void shouldReturnTrueWhenValueIsEmpty(){
//
//        //act
//        boolean result = stringUtils.isEmpty("");
//        //assert
//        Assertions.assertTrue(result);
//    }
//
//    @Test
//    void shouldReturnFalseWhenValueHasContent(){
//
//        //act
//        boolean result = stringUtils.isEmpty("hola");
//
//        // assert
//        Assertions.assertFalse(result);
//    }
//
//
//    @Test
//    void shouldReturnTrueWhenValueHasSpaces(){
//        //act
//        boolean result = stringUtils.isEmpty(" ");
//        //assert
//        Assertions.assertTrue(result);
//    }


    /// -------TEST REVERSE METHOD--------------

//    @Test
//    void shouldReturnNullIfValueIsNull(){
//        String  result =  stringUtils.reverse(null);
//
//        Assertions.assertNull(result);
//
//    }
//
//    @Test
//    void shouldReturnTheSameLetterIfValueHasOneChar(){
//        String result = stringUtils.reverse("a");
//
//        Assertions.assertEquals("a",result);
//    }
//
//
//    @Test
//    void shouldReturnTheReverseWordIfValueHasContent(){
//        String result = stringUtils.reverse("hola");
//
//        Assertions.assertEquals("aloh",result);
//    }
//
//
//    @Test
//    void shouldReturnEmptyValueIfValueIsEmpty(){
//        String result = stringUtils.reverse("");
//
//        Assertions.assertEquals("",result);
//    }
//
//
//    @Test
//    void shouldReturnReverseSpaceIfValueHasSpaces(){
//        String  result = stringUtils.reverse(" ");
//        Assertions.assertEquals(" ", result);
//
//    }
//
//    @DisplayName("Reverse should return null when input is null")
//    @Test
//    void shouldReverseStringWithSpaces() {
//        String result = stringUtils.reverse("h o l a");
//
//        Assertions.assertEquals("a l o h", result);
//    }

    /// =========== Test parametrizado de reverse

    @DisplayName("Parameterized test with csv source")
    @ParameterizedTest
    @CsvSource({
            "hola, aloh",
            "java, avaj"
    })
    void testParameterizedTestWithCsvSource(String input, String expected){
        String result = stringUtils.reverse(input);

        Assertions.assertEquals(expected, result);
    }


    @DisplayName("Parameterized test with null source and empty source")
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"    "})
    void testParameterizedTestWithNullAndEmptySource(String input){
        boolean result = stringUtils.isEmpty(input);

        Assertions.assertTrue(result);
    }


    /// ======metodo de reverse usando methodSource
    @DisplayName("Should reverse all words with method source")
    @ParameterizedTest
    @MethodSource("generateWords")
    void shouldReverseAllWordsWithMethodSource(String value, String expected) {
        String result = stringUtils.reverse(value);

        Assertions.assertEquals(expected,result);
    }

        static Stream<Arguments> generateWords(){
            return Stream.of(
                    Arguments.of("hola", "aloh"),
                    Arguments.of("java", "avaj")
            );
        }




        /// =====metodo isEmpty con method Source
    @ParameterizedTest
    @MethodSource("isEmptyProvider")
    void shouldReturnDynamicExpectedResultInEmptyMethod(String value, boolean expected){
        boolean result = stringUtils.isEmpty(value);

        Assertions.assertEquals(expected,result);
    }

    static Stream<Arguments> isEmptyProvider(){
       return Stream.of("hola", "", " ", null)
               .map(value -> Arguments.of(
                       value, expectedIsEmpty(value)
               ));

    }

    private static boolean expectedIsEmpty(String value){
        return value == null || value.trim().isEmpty();
    }
    }


