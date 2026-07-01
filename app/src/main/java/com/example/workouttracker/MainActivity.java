package com.example.workouttracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView totalWorkoutsTextView;
    private Button addWorkoutButton;
    private ListView workoutListView;

    private WorkoutDatabase database;

    private List<Workout> workoutList;
    private ArrayList<String> workoutNames;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        totalWorkoutsTextView = findViewById(R.id.totalWorkoutsTextView);
        addWorkoutButton = findViewById(R.id.addWorkoutButton);
        workoutListView = findViewById(R.id.workoutListView);

        database = WorkoutDatabase.getInstance(this);

        workoutNames = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                workoutNames
        );

        workoutListView.setAdapter(adapter);

        addWorkoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, AddWorkoutActivity.class);
                startActivity(intent);
            }
        });

        workoutListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                Workout selectedWorkout = workoutList.get(position);

                Intent intent = new Intent(MainActivity.this, WorkoutDetailsActivity.class);

                intent.putExtra("workoutId", selectedWorkout.id);
                intent.putExtra("workoutName", selectedWorkout.name);

                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadWorkouts();
    }

    private void loadWorkouts() {
        workoutList = database.workoutDao().getAllWorkouts();

        workoutNames.clear();

        for (Workout workout : workoutList) {
            workoutNames.add(workout.getWorkoutSummary());
        }

        adapter.notifyDataSetChanged();

        int count = database.workoutDao().getWorkoutCount();
        totalWorkoutsTextView.setText("Total Workouts: " + count);

        if (workoutList.isEmpty()) {
            Toast.makeText(this, "No workouts yet", Toast.LENGTH_SHORT).show();
        }
    }
}