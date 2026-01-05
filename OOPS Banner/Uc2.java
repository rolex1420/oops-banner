public class Uc2 {
    public static void main(String[] args) {
String[][] letters = new String[][] {
    {"   ***   ", "   ***   ", " *******  ", " ******* "},
    {" **   ** ", " **   ** ", "**     **", "**       "},
    {"**     **", "**     **", "**     **", "**       "},
    {"**     **", "**     **", "*******  ", " ******  "},
    {"**     **", "**     **", "**       ", "       **"},
    {" **   ** ", " **   ** ", "**       ", "       **"},
    {"   ***   ", "   ***   ", "**       ", "*******  "}
};

for(String[] row : letters){
    System.out.println(String.join(" ", row));
}
    }
}
