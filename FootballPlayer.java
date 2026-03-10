/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.FootballSystem;

/**
 *
 * @author Dipu
 */
abstract class FootballPlayer {
    private String name;
    private int goals;
    private double monthlySalary; // Confidential

    public FootballPlayer(String name, int goals, double monthlySalary) {
        this.name = name;
        this.goals = goals;
        this.monthlySalary = monthlySalary;
    }

    // Abstract method to be implemented by subclasses
    public abstract double calculateGoalRate();

    // Getters for public info
    public String getName() { return name; }
    public int getGoals() { return goals; }
    
    // Note: No public getter for monthlySalary to keep it confidential
}

