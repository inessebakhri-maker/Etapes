import java.util.Scanner;

public class Etape1 {
    public static void main(String[] args) {
      /*
        int x = 3;
        int y = 4;
        int z = x*= 6;

        if ((x < y && y > z) || y != z) {
            System.out.println("Error");
        }
// ex 1 :

        Scanner sc = new Scanner(System.in);
        System.out.println("Choisi un nombre ");
        int n = sc.nextInt();

        if (n >= 1){
            System.out.println("positif");
        } else if (n <= -1){
            System.out.println("negatif");
        } else {
            System.out.println("nul");
        }


// ex 3 :

        Scanner sc = new Scanner(System.in);
        System.out.println("Écris ta note entre 0 et 20");
        int x = sc.nextInt();

        if (x >= 16) {
            System.out.println("Tres bien");
        } else if (x >= 12) {
            System.out.println("Bien");
        } else if (x >= 10) {
            System.out.println("Bien");
        } else {
            System.out.println("Insuffisant");
        }

*/

        //ex 4 :

        Scanner sc = new Scanner(System.in);
        System.out.println("inscris un nombre x");
        int x = sc.nextInt();
        System.out.println("inscris un nombre y");
        int y = sc.nextInt();

        if (x > y ) {
            System.out.println(x);
        } else if (x < y) {
            System.out.println(y);
        } else {
                System.out.println("égaux");

        }

    }
}
