import java.util.Scanner;

public class FindMax {
    public static void main(String[] args) {
        
        Scanner scanner =  new Scanner(System.in);

        System.out.print("Enter the number of elements of the array: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];

        System.out.print("Enter the elements of the array: ");

        for(int i = 0; i < size; i++) {
            System.out.println("Element " + i + ": ");
            numbers[i] = scanner.nextInt();
        }

        int max = numbers[0];
        int maxIndex = 0;

        for(int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i]; 
                maxIndex = i;
            }
        }

        System.out.println("Maximum Value of array : " + max);
        System.out.println("Found at Index     : " + maxIndex);

        scanner.close();
    }
}