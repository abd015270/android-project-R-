package com.example.workouttracker;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "workouts")
public class Workout {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public String type;
    public int sets;
    public int reps;
    public double weight;
    public boolean completed;

    public Workout(String name, String type, int sets, int reps, double weight, boolean completed) {
        this.name = name;
        this.type = type;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.completed = completed;
    }

    public String getWorkoutSummary() {
        return name + " - " + type;
    }

    public String getFullDetails() {
        String status = completed ? "Completed" : "Not Completed";

        return "Name: " + name +
                "\nType: " + type +
                "\nSets: " + sets +
                "\nReps: " + reps +
                "\nWeight: " + weight + " kg" +
                "\nStatus: " + status;
    }
}