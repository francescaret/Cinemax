import java.util.Scanner;
import java.io.*;
import java.text.SimpleDateFormat;


public static void main (String[] args) throws IOException, NoSuchAlgorithmException, ParseException {
    boolean uscita = false;
    Ruoli FlagRuoloUtente = null;
    File f = new File("data/utenti.csv");
    FileReader fr = new FileReader(f);
    BufferedReader br = new BufferedReader(fr);
    SimpleDateFormat formatterUtente = new SimpleDateFormat("yyyy-MM-dd");
    SimpleDateFormat formatterProiezioni = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    Prenotazioni prenotazioni = new Prenotazioni();
    Proiezioni proiezioni = new Proiezioni();
    GestorePassword gp = new GestorePassword();
    Scanner sc = new Scanner(System.in);
    String username = null;
    String password = null;
    //azioni utenti non loggati
    do {
        System.out.print("Scegli un'opzione (Inserisci un numero): \n1. Cerca proiezione\n2. Visualizza proiezioni\n3. Registrazione\n4. Login\n");
        int scelta = sc.nextInt();
        //switch case con opzioni
        switch (scelta) {
            case 1:
                System.out.print("Cerca proiezione:");
                sc.nextLine();

                System.out.print("\nInserisci il titolo del film da cercare: \n");
                String titolo = sc.nextLine();
                proiezioni.cercaProiezione(titolo);
                break;
            case 2:
                System.out.print("Visualizza proiezioni:");

                proiezioni.visualizzaProiezioni();
                break;
            case 3:
                System.out.print("Registrazione:");
                sc.nextLine();

                //data
                System.out.print("\nInserisci data di nascita in formato yyyy-MM-dd: \n");
                String data = sc.nextLine();
                //nome
                System.out.print("Inserisci Nome\n");
                String nome = sc.nextLine();
                //cognome
                System.out.print("Inserisci Cognome\n");
                String cognome = sc.nextLine();
                //username
                System.out.print("Inserisci un Username\n");
                username = sc.nextLine();
                //password
                System.out.print("Inserisci password\n");
                password = gp.hashPassword(sc.nextLine());
                //indirizzo
                System.out.print("Inserisci Indirizzo\n");
                String indirizzo = sc.nextLine();

                Utente utente = new Utente(data, nome, cognome, username, password, indirizzo);
                System.out.print("Utente registrato, puoi procedere con il login\n");


            case 4:
                System.out.println("Login");

                sc.nextLine();
                System.out.print("Inserisci un Username\n");
                username = sc.nextLine();
                System.out.print("Inserisci password\n");
                password = gp.hashPassword(sc.nextLine());

                String delim = ",";
                String[] informazioniutente = new String[7];
                String riga;
                while ((riga = br.readLine()) != null) {
                    informazioniutente = riga.split(delim);

                    if (username.equals(informazioniutente[2]) && password.equals(informazioniutente[3])) {
                        FlagRuoloUtente = Ruoli.valueOf(informazioniutente[6]);
                        System.out.println("Login eseguito con successo");
                    }
                }
                if (FlagRuoloUtente == null) System.out.println("\nL'utente non esiste o i dati sono incorretti");

                break;
            default:
                System.out.print("Inserire un numero da 1 a 4 in base all'opzione desiderata");
        }
    } while(FlagRuoloUtente == null);

    switch(FlagRuoloUtente) {
        case CLIENTE:
            System.out.println("Benvenuto " + username);
            do {
                System.out.println("\nScegli un'opzione (Inserisci un numero): \n1. Visualizza prenotazioni\n2. Crea prenotazione\n3. Elimina prenotazione\n4. Modifica prenotazione\n5. Esci");
                int scelta = sc.nextInt();
                switch (scelta) {
                    case 1:

                        prenotazioni.trovaPrenotazione(username);
                        break;
                    case 2:
                        sc.nextLine();
                        System.out.print("Inserisci il nome del film da prenotare\n");
                        String filmPrenotato = sc.nextLine();
                        System.out.print("Inserisci la data del film da prenotare\n");
                        String dataFilmPrenotato = sc.nextLine();
                        if (proiezioni.cercaProiezioneConData(filmPrenotato, dataFilmPrenotato) != null) {
                            prenotazioni.aggiungiPrenotazione(username, filmPrenotato, dataFilmPrenotato);
                            System.out.println("Prenotazione effettuata con successo!");
                        } else {
                            System.out.println("Proiezione non disponibile");
                        }
                        break;
                    case 3:
                        sc.nextLine();
                        System.out.print("Inserisci il nome del film da eliminare\n");
                        String filmDaEliminare = sc.nextLine();
                        System.out.print("Inserisci la data del film da eliminare\n");
                        String dataFilmDaEliminare = sc.nextLine();
                        if (proiezioni.cercaProiezioneConData(filmDaEliminare, dataFilmDaEliminare) != null) {
                            prenotazioni.eliminaPrenotazione(username, filmDaEliminare, dataFilmDaEliminare);
                            System.out.println("Prenotazione eliminata con successo!");
                        } else {
                            System.out.println("Prenotazione non trovata");
                        }
                        break;
                    case 4:
                        sc.nextLine();
                        System.out.print("Inserisci il titolo del film");
                        String filmDaModificare = sc.nextLine();
                        System.out.print("Inserisci la data attuale");
                        String dataDaModificare = sc.nextLine();

                        System.out.print("Inserisci la nuova data");
                        String dataModificata = sc.nextLine();
                        if (prenotazioni.modificaPrenotazione(username, filmDaModificare, dataDaModificare, dataModificata)) {
                            System.out.println("Prenotazione modificata con successo");
                        } else { System.out.println("Errore: Prenotazione non è stata modificata"); }
                        break;
                    case 5:
                        uscita=true;
                        break;
                    default:
                        System.out.println("Scelta non valida");
                }
            } while (!uscita);
            //visualizza prenotazioni

            //crea prenotazione
            //elimina prenotazione
            //modifica prenotazione (forse)
            //uscita
            break;

        case PROIEZIONISTA:
            //code
            System.out.println("Benvenuto " + username);
            do {
                System.out.println("\nScegli un'opzione (Inserisci un numero): \n1. Modifica proiezione\n2. Crea proiezione\n3. Elimina proiezione\n4. Esci");
                int scelta = sc.nextInt();
                switch (scelta) {
                    case 1:
                        //modifica proiezione (prezzo o data-ora)
                        sc.nextLine();
                        System.out.println("Inserisci il titolo da modificare");
                        String titoloDaModificare = sc.nextLine();
                        System.out.println("Inserisci la data della proiezione da modificare");
                        String dataDaModificare = sc.nextLine();

                        System.out.println("Selezionare la tipologia di modifica (Inserisci un numero): \n1. Modifica prezzo\n2. Modifica data");
                        int selezioneModifica = sc.nextInt();
                        if (selezioneModifica == 1) {
                            System.out.print("Inserisci il nuovo prezzo");
                            Double nuovoPrezzo = sc.nextDouble();
                            proiezioni.modificaPrezzo_biglietto(titoloDaModificare, dataDaModificare, nuovoPrezzo);

                        } else if (selezioneModifica == 2) {
                            System.out.print("Inserisci la nuova data");
                            String nuovaData = sc.nextLine();
                            proiezioni.modificaDataOra(titoloDaModificare, dataDaModificare, nuovaData);

                        } else { System.out.print("Selezione non valida\n"); };

                        break;
                    case 2:
                        //crea proiezione (da zero o da database)
                        System.out.println("Selezionare il metodo di creazione (Inserisci un numero): \n1. Crea proiezione da zero\n2. Crea proiezione da database");
                        int selezioneAggiunta = sc.nextInt();
                        if (selezioneAggiunta == 1) {
                            //data, titolo, genere, regista, anno, durata, etaminima, prezzo
                            System.out.print("Inserisci la data in formato 'yyyy-MM-dd HH:mm:ss' ");
                            String data = sc.nextLine();
                            System.out.print("Inserisci il titolo");
                            String titolo = sc.nextLine();
                            System.out.print("Inserisci il genere (Action, Adventure, Animation, Biography, Crime, Drama, FilmNoir, Horror)");
                            String genere = sc.nextLine();
                            System.out.print("Inserisci il regista");
                            String regista = sc.nextLine();
                            System.out.print("Inserisci l'anno");
                            String anno = sc.nextLine();
                            System.out.print("Inserisci la durata");
                            String durata = sc.nextLine();
                            System.out.print("Inserisci l'età minima");
                            String etaminima = sc.nextLine();
                            System.out.print("Inserisci il prezzo del biglietto");
                            String prezzo = sc.nextLine();

                            proiezioni.aggiungiProiezioneCustom(data, titolo, genere, regista, anno, durata, etaminima, prezzo);
                        } else if (selezioneAggiunta == 2) {
                            System.out.print("Inserisci il titolo");
                            String titolo = sc.nextLine();
                            System.out.print("Inserisci la data");
                            String dataString = sc.nextLine();
                            Date data = formatterProiezioni.parse(dataString);
                            proiezioni.aggiungiProiezione(data, titolo);

                        } else { System.out.print("Selezione non valida\n"); };
                        break;
                    case 3:
                        //elimina proiezione
                        sc.nextLine();
                        System.out.print("Inserisci il titolo della proiezione da eliminare");
                        String titoloDaEliminare = sc.nextLine();
                        System.out.print("Inserisci la data della proiezione da eliminare");
                        String dataDaEliminare = sc.nextLine();

                        proiezioni.eliminaProiezione(titoloDaEliminare, dataDaEliminare);
                        break;
                    case 4:
                        uscita=true;
                        break;
                    default:
                        System.out.println("Scelta non valida");
                }
            } while (!uscita);
            break;
        case BIGLIETTAIO:
            //code
            System.out.println("Benvenuto " + username);
            do {
                System.out.println("\nScegli un'opzione (Inserisci un numero): \n1. Cerca prenotazioni\n2. Visualizza prenotazioni\n3. Esci");
                int scelta = sc.nextInt();
                switch (scelta) {
                    case 1:
                        //cerca
                        System.out.print("Inserisci l'username per cercare le prenotazioni");
                        String usernameCercato = sc.nextLine();

                        prenotazioni.trovaPrenotazione(usernameCercato);
                        break;
                    case 2:
                        //visualizza (tutte le prenotazioni)


                        prenotazioni.visualizzaPrenotazioni();
                        break;
                    case 3:
                        uscita=true;
                        break;
                    default:
                        System.out.println("Scelta non valida");
                }
            } while (!uscita);
            break;
    }
        System.out.println("Grazie per aver utilizzato il sistema CINEMAX.");


        //cercaproiezione -> inserisci titolo
        //visualizzaproiezioni
        //registrazione -> inserisci tutto tranne ruolo -> controllo nome non duplicato
        //login -> inserisci username -> inserisci password
            //password -> cifrata -> confronta
        //ricava ruolo utente da username
            //switch case in base al ruolo
                //CLIENTE
                    //switch case con opzioni
                        //visualizza prenotazioni
                        //crea prenotazione
                        //elimina prenotazione
                        //modifica prenotazione
                //BIGLIETTAIO
                    //switch case con opzioni
                        //cerca prenotazione (da fare con id)
                        //visualizza prenotazioni (di tutti)
                        //uscita
                //PROIEZIONISTA
                    //switch case con opzioni
                        //modifica proiezione
                        //crea proiezione
                        //elimina proiezione
                        //uscita

}