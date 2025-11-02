package com.utch.agendamvc.views.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.utch.agendamvc.R;
import com.utch.agendamvc.models.Contact;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.VH> {
    public interface OnItemClick { void onClick(Contact c); }
    private List<Contact> data;
    private final OnItemClick listener;
    public ContactAdapter(List<Contact> d, OnItemClick l){ this.data=d; this.listener=l; }
    public void update(List<Contact> d){ this.data=d; notifyDataSetChanged(); }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup p, int v) {
        View view = LayoutInflater.from(p.getContext()).inflate(R.layout.item_contact, p, false);
        return new VH(view);
    }
    @Override public void onBindViewHolder(@NonNull VH h, int pos){
        Contact c = data.get(pos);
        h.tvName.setText(c.getName());
        h.tvPhone.setText(c.getPhone());
        h.tvEmail.setText(c.getEmail()==null?"":c.getEmail());
        h.itemView.setOnClickListener(v -> listener.onClick(c));
    }
    @Override public int getItemCount(){ return data==null?0:data.size(); }

    static class VH extends RecyclerView.ViewHolder{
        TextView tvName, tvPhone, tvEmail;
        VH(@NonNull View item){
            super(item);
            tvName=item.findViewById(R.id.tvName);
            tvPhone=item.findViewById(R.id.tvPhone);
            tvEmail=item.findViewById(R.id.tvEmail);
        }
    }
}
