package AB1;

import AB1.Interfaces.Encoder;

/**
 * The Application class serves as the entry point to the program.
 * <p>This class is used to test and demonstrate the functionality of printing text in Braille format
 * using the LinePrinter, configured with a BrailleFont and a BrailleEncoder.</p>
 * <p>Any implementation is not subject to examination and assessment by the EP2-Team, but serves as
 * free test hub for students.</p>
 */

/*
true:
Klassenmethoden haben keinen Zugriff auf Objektvariablen.
Datenkapselung und Data-Hiding sind für Datenabstraktion hilfreich aber nicht zwingend nötig.
 */
public class Application {
    public static void main(String[] args) {

        // example from documentation
        LinePrinter lp=new  LinePrinter(
                                new BrailleFont(
                                        3,
                                        2,
                                        'o',
                                        '.',
                                        new BrailleEncoder()),
                                20,
                                4
                            );
        lp.printString("Hello World");
        lp.flush();

        // TODO: implementation of any developer specific tests (optional)
        System.out.println("***************");
        lp.printString("varvara");
        lp.flush();
        System.out.println("***************");
        lp.printString("SuN Is heRE");
        lp.flush();



        /*char a = 'z';
        System.out.println((int) a);

        BrailleEncoder encoder = new BrailleEncoder();
        int current = 0;
        int[][][] lowerCaseLetters = new int[26][3][2];
        for (char letter = 'a'; letter <= 'z'; letter++) {
            int binaryRepresentation = encoder.toBinary(letter);
            int[] bits = new int[6];
            for (int i =5; i >=0; i--) {
                bits[i] = ((binaryRepresentation >>> i) & 1) == 1 ? 1 : 0;
                //System.out.print(bits[i]);
            }
            //System.out.println();
            int counter = 0;
            for (int column = 0; column < 2; column++) {
                for (int row = 0; row < 3; row++) {
                    lowerCaseLetters[letter - 97][row][column] = bits[counter];
                    counter++;
                    System.out.print(lowerCaseLetters[letter - 97][row][column]);
                }
                System.out.print("*");
            }
            System.out.println("--------");

        }*/

    }
}