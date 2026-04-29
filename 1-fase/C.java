import java.util.Scanner;

public class C {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int T = input.nextInt();
        for(var i =0; i < T; i++){
            var valor = input.nextInt();
            valor ^= input.nextInt();
            valor ^= input.nextInt();
            System.out.println(valor);
        }

    }
}
