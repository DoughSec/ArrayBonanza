public class Main {
    void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
        task5();
        task6();
        task7();
        task8();
        task9();
        task10();
        task11();
    }

    //Task 1: Write a program that creates an array of integers with a length of 3. Assign the values 1, 2,
    // and 3 to the indexes. Print out each array element.
    public void task1() {
        int[] numbers = new int[3];
        numbers[0] = 1;
        numbers[1] = 2;
        numbers[2] = 3;

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }

    //Task 2: Write a program that returns the middle element in an array. Give the following values to the
    // integer array: {13, 5, 7, 68, 2} and produce the following output: 7
    public void task2() {
        int[] numbers = {13, 5, 7, 68, 2};
        int middleIndex = numbers.length / 2;
        System.out.println(numbers[middleIndex]);
    }

    //Task 3: Write a program that creates an array of String type and initializes it with the strings “red,”
    // “green,” “blue,” and “yellow.” Print out the array length. Make a copy using the clone( ) method. Use
    // the Arrays.toString( ) method on the new array to verify that the original array was copied.
    public void task3() {
        String[] colors = {"red", "green", "blue", "yellow"};
        System.out.println("Array length: " + colors.length);

        String[] colorsCopy = colors.clone();
        System.out.println(java.util.Arrays.toString(colorsCopy));
    }

    //Task 4: Write a program that creates an integer array with 5 elements (i.e., numbers). The numbers can be
    // any integers.  Print out the value at the first index and the last index using length - 1 as the index.
    // Now try printing the value at index = length (e.g., myArray[myArray.length] ).  Notice the type of exception
    // which is produced. Now try to assign a value to the array index 5. You should get the same type of exception.
    public void task4() {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("First index: " + numbers[0]);
        System.out.println("Last index: " + numbers[numbers.length - 1]);

        try {
            System.out.println(numbers[numbers.length]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception: " + e);
        }

        try {
            numbers[5] = 60;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception: " + e);
        }
    }


    //Task 5: Write a program where you create an integer array with a length of 5. Loop through the array and assign
    // the value of the loop control variable (e.g., i) to the corresponding index in the array.
    public void task5() {
        int[] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i;
        }

        for (int number : numbers) {
            System.out.println(number);
        }
    }

    //Task 6: Write a program where you create an integer array of 5 numbers. Loop through the array and assign the
    // value of the loop control variable multiplied by 2 to the corresponding index in the array.
    public void task6() {
        int[] numbers = new int[5];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i * 2;
        }

        for (int number : numbers) {
            System.out.println(number);
        }
    }

    //Task 7: Write a program where you create an array of 5 elements. Loop through the array and print the value of
    // each element, except for the middle (index 2) element.
    public void task7() {
        int[] numbers = {10, 20, 30, 40, 50};
        for (int i = 0; i < numbers.length; i++) {
            if (i == 2) {
                continue;
            }
            System.out.println(numbers[i]);
        }
    }

    //Task 8: Write a program that creates a String array of 5 elements and swaps the first element with the middle
    // element without creating a new array.
    public void task8() {
        String[] strings = {"first", "second", "middle", "fourth", "fifth"};
        int middleIndex = strings.length / 2;

        // Swap first and middle elements
        String temp = strings[0];
        strings[0] = strings[middleIndex];
        strings[middleIndex] = temp;

        for (String str : strings) {
            System.out.println(str);
        }
    }

    //Task 9:
    //Write a program to sort the following int array in ascending order: {4, 2, 9, 13, 1, 0}. Print the array in
    // ascending order, and print the smallest and the largest element of the array. The output will look like the following:
    //Array in ascending order: 0, 1, 2, 4, 9, 13
    //The smallest number is 0
    //The biggest number is 13
    public void task9() {
        int[] numbers = {4, 2, 9, 13, 1, 0};
        java.util.Arrays.sort(numbers);

        System.out.print("Array in ascending order: ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();

        System.out.println("The smallest number is " + numbers[0]);
        System.out.println("The biggest number is " + numbers[numbers.length - 1]);
    }


    //Task 10: Create an array that includes an integer, 3 strings, and 1 double. Print the array.
    public void task10() {
        Object[] mixedArray = {42, "Hello", "World", "Java", 3.14};
        for (Object element : mixedArray) {
            System.out.println(element);
        }
    }

    //Task 11: Write some Java code that asks the user how many favorite things they have. Based on their answer,
    // you should create a String array of the correct size. Then ask the user to enter the things and store them
    // in the array you created. Finally, print out the contents of the array.
    public void task11() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("How many favorite things do you have? ");
        int size = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        String[] favoriteThings = new String[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter favorite thing " + (i + 1) + ": ");
            favoriteThings[i] = scanner.nextLine();
        }

        System.out.println("Your favorite things are:");
        for (String thing : favoriteThings) {
            System.out.println(thing);
        }
    }


}
