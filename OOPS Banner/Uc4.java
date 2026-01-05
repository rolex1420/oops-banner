public class Uc4 {
    static class CharacterPatt{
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
    }
    public static void main(String[] args){
        String[] o1 = CharacterPatt.getLetterO();
        String[] o2 = CharacterPatt.getLetterO();
        String[] p = CharacterPatt.getLetterP();
        String[] s = CharacterPatt.getLetterS();
        
        for(int i = 0; i < o1.length; i++) {
            System.out.println(String.join(" ", o1[i], o2[i], p[i], s[i]));
        }
    }
}
