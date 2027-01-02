  //LUUL FARAH YUUSUF
import java.util.Scanner;
public class studentmarks {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] name = {
                "luul", "Halima", "Sundus", "Ayaan"
        };


        int[][] marks = {
                {90, 80, 60},
                {30, 35, 87},
                {60, 56, 77},
                {30, 20, 99}
        };



        // HALIMA SICIID CIISE
        int highest = 0;
        int lowest = 0;
        int highesttotal = -1;
        int lowesttotal = 301;
        int classtotal = 0;
        int total = 0;

        for (int i = 0; i < name.length; i++) {
            total = 0;

            for (int j = 0; j < marks[i].length; j++) {
                total = total + marks[i][j];
            }

            double average = (double) total / marks[i].length;

            char grade;
            if (average >= 90) {
                grade = 'A';

            } else if (average >= 80) {
                grade = 'B';

            } else if (average >= 70) {
                grade = 'C';

            } else if (average >= 60) {
                grade = 'D';

            } else if (average >= 50) {
                grade = 'E';

            } else {
                grade = 'F';
            }



            // AYAN MAHMUD AHMED
            System.out.println("Name: " + name[i]);
            System.out.println("marks: " + java.util.Arrays.toString(marks[i]));
            System.out.println("Total: " + total);
            System.out.println("Average: " + average);
            System.out.println("Grade: " + grade);

            classtotal = classtotal + total;

            if (total > highesttotal) {
                highesttotal = total;
                highest = i;
            }
            if (total < lowesttotal) {
                lowesttotal = total;
                lowest = i;

            }
        }

        double clasaverage = (double) classtotal / name.length;

        System.out.println("Highest total: " + name[highest] + " = " + highesttotal);
        System.out.println("Lowest total: " + name[lowest] + " = " + lowesttotal);
        System.out.println("Class average: " + clasaverage);



    // SUNDUS ABDIRASHID YUUSUF

        System.out.println("enter student name");

    String searchName = input.nextLine();

    boolean kamida= false;

        for(int i = 0; i<name.length;i++) {
        if (name[i].equals(searchName)) {
            kamida= true;
            System.out.println("Name: " + name[i]);
            break;


        }
    }
        if (kamida == true) {
            System.out.println(" Ardygan wuu ku jira listiga");
        }
        else {
            System.out.println("ardygan kuma jiro listiga");
        }
}

}

































