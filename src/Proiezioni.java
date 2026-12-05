import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.*;
import java.text.SimpleDateFormat;
import java.io.*;
import java.lang.*;

/**
 * Un oggetto della classe <code>Proiezieni</code> rappresenta
 * La lista di film attualmente in proiezione del cinema
 *
 * @author
 */

public class Proiezioni {
    //CAMPI
    private LinkedList<Film> proiezioni;
    private SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    File proiezioniAttuali = new File("data/proiezioniAttuali.csv");
    FileWriter fw;

    {
        try {
            fw = new FileWriter(proiezioniAttuali);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    BufferedWriter bw = new BufferedWriter(fw);

    FileReader fr;

    {
        try {
            fr = new FileReader(proiezioniAttuali);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    BufferedReader br = new BufferedReader(fr);

    //COSTRUTTORI
    public Proiezioni() throws IOException, ParseException, FileNotFoundException {
        proiezioni = new LinkedList<Film>();


        //legge il file proiezioniAttuali.csv, crea un oggetto Film per ogni riga e lo aggiunge alla lista di Film nella classe proiezioni
        String[] colonne = new String[8];
        String riga;
        while ((riga = br.readLine()) != null) {
            String delim = ",";
            colonne = riga.split(delim);
            Film f = new Film(colonne[0], colonne[1], colonne[2], colonne[3], colonne[4], colonne[5], colonne[6], colonne[7]);
            proiezioni.add(f);
        }

    }
    //METODI
    public void aggiungiProiezione(Date data, String titolo) throws IOException, ParseException {
        Film f = new Film(titolo);
        f.setData_ora(data);
        proiezioni.add(f);
        bw.write(f.toString());
        bw.newLine();
        bw.close();
    }

    public void aggiungiProiezioneCustom(String data, String titolo, String genere, String regista, String anno, String durata, String eta_minima, String prezzo_biglietto) throws IOException, ParseException {
        Film f = new Film(data, titolo, genere, regista, anno, durata, eta_minima, prezzo_biglietto);
        proiezioni.add(f);
        bw.write(f.toString());
        bw.newLine();
        bw.close();
    }

    public void eliminaProiezione(String t, String data) throws IOException {
        for (int i=0; i<proiezioni.size(); i++){
            if (t.equals(proiezioni.get(i).getTitolo()) && data.equals(proiezioni.get(i).getData_ora().toString())){
                proiezioni.remove(i);
            }
            else {
                System.out.print("Film non trovato");
            };
        }
        new FileWriter("data/proiezioniattuali.csv", false).close(); //elimina i contenuti del file
        for (int i=0; i < proiezioni.size(); i++) { //riscrive tutta la lista
            bw.write(proiezioni.get(i).toString());
            bw.newLine();
        }
        bw.close();
    }

    public void modificaDataOra(String t, String dataVecchia, String dataNuova) throws FileNotFoundException, ParseException, IOException {
            if (cercaProiezioneConData(t, dataVecchia) != null) {
                Film filmModificato = cercaProiezione(t);

                eliminaProiezione(t, dataVecchia);

                aggiungiProiezioneCustom(dataNuova, filmModificato.getTitolo(), filmModificato.getGenere().toString(), filmModificato.getRegista(), String.valueOf(filmModificato.getAnno()), String.valueOf(filmModificato.getDurata_minuti()), String.valueOf(filmModificato.getEta_minima()), String.valueOf(filmModificato.getPrezzo_biglietto()));

            }
    }

    public void modificaPrezzo_biglietto(String t, String data, double pb) throws FileNotFoundException, IOException, ParseException {
            if (cercaProiezioneConData(t, data) != null) {
                Film filmModificato = cercaProiezione(t);

                eliminaProiezione(t, data);

                aggiungiProiezioneCustom(data, filmModificato.getTitolo(), filmModificato.getGenere().toString(), filmModificato.getRegista(), String.valueOf(filmModificato.getAnno()), String.valueOf(filmModificato.getDurata_minuti()), String.valueOf(filmModificato.getEta_minima()), String.valueOf(pb));

            }
    }
    public void visualizzaProiezioni() throws FileNotFoundException {
        for(int i=0; i<proiezioni.size();i++) {
            System.out.print(proiezioni.get(i));
        }
    }
    public Film cercaProiezione(String t) throws FileNotFoundException {
        for (int i = 0; i < proiezioni.size(); i++) {
            if (t.equals(proiezioni.get(i).getTitolo())) {
                return proiezioni.get(i);

            }
        }
        return null;
    }
    public Film cercaProiezioneConData(String t, String data) {
        for (int i = 0; i < proiezioni.size(); i++) {
            if (t.equals(proiezioni.get(i).getTitolo()) && data.equals(proiezioni.get(i).getData_ora().toString())) {
                return proiezioni.get(i);

            }
        }
        return null;
    }

}