package com.example.micro;

import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Calendar;
public class MainActivity extends AppCompatActivity {

    private EditText editTextTask, editTextSubtask;
    private Spinner spinnerPriority;
    private TextView textViewDate;
    private LinearLayout taskListLayout;
    private Button buttonPickDate, buttonAddTask, buttonAddSubtask;

    private String selectedDate = "No date selected";
    private ArrayList<String> subtasks = new ArrayList<>();

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextTask = findViewById(R.id.editTextTask);
        editTextSubtask = findViewById(R.id.editTextSubTask);
        spinnerPriority = findViewById(R.id.spinnerPriority);
        textViewDate = findViewById(R.id.textViewDate);
        taskListLayout = findViewById(R.id.taskListLayout);
        buttonPickDate = findViewById(R.id.buttonPickDate);
        buttonAddTask = findViewById(R.id.buttonAddTask);
        buttonAddSubtask = findViewById(R.id.buttonAddSubtask);

        buttonPickDate.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            new DatePickerDialog(MainActivity.this,
                    (view, year, month, dayOfMonth) -> {
                        selectedDate = dayOfMonth + "/" + (month + 1) + "/" + year;
                        textViewDate.setText("Due: " + selectedDate);
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)).show();
        });

        buttonAddSubtask.setOnClickListener(v -> {
            String sub = editTextSubtask.getText().toString().trim();
            if (!sub.isEmpty()) {
                subtasks.add(sub);
                Toast.makeText(this, "Subtask added", Toast.LENGTH_SHORT).show();
                editTextSubtask.setText("");
            }
        });

        buttonAddTask.setOnClickListener(v -> {
            String taskTitle = editTextTask.getText().toString().trim();
            String priority = spinnerPriority.getSelectedItem().toString();

            if (!taskTitle.isEmpty()) {
                addTaskToLayout(taskTitle, priority, selectedDate, new ArrayList<>(subtasks));
                editTextTask.setText("");
                textViewDate.setText("No date selected");
                selectedDate = "No date selected";
                subtasks.clear();
            }
        });
    }

    private void addTaskToLayout(String title, String priority, String dueDate, ArrayList<String> subtasks) {
        LinearLayout taskLayout = new LinearLayout(this);
        taskLayout.setOrientation(LinearLayout.VERTICAL);
        taskLayout.setPadding(16, 16, 16, 16);
        taskLayout.setBackgroundColor(Color.parseColor("#EEEEEE"));
        taskLayout.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT));
        taskLayout.setElevation(4);
        TextView taskTitle = new TextView(this);
        taskTitle.setText("• " + title + " (" + priority + ") - Due: " + dueDate);
        taskTitle.setTextSize(16);
        taskTitle.setTypeface(null, Typeface.BOLD);
        taskLayout.addView(taskTitle);

        // Subtasks as CheckBoxes
        for (String sub : subtasks) {
            CheckBox cb = new CheckBox(this);
            cb.setText("- " + sub);
            taskLayout.addView(cb);
        }

        Button deleteButton = new Button(this);
        deleteButton.setText("Delete");
        deleteButton.setOnClickListener(v -> taskListLayout.removeView(taskLayout));
        taskLayout.addView(deleteButton);
        // Add to the task list
        taskListLayout.addView(taskLayout);
    }
}

