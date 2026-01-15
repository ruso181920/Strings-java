public class SubStrings {
    public static String subStr(String str,int start,int end){
       // function for substring
        String subStr="";
        for(int i=start;i<end;i++) {
            subStr+=str.charAt(i);
        }
        return subStr;
    }
    public static void main(String[] args) {
        String str="HelloWorld";
       // System.out.println(str.substring(0,5));
       int start=0;
       int end=5;
        System.out.println(subStr(str,start,end));
        // we can simply do it by java function
        System.out.println(str.substring(0,2));
    }
}
