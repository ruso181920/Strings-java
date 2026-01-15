
public class StringCompare {
    public static void main(String[] args) {
        
    
// In Java, String is an object, but it's treated specially for efficiency.

// String Literals (str1, str2): When you create a string using double quotes,
//  Java checks the String Constant Pool. If "Hello" already exists, 
// it simply gives the new variable a reference to that same memory location.
//  This is why str1 == str2 is true.

// The new Keyword (str3): When you use new String(), 
// you explicitly tell Java to create a new object in the Heap memory,
//  even if the same text already exists elsewhere. 
// This is why str1 == str3 is false.


String str1="Hello";
String str2="Hello";
String str3=new String("Hello");
if (str1==str3)  { 
    System.out.println("Strings are similar");
}
else{
    System.out.println("Strings are not equal");
}
if (str1==str2)  { 
    System.out.println("Strings are similar");
}
else{
    System.out.println("Strings are not equal");
}
if (str1.equals(str3))  { 
    System.out.println("Strings are similar");
}
else{
    System.out.println("Strings are not equal");
}
}
}