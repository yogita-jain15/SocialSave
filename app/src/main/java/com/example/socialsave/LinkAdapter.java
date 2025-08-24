package com.example.socialsave;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class LinkAdapter extends RecyclerView.Adapter<LinkAdapter.ViewHolder> {

    private Context context;
    private List<String> linkList;

    public LinkAdapter(Context context, List<String> linkList) {
        this.context = context;
        this.linkList = linkList;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_1, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.linkItem.setText(linkList.get(position));
    }

    @Override
    public int getItemCount() {
        return linkList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView linkItem;

        public ViewHolder(View itemView) {
            super(itemView);
            linkItem = itemView.findViewById(android.R.id.text1);
        }
    }
}

