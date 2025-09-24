import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TwelveHomeTask_Practis {
    public static void main(String[] args) {
        String practis = "Today my 17th lesson. I’m the best 1! Find me in inst: @teachmeskills";

        //1
        Pattern first = Pattern.compile("[\\d]");
        Matcher mfirst = first.matcher(practis);
        while (mfirst.find()) {
            System.out.println(mfirst.group());
        }

        //2
        System.out.println(practis.replaceAll("[A-z]", "&"));

        //3
        Pattern second = Pattern.compile("[@][A-z]{2,}");
        Matcher msecond = second.matcher(practis);
        while (msecond.find()) {
            System.out.println(msecond.group());
        }

        //4
        String four = "null";
        System.out.println(four.matches("null"));

        //5
        String five = "“Hello \\n world \\n !!!";
        System.out.println(five.replaceAll("\\\\n", ""));

        //6
        String six = "Всем привет!! Меня зовут Билл Гейтс и я мечтаю учиться в TeachMeSkills!";
        Pattern sixth = Pattern.compile("[А-Я][а-я]{2,} [А-Я][а-я]{2,}");
        Matcher msixth = sixth.matcher(six);
        while (msixth.find()) {
            System.out.println(msixth.group());
        }
    }
}
