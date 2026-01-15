import java.util.Scanner;

public class ShortestPath {
     public static float shortestPath(String str) {
        int n=str.length();
        int x=0;
        int y=0;
        for(int i=0;i<n;i++) {
        //south
        if(str.charAt(i)=='S') {
            y--;
        }
        //north
       else if(str.charAt(i)=='N') {
            y++;
        }
        //west
       else if(str.charAt(i)=='W') {
            x--;
        }
        //east
        else if(str.charAt(i)=='E') {
            x++;
        }
        else {
            System.out.println("Enter the right direction.");
            break;
        }

      }
      int X2=x*x;
      int Y2=y*y;
      return (float) Math.sqrt(X2+Y2);          
 }
    public static void main (String[] args){
        Scanner inp=new Scanner(System.in) ;
        System.out.print("Enter the directions :");
        // GIVE INPUT IN CAPITAL CASE ONLY
        // FOR : WEST-W,EAST-E,SOUTH-S,NORTH-N
        //DO NOT GIVE SPACE ,KEEP IT CONTINUE
        // FOR DIRECTION -> WNEENESENNN , DISTANCE IS 5.0
        String directions=inp.nextLine();
        System.out.println("The shortest path is : "+shortestPath(directions));
    }
}
