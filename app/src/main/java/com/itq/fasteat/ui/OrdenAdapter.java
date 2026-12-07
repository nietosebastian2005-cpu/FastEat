package com.itq.fasteat.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.itq.fasteat.R;
import com.itq.fasteat.model.Orden;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import com.itq.fasteat.model.MenuItem;

public class OrdenAdapter extends RecyclerView.Adapter<OrdenAdapter.OrdenViewHolder> {
    public interface OnAvanzarEstatusListener {
        void onAvanzar(Orden orden);
    }

    private List<Orden> ordenes = new ArrayList<>();
    private final OnAvanzarEstatusListener listener;

    public OrdenAdapter(OnAvanzarEstatusListener listener) {
        this.listener = listener;
    }

    public void actualizarLista(List<Orden> nuevasOrdenes) {
        this.ordenes = nuevasOrdenes;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public OrdenViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_orden, parent, false);
        return new OrdenViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrdenViewHolder holder, int position) {
        Orden orden = ordenes.get(position);
        String cortoId = orden.getId().substring(0, Math.min(6, orden.getId().length()));
        holder.tvOrdenId.setText(String.format(Locale.US, "Orden #%s - Total: $%.2f", cortoId, orden.getTotal()));

        StringBuilder detalle = new StringBuilder();
        if (orden.getItems() != null) {
            for (MenuItem item : orden.getItems()) {
                detalle.append("• ").append(item.getNombre()).append("\n");
            }
        }
        holder.tvOrdenDetalle.setText(detalle.toString().trim());
        holder.tvOrdenEstatus.setText("ESTATUS: " + orden.getEstatus().toUpperCase(Locale.ROOT));
        if ("entregado".equals(orden.getEstatus())) {
            holder.btnCambiar.setText("Eliminar Pedido");
        } else {
            holder.btnCambiar.setText("Avanzar Estatus");
        }
        holder.btnCambiar.setEnabled(true);
        holder.btnCambiar.setOnClickListener(v -> listener.onAvanzar(orden));
    }

    @Override
    public int getItemCount() {
        return ordenes.size();
    }

    static class OrdenViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrdenId, tvOrdenDetalle, tvOrdenEstatus;
        Button btnCambiar;

        OrdenViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrdenId = itemView.findViewById(R.id.tvOrdenId);
            tvOrdenDetalle = itemView.findViewById(R.id.tvOrdenDetalle);
            tvOrdenEstatus = itemView.findViewById(R.id.tvOrdenEstatus);
            btnCambiar = itemView.findViewById(R.id.btnCambiarEstatus);
        }
    }
}