import java.util.Scanner;

public class Simple_Intrest {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter principal amount: ");
        double principalamount = Myobj.nextDouble();
        System.out.println("Enter time of the amount: ");
        double timeamount = Myobj.nextDouble();
        System.out.println("Enter rate of interest of the amount: ");
        double rateofintrest = Myobj.nextDouble();
        double Simple_Intrest = principalamount * timeamount * rateofintrest/100;
        System.out.println("simple intrest :" + Simple_Intrest);
        Myobj.close();
    }
}
