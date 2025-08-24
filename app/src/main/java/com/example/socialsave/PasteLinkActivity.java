package com.example.socialsave;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.example.socialsave.database.CategoryDbHelper;
import com.example.socialsave.database.CategoryContract;
import com.example.socialsave.database.LinkDbHelper;

import androidx.appcompat.app.AppCompatActivity;

public class PasteLinkActivity extends AppCompatActivity {

    private TextView tvCategoryName;
    private EditText etLinkInput, etNoteInput;
    private Button btnSaveLink, btnViewLinks;
    private LinkDbHelper linkDbHelper;  // Database helper instance

    private String categoryName;  // Store category name passed from intent

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paste_link);

        // Initialize database helper
        linkDbHelper = new LinkDbHelper(this);

        // Find Views
        tvCategoryName = findViewById(R.id.tvCategoryName);
        etLinkInput = findViewById(R.id.etLinkInput);
        etNoteInput = findViewById(R.id.etNoteInput);
        btnSaveLink = findViewById(R.id.btnSaveLink);
        btnViewLinks = findViewById(R.id.btnViewLinks);

        // Get category name passed from previous activity
        categoryName = getIntent().getStringExtra("category");

        // Set the category name in the TextView
        if (categoryName != null) {
            tvCategoryName.setText(categoryName);
        }
        // Save the link and note
        btnSaveLink.setOnClickListener(v -> {
            String link = etLinkInput.getText().toString().trim();
            String note = etNoteInput.getText().toString().trim();

            if (link.isEmpty() || note.isEmpty()) {
                Toast.makeText(this, "Please enter both link and note", Toast.LENGTH_SHORT).show();
            } else {
                saveLinkToDatabase(link, note, categoryName);
                finish();  // Close the activity after saving
            }
        });

        btnViewLinks.setOnClickListener(v -> {
            // Launch ViewLinksFragment to show saved links for the current category
            ViewLinksFragment viewLinksFragment = new ViewLinksFragment();
            Bundle bundle = new Bundle();
            bundle.putString("category_name", categoryName); // Pass category name to the fragment
            viewLinksFragment.setArguments(bundle);

            // Open ViewLinksFragment in a new transaction
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, viewLinksFragment) // Replace with the container holding fragments
                    .addToBackStack(null)
                    .commit();
        });
    }

    // Method to insert link into the database
    private void saveLinkToDatabase(String link, String note, String category) {
        SQLiteDatabase db = linkDbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("category_name", category);
        values.put("link", link);
        values.put("note", note);

        long newRowId = db.insert("links", null, values);

        if (newRowId != -1) {
            Toast.makeText(this, "Link Saved in " + category, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to save link", Toast.LENGTH_SHORT).show();
        }
    }
}