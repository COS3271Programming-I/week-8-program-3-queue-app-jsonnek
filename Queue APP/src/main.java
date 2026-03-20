// Jonathan Sonnek
// March 19th 2026
// Queue APP

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;

public class main {
    static Random rand = new Random();
    public static void main(String[] args) {
        // Creating Queues
        Queue<String> Q1 = new LinkedList<>();
        Queue<String> Q2 = new LinkedList<>();

        // Variables
        char let = 'A';
        int time = 0;
        String person = "" + let + let + let;
        Q1.add(person);

        while (time < 40)
        {
            // Generate random numbers
            int action = rand.nextInt(6);
            int line = rand.nextInt(2);
            // Edit Line 1
            if (line == 0){
                if (((action == 1) || (action == 2) || (action == 3)) && Q1.size() <10){
                    // New Person
                    let++;
                    person = "" + let + let + let;
                    // Adding new person
                    Q1.add(person);
                }
                if ((action == 4) || (action == 5)) {
                    Q1.poll();
                }
            }
            // Edit Line 2
            else if (line == 1){
                if (((action == 1) || (action == 2) || (action == 3)) && Q2.size() <10){
                    // New Person
                    let++;
                    person = "" + let + let + let;
                    // Adding new person
                    Q2.add(person);
                }
                if ((action == 4) || (action == 5)) {
                    Q2.poll();
                }
            }
            System.out.println("Time " + time + " : Line 1=" + Q1);
            System.out.println("Time " + time + " : Line 2=" + Q2);
            time ++;

        }

    }
}