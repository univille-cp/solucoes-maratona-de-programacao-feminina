import java.util.Arrays;
import java.util.Scanner;

//https://codeforces.com/group/9CNwiex6Ir/contest/606592/problem/A
public class A {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int N = input.nextInt();
        int M = input.nextInt();
        int B[] = new int[M];
        for(int i =0; i < N; i++){
            var j = input.nextInt() -1;
            B[j]++;
        }
        int soma = B[B.length -1];
        for(int i = M -2; i > -1; i--){
            B[i] = B[i] + soma;
            soma = B[i];
        }
        for(int i =0; i < M; i++) {
            System.out.print(B[i]);
            if(i <= M-2) System.out.print(" ");
        }
    }

}
