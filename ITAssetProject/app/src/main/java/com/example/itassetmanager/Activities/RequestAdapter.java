package com.example.itassetmanager.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.itassetmanager.R;

import java.util.ArrayList;

public class RequestAdapter extends ArrayAdapter<String> {

    public RequestAdapter(Context context, ArrayList<String> requests) {
        super(context, 0, requests);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        String request = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.request_list_item, parent, false);
        }

        TextView requestText = convertView.findViewById(R.id.requestText);
        requestText.setText(request);

        return convertView;
    }
}
