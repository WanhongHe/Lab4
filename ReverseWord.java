import java.util.Scanner; //Yup you guessed it we need to import something to get user keyboard input

/**
 * Program Description
 * 1) Read a line of words ending with "quit"
 * 2) For each word, move first letter to end, reverse, compare with original
 * 3) Report "<word> works" or "<word> does not work"
 * 4) Ask if user wants to process another line (yes/no)
 * 
 * @author WanhongHe
 * @version v1.0
 * @since 9/28/25
 */

public class ReverseWord {  //Remove _Starter.
    public static void main (String[] args){
        ////vars section
        String word, remaining, combined, flipped; //String for word, remaining, combined, and flipped
        char firstLetter; //char for firstLetter

        Scanner keyboard = new Scanner(System.in); //create Scanner object to read in keyboard
        String again; //var for user response to continue or not

        do{  ////create working program and then put in do-while
            System.out.print("Enter words separated by a space ending with the word quit: "); //Enter msg to user 
            word = keyboard.next().toLowerCase(); ////you can get the first word using .next() and forcing .toLowerCase();

            ////Since we don't know how many words, best to use a while. Create while loop (pit) looking
            while(!word.equals("quit")){ ////for the word quit, since we don't want "quit' to work, think ! here
                combined = ""; flipped = ""; //on each pass through the while loop, clear combined and flipped (ie combined = "";) NOTE-This is 2 "s without a space.
                firstLetter = word.charAt(0); //get firstLetter
                remaining = word.substring(1) ; //get remaining, think substring here
                combined = remaining + firstLetter; //set combined to remaining + firstLetter

                for(int i = combined.length()-1; i >= 0; i--){ //for loop to reverse combined and set to flipped. Start with right most letter (char)
                    flipped += combined.charAt(i); // use something like this in the for loop, flipped+=combined.charAt(i);
                }

                if(flipped.equals(word)){ //Test to see if flipped is same as word. HINT-Since strings, must use equals()
                    System.out.println(word + " works"); ////Print out <word> works
                } else { //else
                    System.out.println(word + " does not work"); ////Print out <word> does not work
                }

                word = keyboard.next().toLowerCase(); //get next word that while boolean will test (HINT-use same statement just before while loop)
            } ////end while

            System.out.print("Enter yes to process another line? "); ////Optional do while, print msg to process another line (ie type yes)
            keyboard.nextLine(); //清掉缓冲区的换行
        } while(keyboard.nextLine().equalsIgnoreCase("yes"));//while to see if desired input was word to repeat, .use equalsIgnoreCase());
    }////end main ()
}////end class
