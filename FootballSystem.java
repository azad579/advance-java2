/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.FootballSystem;

/**
 *
 * @author Dipu
 */
public class FootballSystem {

    public static void main(String[] args) {
        LaLigaPlayer messi = new LaLigaPlayer("Messi", 800, 5000000, 900);
        PremierLeaguePlayer ronaldo = new PremierLeaguePlayer("Ronaldo", 850, 4500000, 1100);
        messi.displayDetails();
        ronaldo.displayDetails();
    }
}
