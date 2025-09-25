import java.util.Scanner;
public class Grade {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        System.out.println("Hello and welcome to Student Grading Calculator!");
        float marks1;
        float marks2;
        float marks3;
        float marks4;
        while(true){
            System.out.println("Please enter Quiz Marks: ");
             marks1 = input.nextInt();
            if ( marks1 > 15){
                System.out.println("Invalid Quiz Marks! Please enter Again");
            }
            else{
                break;
            }

        }

        while(true){
            System.out.println("Please enter Assignment Marks: ");
            marks2 = input.nextInt();
            if ( marks2 > 10){
                System.out.println("Invalid Assignment Marks! Please enter Again");
            }
            else{
                break;
            }
        }

        while(true){
            System.out.println("Please enter Mid Marks: ");
            marks3 = input.nextInt();
            if ( marks3 > 25){
                System.out.println("Invalid Quiz Marks! Please enter Again");
            }
            else{
                break;
            }
        }

        while(true){
            System.out.println("Please enter Final Marks: ");
            marks4 = input.nextInt();
            if ( marks4 > 50){
                System.out.println("Invalid Final Marks! Please enter Again");
            }
            else{
                break;
            }
        }

        System.out.println("Quiz= "+marks1);
        System.out.println("Assignment= "+marks2);
        System.out.println("Mid= "+marks3);
        System.out.println("Final= "+marks4);
        System.out.println();
        float totalMarks = (float) (marks1 + marks2 + marks3+ marks4);
        System.out.println("Total Marks= "+totalMarks);
        float averageMarks = (float) totalMarks/4;
        System.out.println("Average Marks= "+averageMarks);

        System.out.printf("Grade= ");
        if (totalMarks>=85)
        {
            System.out.println("A+");
        }

        else if (totalMarks>=70 && totalMarks<=84)
        {
            System.out.println("B");
        }

        else if (totalMarks>=50 && totalMarks<70)
        {
            System.out.println("C");
        }
        else {
            System.out.println("Fail");
        }



    }
}