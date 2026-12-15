public class ProgettoInnovazione extends Progetto{
    private int numAziende;
    private double importoTot;

    public ProgettoInnovazione(int codice, String tipo, String titolo, 
        String coordinatore, String organizzazioneCoord, int numAziende, double importoTot){
            super(codice, tipo, titolo, coordinatore, organizzazioneCoord);
            this.numAziende=numAziende;
            this.importoTot=importoTot;
        }
}