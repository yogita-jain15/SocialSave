package com.example.socialsave;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.example.socialsave.database.CategoryDbHelper;
import com.example.socialsave.database.CategoryContract;

public class AddCategoryActivity extends AppCompatActivity {

    private EditText etCategoryName;
    private Button btnSaveCategory;
    private CategoryDbHelper dbHelper;  // Database helper instance

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_category);

        // Initialize views
        etCategoryName = findViewById(R.id.etCategoryName);
        btnSaveCategory = findViewById(R.id.btnSaveCategory);

        // Initialize database helper
        dbHelper = new CategoryDbHelper(this);

        // Set click listener to save category
        btnSaveCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String categoryName = etCategoryName.getText().toString().trim();

                if (categoryName.isEmpty()) {
                    Toast.makeText(AddCategoryActivity.this, "Please enter a category name", Toast.LENGTH_SHORT).show();
                } else {
                    addCategoryToDatabase(categoryName);
                    returnToHomePage(categoryName);  // Send the new category name back to the homepage
                }
            }
        });
    }

    // Method to insert category into the database
    private void addCategoryToDatabase(String categoryName) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        // Check if category already exists
        String query = "SELECT * FROM " + CategoryContract.CategoryEntry.TABLE_NAME +
                " WHERE " + CategoryContract.CategoryEntry.COLUMN_NAME + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{categoryName});

        if (cursor.getCount() > 0) {
            // Category already exists
            Toast.makeText(this, "Category already exists", Toast.LENGTH_SHORT).show();
            cursor.close();
        } else {
            // Insert new category
            ContentValues values = new ContentValues();
            values.put(CategoryContract.CategoryEntry.COLUMN_NAME, categoryName);

            long newRowId = db.insert(CategoryContract.CategoryEntry.TABLE_NAME, null, values);

            if (newRowId != -1) {
                // If insertion was successful, send the result back
                Toast.makeText(this, "Category Added: " + categoryName, Toast.LENGTH_SHORT).show();
                returnToHomePage(categoryName);  // Send the new category name back to the homepage
            } else {
                Toast.makeText(this, "Error adding category", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Method to send data back to the homepage
    private void returnToHomePage(String categoryName) {
        Intent resultIntent = new Intent();
        resultIntent.putExtra("category_name", categoryName);
        setResult(RESULT_OK, resultIntent);
        finish();
    }
}
