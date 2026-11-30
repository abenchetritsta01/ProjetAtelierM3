/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetm3.fiabilité;

// Le résultat du calcul pour une machine
public class ResultatFiabilite {

    private String refMachine;
    private long minutesArret;     // temps d'arrêt, en minutes d'ouverture
    private double fiabilite;      // entre 0 et 1 (1 = 100 %)

    public ResultatFiabilite(String refMachine, long minutesArret, double fiabilite) {
        this.refMachine = refMachine;
        this.minutesArret = minutesArret;
        this.fiabilite = fiabilite;
    }

    public String getRefMachine() {
        return refMachine;
    }

    public long getMinutesArret() {
        return minutesArret;
    }

    public double getFiabilite() {
        return fiabilite;
    }
}