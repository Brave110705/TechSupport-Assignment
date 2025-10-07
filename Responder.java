import java.util.Random;
import java.util.HashMap;
import java.util.Map;

public class Responder
{
    private Random random;
    private Map<String, String> responses;
    
    public String generateResponse(String userInput)
    {
        responses = new HashMap<>();    
        responses.put("error", "Apakah Anda menerima pesan kesalahan? Coba restart sistem.");  
        responses.put("help", "Apa yang bisa saya bantu?");  
        responses.put("crash", "Kapan crash terjadi? Apakah ada pesan spesifik?");  
        responses.put("slow", "Sudahkah Anda memeriksa penggunaan CPU dan RAM?");
        responses.put("lag", "Bisakah Anda mencoba untuk restart router?");
        responses.put("koneksi", "Bisakah anda mematikan wifi dan menyalakannya lagi?");
        responses.put("lambat", "Bisakah anda merestart device anda?");
        responses.put("suara", "Bisakah anda cek kabel speaker anda?");
        responses.put("mic", "Bisakah anda cek kabel microphone anda?");
        responses.put("keluar","Ketik 'exit' untuk keluar");
        
        String[] words = userInput.toLowerCase().split("\\s+");  
             for (String w : words) {  
               if (responses.containsKey(w)) {  
                 return responses.get(w);  
               }  
             }  

        random = new Random();
        String[] generic = {  
           "Coba jelaskan lebih rinci.",  
           "Saya belum mengerti, bisa ulangi?",  
           "Bisakah Anda memberi detail lebih lanjut?" 
         };  
         return generic[random.nextInt(generic.length)];  
    }
}