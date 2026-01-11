import java.util.Scanner;

public class SolidRhombus {
 public static void main(String args []){
        Scanner inp=new Scanner (System.in);
        System.out.print("Enter no of rows : ");
        int rows=inp.nextInt();
        int nsp=rows-1;
        
        for(int i=1;i<=rows;i++) {
            for(int j=1;j<=nsp;j++) {  
                System.out.print(" ");
             }
             for(int j=1;j<=rows;j++) {  
                System.out.print("*");
             }
             nsp--;
            System.out.println();  

        }
        }
}
