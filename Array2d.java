package cce;

import java.util.Arrays;

public class Array2d {

    public static void main(String[] args) {
        int numbers[][] = {{100, 200, 300, 400}, {10, 20, 30, 40}, {1, 2, 3, 4},  {5, 15, 30, 90}};
            

        // print the current array
        System.out.println("Current 2D Array:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(Arrays.toString(numbers[i]));
        }
        System.out.println();

        // store the x and y
        int x = 0;
        int y = 0;

        // find the number 15
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                
                if (numbers[i][j] == 15) {
                    // get the x and y
                    x = i;
                    y = j;
                    
                    //  print the number 15
                    System.out.println("Number 15 is found at indices " + x + " & " + y);
                    
                    // 5. update 15 to 99
                    numbers[x][y] = 99;
                }
            }
        }

        //  print the new array
        System.out.println("\nUpdated 2D Array:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(Arrays.toString(numbers[i]));
        }
    }
}