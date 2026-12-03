package formapplication;

/**
 * @Class Carta
 * Gestisce gli oggetti delle carte.
 */
public class Carta {
    
    private String _nome;       //Nome della carta.
    private String _imgPath;    //Percorso dell'immagine.
    private Double _prezzoMKM;  //Prezzo di tendenza MKM.
    
    //Costruttore della classe.
    //Bisogna passare il nome, il percorso dell'immagine e il prezzo.
    public Carta(String nomeCarta, String pathImage, Double tendenzaMKM){
        _nome = nomeCarta;
        _imgPath = pathImage;
        _prezzoMKM = tendenzaMKM;
    }
    
    //Metodi per ottenere nome, immagine e prezzo.
    public String getNomeCarta(){ return _nome; }
    public String getImmagineCarta(){ return _imgPath; }
    public Double getPrezzo() { return _prezzoMKM; }
}
