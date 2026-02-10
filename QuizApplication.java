import java.util.*;

class Question
{
    private String questionText;
    private List<String> options;
    private int correctAnswer;

    public Question(String questionText,List<String> options,int correctAnswer)
    {
        this.questionText=questionText;
        this.options=options;
        this.correctAnswer=correctAnswer;
    }

    public boolean askQuestion(Scanner sc)
    {
        System.out.println("\n"+questionText);

        for(int i=0;i<options.size();i++)
        {
            System.out.println((i+1)+". "+options.get(i));
        }

        System.out.print("Enter your answer (1-4): ");
        int userAnswer=sc.nextInt();

        if(userAnswer==correctAnswer)
        {
            System.out.println("Correct Answer ✔");
            return true;
        }
        else
        {
            System.out.println("Wrong Answer X Correct is option "+correctAnswer);
            return false;
        }
    }
}

public class QuizApplication
{
    static ArrayList<Question> quizList=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);

    public static void main(String args[])
    {
        loadQuestions();

        System.out.println("===== Welcome to Java Quiz Application =====");
        int score=0;

        for(Question q:quizList)
        {
            if(q.askQuestion(sc))
            {
                score++;
            }
        }

        showResult(score);
    }

    static void loadQuestions()
    {
        quizList.add(new Question(
            "Which language runs on JVM?",
            Arrays.asList("Python","Java","C","HTML"),
            2
        ));

        quizList.add(new Question(
            "Which collection allows dynamic size?",
            Arrays.asList("Array","ArrayList","Pointer","String"),
            2
        ));

        quizList.add(new Question(
            "Which keyword is used for inheritance?",
            Arrays.asList("this","super","extends","final"),
            3
        ));

        quizList.add(new Question(
            "Which is not OOP principle?",
            Arrays.asList("Encapsulation","Inheritance","Compilation","Polymorphism"),
            3
        ));

        quizList.add(new Question(
            "Which package contains Scanner?",
            Arrays.asList("java.io","java.sql","java.util","java.lang"),
            3
        ));
    }

    static void showResult(int score)
    {
        System.out.println("\n===== Quiz Completed =====");
        System.out.println("Total Questions: "+quizList.size());
        System.out.println("Correct Answers: "+score);

        double percentage=(score*100.0)/quizList.size();
        System.out.println("Score Percentage: "+percentage+"%");

        if(percentage>=80)
            System.out.println("Grade: Excellent ");
        else if(percentage>=60)
            System.out.println("Grade: Good ");
        else if(percentage>=40)
            System.out.println("Grade: Average ");
        else
            System.out.println("Grade: Needs Improvement ");
    }
}
