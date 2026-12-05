import java.io.*;
import java.text.ParseException;
import java.util.Date;
import java.util.LinkedList;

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
    public void aggiungiPrenotazione(String username, String titolo, String data) throws IOException, ParseException {
        String informazioniFilm = proiezioni.cercaProiezioneConData(titolo, data).toString();
        prenotazioni.add(username + "," + informazioniFilm);
        bw.write(username + "," + informazioniFilm);
        bw.newLine();
        bw.close();
    }

    public void eliminaPrenotazione(String username, String titolo, String data) throws IOException, ParseException{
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
    public boolean modificaPrenotazione(String u, String t, String datavecchia, String datanuova)throws IOException, ParseException{
        if(trovaPrenotazioneConData(u, datavecchia)){
            eliminaPrenotazione(u, t, datavecchia);
            aggiungiPrenotazione(u, t, datanuova);
            return true;
        }
        return false;
    }
    public void visualizzaPrenotazioni(){
        for (int i=0; i<prenotazioni.size(); i++){
            System.out.println(prenotazioni.get(i));
        }
    }
}
