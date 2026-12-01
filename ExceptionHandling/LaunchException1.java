import java.util.Scanner;

class Alpha {
    public void calc() {
        System.out.println("Alpha Connection Established");
        try {
            Scanner scan = new Scanner(System.in);

            System.out.println("Kindly Enter the Numerator for division");
            int n = scan.nextInt();

            System.out.println("Kindly Enter the Denominator for division");
            int d = scan.nextInt();

            int res = n / d;

            System.out.println("Result is " + res);
        } catch (Exception e) {
            System.out.println("Pleaser Enter Denomintaor Greater Than nume");

        }


        System.out.println("Alpha Connection Terminated");
    }
    //Agar yis method ke andar koi sa bhi exception aata hai to wo exception jvm ke pass jata hai..JVM Checks ==userdefined exception hai ya nhi
    //Note=hamesha exception maar wali cheez ko ham try block me rhkte hai

}

class Beta {
    public void disp() {
        Alpha a = new Alpha();
        a.calc();
    }
}

public class LaunchException1 {
    public static void main(String[] args) {
        Beta b = new Beta();
        b.disp();
    }
}