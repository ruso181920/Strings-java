
import java.util.Scanner;


public class BasicIo {
    public static void printLetters(String str) {
        System.out.print("the letters are :");
        for(int i=0;i<str.length();i++) {
             System.out.print( str.charAt(i) +" ");
        }
    }
    public static void main(String[] args) {
        char arr[]={'a','b','c','d'};
        // declaration
        // String str="abcd";
        // String str2=new String("xyz");
        // System.out.println(str2);
        // Strings are imutable
       
       
        // input-output

        Scanner inp=new Scanner(System.in);
        System.out.print("Enter your name ");
        String name=inp.nextLine();
        System.out.println("your name is :"+ name);
        System.out.print("Enter your favourite pet name:");
        String pet=inp.nextLine();
        System.out.println("your love "+ pet);

        // length of string
        System.out.println(name.length());

        // concatenation
        String info=name+"'s favourite pet is "+ pet;
        System.out.println(info);

        //  printing letters -> charAt
            printLetters(info);
    }
}
