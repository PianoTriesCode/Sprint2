package com.example.listycity;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    // Defined variables at the top for easier access
    private ArrayAdapter<String> cityAdapter;
    private ArrayList<String> cityDataList;
    
    private LinearLayout entryLayout;
    private EditText cityInput;
    
    // Tracks which item is clicked
    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize the List and Adapter
        setupListView();

        // 2. Initialize the Buttons and attach Listeners
        setupButtons();
    }

    // Method to handle List View setup
    private void setupListView() {
        ListView cityListView = findViewById(R.id.city_list);
        
        cityDataList = new ArrayList<>();
        Collections.addAll(cityDataList, "Edmonton", "Vancouver", "Montréal", "Calgary", "Toronto");

        cityAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, cityDataList);
        cityListView.setAdapter(cityAdapter);

        // Standard OnItemClickListener implementation
        cityListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedPosition = position;
            }
        });
    }

    // Method to handle Button setup
    private void setupButtons() {
        Button btnAdd = findViewById(R.id.add_city_button);
        Button btnDelete = findViewById(R.id.delete_city_button);
        Button btnConfirm = findViewById(R.id.confirm_button);
        
        entryLayout = findViewById(R.id.add_city_layout);
        cityInput = findViewById(R.id.add_city_edit_text);

        // --- LISTENER 1: OPEN MENU ---
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                entryLayout.setVisibility(View.VISIBLE);
            }
        });

        // --- LISTENER 2: CONFIRM ADDITION ---
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addCityLogic();
            }
        });

        // --- LISTENER 3: DELETE ITEM ---
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                deleteCityLogic();
            }
        });
    }

    // Separated logic for adding a city
    private void addCityLogic() {
        String text = cityInput.getText().toString();

        // Check if text is not empty
        if (!TextUtils.isEmpty(text)) {
            cityDataList.add(text);
            cityAdapter.notifyDataSetChanged();
            
            // Clean up UI
            cityInput.setText("");
            entryLayout.setVisibility(View.GONE);
        }
    }

    // Separated logic for deleting a city
    private void deleteCityLogic() {
        // Check if a valid position is selected
        if (selectedPosition >= 0 && selectedPosition < cityDataList.size()) {
            cityDataList.remove(selectedPosition);
            cityAdapter.notifyDataSetChanged();
            
            // Reset the selection tracker
            selectedPosition = -1;
        }
    }
}