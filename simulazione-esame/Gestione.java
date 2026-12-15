import java.io.BufferedReader;
import java.io.FileReader;
import java.util.StringTokenizer;

public class Gestione {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("progetti.txt"));
	        String line=br.readLine();
            while (line!= null) { 
                StringTokenizer tok = new StringTokenizer(line); 
                int codice = Integer.parseInt(tok.nextToken());
                String tipo = tok.nextToken();
                String titolo = br.readLine();
                String coordinatore = br.readLine();
                String organizzazioneCoord = br.readLine();

                if(tipo.equals("ricerca")){
                    tok = new StringTokenizer(br.readLine());
                    String codiceArgomento = tok.nextToken();
                    int numPartner = Integer.parseInt(tok.nextToken());
                    double importoTot = Double.parseDouble(br.readLine());

                    
                }
            }
            br.close();

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
