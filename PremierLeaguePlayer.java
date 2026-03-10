/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.FootballSystem;

/**
 *
 * @author Dipu
 */
class PremierLeaguePlayer extends FootballPlayer{
    private int matchesPlayed;
    private String league = "Premier League";

    public PremierLeaguePlayer(String name, int goals, double salary, int matchesPlayed) {
        super(name, goals, salary);
        this.matchesPlayed = matchesPlayed;
    }

    @Override
    public double calculateGoalRate() {
        return (double) getGoals() / matchesPlayed;
    }

    public void displayDetails() {
        System.out.println("Player: " + getName());
        System.out.println("League: " + league);
        System.out.println("Goals: " + getGoals());
        System.out.printf("Goal Rate: %.2f\n", calculateGoalRate());
        System.out.println("-----------------------");
    }
}