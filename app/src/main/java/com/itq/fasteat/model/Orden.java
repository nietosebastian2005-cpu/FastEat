package com.itq.fasteat.model;

import java.util.List;
import java.util.Map;

public class Orden {
    private String id;
    private String usuario_id;
    private List<MenuItem> items;
    private double total;
    private String estatus;
    private long timestamp;

    public Orden() {
    }

    public Orden(String id, String usuario_id, List<MenuItem> items, double total, String estatus, long timestamp) {
        this.id = id;
        this.usuario_id = usuario_id;
        this.items = items;
        this.total = total;
        this.estatus = estatus;
        this.timestamp = timestamp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(String usuario_id) {
        this.usuario_id = usuario_id;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void setItems(List<MenuItem> items) {
        this.items = items;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getEstatus() {
        return estatus;
    }

    public void setEstatus(String estatus) {
        this.estatus = estatus;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}