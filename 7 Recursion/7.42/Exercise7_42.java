import java.util.TreeSet;
/**
 * Class takes a word as parameter from command line as arg[0] and uses recursion to return all 
 * substrings that exist. If using multiple words group by "<word> <word>"
 * @author Nicholas Webb
 * @version 2024-02-04
 */
public class Exercise7_42 {
    /**
     * Method that calls helper function to do recursion and returns back substrings ass a TreeSet.
     * @param pOriginal Original String.
     * @return TreeSet<String> Set of all substrings.
     */
    public static TreeSet<String> getAllWords(String pOriginal) {
        // Creates treeset to hold substrings.
        TreeSet<String> mSubstringSet = new TreeSet<>();

        // Calls generateSubStrings passing an initial empty string, user supplied string, and TreeSet.
        generateSubstrings("", pOriginal, mSubstringSet);

        return mSubstringSet;
    }

    /**
     * Method generateSubstrings is a helper method that does the recursion to find all the substrings in the
     * supplied string. 
     * @param pSubString Current Substring to be added to TreeSet if not already entered.
     * @param pRemainingString Remaining String that uses substring(1) to create a new substring until it is empty.
     * @param pSubStringSet Passes along the TreeSet for substrings so new substrings can be added
     */
    public static void generateSubstrings(String pSubString, String pRemainingString, TreeSet<String> pSubStringSet) {
        // Adds substring if not already entered
        pSubStringSet.add(pSubString);

        // If there are no more characters in remaining string, recursion stops.
        if(!pRemainingString.isEmpty()){
            // recursion state with adding charAt(0) from remainingString to get first set of possible permutations.
            generateSubstrings(pSubString + pRemainingString.charAt(0), pRemainingString.substring(1), pSubStringSet);
            // Recursion that just passes along the string from parent method along the stack to test cases of not updating the subString while
            // deleting the first char in a new substring for remainingstring.
            generateSubstrings(pSubString, pRemainingString.substring(1), pSubStringSet);
        }
        
    }
/**
 * Main method to print out list of TreeSet<String>.
 * @param args[0] Only arg[0] is used. If passing multiple words include in quotes.
 */
public static void main(String[] args) {
    System.out.println(getAllWords(args[0]));
}
}