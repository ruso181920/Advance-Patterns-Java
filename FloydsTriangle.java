import java.util.Scanner;

public class FloydsTriangle {
      public static void main(String args []){
        Scanner inp=new Scanner (System.in);
        System.out.print("Enter no of rows : ");
        int rows=inp.nextInt();
        int value=1;

        for(int i=1;i<=rows;i++) {
            for(int j=1;j<=i;j++) {
                System.out.print( value+" " );
                value++;
            }
            
            System.out.println();  

        }
       
           

        }

}
