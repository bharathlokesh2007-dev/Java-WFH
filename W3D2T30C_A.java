
import java.util.*;

class Main
{
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args)
    {
        while(true)
        {
            System.out.println("\n1. Hospital Patient ID Verification");
            System.out.println("2. E-Commerce Duplicate Order Detection");
            System.out.println("3. Bank Transaction Target Finder");
            System.out.println("4. Warehouse Stock Rearrangement");
            System.out.println("5. Employee Performance Ranking");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    task1();
                    break;

                case 2:
                    task2();
                    break;

                case 3:
                    task3();
                    break;

                case 4:
                    task4();
                    break;

                case 5:
                    task5();
                    break;

                case 6:
                    System.out.println("Program Ended");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    // Task 1: Binary Search
    static void task1()
    {
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter patient IDs:");

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);

        System.out.print("Enter patient ID to search: ");
        int key = sc.nextInt();

        int low = 0;
        int high = n - 1;
        int found = -1;

        while(low <= high)
        {
            int mid = low + (high - low) / 2;

            if(arr[mid] == key)
            {
                found = mid;
                break;
            }
            else if(arr[mid] < key)
            {
                low = mid + 1;
            }
            else
            {
                high = mid - 1;
            }
        }

        if(found != -1)
        {
            System.out.println("Patient ID exists");
            System.out.println("Index: " + found);
        }
        else
        {
            System.out.println("Patient ID does not exist");
        }
    }

    // Task 2: Duplicate Detection using HashSet
    static void task2()
    {
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter order IDs:");

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new LinkedHashSet<>();

        for(int i = 0; i < n; i++)
        {
            if(!seen.add(arr[i]))
            {
                duplicates.add(arr[i]);
            }
        }

        if(duplicates.isEmpty())
        {
            System.out.println("No duplicate order IDs found");
        }
        else
        {
            System.out.println("Duplicate Order IDs: " + duplicates);
        }
    }

    // Task 3: Two Sum using HashMap
    static void task3()
    {
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter transaction amounts:");

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter target amount: ");
        int target = sc.nextInt();

        HashMap<Integer, Integer> map = new HashMap<>();

        boolean found = false;

        for(int i = 0; i < n; i++)
        {
            int complement = target - arr[i];

            if(map.containsKey(complement))
            {
                System.out.println("Matching Transactions: " +
                        complement + " and " + arr[i]);

                System.out.println("Indices: " +
                        map.get(complement) + " and " + i);

                found = true;
                break;
            }

            map.putIfAbsent(arr[i], i);
        }

        if(!found)
        {
            System.out.println("No matching transactions");
        }
    }

    // Task 4: Move Zeros to End
    static void task4()
    {
        int arr[] = {0, 25, 0, 40, 15, 0, 30};

        int index = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] != 0)
            {
                arr[index] = arr[i];
                index++;
            }
        }

        while(index < arr.length)
        {
            arr[index] = 0;
            index++;
        }

        System.out.println("Rearranged Array: " + Arrays.toString(arr));
    }

    // Task 5: Second Highest Distinct Score
    static void task5()
    {
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter employee scores:");

        for(int i = 0; i < n; i++)
        {
            arr[i] = sc.nextInt();
        }

        int highest = 0;
        int secondHighest = 0;

        boolean hasHighest = false;
        boolean hasSecond = false;

        for(int i = 0; i < n; i++)
        {
            if(!hasHighest || arr[i] > highest)
            {
                if(hasHighest)
                {
                    secondHighest = highest;
                    hasSecond = true;
                }

                highest = arr[i];
                hasHighest = true;
            }
            else if(arr[i] < highest &&
                    (!hasSecond || arr[i] > secondHighest))
            {
                secondHighest = arr[i];
                hasSecond = true;
            }
        }

        if(hasSecond)
        {
            System.out.println("Second Highest Score: " + secondHighest);
        }
        else
        {
            System.out.println("Second highest distinct score does not exist");
        }
    }
}