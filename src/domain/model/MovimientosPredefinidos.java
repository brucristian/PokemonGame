package domain.model;

import application.service.tipoPokemon;

import java.util.ArrayList;
import java.util.List;

public class MovimientosPredefinidos {

    public static Movimiento IMPACTRUENO = new Movimiento(
            "Impactrueno", tipoPokemon.ELECTRICO, 40, 100, 30, "ESPECIAL", 0,
            "PARALIZAR", 10.0, 0, "UNICO", false, 0
    );

    public static Movimiento RAYO = new Movimiento(
            "Rayo", tipoPokemon.ELECTRICO, 90, 100, 15, "ESPECIAL", 0,
            "PARALIZAR", 10.0, 0, "UNICO", false, 0
    );

    public static Movimiento ASCUAS = new Movimiento(
            "Ascuas", tipoPokemon.FUEGO, 40, 100, 25, "ESPECIAL", 0,
            "QUEMAR", 10.0, 0, "UNICO", false, 0
    );

    public static Movimiento LLAMARADA = new Movimiento(
            "Llamarada", tipoPokemon.FUEGO, 90, 100, 15, "ESPECIAL", 0,
            "QUEMAR", 10.0, 0, "UNICO", false, 0
    );

    public static Movimiento PISTOLA_AGUA = new Movimiento(
            "Pistola Agua", tipoPokemon.AGUA, 40, 100, 25, "ESPECIAL", 0,
            null, 0, 0, "UNICO", false, 0
    );

    public static Movimiento HIDROBOMBA = new Movimiento(
            "Hidrobomba", tipoPokemon.AGUA, 110, 80, 5, "ESPECIAL", 0,
            null, 0, 0, "UNICO", false, 0
    );

    public static Movimiento HOJA_AFILADA = new Movimiento(
            "Hoja Afilada", tipoPokemon.PLANTA, 55, 95, 25, "ESPECIAL", 0,
            null, 0, 0, "UNICO", false, 0
    );

    public static Movimiento DRENADORAS = new Movimiento(
            "Drenadoras", tipoPokemon.PLANTA, 20, 100, 25, "ESPECIAL", 0,
            "DRENAJE", 100, 0, "UNICO", false, 50
    );

    public static Movimiento BOLA_SOMBRA = new Movimiento(
            "Bola Sombra", tipoPokemon.FANTASMA, 80, 100, 15, "ESPECIAL", 0,
            "BAJAR_DEFENSA_ESPECIAL", 20.0, 0, "UNICO", false, 0
    );

    public static Movimiento HIPNOSIS = new Movimiento(
            "Hipnosis", tipoPokemon.PSIQUICO, 0, 60, 20, "ESTADO", 0,
            "DORMIR", 100, 3, "UNICO", false, 0
    );

    public static Movimiento CONFUSION = new Movimiento(
            "Confusión", tipoPokemon.PSIQUICO, 50, 100, 25, "ESPECIAL", 0,
            "CONFUNDIR", 10.0, 2, "UNICO", false, 0
    );

    public static Movimiento PSIQUICO = new Movimiento(
            "Psíquico", tipoPokemon.PSIQUICO, 90, 100, 10, "ESPECIAL", 0,
            "BAJAR_DEFENSA_ESPECIAL", 10.0, 0, "UNICO", false, 0
    );

    public static Movimiento PLACAJE = new Movimiento(
            "Placaje", tipoPokemon.NORMAL, 40, 100, 35, "FISICO", 0,
            null, 0, 0, "UNICO", false, 0
    );

    public static Movimiento ATAQUE_RAPIDO = new Movimiento(
            "Ataque Rápido", tipoPokemon.NORMAL, 40, 100, 30, "FISICO", 1,
            null, 0, 0, "UNICO", false, 0
    );

    public static Movimiento DESEO_CURA = new Movimiento(
            "Deseo Cura", tipoPokemon.NORMAL, 0, 100, 10, "ESTADO", 0,
            "CURACION_TOTAL", 100, 0, "PROPIO", false, 100
    );

    public static Movimiento PROTECCION = new Movimiento(
            "Protección", tipoPokemon.NORMAL, 0, 100, 10, "ESTADO", 3,
            "PROTEGER", 100, 1, "PROPIO", false, 0
    );

    public static List<Movimiento> getMovimientosPorTipo(tipoPokemon tipo) {
        List<Movimiento> movimientos = new ArrayList<>();

        for (Movimiento m : getAllMovimientos()) {
            if (m.getTipo() == tipo) {
                movimientos.add(m);
            }
        }
        return movimientos;
    }

    public static List<Movimiento> getAllMovimientos() {
        List<Movimiento> movimientos = new ArrayList<>();
        movimientos.add(IMPACTRUENO);
        movimientos.add(RAYO);
        movimientos.add(ASCUAS);
        movimientos.add(LLAMARADA);
        movimientos.add(PISTOLA_AGUA);
        movimientos.add(HIDROBOMBA);
        movimientos.add(HOJA_AFILADA);
        movimientos.add(DRENADORAS);
        movimientos.add(BOLA_SOMBRA);
        movimientos.add(HIPNOSIS);
        movimientos.add(CONFUSION);
        movimientos.add(PSIQUICO);
        movimientos.add(PLACAJE);
        movimientos.add(ATAQUE_RAPIDO);
        movimientos.add(DESEO_CURA);
        movimientos.add(PROTECCION);
        return movimientos;
    }
}