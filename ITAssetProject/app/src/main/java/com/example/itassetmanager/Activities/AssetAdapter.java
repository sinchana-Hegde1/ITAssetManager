package com.example.itassetmanager.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.itassetmanager.R;

import java.util.ArrayList;

public class AssetAdapter extends ArrayAdapter<String> {

    public AssetAdapter(Context context, ArrayList<String> assets) {
        super(context, 0, assets);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        String asset = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.asset_list_item, parent, false);
        }

        TextView assetText = convertView.findViewById(R.id.assetText);
        assetText.setText(asset);

        return convertView;
    }
}
