import java.util.Scanner;

public class Butterfly {
     public static void main(String args []){
        Scanner inp=new Scanner (System.in);
        System.out.print("Enter no of rows : ");
        int rows=inp.nextInt();
     // 1st half
        for(int i=1;i<=rows;i++) {
            for(int j=1;j<=i;j++) {
                System.out.print("*");
               
            }
            for(int k=1;k<=2*(rows-i);k++) {
                System.out.print(" ");
               
            }
            for(int l=1;l<=i;l++) {
                System.out.print("*"); 
            }
            System.out.println();  

        }

        // 2nd half

         for(int i=rows;i>=1;i--) {
            for(int j=1;j<=i;j++) {
                System.out.print("*");
               
            }
            for(int k=1;k<=2*(rows-i);k++) {
                System.out.print(" ");
               
            }
            for(int l=1;l<=i;l++) {
                System.out.print("*"); 
            }
            System.out.println();  

        }
        }

}
