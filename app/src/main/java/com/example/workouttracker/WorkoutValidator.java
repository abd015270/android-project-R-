package com.example.workouttracker;

public class WorkoutValidator {

    public WorkoutValidator() {
    }

    public boolean isNameValid(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public boolean isNumberPositive(int number) {
        return number > 0;
    }

    public boolean isWeightValid(double weight) {
        return weight >= 0;
    }

    public String validateWorkout(String name, int sets, int reps, double weight) {
        if (!isNameValid(name)) {
            return "Please enter workout name";
        }

        if (!isNumberPositive(sets)) {
            return "Sets must be greater than 0";
        }

        if (!isNumberPositive(reps)) {
            return "Reps must be greater than 0";
        }

        if (!isWeightValid(weight)) {
            return "Weight cannot be negative";
        }

        return "OK";
    }
}