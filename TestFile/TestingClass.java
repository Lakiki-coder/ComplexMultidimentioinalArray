import org.junit.jupiter.api.Test;

import java.sql.SQLOutput;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class TestingClass {

    @Test
    public void testFirst() {
        int[][] testArray = {{1,2,5},{3,4,6}};
        int[][] testArray2 = ReplacementOfRawAndColumn.tranpose(testArray);
        System.out.println(Arrays.deepToString(testArray2));
        //assertEquals();
    }
}
