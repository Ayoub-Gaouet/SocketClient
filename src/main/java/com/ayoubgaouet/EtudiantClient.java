package com.ayoubgaouet;

import javax.swing.*;
import java.io.*;
import java.net.*;
import java.util.*;

public class EtudiantClient {

    public static void main(String[] args) {
        Socket socket = null;
        BufferedReader br = null;
        PrintWriter pw = null;
        Scanner sc = null;
        try {
            // Connexion au serveur
            socket = new Socket("127.0.0.1", 9001);
            System.out.println("Connexion au serveur établie");

            // Initialiser les flux d'entrée/sortie
            br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            pw = new PrintWriter(socket.getOutputStream(), true);
            sc = new Scanner(System.in);

            // Réception du message de demande d'ID
            String demande = br.readLine();
            System.out.println(demande);

            // Envoi de l'ID
            String id = sc.nextLine();
            pw.println(id);

            // Réception et traitement des 20 questions
            for (int i = 0; i < 20; i++) {
                // Recevoir la question
                String question = br.readLine();
                String reponseA = br.readLine();
                String reponseB = br.readLine();
                String reponseC = br.readLine();

                // Afficher la question et les réponses
                System.out.println("\nQuestion " + (i + 1) + ":");
                System.out.println(question);
                System.out.println("A) " + reponseA);
                System.out.println("B) " + reponseB);
                System.out.println("C) " + reponseC);
                System.out.print("Répondre par a, b ou c : ");

                // Lire la réponse
                String reponse = sc.nextLine().toLowerCase();

                // Envoyer la réponse
                pw.println(reponse);
            }

            // Recevoir le résultat final
            String resultat = br.readLine();

            // Afficher le résultat dans une boîte de dialogue
            JOptionPane.showMessageDialog(null, resultat);

        } catch (SocketException e) {
            System.err.println("Erreur de connexion : " + e.getMessage());
            e.printStackTrace();
        } catch (IOException e) {
            System.err.println("Erreur d'entrée/sortie : " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Fermer les ressources
            try {
                if (sc != null) sc.close();
                if (pw != null) pw.close();
                if (br != null) br.close();
                if (socket != null) socket.close();
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture des ressources : " + e.getMessage());
            }
        }
    }
}

