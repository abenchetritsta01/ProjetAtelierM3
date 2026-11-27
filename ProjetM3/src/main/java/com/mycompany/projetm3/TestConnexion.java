/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.mycompany.projetm3;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class TestConnexion {

    public static void main(String[] args) {

        try (Connection connexion = ConnectionPool.getConnection();
             Statement requete = connexion.createStatement();
             ResultSet resultat = requete.executeQuery("SELECT 1")) {

            if (resultat.next()) {
                System.out.println("Connexion MySQL réussie !");
                System.out.println("Résultat : " + resultat.getInt(1));
            }

        } catch (Exception e) {
            System.err.println("Erreur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}

