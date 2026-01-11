import java.util.Scanner;

public class InvertedNumpyra {
      public static void main(String args []){
        Scanner inp=new Scanner (System.in);
        System.out.print("Enter no of rows : ");
        int rows=inp.nextInt();
        int num=rows;
        for(int i=1;i<=rows;i++) {
            for(int j=1;j<=num;j++) {
                System.out.print(j);
              
            }
            num--;
            System.out.println();  

        }
       
           

        }

}
