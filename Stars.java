 import java.util.Scanner; //import for Scanner;
/**
* Program Description
* 1) Ask the user for the maximum width of stars
* 2) Ensure the width is an odd number
* 3) Print the top half of the diamond
* 4) Print the bottom half of the diamond
*
* @author WanhongHe
* @version v1.0
* @since 9/28/25
*/
public class Stars { //Remove _Starter.
    public static void main (String args[]){
        ////vars section
        int width, line, spaces, stars; //int for width (largest width of stars), line, spaces, and stars
        Scanner keyboard = new Scanner(System.in); //Scanner to get user input, something like "Enter max width for stars"
        System.out.print("Enter max width for stars: ");
        width = keyboard.nextInt();
        //test to see if width is even (width%2==0). If true increment width by 1. Ensures width is an odd number
        if(width % 2 == 0){
        width++;
        }
        ////top half section
        for (line=1,spaces=width/2;line<=width/2+1;line++,spaces--){ ////how many lines should be based on width
            for (int i=1;i<=spaces;i++){ //this is for spaces
                System.out.print(" ");
            }
            for (stars=1;stars<=line*2-1;stars++){ //this is for stars
                System.out.print("*");
            }
            System.out.println(""); //this gets to next line
        }
        ////bottom half
        for (line=width/2,spaces=1;line>0;line--,spaces++){ //lines start one less than largest line in top half, go down, based on width
            for (int i=1;i<=spaces;i++){ //this is for spaces
                System.out.print(" ");
            }
            for (stars=1;stars<=line*2-1;stars++){ //this is for stars
                System.out.print("*");
            }
            System.out.println(""); //this gets to next line
        }
    } ////end main()
} ////end class
