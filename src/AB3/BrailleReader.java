package AB3;
import AB3.Interfaces.Decoder;
import AB3.Provided.TreeNode;       // added 20:03

/**
 * The BrailleReader class provides functionality to translate Braille text lines represented as
 * scan lines into ASCII text. It uses a Decoder to decode Braille character bitmaps into corresponding
 * ASCII characters.
 */
public class BrailleReader {
    private final int WIDTH=2;
    private final int HEIGHT=3;

    private Decoder decoder;    // can store a reference to a BrailleDecoder

    /**
     * Constructs a BrailleReader instance.
     */
    public BrailleReader(Decoder decoder){ // Hint: pass your BrailleDecoder to this constructor
        this.decoder = decoder;
    }

    /**
     * Extracts a Braille character represented as a 2D array from the given Braille scanlines.
     *
     * @param position the zero-based number of the Braille character in the given line data.
     * @param spacing the number of characters used as spacing between Braille characters in the line data.
     * @param brailleLine an array of strings (scanlines) representing the Braille line data.
     * @return the bitmap of a single Braille character extracted from the provided
     *         line data, or null if the {@code brailleLine} is invalid or {@code null},
     *         or the specified position is out of bounds.
     */
    private char[][] getBrailleChar(int position, int spacing, String[] brailleLine){
        char[][] brailleChar = new char[3][2];

        int index = position * (2 + spacing);

        for (int row = 0; row < 3; row++) {
            brailleChar[row][0] = brailleLine[row].charAt(index);
            brailleChar[row][1] = brailleLine[row].charAt(index + 1);
        }
        return brailleChar;
    }

    /**
     * Translates the given Braille text lines into an ASCII representation.
     *
     * @param brailleLine an array of strings representing scanlines of Braille text.
     * @param dotSymbol the character used to represent raised Braille dots in the bitmap.
     * @param spacing the number of spaces between individual Braille characters within the input.
     * @return a string representing the ASCII translation of the Braille text. Returns an
     *         empty string if the input is invalid or no Braille characters are detected.
     */
    public String translate(String[] brailleLine, char dotSymbol, int spacing){
        if (brailleLine == null || brailleLine.length != 3 ||
            brailleLine[0] == null || brailleLine[1] == null || brailleLine[2] == null) {
            return "";
        }

        int lineLength = brailleLine[0].length();
        int symbolWidth = 2 + spacing;

        if ((lineLength + spacing) % symbolWidth != 0) {
            return "";
        }

        int numSymbols = (lineLength + spacing) / symbolWidth;
        StringBuilder result = new StringBuilder();

        for (int pos = 0; pos < numSymbols; pos++) {
            char[][] bitmap = getBrailleChar(pos, spacing, brailleLine);
            char decoded = decoder.decodeBitmap(bitmap, dotSymbol);

            if (decoded != 0) {
                result.append(decoded);
            }
        }
        return result.toString();
    }
}
