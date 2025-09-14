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
                    timer = 500 * dice;
                    switch (i){
                        case 1,11 -> System.out.printf("wait, still counting the %dst dice roll:\n", i);
                        case 2,12 -> System.out.printf("wait, still counting the %dnd dice roll:\n", i);
                        case 3,13 -> System.out.printf("wait, still counting the %drd dice roll:\n", i);
                        default ->   System.out.printf("wait, still counting the %dth dice roll:\n", i);
                    }
                    Thread.sleep(timer);
                    System.out.print(DiceArt.getDiceArt(dice));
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
}
