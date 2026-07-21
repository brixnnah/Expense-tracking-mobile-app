package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.adapters.ExpenseAdapter;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Expense;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvExpenses;
    private FloatingActionButton fabAdd;
    private ExpenseAdapter adapter;
    private DatabaseHelper dbHelper;
    private List<Expense> expenseList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DatabaseHelper(this);
        rvExpenses = findViewById(R.id.rv_expenses);
        fabAdd = findViewById(R.id.fab_add);
        
        androidx.appcompat.widget.Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        adapter = new ExpenseAdapter(expenseList, expense -> {
            Intent intent = new Intent(MainActivity.this, EditExpenseActivity.class);
            intent.putExtra("EXPENSE_ID", expense.getId());
            startActivity(intent);
        });
        rvExpenses.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddExpenseActivity.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadExpenses();
    }

    private void loadExpenses() {
        expenseList = dbHelper.getAllExpenses();
        adapter.setExpenses(expenseList);
    }
}
