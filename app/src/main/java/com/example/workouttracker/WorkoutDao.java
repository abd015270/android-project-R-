package com.example.workouttracker;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface WorkoutDao {

    @Insert
    void insertWorkout(Workout workout);

    @Delete
    void deleteWorkout(Workout workout);

    @Query("SELECT * FROM workouts ORDER BY id DESC")
    List<Workout> getAllWorkouts();

    @Query("SELECT * FROM workouts WHERE id = :workoutId LIMIT 1")
    Workout getWorkoutById(int workoutId);

    @Query("SELECT COUNT(*) FROM workouts")
    int getWorkoutCount();
}