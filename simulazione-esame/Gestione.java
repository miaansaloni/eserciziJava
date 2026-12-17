import java.io.*;
import java.util.*;

public class Gestione {

        static List<Progetto> progetti = new LinkedList<Progetto>();
        static List<Ricercatore> ricercatori = new LinkedList<Ricercatore>();
        static Map<Integer,Progetto> codiceProg = new HashMap<Integer,Progetto>();
    public static void main(String[] args) {

        //PUNTO 1: lettura e memorizzazione progetti
        try {
            BufferedReader br = new BufferedReader(new FileReader("progetti.txt"));
            String line=br.readLine();

            while (line!= null){
                if (line.trim().isEmpty()) {          // salta eventuali righe vuote
                    line = br.readLine();
                    continue;
                }

                StringTokenizer tok = new StringTokenizer(line);
                int codice = Integer.parseInt(tok.nextToken());
                String tipo = tok.nextToken();
                String titolo = br.readLine();
                String coordinatore = br.readLine();
                String organizzazione = br.readLine();
                line = br.readLine();

                    if (tipo.equals("ricerca")) {
                        tok = new StringTokenizer(line);
                        String argomento = tok.nextToken();
                        int partner = Integer.parseInt(tok.nextToken());
                        double importo = Double.parseDouble(br.readLine());

                        Ricerca r = new Ricerca(codice,titolo,coordinatore,organizzazione,argomento,partner,importo);
                        progetti.add(r);
                        codiceProg.put(codice, r);

                    } else {
                        tok = new StringTokenizer(line);
                        int aziende = Integer.parseInt(tok.nextToken());
                        double importo = Double.parseDouble(tok.nextToken());

                        Innovazione i = new Innovazione(codice,titolo,coordinatore,organizzazione,aziende,importo);
                        progetti.add(i);
                        codiceProg.put(codice,i);
                    }
                    line = br.readLine();
                }
            br.close();

        } catch (IOException e) {
            System.err.println(e);
        }
        catch (Exception e) {
			System.err.println(e);
        }

        //PUNTO 2: lettura e memorizzazione ricercatori
        try {
            BufferedReader br = new BufferedReader(new FileReader("ricercatori.txt"));
            String line = br.readLine();

            while (line!= null){
                if (line.trim().isEmpty()) {           // salta righe vuote di separazione/finali
                    line = br.readLine();
                    continue;
                }

                String nome = line;
                String cognome = br.readLine();

                Ricercatore r = new Ricercatore(nome,cognome);
                ricercatori.add(r);
                line=br.readLine();

                while (line!= null && !line.equals("")){
                    StringTokenizer tok = new StringTokenizer(line);
                    int codice = Integer.parseInt(tok.nextToken());
                    double impegno = Double.parseDouble(tok.nextToken());

                    r.addProg(codiceProg.get(codice),impegno);
                    line = br.readLine();
                }
                line = br.readLine();
            }
           br.close();
        }
        catch (IOException e) {
            System.err.println(e);
        }

        //PUNTO 3: stampa di tutti i progetti
        System.out.println("tipo, titolo, codice, coordinatore, organizzazione, argomento, partner, aziende, importo totale in migliaia di euro");
        for (Progetto p : progetti)
            System.out.println(p);
        System.out.println();

        //PUNTO 4: stampa ricercatori
        for (Ricercatore r : ricercatori)
          System.out.println(r);

        //PUNTO 5: impegno orario piu' alto per i ricercatori con il cognome dato
        System.out.println();
        if (args.length == 0) {
            System.err.println("Uso: java Gestione <cognome>");
            return;
        }

        String cognome = args[0];
        boolean trovato = false;

        for (Ricercatore r : ricercatori) {
            if (r.getCognome().equals(cognome)) {
                trovato = true;
                Impegno i = r.getMax();
                if (i != null) {
                    System.out.println(r.getNome() + " " + r.getCognome() + " "
                        + i.getImpegno() + " " + i.getProgetto().getTitolo());
                } else {
                System.out.println(r.getNome() + " " + r.getCognome() + " nessun progetto");
                }
            }
        }

        if (!trovato)
            System.out.println("Nessun ricercatore con cognome " + cognome);
        }
    }
