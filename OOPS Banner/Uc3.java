public class Uc3 {
    
    public static String[] getLetterO() {
        return new String[] {
            "   ***   ",
            " **   ** ",
            "**     **",
            "**     **",
            "**     **",
            " **   ** ",
            "   ***   "
        };
    }
    
    public static String[] getLetterP() {
        return new String[] {
            " *******  ",
            "**     **",
            "**     **",
            "*******  ",
            "**       ",
            "**       ",
            "**       "
        };
    }
    
    public static String[] getLetterS() {
        return new String[] {
            " ******* ",
            "**       ",
            "**       ",
            " ******  ",
            "       **",
            "       **",
            "*******  "
        };
    }
    
    public static void main(String[] args) {
        String[] o1 = getLetterO();
        String[] o2 = getLetterO();
        String[] p = getLetterP();
        String[] s = getLetterS();
        
        for(int i = 0; i < o1.length; i++) {
            System.out.println(String.join(" ", o1[i], o2[i], p[i], s[i]));
        }
    }
}