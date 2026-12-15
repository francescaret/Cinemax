import java.io.*;
import java.text.ParseException;
import java.util.Date;
import java.util.LinkedList;

/**
 * Un oggetto della classe <code>Prenotazioni</code> rappresenta
 * una Prenotazione, con ruolo e dati anagrafici.
 *
 * @author Francesco Caretta
 * @author Simone Bonanno
 * @version 1.0
 */


public class Prenotazioni {

    //CAMPI
    private Proiezioni proiezioni = new Proiezioni();
    private LinkedList<String> prenotazioni;
    private File file= new File("data/prenotazioni.csv");
    private FileWriter fw = new FileWriter(file);
    private BufferedWriter bw = new BufferedWriter(fw);
    private FileReader fr = new FileReader(file);
    private BufferedReader br = new BufferedReader(fr);


    //COSTRUTTORI

    /**
     * Costruisce un oggetto che rappresenta il cliente
     * con i suoi dati anagrafici e il ruolo di default "CLIENTE"
     * @param proiezioni ogni prenotazione è collegata a un oggetto proiezione
     * @param prenotazioni è una lista di prenotazioni
     */

    public Prenotazioni() throws IOException, ParseException {
        prenotazioni = new LinkedList<>();

        String[] colonne = new String[8];
        String riga;
        while ((riga = br.readLine()) != null) {
            String delim = ",";
            colonne = riga.split(delim);
            Film f = new Film(colonne[1], colonne[2], colonne[3], colonne[4], colonne[5], colonne[6], colonne[7], colonne[8]);
            String film = f.toString();

            prenotazioni.add(colonne[0] + "," + film);
        }

    }


    //METODI
    /**
     * Scrive una prenotazione nel file "prenotazioni.csv"
     *
     *  @param username il tuo username
     *  @param titolo il titolo del film che vuoi vedere
     *  @param data la data in cui lo vuoi vedere
     *
     *  @throws <IOException>
     */
    public void aggiungiPrenotazione(String username, String titolo, String data) throws IOException  {
        String informazioniFilm = proiezioni.cercaProiezioneConData(titolo, data).toString();
        prenotazioni.add(username + "," + informazioniFilm);
        bw.write(username + "," + informazioniFilm);
        bw.newLine();
        bw.close();
    }


    /**
     * Elimina una prenotazione nel file "prenotazioni.csv"
     *
     *  @param username dell'utente che cancella
     *  @param titolo titolo del film da cancellare
     *  @param data data della prenotazione da cancellare
     *
     *  @throws <IOException>
     */
    public void eliminaPrenotazione(String username, String titolo, String data) throws IOException {
        String informazioniFilm = proiezioni.cercaProiezioneConData(titolo, data).toString();
        String prenotazionedaeliminare =username + "," + informazioniFilm;
        for(int i=0; i < prenotazioni.size();i++){
            if(prenotazioni.get(i)==prenotazionedaeliminare){
                prenotazioni.remove(i);
            }
        }
        new FileWriter("data/prenotazioni.csv", false).close(); //elimina i contenuti del file
        for (int i=0; i < prenotazioni.size(); i++) { //riscrive tutta la lista
            bw.write(prenotazioni.get(i));
            bw.newLine();
        }
        bw.close();
    }


    /**
     * Trova le prenotazioni nel file "prenotazioni.csv"
     *
     *  @param u nome dell'utente per vedere le sue prenotazioni
     *
     *  @throws <IOException>
     */
    public void trovaPrenotazione(String u) throws IOException {
        String[] colonne = new String[3];
        String riga;
        boolean trovata=false;

        while ((riga = br.readLine()) != null) {
            colonne = riga.split(",");

            if (u.equals(colonne[1])) {
                System.out.println(colonne);
                trovata=true;
            }
        }
        if (!trovata){
            System.out.println("nessuna prenotazione trovata");
        }

    }


    /**
     * Trova una prenotazione una prenotazione dando una data nel file "prenotazioni.csv"
     *
     *  @param u nome dell'utente per vedere le sue prenotazioni
     *  @param data data della proiezione che hai prenotato
     *
     *  @throws <IOException>
     */
    public boolean trovaPrenotazioneConData(String u, String data)throws IOException{
        String[] colonne = new String[3];
        String riga;

        while ((riga = br.readLine()) != null) {
            colonne = riga.split(",");

            if (u.equals(colonne[1]) && data.equals(colonne[3])) {
            return true;
            }
        }
        return false;
    }


    /**
     * Modifica una prenotazione una prenotazione nel file "prenotazioni.csv"
     *
     *  @param u nome dell'utente per vedere le sue prenotazioni
     *  @param t titolo del film
     *  @param datavecchia è la data da sostituire nella prenotazione
     *  @param datanuova è la data che sostituisce nella prenotazione
     *
     *  @throws <IOException>
     */
    public boolean modificaPrenotazione(String u, String t, String datavecchia, String datanuova)throws IOException, ParseException{
        if(trovaPrenotazioneConData(u, datavecchia)){
            eliminaPrenotazione(u, t, datavecchia);
            aggiungiPrenotazione(u, t, datanuova);
            return true;
        }
        return false;
    }


    /**
     * Restituisce tutte le prenotazioni
     * @return tutte le prenotazioni
     */
    public void visualizzaPrenotazioni(){
        for (int i=0; i<prenotazioni.size(); i++){
            System.out.println(prenotazioni.get(i));
        }
    }
}
