package com.itq.fasteat.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.itq.fasteat.model.MenuItem;
import com.itq.fasteat.model.Orden;
import com.itq.fasteat.repository.FastEatRepository;
import com.itq.fasteat.util.GeofenceHelper;
import com.itq.fasteat.util.NotificationHelper;
import java.util.ArrayList;
import java.util.List;

public class FastEatViewModel extends AndroidViewModel {
    private final FastEatRepository repository;
    private final MutableLiveData<List<MenuItem>> menuItems = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<List<MenuItem>> carrito = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Double> totalCarrito = new MutableLiveData<>(0.0);
    private final MutableLiveData<List<Orden>> ordenes = new MutableLiveData<>(new ArrayList<>());
    private final MutableLiveData<Boolean> dentroDeCampus = new MutableLiveData<>(true);
    private final MutableLiveData<Double> distanciaKm = new MutableLiveData<>(0.0);

    public FastEatViewModel(@NonNull Application application) {
        super(application);
        repository = new FastEatRepository();
        repository.observarMenu(menuItems);
        repository.observarOrdenes(ordenes);
    }

    public LiveData<List<MenuItem>> getMenuItems() {
        return menuItems;
    }

    public LiveData<List<MenuItem>> getCarrito() {
        return carrito;
    }

    public LiveData<Double> getTotalCarrito() {
        return totalCarrito;
    }

    public LiveData<List<Orden>> getOrdenes() {
        return ordenes;
    }

    public LiveData<Boolean> getDentroDeCampus() {
        return dentroDeCampus;
    }

    public LiveData<Double> getDistanciaKm() {
        return distanciaKm;
    }

    public void actualizarUbicacion(double lat, double lon) {
        double metros = GeofenceHelper.calcularDistanciaMetros(lat, lon, GeofenceHelper.CAMPUS_LAT, GeofenceHelper.CAMPUS_LON);
        distanciaKm.setValue(metros / 1000.0);
        dentroDeCampus.setValue(metros <= GeofenceHelper.RADIO_MAXIMO_METROS);
    }

    public void agregarAlCarrito(MenuItem item) {
        List<MenuItem> actual = carrito.getValue();
        if (actual == null) {
            actual = new ArrayList<>();
        }
        actual.add(item);
        carrito.setValue(actual);
        recalcularTotal(actual);
    }

    public void confirmarPedido(String usuarioId) {
        List<MenuItem> itemsCarrito = carrito.getValue();
        Double total = totalCarrito.getValue();
        if (itemsCarrito == null || itemsCarrito.isEmpty() || total == null) {
            return;
        }
        Orden nuevaOrden = new Orden("", usuarioId, new ArrayList<>(itemsCarrito), total, "recibido", System.currentTimeMillis());
        repository.crearOrden(nuevaOrden);
        carrito.setValue(new ArrayList<>());
        totalCarrito.setValue(0.0);
    }

    public void avanzarEstatusOrden(Orden orden) {
        if ("entregado".equals(orden.getEstatus())) {
            repository.eliminarOrden(orden.getId());
            return;
        }
        String siguiente;
        switch (orden.getEstatus()) {
            case "recibido":
                siguiente = "preparando";
                break;
            case "preparando":
                siguiente = "listo";
                break;
            default:
                siguiente = "entregado";
                break;
        }
        repository.actualizarEstatusOrden(orden.getId(), siguiente);
        if ("listo".equals(siguiente)) {
            NotificationHelper.mostrarNotificacionListo(getApplication(), orden.getId());
        }
    }

    private void recalcularTotal(List<MenuItem> items) {
        double suma = 0.0;
        for (MenuItem m : items) {
            suma += m.getPrecio();
        }
        totalCarrito.setValue(suma);
    }
}