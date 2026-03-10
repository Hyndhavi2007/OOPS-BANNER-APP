/**
 * UC7 - OOPS Banner App
 * Demonstrates storing character patterns using an inner static class
 * and printing the word OOPS as a banner using * characters.
 */
public class UC7 {

    /**
     * Inner static class that encapsulates a character
     * and its corresponding 7-line banner pattern.
     */
    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

        /**
         * Constructor
         * @param character character represented
         * @param pattern 7-line banner pattern
         */
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        /**
         * Getter for character
         * @return character
         */
        public char getCharacter() {
            return character;
        }

        /**
         * Getter for pattern
         * @return banner pattern
         */
        public String[] getPattern() {
            return pattern;
        }
    }

    /**
     * Utility method to print the banner word
     * @param word characters to print
     * @param patterns array of CharacterPatternMap
     */
    public static void printBanner(String word, CharacterPatternMap[] patterns) {

        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();

            for (char c : word.toCharArray()) {
                for (CharacterPatternMap p : patterns) {
                    if (p.getCharacter() == c) {
                        line.append(p.getPattern()[row]).append("  ");
                    }
                }
            }

            System.out.println(line);
        }
    }

    public static void main(String[] args) {

        CharacterPatternMap oPattern = new CharacterPatternMap('O', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                "*     *",
                " ***** "
        });

        CharacterPatternMap pPattern = new CharacterPatternMap('P', new String[]{
                " ***** ",
                "*     *",
                "*     *",
                " ***** ",
                "*      ",
                "*      ",
                "*      "
        });

        CharacterPatternMap sPattern = new CharacterPatternMap('S', new String[]{
                " ***** ",
                "*      ",
                "*      ",
                " ***** ",
                "      *",
                "      *",
                " ***** "
        });

        CharacterPatternMap[] patterns = {oPattern, pPattern, sPattern};

        printBanner("OOPS", patterns);
    }
}