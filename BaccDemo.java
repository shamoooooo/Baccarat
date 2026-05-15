import java.util.Scanner;

public class BaccDemo {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        int bankRoll, startingBank, bet;


       System.out.println("Would you like to play a hand of baccarat?" +
                "\nEnter Yes to play");
        String ans = input.nextLine();
        char x = ans.charAt(0);


        System.out.println("Enter bankroll: ");
        bankRoll = input.nextInt();
        input.nextLine();
        startingBank = bankRoll;

        while(x == 'y' || x == 'Y')
        {
        
        
        System.out.println("Enter amount in dollars to bet: ");
        bet = input.nextInt();
        while(bet>bankRoll && bet>0)
        {
            System.out.println("Invalid bet\nMake a bet above zero but not above" +
            " this amount: " + bankRoll);
            bet = input.nextInt();
        }
        
        input.nextLine();
        System.out.println("Place your bet, Banker or Player?");
        String pick = input.nextLine();
        
        boolean result = false;
        
        int player = BaccaratDemo.getpScore();
        
        int banker = BaccaratDemo.getbScore();
        
        if(pick.equalsIgnoreCase("banker") && player > banker)
        {
            result = false;
        }
        else if(pick.equalsIgnoreCase("banker") && banker > player)
        {
            result = true;
        }
        else if(pick.equalsIgnoreCase("player") && player > banker)
        {
            result = true;
        }
        else if(pick.equalsIgnoreCase("player") && banker > player)
        {
            result = false;
        }
        
        if(player > banker && result)
        {
           System.out.printf("Player wins %d over %d%n",player, banker);
           System.out.printf("%nYou won: $%d%n",bet);
           bankRoll += bet;
        }
        else if(player > banker && !result)
        {
           System.out.printf("Player wins %d over %d%n",player, banker);
           System.out.printf("%nYou lost: $%d%n",bet);
           bankRoll -= bet;
        }
        else if(banker > player && result)
        {
            System.out.printf("Banker wins %d over %d%n", banker, player);
            System.out.printf("%nYou won: $%d%n", bet);
            bankRoll += bet;
        }
        else if(banker > player && !result)
        {
            System.out.printf("Banker wins %d over %d%n", banker, player);
            System.out.printf("%nYou lost: $%d%n",bet);
            bankRoll -= bet;
        }
        else
        {
            System.out.printf("Tie hand at %d%n",banker);
            System.out.println("Bankroll unchanged");
        }
        if(bankRoll > 0)
        {System.out.println("Would you like to play again?"
            + "\nEnter yes or no");
        ans = input.nextLine();
        
        x = ans.charAt(0);
        }
        else
        {
            x = 'n';
        }
        }
        int profit = bankRoll - startingBank;
        
        System.out.printf("You started with: $%d and left with $%d%n",startingBank, bankRoll);
        System.out.printf("Thats a profit of: $%d%n", profit);
        System.out.println("Hope you had fun!");

    }
    
}
