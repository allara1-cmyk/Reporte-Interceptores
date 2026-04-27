package com.demo.tareas.report;

public class ReportRequestModel {
    private String tipoReporte;
    private String tipoEnvio;
    private String destino;
    private String titulo;

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public String getTipoEnvio() {
        return tipoEnvio;
    }

    public void setTipoEnvio(String tipoEnvio) {
        this.tipoEnvio = tipoEnvio;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "ReportRequestModel{" +
                "tipoReporte='" + tipoReporte + '\'' +
                ", tipoEnvio='" + tipoEnvio + '\'' +
                ", destino='" + destino + '\'' +
                ", titulo='" + titulo + '\'' +
                '}';
    }
}
