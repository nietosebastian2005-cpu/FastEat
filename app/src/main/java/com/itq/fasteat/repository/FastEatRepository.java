package com.itq.fasteat.repository;

import androidx.lifecycle.MutableLiveData;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.itq.fasteat.model.MenuItem;
import com.itq.fasteat.model.Orden;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FastEatRepository {
    private final FirebaseFirestore db;

    public FastEatRepository() {
        db = FirebaseFirestore.getInstance();
    }

    public void observarMenu(MutableLiveData<List<MenuItem>> menuLiveData) {
        db.collection("menu_items")
                .whereEqualTo("disponible", true)
                .addSnapshotListener((snapshots, error) -> {
                    if (error != null || snapshots == null) {
                        menuLiveData.setValue(obtenerMenuRespaldo());
                        return;
                    }
                    if (snapshots.isEmpty()) {
                        cargarMenuInicial();
                        return;
                    }
                    List<MenuItem> lista = new ArrayList<>();
                    for (DocumentSnapshot doc : snapshots.getDocuments()) {
                        MenuItem item = doc.toObject(MenuItem.class);
                        if (item != null) {
                            item.setId(doc.getId());
                            lista.add(item);
                        }
                    }
                    menuLiveData.setValue(lista);
                });
    }

    public void observarOrdenes(MutableLiveData<List<Orden>> ordenesLiveData) {
        db.collection("ordenes")
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .addSnapshotListener((snapshots, error) -> {
                    if (error != null || snapshots == null) {
                        return;
                    }
                    List<Orden> lista = new ArrayList<>();
                    for (DocumentSnapshot doc : snapshots.getDocuments()) {
                        Orden orden = doc.toObject(Orden.class);
                        if (orden != null) {
                            orden.setId(doc.getId());
                            lista.add(orden);
                        }
                    }
                    ordenesLiveData.setValue(lista);
                });
    }

    public void crearOrden(Orden orden) {
        String docId = db.collection("ordenes").document().getId();
        orden.setId(docId);
        db.collection("ordenes").document(docId).set(orden);
    }

    public void actualizarEstatusOrden(String ordenId, String nuevoEstatus) {
        db.collection("ordenes").document(ordenId).update("estatus", nuevoEstatus);
    }

    public void eliminarOrden(String ordenId) {
        db.collection("ordenes").document(ordenId).delete();
    }

    private void cargarMenuInicial() {
        for (MenuItem item : obtenerMenuRespaldo()) {
            db.collection("menu_items").document(item.getId()).set(item);
        }
    }

    private List<MenuItem> obtenerMenuRespaldo() {
        return Arrays.asList(
                new MenuItem("item_1", "Chilaquiles Verdes", "Totopos con salsa verde, crema, queso y pollo", 55.0, "https://mmmole.com/wp-content/uploads/2021/08/chilaquiles-primal-12.jpg", true, "Desayunos"),
                new MenuItem("item_2", "Molletes Especiales", "Bolillo con frijoles refritos, queso gratinado y pico de gallo", 40.0, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQh46TQQXg-EInNYecXxeB3S3OSwOr-nrQar2s5AfLPMgkH2_u7nmVYLKPr&s=10", true, "Desayunos"),
                new MenuItem("item_3", "Torta de Milanesa", "Pan telera, milanesa de res, aguacate, jitomate y chipotle", 60.0, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQVKpU2k0s85PhUVcmJOeKDpb47NbIMu2Z4sHub7FTjIV4jvyen6f2Pl2Y&s=10", true, "Comidas"),
                new MenuItem("item_4", "Café Americano 12oz", "Grano de altura recién molido", 25.0, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTWJf5TFJjG3C7-88xOO59xYU7YJKk-khKi_6x9xhTiVnDjYojWixwUjb4&s=10", true, "Bebidas")
        );
    }
}