package com.example.socialsave;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import android.content.Intent;
import androidx.annotation.Nullable;
import com.example.socialsave.database.CategoryDbHelper;
import com.example.socialsave.database.CategoryContract;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Toast;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView rvCategories;
    private Button btnAddCategory;
    private CategoryAdapter categoryAdapter;
    private List<String> categoryList;

    private static final int ADD_CATEGORY_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // 1. Initialize RecyclerView and Button
        rvCategories = findViewById(R.id.rvCategories);
        btnAddCategory = findViewById(R.id.btnAddCategory);

        // 2. Initialize the category list
        categoryList = new ArrayList<>();

        // 3. Initialize the adapter and set it to RecyclerView
        categoryAdapter = new CategoryAdapter(categoryList, this);
        rvCategories.setLayoutManager(new LinearLayoutManager(this));
        rvCategories.setAdapter(categoryAdapter);

        // 4. Load categories from the database
        loadCategoriesFromDatabase();

        // 5. Add new categories when the button is clicked
        btnAddCategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, AddCategoryActivity.class);
                startActivityForResult(intent, ADD_CATEGORY_REQUEST);
            }
        });
    }

    // 6. Handle result returned from AddCategoryActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == ADD_CATEGORY_REQUEST && resultCode == RESULT_OK) {
            // Get the new category name from the result
            String newCategory = data.getStringExtra("category_name");

            // Avoid adding duplicates to the list
            if (!categoryList.contains(newCategory)) {
                categoryList.add(newCategory);
                categoryAdapter.notifyDataSetChanged();
            } else {
                Toast.makeText(this, "Category already added", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // 7. Method to load categories from the database
    private void loadCategoriesFromDatabase() {
        categoryList.clear();
        SQLiteDatabase db = new CategoryDbHelper(this).getReadableDatabase();

        Cursor cursor = db.query(
                CategoryContract.CategoryEntry.TABLE_NAME,
                null, null, null, null, null, null
        );
        if (cursor == null || cursor.getCount() == 0) {
            Toast.makeText(this, "No categories found", Toast.LENGTH_SHORT).show();
            return;
        }

        while (cursor.moveToNext()) {
            try {
                // Use getColumnIndexOrThrow to catch missing columns
                int columnIndex = cursor.getColumnIndexOrThrow(CategoryContract.CategoryEntry.COLUMN_NAME);
                String categoryName = cursor.getString(columnIndex);
                categoryList.add(categoryName);
            } catch (IllegalArgumentException e) {
                // Handle exception if column doesn't exist
                Toast.makeText(this, "Error: Column not found", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        }
        cursor.close();
        categoryAdapter.notifyDataSetChanged();
    }

    // 8. Add new category to the database
    private void addCategoryToDatabase(String categoryName) {
        SQLiteDatabase db = new CategoryDbHelper(this).getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(CategoryContract.CategoryEntry.COLUMN_NAME, categoryName);
        db.insert(CategoryContract.CategoryEntry.TABLE_NAME, null, values);
    }
}