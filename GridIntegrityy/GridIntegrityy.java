
import java.util.Arrays;

public class GridIntegrityy {

    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }

    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }

    public static void main(String[] args) {

        Object[][] sheet1 = {
            {"Name", "Age"},
            {"John", 20},
            {"Alice", 25}
        };

        Object[][] sheet2 = {
            {"Name", "Age"},
            {"John", 20},
            {"Alice", 25}
        };

        System.out.println(areSheetsEqual(sheet1, sheet2));

        System.out.println(sheetDigest(sheet1));
        System.out.println(sheetDigest(sheet2));

        System.out.println(sheetDigest(sheet1) == sheetDigest(sheet2));
    }
}
