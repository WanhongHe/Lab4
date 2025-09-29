import java.util.Random; //import class to generate random numbers

/**
 * Program Description
 * 1) Generate three random integers between 0 and 999
 * 2) For each number, print its label (Number 1, Number 2, Number 3)
 * 3) If the number is less than 100, print "<100 no stars"
 * 4) Otherwise, print one star for each 100 contained in the number
 * 5) Print the stars horizontally on one line
 * 6) Repeat for all three numbers
 * 
 * @author WanhongHe
 * @version v1.0
 * @since 9/28/25
 */
public class BarChart { //Remove _Starter.
    public static void main (String[] args) {
        ////vars section
        int first, second, third; //int vars for first, second, third

        ////generate and assign random numbers section
        Random rand = new Random();
        first = rand.nextInt(1000);
        second = rand.nextInt(1000);
        third = rand.nextInt(1000);

        System.out.println("Number 1 is: " + first);
        System.out.println("Number 2 is: " + second);
        System.out.println("Number 3 is: " + third);

        System.out.println("\nNUMBER BAR CHART");

        ////first stars
        System.out.print("Number 1: "); //Print out "Number 1: " without a line break
        if (first<100)
            System.out.print("<100 no stars"); //Print out "<100 no stars"
        else
            for (int i=1;i<=first/100;i++) //for loop that prints out stars for each 100 (ie 35... 3 stars).  Take advantage of integer division here (first/100)
                System.out.print("*"); //Print a *, HINT-The stars should be horizontal (on 1 line) for each number.
        System.out.println(""); //Print line to get to a new line

        ////second stars
        System.out.print("Number 2: "); //Print out "Number 2: " without a line break
        if (second<100)
            System.out.print("<100 no stars"); //Print out "<100 no stars"
        else
            for (int i=1;i<=second/100;i++) //for loop that prints out stars for each 100 (ie 35... 3 stars).  Take advantage of integer division here (second/100)
                System.out.print("*"); //Print a *, HINT-The stars should be horizontal (on 1 line) for each number.
        System.out.println(""); //Print line to get to a new line
        
        ////third stars
        System.out.print("Number 3: "); //Print out "Number 3: " without a line break
        if (third<100)
            System.out.print("<100 no stars"); //Print out "<100 no stars"
        else
            for (int i=1;i<=third/100;i++) //for loop that prints out stars for each 100 (ie 35...t 3 stars).  Take advantage of integer division here (third/100)
                System.out.print("*"); //Print a *, HINT-The stars should be horizontal (on 1 line) for each number.
        System.out.println(""); //Print line to get to a new line
    }////end main ()
}////end class

