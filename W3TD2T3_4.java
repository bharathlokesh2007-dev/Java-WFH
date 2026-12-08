class main
{
    public static void main(String[] args)
    {
        int n = 10;
        int sum = 0;
        for(int i =0;i <= n;i++)
        {
            System.out.println(i);
            sum += i;
        }
        System.out.println(sum);
        for(int i=0;i <=n ; i++)
        {
            if(i%2==0)
            {
                System.out.println(i);
            } 
        }
        int f = 1234;
        int count = 0;
        while(f > 0)
        {
            count++;
            f/=10;
        }
        System.out.println(count);
        int product = 1;
        for(int i = 1; i <= n;i++)
        {
            product *= i;
        }
        System.out.println(product);
        int num = 58321;
        int max = 0;

        while(num > 0)
        {
            int digit = num % 10;

            if(digit > max)
            {
                max = digit;
            }

            num = num / 10;
        }

        System.out.println("Largest digit: " + max);
    }
    class main
{
    public static void main(String[] args)
    {
        // Reverse a number
        int number = 12345;
        int reverse = 0;

        while(number > 0)
        {
            int digit = number % 10;
            reverse = reverse * 10 + digit;
            number = number / 10;
        }
        System.out.println("Reverse: " + reverse);


        // PART 3 - ARRAY OPERATIONS

        int[] arr = {10, 20, 30, 40, 50};

        // 1. Print array in reverse order
        System.out.println("Reverse Array:");
        for(int i = arr.length - 1; i >= 0; i--)
        {
            System.out.print(arr[i] + " ");
        }

        // 2. Average of array elements
        int total = 0;
        for(int i = 0; i < arr.length; i++)
        {
            total = total + arr[i];
        }
        System.out.println("\nAverage: " + (total / arr.length));

        // 3. Count elements greater than a given number
        int given = 25;
        int greaterCount = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] > given)
            {
                greaterCount++;
            }
        }
        System.out.println("Greater Count: " + greaterCount);

        // 4. Smallest element
        int smallest = arr[0];

        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] < smallest)
            {
                smallest = arr[i];
            }
        }
        System.out.println("Smallest: " + smallest);

        // 5. Check all elements are positive
        boolean positive = true;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] <= 0)
            {
                positive = false;
                break;
            }
        }
        System.out.println("All Positive: " + positive);


        // PART 4 - NESTED LOOP PROBLEMS

        // 1. Pairs from two different arrays
        int[] firstArray = {1, 2, 3};
        int[] secondArray = {4, 5, 6};

        System.out.println("All Pairs:");
        for(int i = 0; i < firstArray.length; i++)
        {
            for(int j = 0; j < secondArray.length; j++)
            {
                System.out.println(firstArray[i] + "," + secondArray[j]);
            }
        }

        // 2. Square star pattern
        int rows = 4;

        for(int i = 1; i <= rows; i++)
        {
            for(int j = 1; j <= rows; j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 3. Count pairs whose sum equals target
        int[] pairArray = {1, 2, 3, 4, 5};
        int target = 6;
        int pairCount = 0;

        for(int i = 0; i < pairArray.length - 1; i++)
        {
            for(int j = i + 1; j < pairArray.length; j++)
            {
                if(pairArray[i] + pairArray[j] == target)
                {
                    pairCount++;
                }
            }
        }
        System.out.println("Target Pairs: " + pairCount);

        // 4. Number pattern
        int patternRows = 4;

        for(int i = 1; i <= patternRows; i++)
        {
            for(int j = 1; j <= patternRows; j++)
            {
                System.out.print(((j - 1) % 3 + 1) + " ");
            }
            System.out.println();
        }

        // 5. Print matching elements
        int[] matchArray = {10, 20, 30, 20, 10, 40};

        System.out.println("Matching Elements:");
        for(int i = 0; i < matchArray.length - 1; i++)
        {
            for(int j = i + 1; j < matchArray.length; j++)
            {
                if(matchArray[i] == matchArray[j])
                {
                    System.out.println(matchArray[i]);
                }
            }
        }


        // PART 5 - LOGARITHMIC LOOP PROBLEMS

        // 1. Print powers of 2 until value exceeds N
        int limit = 100;
        int power = 1;

        while(power <= limit)
        {
            System.out.println(power);
            power = power * 2;
        }

        // 2. Divide a number by 5 until zero
        int divideNumber = 625;
        int divideCount = 0;

        while(divideNumber > 0)
        {
            divideNumber = divideNumber / 5;
            divideCount++;
        }
        System.out.println("Division Count: " + divideCount);

        // 3. Sum of digits
        int sumNumber = 12345;
        int digitSum = 0;

        while(sumNumber > 0)
        {
            digitSum = digitSum + sumNumber % 10;
            sumNumber = sumNumber / 10;
        }
        System.out.println("Digit Sum: " + digitSum);

        // 4. Check power of 2
        int checkNumber = 16;

        while(checkNumber > 1 && checkNumber % 2 == 0)
        {
            checkNumber = checkNumber / 2;
        }

        if(checkNumber == 1)
        {
            System.out.println("Power of 2");
        }
        else
        {
            System.out.println("Not Power of 2");
        }

        // 5. Largest power of 2 less than or equal to N
        int maxLimit = 50;
        int largestPower = 1;

        while(largestPower * 2 <= maxLimit)
        {
            largestPower = largestPower * 2;
        }
        System.out.println("Largest Power: " + largestPower);


        // PART 6 - BASIC SPACE COMPLEXITY

        // 1. Create array and store 1 to N
        int size = 5;
        int[] newArray = new int[size];

        for(int i = 0; i < size; i++)
        {
            newArray[i] = i + 1;
        }

        System.out.println("New Array:");
        for(int i = 0; i < size; i++)
        {
            System.out.print(newArray[i] + " ");
        }

        // 2. Copy one array into another
        int[] original = {10, 20, 30, 40};
        int[] copied = new int[original.length];

        for(int i = 0; i < original.length; i++)
        {
            copied[i] = original[i];
        }

        System.out.println("\nCopied Array:");
        for(int i = 0; i < copied.length; i++)
        {
            System.out.print(copied[i] + " ");
        }

        // 3. Sum of array elements using recursion
        int[] recursiveArray = {10, 20, 30, 40, 50};
        System.out.println("\nRecursive Sum: " + sumArray(recursiveArray, 0));

        // 4. Print N to 1 using recursion
        System.out.println("Reverse Numbers:");
        printReverse(5);

        // 5. Generate N x N matrix
        int matrixSize = 3;
        int[][] matrix = new int[matrixSize][matrixSize];

        int value = 1;

        for(int i = 0; i < matrixSize; i++)
        {
            for(int j = 0; j < matrixSize; j++)
            {
                matrix[i][j] = value++;
            }
        }

        System.out.println("Matrix:");
        for(int i = 0; i < matrixSize; i++)
        {
            for(int j = 0; j < matrixSize; j++)
            {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Recursive array sum
    static int sumArray(int[] numbers, int index)
    {
        if(index == numbers.length)
        {
            return 0;
        }

        return numbers[index] + sumArray(numbers, index + 1);
    }

    // Recursive reverse printing
    static void printReverse(int count)
    {
        if(count == 0)
        {
            return;
        }

        System.out.println(count);
        printReverse(count - 1);
    }
}
}