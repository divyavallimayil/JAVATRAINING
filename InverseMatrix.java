import java.util.Scanner;
public class InverseMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[][] = new int[2][2];
        double inv[][] = new double[2][2];
        System.out.println("Enter a 2*2 matrix:");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int det = arr[0][0] * arr[1][1] - arr[0][1] * arr[1][0];
        if (det == 0) {
            System.out.println("Inverse does not exist");
        } else {    
            inv[0][0] = (double) arr[1][1] / det;
            inv[0][1] = (double) -arr[0][1] / det;
            inv[1][0] = (double) -arr[1][0] / det;
            inv[1][1] = (double) arr[0][0] / det;
            System.out.println("Inverse matrix:");
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.print(inv[i][j] + " ");
                }
                System.out.println();
            }
        }
        sc.close();
    }
}
