public class arrays {
    public static void main (String args[]){
        // int[] arr = {10, 20, 30, 40, 50};
        // System.out.println(arr.length);
        // System.out.println(arr[1]);
        // arr[2] = 99;
        // System.out.println(arr[2]);
        // System.out.println(arr[arr.length-1]);
        // System.out.println(arr[5]);
        // int[][] m = {{1,2,3}, {4,5,6}} ;
        // System.out.println(m.length);
        // System.out.println(m[0].length);
        // System.out.println(m[1][2]);
        
        // ===== 1. 1D ARRAY: declare + initialize =====
        int[] arr = {10, 20, 30, 40, 50};   // convention: int[] arr (type stays together)

        // ===== 2. length and index (index starts at 0) =====
        System.out.println(arr.length);          // 5  (number of elements)
        System.out.println(arr[1]);              // 20 (2nd element)
        arr[2] = 99;                             // change the value at index 2
        System.out.println(arr[2]);              // 99
        System.out.println(arr[arr.length - 1]); // 50 (last index = length - 1)

        // ===== 3. Out of range =====
        // System.out.println(arr[5]);  // compiles fine, crashes at RUNTIME:
        //                              // ArrayIndexOutOfBoundsException
        //                              // valid indexes: 0 to length-1

        // ===== 4. Loop + sum =====
        int[] data = {10, 20, 30, 40, 50};
        int sum = 0;                             // start at 0 (adds nothing)
        for (int i = 0; i < data.length; i++) {  // i < length, NOT <= (else index 5 crashes)
            sum = sum + data[i];                 // add the ELEMENT, not the index
        }
        System.out.println(sum);                 // 150

        // ===== 5. Loop + max =====
        int[] scores = {30, 80, 20, 80, 50};
        int max = scores[0];                     // start with first element
        for (int i = 1; i < scores.length; i++) { // start at 1: scores[0] is already in max
            if (scores[i] > max) {               // > (not >=): equal value doesn't change max
                max = scores[i];
            }
        }
        System.out.println(max);                 // 80

        // ===== 6. 2D ARRAY = array of arrays (rows, then columns) =====
        int[][] m = { {1, 2, 3}, {4, 5, 6} };
        System.out.println(m.length);            // 2 -> number of ROWS
        System.out.println(m[0].length);         // 3 -> number of COLUMNS in row 0
        System.out.println(m[1][2]);             // 6 -> m[row][col], both start at 0
        // m[1] alone is the whole row {4, 5, 6}

        // ===== 7. Nested loop: outer = rows, inner = columns =====
        for (int i = 0; i < m.length; i++) {          // rows: m.length
            for (int j = 0; j < m[i].length; j++) {   // columns of THIS row: m[i].length
                System.out.print(m[i][j] + " ");
            }
            System.out.println();                // new line after each row
        }
        // prints:
        // 1 2 3
        // 4 5 6

        // ===== 8. Row sums (where "= 0" sits matters) =====
        for (int i = 0; i < m.length; i++) {
            int rowSum = 0;                      // INSIDE outer loop: resets every row
            for (int j = 0; j < m[i].length; j++) {
                rowSum = rowSum + m[i][j];
            }
            System.out.println(rowSum);          // 6, then 15
        }
        // if "int rowSum = 0;" were ABOVE the outer loop: 6, then 21 (keeps accumulating)

        
    }
}
