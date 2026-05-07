import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Scanner;
void main() {
    Scanner scan = new Scanner(System.in);
    System.out.println("Введите строку с ip-адрессом");
    String a = scan.nextLine();
    String pat2 = "::1";
    String pat = "([0-9a-fA-F]?[0-9a-fA-F]?[0-9a-fA-F]?[0-9afA-F]):([0-9a-fA-F]?[0-9a-fA-F]?[0-9a-fA-F]?[0-9afA-F])?:([0-9a-fA-F]?[0-9a-fA-F]?[0-9a-fA-F]?[0-9afA-F])?:([0-9a-fA-F]?[0-9a-fA-F]?[0-9a-fA-F]?[0-9afA-F])?:([0-9a-fA-F]?[0-9a-fA-F]?[0-9a-fA-F]?[0-9afA-F])?:([0-9a-fA-F]?[0-9a-fA-F]?[0-9a-fA-F]?[0-9afA-F])?:([0-9a-fA-F]?[0-9a-fA-F]?[0-9a-fA-F]?[0-9afA-F])?:([0-9a-fA-F]?[0-9a-fA-F]?[0-9a-fA-F]?[0-9afA-F])?";
    Pattern p = Pattern.compile(pat);
    Matcher m = p.matcher(a);
    Pattern p2 = Pattern.compile(pat2);
    Matcher m2 = p.matcher(a);
    if(m.find()){
        System.out.println("Адресс v6: " + m.group());
    }
    else if(m2.find()){
        System.out.println("Адресс v6: " + m2.group());
    }
    else{
        System.out.println("Адресс v6 не найден или введен некорректно");
    }
}
