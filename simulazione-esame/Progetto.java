public abstract class Progetto {
    protected int codice;
    protected String tipo;
    protected String titolo;
    protected String coordinatore;
    protected String organizzazioneCoord;

    public Progetto(int codice, String tipo, String titolo, String coordinatore, 
        String organizzazioneCoord){
        this.codice=codice;
        this.tipo=tipo;
        this.titolo=titolo;
        this.coordinatore=coordinatore;
        this.organizzazioneCoord=organizzazioneCoord;
    }
    
}
