package formapplication;

/**
 * @Class Couple
 * Gestisce un oggetto coppia.
 */
public class Couple {
    
    //Id e valore della coppia.
    private Object _id;
    private Object _value;
    
    //Costruttore della classe.
    public Couple(Object id, Object value){
        _id = id;
        _value = value;
    }
    
    //Metodi per ottenere l'id e il valore.
    public Object getId(){ return _id;}
    public Object getValue() {return _value;}
    
}
