

public class SearchForGold {
    public static void main(String[] args) {
        {
            for (int i=1; i<=100; i++)
            {
                if(i == 42)
                {
                    System.out.println("Gold Coin found at position 42! Stopping search...");
                    break;
                }
                System.out.println("Checking item: "+i);
            }
        }
    }
}
