import java.util.Scanner;

public class SwitchFunction {
   public static void main(String[] args) {
    

    //  Switch Function 
    
    Scanner sc = new Scanner (System.in);
        System.out.print("Enter the Alphabet  =  ");
        char values = sc.next().charAt(0);
        
        switch(values){
            case 'a' :
                System.out.print("you enetered vowel = " + values);
                break;
             case 'o' :
                System.out.print("you enetered vowel = "  + values );
                break;
                
              case 'e' :
                System.out.print("you enetered vowel = "  + values);
                break;
                
               case 'u' :
                System.out.print("you enetered vowel = "  + values);
                break;
                
                case 'i' :
                System.out.print("you enetered vowel  = "  + values);
                break;
                
                default:
                    System.out.print("you enetered  constant  = " +values );            
        }
   } 
}
