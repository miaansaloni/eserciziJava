public class ProgettoRicerca extends Progetto{
    private String codiceArgomento;
    private int numPartner;
    private double importoTot;

    public ProgettoRicerca(int codice, String tipo, String titolo, String coordinatore, 
        String organizzazioneCoord, String codiceArgomento, int numPartner, double importoTot){
            super(codice, tipo, titolo, coordinatore, organizzazioneCoord);
            this.codiceArgomento=codiceArgomento;
            this.numPartner=numPartner;
            this.importoTot=importoTot;
        }
}
