/*
 * Progetto di una vendita offline di carte collezionabili.
 */
package formapplication;

//Imports
import java.awt.List;
import java.io.*;
import javax.xml.parsers.*;
import org.w3c.dom.*;

/**
 *
 * @author Michele Pignalosa (Matr. 893808)
 */
public class FormApplication {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {       
        
        //Blocco try-catch per evitare malfunzionamenti e interruzioni durante l'esecuzione dell'eseguibile.
        try{
            //Carico in memoria il file XML contenente le mie informazioni.
            File xmlFile = new File("xml/test.xml");
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder();
            //Parse del documento XML.
            Document doc = dBuilder.parse(xmlFile);
            doc.getDocumentElement().normalize();
            
            //Lista dei nomi delle espansioni.
            List lstNomiEspansioni = new List();
            
            //Mi ricavo il nodo Root e la lista dei nodi dell'espansione.
            Element el = doc.getDocumentElement();
            NodeList nodeExps = el.getElementsByTagName("espansione");
            
            Home h = new Home(); //Istanzio una nuova Form.
            
            //Ciclo i nodi dell'espansione.
            for(int e = 0; e < nodeExps.getLength(); e++){
                //Converto il nodo in un elemento XML.
                Node nEspansione = nodeExps.item(e);
                Element elExp = (Element)nEspansione;
                
                //Mi ricavo il nome dell'espansione e il logo.
                String nomeEspansione = elExp.getAttribute("nome");
                String nomeOriginaleEspansione = elExp.getAttribute("nomeOriginale");
                String logo = elExp.getAttribute("logo");
                
                //Istanzio un nuovo oggetto espansione.
                Espansione expansion = new Espansione(nomeEspansione, nomeOriginaleEspansione, logo);
                
                //Mi ricavo le carte e le aggiungo all'espansione.
                NodeList nodeCards = elExp.getElementsByTagName("carta");
                
                //Ciclo le carte.
                for(int c = 0; c < nodeCards.getLength(); c++){
                    Node nCarta = nodeCards.item(c);
                    Element elCard = (Element)nCarta;
                    
                    //Mi ricavo il nome della carta, l'immagine e il prezzo.
                    String nomeCarta = elCard.getAttribute("nome");
                    String immagine = elCard.getAttribute("immagine");
                    String prezzo = elCard.getAttribute("tendenzaMKM");
                    
                    //Converto il prezzo da stringa a double.
                    Double prezzo_carta = Double.parseDouble(prezzo);
                    
                    //Istanzio un nuovo oggetto carta e aggiungo all'espansione.
                    Carta card = new Carta(nomeCarta, immagine, prezzo_carta);
                    expansion.aggiungiCarta(card);                    
                }
                
                //Popolo la lista delle espansioni della Form.
                h.lstExpansion.add(expansion);
            }

            
            
            //Carico la Form e la visualizzo.
            h.loadFrame();
            h.pack();
            h.setLocationRelativeTo(null);
            h.setVisible(true);            
        }
        catch(Exception exc){
            exc.getMessage();
        }
    }
    
}
