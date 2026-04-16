package methodOverloading;

public class MultiDimentionArr {

    public static void main(String[] args) {

        int arr[][] = new int[2][4];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = i + j;
                System.out.print(arr[i][j] + " ");
            }

            System.out.println();
        }
    }
}
