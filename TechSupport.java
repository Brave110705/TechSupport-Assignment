 import java.util.Map;  
 import java.util.HashMap;  
 import java.util.Random;  
 import java.util.Scanner;
 
 public class TechSupport {  
   private Random random;  
   private InputReader reader;
   private Responder responder;
   public TechSupport() {  
     reader = new InputReader();
     responder = new Responder();
   }  

   public void start() {
       boolean finished = false;
       
       System.out.println("Coba jelaskan keluhan anda, input 'exit' untuk keluar");
       
       while (!finished) {
           String input = reader.getInput();
        
           if (input.startsWith("exit")) {
               finished = true;
           }
           else {
               String response = responder.generateResponse(input);
               System.out.println(response);
           }
       }
   }
}  