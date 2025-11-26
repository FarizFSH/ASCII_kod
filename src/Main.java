//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        char name ='a';             //a-nin ascii kodu tapmaq ucun
        int name1 = (int) name;     //a simbolunun reqem olaraq deyeri verilmesi ucun
        System.out.println(name1);  // neticede name1 97 olacaq

        char name2 = 'a';
        System.out.println((int)name2);    // usteki kodu daha qisa yazmaq ucun

        int ascii = 100;                   // 100 ededinin ascii kodda simbolunu tapiriq
        System.out.println((char)ascii);   // netice d

        char ch = (char)ascii;              // 2-ci variant
        System.out.println(ch);

        // riyazi hesablama

        char name3 = 'a' - 'A';           // ascii kodda balaca a ve boyu A simbollarla cixma emeliyyati
        int charToascii = (int) name3;    // int deyerice cevirilerek hesablama apaririq
        System.out.println(charToascii);  // netice 97-65=32 olacaq

        System.out.println("______________________________________________");

        String age = "100";             //String yazdigimiz ucun soz olaraq qebul edir
        int age1 = 1;                   // soz ve reqem yan yana yazilacaq
        System.out.println(age+age1);   // netice 1001 soz ve reqem birlikde yazilacaq

        String age2 = "100";                     //String yazdigimiz ucun soz olaraq qebul edir
        int age3 = 1;
        int result = Integer.parseInt(age2);     // parseInt-le simbolu deyere ceviririk
        System.out.println( result + age3 );     // toplama emeliyyati ve netice 101 olacaq
    }
}