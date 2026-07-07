import java.util.Scanner;

public class ExamPredictor_GEMINI_AI_SAMPLE

{
    public static void main(String[] args) 
    {
        Scanner in = new Scanner(System.in);

        System.out.println("=====================================");//nice design !!!!
        System.out.println("   WELCOME TO EXAM PREDICTOR SYSTEM  ");
        System.out.println("=====================================");
        
        System.out.print("Enter your Category (OC / OBC / SC / ST): ");
        String cat = in.nextLine();

        System.out.print("Enter your Total Marks: ");
        int marks = in.nextInt();

        System.out.print("Enter your Overall Percentage: ");
        int percent = in.nextInt();

        System.out.println("\n********* REPORT CARD STATUS *********");
        System.out.println("Candidate Category : " + cat);
        System.out.println("Marks Secured      : " + marks);
        System.out.println("Percentage Secured : " + percent + "%");
        System.out.println("-------------------------------------");

        if (cat.equalsIgnoreCase("OC") || cat.equalsIgnoreCase("OBC")) 
        {
            if (marks > 90 && percent > 90) 
            {
                System.out.println("Eligibility Status: Qualified for Round 1");
            } 
            else if (marks <= 90 && percent >= 90) 
            {
                System.out.println("Eligibility Status: Qualified for Round 2");
            } 
            else if (marks >= 90 && percent <= 90) 
            {
                System.out.println("Eligibility Status: Qualified for Round 3");
            } 
            else 
            {
                System.out.println("Eligibility Status: Qualified for Round 4");
            }
        }
        else if (cat.equalsIgnoreCase("SC") || cat.equalsIgnoreCase("ST")) 
        {
            if (marks > 80 && percent > 80) 
            {
                System.out.println("Eligibility Status: Qualified for Round 1");
            } 
            else if (marks <= 80 && percent >= 80) 
            {
                System.out.println("Eligibility Status: Qualified for Round 2");
            } 
            else if (marks >= 80 && percent <= 80) 
            {
                System.out.println("Eligibility Status: Qualified for Round 3");
            } 
            else 
            {
                System.out.println("Eligibility Status: Qualified for Round 4");
            }
        }
        else 
        {
            System.out.println("ERROR: Invalid Category Entered!");
        }
        System.out.println("*************************************");
    }
}