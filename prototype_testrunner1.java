class prototype_testrunner1 
{
    void jj(int percent)
    {
        System .out.println("Percentage / percentile Entered ");
        
        
        System.out.println(percent);
        
        if(percent < 90 )
        {
            System.out.println("Round 3 process");
        }
        if(percent >90 && percent< 95 )
        {
            System.out.println("Round 2 process");
        }
        if(percent > 95)
        {
            System.out.println(" Round 1 process " );
            
        }
    }
}