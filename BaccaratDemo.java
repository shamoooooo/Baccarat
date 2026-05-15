


public class BaccaratDemo
{
    private static int bet;
    private static char betChar;
    private static int bScore, pScore;
    private static boolean outcome;
    
    public BaccaratDemo()
    {
        
    }
    
    public static int getbScore()
    {
        int score = (int)(Math.random()*10)+1;
        
        if(score==10)
        {
            score = 0;
        }
        
        bScore = score;
        return bScore;
    }
    
    public static int getpScore()
    {
        int score = (int)(Math.random()*10)+1;
        
        if(score==10)
        {
            score = 0;
        }
        
        pScore = score;
        return pScore;
    }
    
    public static boolean win()
    {
        if(bScore>pScore && (betChar=='b' || betChar=='B'))
        {
            outcome = true;
            System.out.println("Banker win");
        }
        else
        {
            outcome = false;
            System.out.println("Player win");
        }
        
        return outcome;
    }
    
    public static void setBet(int x)
    {
        bet = x;
    }
    
    public static void pickSide(char x)
    {
        if(x == 'b' || x == 'B')
        {
            System.out.println("You picked bank");
            
        }
        else
        {
            System.out.println("You picked player");
            
        }
        betChar = x;
    }
    
}