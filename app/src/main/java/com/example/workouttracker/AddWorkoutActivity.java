package com.example.workouttracker;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddWorkoutActivity extends AppCompatActivity {

    private EditText workoutNameEditText;
    private EditText setsEditText;
    private EditText repsEditText;
    private EditText weightEditText;
    private Spinner workoutTypeSpinner;
    private CheckBox completedCheckBox;
    private Button saveWorkoutButton;

    private WorkoutDatabase database;
    private WorkoutValidator validator;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_workout);

        workoutNameEditText = findViewById(R.id.workoutNameEditText);
        setsEditText = findViewById(R.id.setsEditText);
        repsEditText = findViewById(R.id.repsEditText);
        weightEditText = findViewById(R.id.weightEditText);
        workoutTypeSpinner = findViewById(R.id.workoutTypeSpinner);
        completedCheckBox = findViewById(R.id.completedCheckBox);
        saveWorkoutButton = findViewById(R.id.saveWorkoutButton);

        database = WorkoutDatabase.getInstance(this);
        validator = new WorkoutValidator();

        setupSpinner();

        saveWorkoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveWorkout();
            }
        });
    }

    private void setupSpinner() {
        String[] workoutTypes = {
                "Chest",
                "Back",
                "Legs",
                "Arms",
                "Shoulders",
                "Cardio",
                "Abs"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                workoutTypes
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        workoutTypeSpinner.setAdapter(adapter);
    }

    private void saveWorkout() {
        String name = workoutNameEditText.getText().toString().trim();
        String type = workoutTypeSpinner.getSelectedItem().toString();
        String setsText = setsEditText.getText().toString().trim();
        String repsText = repsEditText.getText().toString().trim();
        String weightText = weightEditText.getText().toString().trim();
        boolean completed = completedCheckBox.isChecked();

        if (setsText.isEmpty() || repsText.isEmpty() || weightText.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        int sets;
        int reps;
        double weight;

        try {
            sets = Integer.parseInt(setsText);
            reps = Integer.parseInt(repsText);
            weight = Double.parseDouble(weightText);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        String validationResult = validator.validateWorkout(name, sets, reps, weight);

        if (!validationResult.equals("OK")) {
            Toast.makeText(this, validationResult, Toast.LENGTH_SHORT).show();
            return;
        }

        Workout workout = new Workout(name, type, sets, reps, weight, completed);

        database.workoutDao().insertWorkout(workout);

        Toast.makeText(this, "Workout saved successfully", Toast.LENGTH_SHORT).show();

        finish();
    }
}