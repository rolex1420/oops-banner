import java.util.*;
class Uc5{


   public static TreeMap<Character,String[]> mpp(){
TreeMap<Character,String[]> mp= new TreeMap<>();
   mp.put('o',new String[]{
        "   ***   ",
        " **   ** ",
        "**     **",
        "**     **",
        "**     **",
        " **   ** ",
        "   ***   "
      });
      mp.put('O',new String[]{
        "   ***   ",
        " **   ** ",
        "**     **",
        "**     **",
        "**     **",
        " **   ** ",
        "   ***   "
      });
      mp.put('p',new String[] {
        "*******  ",
        "**     **",
        "**     **",
        "*******  ",
        "**       ",
        "**       ",
        "**       "
    });
    mp.put('s',new String[] {
        " ******* ",
        "**       ",
        "**       ",
        " ******  ",
        "       **",
        "       **",
        "*******  "
    });
    return mp;
   }

   static void display(TreeMap<Character,String[]> mp){
    int l=mp.get('o').length;
    for(int i=0;i<l;i++){
        
        for (String[] value : mp.values()) {
            System.out.print(value[i]+" ");
    
}
System.out.println();
    }
   }
  
 public static void main(String[] args){
    TreeMap<Character,String[]> ch=mpp();
   display(ch);
      

    }
}