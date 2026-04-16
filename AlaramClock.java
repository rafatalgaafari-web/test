import java.util.Scanner;
import java.awt.Toolkit;
public class AlaramClock {
    static void main() throws InterruptedException {
        Scanner scanner=new Scanner(System.in);
        System.out.print("Enter the hour of the  alaram :");
        int alaramHour=scanner.nextInt();
        System.out.println("");
        System.out.print("Enter the minutes of the alaram ");
        int alarmMinutes=scanner.nextInt();
        System.out.println("");
        int hours=0;
        int minutes=0;
        int seconds=0;
        System.out.println("The alaram is ready");
        while (true){
            for (seconds=0;seconds<=60;seconds++){
                System.out.printf("\r%02d:%02d:%02d:",hours,minutes,seconds);
                if (hours==alaramHour&& minutes==alarmMinutes&&seconds==0){
                    System.out.println("ranging ");
                    for (int i=0;i<5;i++){
                        Toolkit.getDefaultToolkit().beep();
                        Thread.sleep(500);
                    }
                }
                Thread.sleep(1000);
            }
            minutes++;
            if (minutes==60){
                minutes=0;
                hours++;

            }
            if (hours==24){
                hours=0;
            }
        }

    }
}
