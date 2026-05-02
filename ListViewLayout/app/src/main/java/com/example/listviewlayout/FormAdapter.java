package com.example.listviewlayout;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.TextView;

public class FormAdapter extends BaseAdapter {

    private Context context;
    private String[] labels;
    private String[] values;

    public FormAdapter(Context context, String[] labels) {
        this.context = context;
        this.labels = labels;
        this.values = new String[labels.length];
    }

    @Override
    public int getCount() {
        return labels.length;
    }

    @Override
    public Object getItem(int position) {
        return values[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.form_item, parent, false);
        }

        TextView txtLabel = convertView.findViewById(R.id.txtLabel);
        EditText edtInput = convertView.findViewById(R.id.edtInput);

        txtLabel.setText(labels[position]);
        edtInput.setHint("Enter " + labels[position]);

        edtInput.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) {
                values[position] = edtInput.getText().toString();
            }
        });

        return convertView;
    }

    public String[] getValues() {
        return values;
    }
}
