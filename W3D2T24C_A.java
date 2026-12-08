import java.util.*;

class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> questions = new ArrayList<>();

        HashMap<Integer, Integer> scores = new HashMap<>();

        HashSet<Integer> registered = new HashSet<>();

        Queue<Integer> waitingList = new LinkedList<>();

        TreeMap<Integer, Integer> rankings = new TreeMap<>();

        while(true)
        {
            System.out.println("\n1. Register Student");
            System.out.println("2. Add Question");
            System.out.println("3. Display Questions");
            System.out.println("4. Start Examination");
            System.out.println("5. Display Results");
            System.out.println("6. Display Registered Students");
            System.out.println("7. Display Rankings");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if(choice == 1)
            {
                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();

                if(registered.add(id))
                {
                    waitingList.add(id);
                    System.out.println("Student Registered Successfully");
                }
                else
                {
                    System.out.println("Student Already Registered");
                }
            }

            else if(choice == 2)
            {
                sc.nextLine();

                System.out.print("Enter Question: ");
                String question = sc.nextLine();

                questions.add(question);

                System.out.println("Question Added Successfully");
            }

            else if(choice == 3)
            {
                System.out.println("Examination Questions:");

                for(int i = 0; i < questions.size(); i++)
                {
                    System.out.println((i + 1) + ". " + questions.get(i));
                }
            }

            else if(choice == 4)
            {
                if(waitingList.isEmpty())
                {
                    System.out.println("No Students Waiting");
                }
                else if(questions.isEmpty())
                {
                    System.out.println("No Questions Available");
                }
                else
                {
                    int id = waitingList.poll();

                    int score = 0;

                    System.out.println("Student ID: " + id);
                    System.out.println("Answer the following questions:");

                    for(int i = 0; i < questions.size(); i++)
                    {
                        System.out.println((i + 1) + ". " + questions.get(i));

                        System.out.print("Enter 1 for Correct or 0 for Wrong: ");
                        int answer = sc.nextInt();

                        if(answer == 1)
                        {
                            score++;
                        }
                    }

                    scores.put(id, score);

                    System.out.println("Examination Completed");
                    System.out.println("Your Score: " + score);
                }
            }

            else if(choice == 5)
            {
                System.out.println("Examination Results:");

                for(Integer id : scores.keySet())
                {
                    System.out.println("Student ID: " + id);
                    System.out.println("Score: " + scores.get(id));
                }
            }

            else if(choice == 6)
            {
                System.out.println("Registered Students:");

                for(Integer id : registered)
                {
                    if(scores.containsKey(id))
                    {
                        System.out.println(id + " - Score: " + scores.get(id));
                    }
                    else
                    {
                        System.out.println(id + " - Examination Not Completed");
                    }
                }
            }

            else if(choice == 7)
            {
                rankings.clear();

                for(Integer id : scores.keySet())
                {
                    rankings.put(id, scores.get(id));
                }

                System.out.println("Student Rankings Based on ID:");

                for(Integer id : rankings.keySet())
                {
                    System.out.println("Student ID: " + id + " - Score: " + rankings.get(id));
                }
            }

            else if(choice == 8)
            {
                System.out.println("Thank You");
                break;
            }

            else
            {
                System.out.println("Invalid Choice");
            }
        }

        sc.close();
    }
}