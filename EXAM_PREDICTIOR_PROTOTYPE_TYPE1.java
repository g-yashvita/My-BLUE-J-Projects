import java.util.Scanner;
class EXAM_PREDICTIOR_PROTOTYPE_TYPE1 
{
    void k( )
    
    {
        Scanner r = new Scanner(System.in); 
        
        System.out.println("Enter your Cast to verify ");
        System.out.println("OC");
        System.out.println("OBC");
        System.out.println("SC");
        System.out.println("ST");
        String input = r.nextLine(); 
        
        
        System.out.println("The Marks entered - ");
        
        int marks =r.nextInt();
        System.out.println( marks);
        
        System.out.println("The Percentage entered - ");
        int percent=r.nextInt();
        System.out.println( percent);
        if(marks >= 90 && percent <= 90)
    
        {
            System.out.println("Round 3 ");
        
        }
        if(marks > 90 && percent > 90 )
        {
            System.out.println("Round 1 ");
                    }
        if(marks < 90 && percent < 90 )
        {
            System.out.println("Round 4");
        }
        if(marks <= 90 && percent >= 90 )
        {
            System.out.println("Round 2  ");
        }
       
        
        
        
    
        
    }
}