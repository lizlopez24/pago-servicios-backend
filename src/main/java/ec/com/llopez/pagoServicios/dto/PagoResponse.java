package ec.com.llopez.pagoServicios.dto;

public class PagoResponse {
    public boolean ok;
    public String message;
    public Integer idGenerado;
    public Double saldoActual;

    public static PagoResponse ok(Integer id, Double saldo) {
        PagoResponse r = new PagoResponse();
        r.ok = true; r.message = "Pago registrado"; r.idGenerado = id; r.saldoActual = saldo;
        return r;
    }

    public static PagoResponse error(String msg) {
        PagoResponse r = new PagoResponse();
        r.ok = false; r.message = msg;
        return r;
    }
}