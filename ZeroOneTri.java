import java.util.Scanner;

public class ZeroOneTri {
      public static void main(String args []){
        Scanner inp=new Scanner (System.in);
        System.out.print("Enter no of rows : ");
        int rows=inp.nextInt();
       

        for(int i=1;i<=rows;i++) {
            for(int j=1;j<=i;j++) {
                if((i+j)%2==0){
                    System.out.print(1);
                }
                else{
                    System.out.print(0);
                }
            }
            System.out.println();  

        }
        }
}
