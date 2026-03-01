public class uc6 {
    public static void main(String[] args) {
        String[] o = letterO();
        String[] p = letterP();
        String[] s = letterS();
        String[] banner = {
            String.join("", o[0], o[0], p[0], s[0]),
            String.join("", o[1], o[1], p[1], s[1]),
            String.join("", o[2], o[2], p[2], s[2]),
            String.join("", o[3], o[3], p[3], s[3]),
            String.join("", o[4], o[4], p[4], s[4]),
            String.join("", o[5], o[5], p[5], s[5])
        };
        for (String line : banner) {
            System.out.println(line);
        }
    }
    static String[] letterO() {
        return new String[]{
                " *****   ",
                "*     *  ",
                "*     *  ",
                "*     *  ",
                "*     *  ",
                " *****   "
        };
    }
    static String[] letterP() {
        return new String[]{
                " ******  ",
                "*     *  ",
                "*     *  ",
                " ******  ",
                "*        ",
                "*        "
        };
    }
    static String[] letterS() {
        return new String[]{
                " *****   ",
                "*     *  ",
                "*        ",
                " *****   ",
                "      *  ",
                " *****   "
        };
    }
}