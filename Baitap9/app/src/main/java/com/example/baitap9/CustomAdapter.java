package com.example.baitap9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

public class CustomAdapter extends ArrayAdapter<Contact> {
    private Context context;
    private int resource;
    private List<Contact> contacts;

    public CustomAdapter(Context context, int resource, List<Contact> contacts) {
        super(context, resource, contacts);
        this.context = context;
        this.resource = resource;
        this.contacts = contacts;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(resource, parent, false);
            holder = new ViewHolder();
            holder.tvAvatar = convertView.findViewById(R.id.tvAvatar);
            holder.tvName = convertView.findViewById(R.id.tvName);
            holder.tvMaSinhVien = convertView.findViewById(R.id.tvMaSinhVien);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Contact contact = contacts.get(position);
        holder.tvAvatar.setBackgroundColor(contact.getColor());
        holder.tvAvatar.setText(String.valueOf(position + 1));
        holder.tvName.setText(contact.getName());
        holder.tvMaSinhVien.setText(contact.getIdStudent());

        return convertView;
    }

    static class ViewHolder {
        TextView tvAvatar, tvName, tvMaSinhVien;
    }
}
