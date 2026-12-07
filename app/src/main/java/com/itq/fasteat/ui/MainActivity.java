package com.itq.fasteat.ui;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.itq.fasteat.R;
import com.itq.fasteat.util.GeofenceHelper;
import com.itq.fasteat.viewmodel.FastEatViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private FastEatViewModel viewModel;
    private FusedLocationProviderClient locationClient;
    private String rol;
    private String usuarioId;
    private TextView tvEstadoGps;
    private Button btnConfirmarPedido;

    private final ActivityResultLauncher<String[]> permisosLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> obtenerUbicacionGps());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rol = getIntent().getStringExtra("ROL");
        usuarioId = getIntent().getStringExtra("USUARIO_ID");
        if (rol == null) {
            rol = "estudiante";
        }
        if (usuarioId == null) {
            usuarioId = "estudiante@itq.edu.mx";
        }

        viewModel = new ViewModelProvider(this).get(FastEatViewModel.class);
        locationClient = LocationServices.getFusedLocationProviderClient(this);

        TextView tvRolTitulo = findViewById(R.id.tvRolTitulo);
        Button btnSalir = findViewById(R.id.btnSalir);
        tvEstadoGps = findViewById(R.id.tvEstadoGps);
        RecyclerView rvPrincipal = findViewById(R.id.rvPrincipal);
        LinearLayout layoutCarrito = findViewById(R.id.layoutCarrito);
        TextView tvResumenCarrito = findViewById(R.id.tvResumenCarrito);
        btnConfirmarPedido = findViewById(R.id.btnConfirmarPedido);

        rvPrincipal.setLayoutManager(new LinearLayoutManager(this));
        btnSalir.setOnClickListener(v -> finish());

        if ("cafeteria".equals(rol)) {
            tvRolTitulo.setText("Panel de Cocina - Comandas");
            tvEstadoGps.setVisibility(View.GONE);
            layoutCarrito.setVisibility(View.GONE);

            OrdenAdapter ordenAdapter = new OrdenAdapter(orden -> {
                viewModel.avanzarEstatusOrden(orden);
                Toast.makeText(this, "Estatus actualizado", Toast.LENGTH_SHORT).show();
            });
            rvPrincipal.setAdapter(ordenAdapter);
            viewModel.getOrdenes().observe(this, ordenAdapter::actualizarLista);
        } else {
            tvRolTitulo.setText("FastEat - Menú Digital");
            MenuAdapter menuAdapter = new MenuAdapter(item -> {
                viewModel.agregarAlCarrito(item);
                Toast.makeText(this, item.getNombre() + " agregado", Toast.LENGTH_SHORT).show();
            });
            rvPrincipal.setAdapter(menuAdapter);

            viewModel.getMenuItems().observe(this, menuAdapter::actualizarLista);
            viewModel.getTotalCarrito().observe(this, total -> {
                int cantidad = viewModel.getCarrito().getValue() != null ? viewModel.getCarrito().getValue().size() : 0;
                tvResumenCarrito.setText(String.format(Locale.US, "Carrito: %d items ($%.2f)", cantidad, total));
            });

            viewModel.getDentroDeCampus().observe(this, cerca -> {
                Double km = viewModel.getDistanciaKm().getValue();
                double dist = km != null ? km : 0.0;
                if (cerca) {
                    tvEstadoGps.setText(String.format(Locale.US, "GPS Activo: A %.2f km del campus (Pedido habilitado)", dist));
                    btnConfirmarPedido.setEnabled(true);
                } else {
                    tvEstadoGps.setText(String.format(Locale.US, "Fuera de rango: A %.2f km (Debes estar a menos de 3 km)", dist));
                    btnConfirmarPedido.setEnabled(false);
                }
            });

            btnConfirmarPedido.setOnClickListener(v -> {
                viewModel.confirmarPedido(usuarioId);
                Toast.makeText(this, "Pedido enviado a cocina", Toast.LENGTH_LONG).show();
            });

            solicitarPermisos();
        }
    }

    private void solicitarPermisos() {
        List<String> permisos = new ArrayList<>();
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            permisos.add(Manifest.permission.ACCESS_FINE_LOCATION);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            permisos.add(Manifest.permission.POST_NOTIFICATIONS);
        }
        if (!permisos.isEmpty()) {
            permisosLauncher.launch(permisos.toArray(new String[0]));
        } else {
            obtenerUbicacionGps();
        }
    }

    private void obtenerUbicacionGps() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            locationClient.getLastLocation().addOnSuccessListener(location -> {
                if (location != null) {
                    viewModel.actualizarUbicacion(location.getLatitude(), location.getLongitude());
                } else {
                    viewModel.actualizarUbicacion(GeofenceHelper.CAMPUS_LAT, GeofenceHelper.CAMPUS_LON);
                }
            });
        }
    }
}