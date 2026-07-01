package com.example.workouttracker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WorkoutDetailsActivity extends AppCompatActivity {

    private TextView workoutDetailsTextView;
    private Button deleteWorkoutButton;

    private WorkoutDatabase database;
    private Workout selectedWorkout;

    private int workoutId;
    private String workoutName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_workout_details);

        workoutDetailsTextView = findViewById(R.id.workoutDetailsTextView);
        deleteWorkoutButton = findViewById(R.id.deleteWorkoutButton);

        database = WorkoutDatabase.getInstance(this);

        workoutId = getIntent().getIntExtra("workoutId", -1);
        workoutName = getIntent().getStringExtra("workoutName");

        if (workoutId == -1) {
            Toast.makeText(this, "Workout not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        loadWorkoutDetails();

        deleteWorkoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteWorkout();
            }
        });
    }

    private void loadWorkoutDetails() {
        selectedWorkout = database.workoutDao().getWorkoutById(workoutId);

        if (selectedWorkout == null) {
            Toast.makeText(this, "Workout not found", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        workoutDetailsTextView.setText(selectedWorkout.getFullDetails());
    }

    private void deleteWorkout() {
        if (selectedWorkout != null) {
            database.workoutDao().deleteWorkout(selectedWorkout);

            Toast.makeText(this, "Workout deleted successfully", Toast.LENGTH_SHORT).show();

            finish();
        }
    }
}