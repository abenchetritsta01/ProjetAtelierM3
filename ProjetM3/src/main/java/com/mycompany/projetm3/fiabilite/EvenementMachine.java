/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetm3.fiabilite;

import java.time.LocalDateTime;

// Un événement du carnet de maintenance : un arrêt ou un redémarrage d'une machine.
// Comparable : permet de trier les événements par date avec Collections.sort(...)
public class EvenementMachine implements Comparable<EvenementMachine> {

    private String refMachine;
    private LocalDateTime dateHeure;
    private TypeEvenement type;
    private String refOperateur;
    private String cause;

    public EvenementMachine(String refMachine, LocalDateTime dateHeure,
                            TypeEvenement type, String refOperateur, String cause) {
        this.refMachine = refMachine;
        this.dateHeure = dateHeure;
        this.type = type;
        this.refOperateur = refOperateur;
        this.cause = cause;
    }

    // Tri par date, du plus ancien au plus récent
    @Override
    public int compareTo(EvenementMachine autre) {
        return this.dateHeure.compareTo(autre.dateHeure);
    }

    public String getRefMachine() {
        return refMachine;
    }

    public LocalDateTime getDateHeure() {
        return dateHeure;
    }

    public TypeEvenement getType() {
        return type;
    }

    public String getRefOperateur() {
        return refOperateur;
    }

    public String getCause() {
        return cause;
    }
}
