package com.example.socialsave;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.socialsave.database.CategoryDbHelper;

import java.util.ArrayList;
import java.util.List;

public class ViewLinksFragment extends Fragment {

    private RecyclerView recyclerView;
    private LinkAdapter linkAdapter;
    private CategoryDbHelper dbHelper;
    private List<String> linkList;
    private int categoryId;  // Passed from previous screen

    public ViewLinksFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_view_links, container, false);

        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        dbHelper = new CategoryDbHelper(getContext());
        linkList = new ArrayList<>();

        if (getArguments() != null) {
            categoryId = getArguments().getInt("category_id");
            loadLinks();
        }

        return view;
    }

    private void loadLinks() {
        linkList = dbHelper.getLinksByCategory(categoryId);
        linkAdapter = new LinkAdapter(getContext(), linkList);
        recyclerView.setAdapter(linkAdapter);
    }
}

