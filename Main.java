import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int [][] a = new int[3][4];
        int sum=0;
        Random random = new Random();
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
                a[i][j] = random.nextInt(10);
                sum+=a[i][j];
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("합은 "+sum);
    }
}