import java.util.Scanner;

public class QuizApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Your Name ");
          String name= scanner.next();
        System.out.println("Mr." + name + " Your Questions is " );

        String[] question={
                "1:Which company makes the Xperia smartphone model?",
                "2:Who wrote the novel \"War and Peace\"?",
                "3:Which of the following planets is not a gas giant?",
                "4:Who sang the title song for the latest Bond film, \"No Time to Die\"? ",
                "5:What is the process by which plants convert sunlight into energy?",
        };
        String[][] Options={
                {"a) Samsung ,b) Sony ,c) Nokia ,d) Apple"},
                {" a) Fyodor Dostoevsky, b) Anton Chekhov, c) Leo Tolstoy , d) Ivan Turgenev"},
                {"a) Jupiter,b) Saturn,c) Uranus ,d) Mars "},
                {"a) Adele ,b) Sam Smith ,c) Billie Eilis ,d) Dua Lipa "},
                { "a) Respiration,b) Oxidation,c) Photosynthesis ,d) Evolution "},
        };
        char[] answers={'b','c','d','c','c'};
        int Score=0;
        for(int i=0;i<question.length;i++)
        {
            System.out.println(question[i]);
            for(String option:Options[i])
            {
                System.out.println(option);
            }
            System.out.println("Answer Please:");
            char answer=Character.toLowerCase(scanner.next().charAt(0));
            if(answer==answers[i])
            {
                System.out.println("Correct");
                Score++;
            }
            else {
                System.out.println("Wrong");
            }
        }
        System.out.println("Mr."+name+ "  Your Final Score :"+Score+ " out of "+question.length);
    }
}
