import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TwelveHomeTask_2 {
    public static void main(String[] args) {
        Scanner secondScanner = new Scanner(System.in);
        String stringSecondTask = secondScanner.nextLine();
        Pattern emailPattern = Pattern.compile("[A-Za-z]{1,}[@][a-z]+\\.[a-z]{2,}");
        Matcher emailMatcher = emailPattern.matcher(stringSecondTask);
        while (emailMatcher.find()) {
            System.out.println("email: " + emailMatcher.group());
        }

        Pattern documentPattern = Pattern.compile("(\\d{4}-){2}\\d{2}");
        Matcher documentMatcher = documentPattern.matcher(stringSecondTask);
        while (documentMatcher.find()) {
            System.out.println("Document number: " + documentMatcher.group());
        }

        Pattern phonePattern = Pattern.compile("\\+\\$\\d{2,}\\$\\d{7,}"); //не получается вывести символы "(" и ")", как можно пофмксить? Через \\ пытается найти символ $
        Matcher phoneMatcher = phonePattern.matcher(stringSecondTask);
        while (phoneMatcher.find()) {
            System.out.println("Phone number: " + phoneMatcher.group());
        }
    }
}
