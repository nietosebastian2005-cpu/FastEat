package com.itq.fasteat.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.itq.fasteat.R;
import com.itq.fasteat.model.MenuItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.MenuViewHolder> {
    public interface OnAgregarClickListener {
        void onAgregar(MenuItem item);
    }

    private List<MenuItem> items = new ArrayList<>();
    private final OnAgregarClickListener listener;

    public MenuAdapter(OnAgregarClickListener listener) {
        this.listener = listener;
    }

    public void actualizarLista(List<MenuItem> nuevosItems) {
        this.items = nuevosItems;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_menu, parent, false);
        return new MenuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder holder, int position) {
        MenuItem item = items.get(position);
        holder.tvNombre.setText(item.getNombre());
        holder.tvDescripcion.setText(item.getDescripcion());
        holder.tvPrecio.setText(String.format(Locale.US, "$%.2f", item.getPrecio()));
        if (item.getFoto_url() != null && !item.getFoto_url().isEmpty()) {
            Glide.with(holder.itemView.getContext()).load(item.getFoto_url()).into(holder.ivFoto);
        }
        holder.btnAgregar.setOnClickListener(v -> listener.onAgregar(item));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class MenuViewHolder extends RecyclerView.ViewHolder {
        ImageView ivFoto;
        TextView tvNombre, tvDescripcion, tvPrecio;
        Button btnAgregar;

        MenuViewHolder(@NonNull View itemView) {
            super(itemView);
            ivFoto = itemView.findViewById(R.id.ivFotoPlatillo);
            tvNombre = itemView.findViewById(R.id.tvNombrePlatillo);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcionPlatillo);
            tvPrecio = itemView.findViewById(R.id.tvPrecioPlatillo);
            btnAgregar = itemView.findViewById(R.id.btnAgregar);
        }
    }
}