import java.util.Scanner;
class loopsII{
    public static void main(String[]args){
        Scanner scn = new Scanner(System.in);
        int n = scn.nextInt();
        for(int i=1; i<=n; i++){
            System.out.print("Enter number"+i+": ");
            int num = scn.nextInt();
            int count  = 0;
                for (int div = 2; div * div <= num; div++) {
                    if (num % div == 0) {
                        count++;
                        break;
                    }
                }
                if (num <= 1) {
                    System.out.println(num + " is not a prime number.");
                } else if (count == 0) {
                    System.out.println(num + " is a prime number.");
                } else {
                    System.out.println(num + " is not a prime number.");
                }
        }
        scn.close();
    }
}