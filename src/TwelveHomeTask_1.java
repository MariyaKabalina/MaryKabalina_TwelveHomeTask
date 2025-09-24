import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TwelveHomeTask_1 {
    public static void main(String[] args) {
        Scanner firstScanner = new Scanner(System.in);
        String firstTask = firstScanner.nextLine();
        Pattern firstTaskPattern = Pattern.compile("([A-Z]{2,6}){1,}");
        Matcher mfirst = firstTaskPattern.matcher(firstTask);
        while (mfirst.find()) {
            System.out.println(mfirst.group());
        }
    }
}
