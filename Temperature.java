import java.util.Scanner;

/**
 * Program Description
 * 1)Converts temperatures between Celsius and Fahrenheit.
 * 2）Input: number + C/F (e.g., 100 F). 
 * 3)Repeats while user enters "yes".
 * 
 * @author WanhongHe
 * @version v1.0
 * @since 9/28/25
 */

public class Temperature {  //Remove _Starter.
    public static void main (String[] args){
        ////vars section
        double inputTemp,output; 
        char inputUnit;
        //create vars for inputTemp, output (num with decimal), and char inputUnit

        Scanner keyboard = new Scanner(System.in);//create Scanner object to read in keyboard
        String again;
        
        do{  ////create working program and then put in do-while
            System.out.print("Enter a number and C or F (e.g. 100 F): ");
            //Enter msg to user something like, Enter a whole number, a space, 
            //  and C or F (ie 100 F converts to Cels");
            inputTemp = keyboard.nextDouble();//get inputTemp
            inputUnit = keyboard.next().toUpperCase().charAt(0);//get inputUnit, recommend forcing toUpperCase or toLowerCase
            //  before getting char.  This will make the while pit easier :-)

             while(!(inputUnit == 'C' || inputUnit == 'F')) { 
                System.out.print("Enter C or F: ");
                inputUnit = keyboard.next().toUpperCase().charAt(0);
            }////while loop pit.  You want a 'C' OR 'F', if a user enters this
            ////you want to keep them out.  So how do you do the opposite?
            ////How about using !
            ////If a user is in the while pit, tell them want you want to get
            ////them out by entering 'C' OR 'F'.  Grab the char, just like above
            ////before the while pit. 

            if(inputUnit == 'F') { //if inputUnit is 'F'  ////remember a primitive type therefore use ==
                output = (inputTemp - 32) * (5.0/9.0); //compute output (F->C).  Assuming you collected an int from the user, you will need
                System.out.printf("%.1f C%n", output); //then nicely format (think printf here) the output to one decimal place.  

            ////compute output (F->C).  Assuming you collected an int from the user, you will need
            ////to cast part of the equation as a double or using a double in the equation (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double

            } else {
                output = inputTemp * (9.0/5.0) + 32; // else compute output (C->F).  You know at this point the only other possible char is 'C'
                System.out.printf("%.1f F%n", output);
            }
            //  compute output (C->F).  You know at this point the only other possible char is 'C'
            ////You will need to cast part of the equation as a double or use a double (ie 5.0).
            ////then nicely format (think printf here) the output to one decimal place.  
            ////%d is for int, %c is for char, %f along with precision for double
            
            System.out.print("Enter yes to calculate another temp (anything else to quit): ");//Now you can will need to collect input for the do-while part
            again = keyboard.next(); //Message to user to enter yes to calculate another temp.
        }while(again.equalsIgnoreCase("yes"));//      toUpperCase/toLowerCase and then grab charAt(0) and have the while evaluate to == 'Y' (or 'y')
    }//// end main ()
}//// end class
