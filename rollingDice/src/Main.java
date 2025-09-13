import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[]args) throws InterruptedException{
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int rolls;
        int dice;
        int total = 0;
        int tempTotal;
        int exitCode = -999;
        int timer;
        System.out.println("welcome to this dice rolling app, by onlyzaki!");

        while (true){
            tempTotal = 0;
            System.out.print("choose a # of rolls: ");
            rolls = scanner.nextInt();
            if (rolls == exitCode){
                break;
            } else if (rolls < 0){
                System.out.println("Can't accept negative numbers, try again!");
                continue;
            }else{
                for(int i = 1; i < rolls +1; i++){
                    dice = random.nextInt(1, 7);
                    timer = 1000 * dice;
                    if(i == 1){
                        System.out.printf("wait, still counting the %dst dice roll:\n", i);
                    } else if (i == 2) {
                        System.out.printf("wait, still counting the %dnd dice roll:\n", i);
                    } else if (i == 3) {
                        System.out.printf("wait, still counting the %drd dice roll:\n", i);
                    }else {
                        System.out.printf("wait, still counting the %dth dice roll:\n", i);
                    }
                    Thread.sleep(timer);
                    roll(dice);
                    tempTotal += dice;
                }
                System.out.println(" Total : " + tempTotal);
                total += tempTotal;
            }

        }
        System.out.printf("here is the total: %d\n", total);
        System.out.println("thank you for trying this app,check other projects by onlyzaki");

        scanner.close();
    }
    static void roll(int dice) {
        String[]  diceDraw = {"""
                     *---------*
                     |         |
                     |    ●    |
                     |         |
                     *---------*
                     rolled: 1
                    """,
                    """
                     *---------*
                     | ●       |
                     |         |
                     |       ● |
                     *---------*
                     rolled: 2
                    """,
                    """
                     *---------*
                     | ●       |
                     |    ●    |
                     |       ● |
                     *---------*
                     rolled: 3
                    """,
                    """
                     *---------*
                     | ●     ● |
                     |         |
                     | ●     ● |
                     *---------*
                     rolled: 4
                    """,
                    """
                     *---------*
                     | ●     ● |
                     |    ●    |
                     | ●     ● |
                     *---------*
                     rolled: 5
                    """,
                    """
                     *---------*
                     | ●     ● |
                     | ●     ● |
                     | ●     ● |
                     *---------*
                     rolled: 6
                    """};

        System.out.print(diceDraw[dice -1 ]);
    }
}
