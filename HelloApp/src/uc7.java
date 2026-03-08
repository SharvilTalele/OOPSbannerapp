public class uc7 {
    static class CharacterPatternMap {
        private char character;
        private String[] pattern;
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }
        public char getCharacter() {
            return character;
        }
        public String[] getPattern() {
            return pattern;
        }
        public void setCharacter(char character) {
            this.character = character;
        }
        public void setPattern(String[] pattern) {
            this.pattern = pattern;
        }
    }
    public static void main(String[] args) {
        CharacterPatternMap[] patterns = {

                new CharacterPatternMap('O', new String[]{
                        "  ***    ",
                        " *   *   ",
                        "*     *  ",
                        "*     *  ",
                        "*     *  ",
                        " *   *   ",
                        "  ***    "
                }),

                new CharacterPatternMap('P', new String[]{
                        " *****   ",
                        "*     *  ",
                        "*     *  ",
                        " *****   ",
                        "*        ",
                        "*        ",
                        "*        "
                }),

                new CharacterPatternMap('S', new String[]{
                        "  *****  ",
                        " *     * ",
                        "*        ",
                        "  *****  ",
                        "       * ",
                        " *     * ",
                        "  *****  "
                })
        };

        String word = "OOPS";

        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (int i = 0; i < word.length(); i++) {

                char ch = word.charAt(i);

                for (CharacterPatternMap pattern : patterns) {

                    if (pattern.getCharacter() == ch) {
                        line.append(pattern.getPattern()[row]).append(" ");
                    }
                }
            }

            System.out.println(line);
        }
    }
}