package formapplication;

import java.util.*;

/**
 * @Class Espansione
 * Gestisce oggetti espansione
 */
public class Espansione {
    
    private String _nome;                                       //Nome della espansione.
    private String _nomeOriginale;                              //Nome originale in inglese.
    private String _nomeImage;                                  //Logo dell'espansione.
    private List<Carta> _expCards = new ArrayList<Carta>();     //Lista delle carte.
    
    public Espansione(){} //Costruttore vuoto,
    
    //Costruttore della classe.
    public Espansione(String nome, String nomeOrig, String imm){
        _nome = nome;
        _nomeOriginale = nomeOrig;
        _nomeImage = imm;
    }
    
    //Metodi per ottenere le informazioni dell'espansione.
    public String getNome(){ return _nome; }
    public String getNomeOriginale(){ return _nomeOriginale; }
    public String getLogo(){ return _nomeImage; }
    public List<Carta> getCarteEspansione() { return _expCards; }
    
    //Aggiungo la carta all'espansione.
    public void aggiungiCarta(Carta c){
        _expCards.add(c);
    }
    
    //Ottengo tutti i nomi delle carte dell'espansione.
    public List<String> getNomiCarte(){
        //Lista dei nomi.
        List<String> nomiCarte = new ArrayList<>();
        
        //Ciclo le carte e mi ricavo i nomi.
        getCarteEspansione().forEach((crd) -> {
            nomiCarte.add(crd.getNomeCarta());
        });
        
        return nomiCarte;
    }
        
}
