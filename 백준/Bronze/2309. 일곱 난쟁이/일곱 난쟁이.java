import java.util.*;
import java.io.*;

public class Main
{
    static int num = 9;
    static int[] dwarfs = new int[9];
    static int[] selectedDwarfs = new int[7];
    static boolean isFind = false;

    public static void main(String args[]) throws Exception
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < num; i++) {
            dwarfs[i] = Integer.parseInt(br.readLine());
        }

        find(0, 0);

        for (int i = 0; i < selectedDwarfs.length; i++) {
            System.out.println(selectedDwarfs[i]);
        }
    }

    private static void find(int k, int l) {
        if (isFind) return;

        if (k == selectedDwarfs.length) {
            int sum = 0;

            for (int i = 0; i < selectedDwarfs.length; i++) {
                sum += selectedDwarfs[i];
            }

            if (sum == 100) {
                Arrays.sort(selectedDwarfs);
                isFind = true;
            }

            return;
        }

        for (int i = l; i < 9; i++) {
            selectedDwarfs[k] = dwarfs[i];
            find(k + 1, i + 1);
            if(isFind) return;
            selectedDwarfs[k] = 0;
        }
    }
}