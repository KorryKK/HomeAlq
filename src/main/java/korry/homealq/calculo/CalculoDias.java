package korry.homealq.calculo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public final class CalculoDias {

    public static int diasDeFactura(
            LocalDate fechaInicio,
            LocalDate fechaFin){

        Objects.requireNonNull(fechaInicio, "Fecha inicio factura null.");
        Objects.requireNonNull(fechaFin, "Fecha fin factura null.");

        long dias = ChronoUnit.DAYS.between(fechaInicio, fechaFin);

        if (dias <= 0) {
            throw new IllegalArgumentException(
                    "La fecha fin debe ser posterior a la fecha de inicio."
            );
        }

        return Math.toIntExact(dias);

    }

    public static int diasDeContratoEnFactura(
            LocalDate entrada,
            LocalDate salida,
            LocalDate inicioFactura,
            LocalDate finFactura) {

        Objects.requireNonNull(entrada, "Fecha entrada inválida.");
        Objects.requireNonNull(inicioFactura, "Fecha inicio factura inválida.");
        Objects.requireNonNull(finFactura, "Fecha fin factura inválida.");

        if (salida != null && salida.isBefore(entrada)) {
            throw new IllegalArgumentException(
                    "La fecha de salida no puede ser posterior a la fecha de inicio."
            );
        }

        if (finFactura.isBefore(inicioFactura)) {
            throw new IllegalArgumentException(
                    "La fecha del fin de la factura no puede ser anterior a la fecha de inicio."
            );
        }

        if (inicioFactura.isEqual(finFactura)) {
            throw new IllegalArgumentException(
                    "Las fechas de inicio y fin de la factura son iguales."
            );
        }

        // Validamos y obtenemos los días de la factura
        int diasFactura = diasDeFactura(inicioFactura, finFactura);

        // El inicio del tramo será la fecha más tardía
        LocalDate inicio = entrada.isAfter(inicioFactura)
                ? entrada
                : inicioFactura;

        // Si el contrato sigue abierto, utilizamos el fin de factura
        LocalDate fin = (salida == null || salida.isAfter(finFactura))
                ? finFactura
                : salida;

        if (inicio.isAfter(fin)) {
            return 0;
        }

        // Contamos ambos extremos
        long diasTramo = ChronoUnit.DAYS.between(inicio, fin) +1;

        // Nunca puede superar los días de la factura
        return Math.toIntExact(Math.min(diasTramo, diasFactura));

    }
}
