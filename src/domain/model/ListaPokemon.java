package domain.model;

import application.service.tipoPokemon;
import java.util.ArrayList;
import java.util.List;

public class ListaPokemon {

    private List<Pokemon> pokemons;

    public ListaPokemon() {
        pokemons = new ArrayList<>();
        inicializarPokemons();
    }

    private void inicializarPokemons() {

        // ========== MOVIMIENTOS USANDO MOVIMIENTOSPREDEFINIDOS ==========

        // Movimientos Pikachu
        ArrayList<Movimiento> movimientosPikachu = new ArrayList<>();
        movimientosPikachu.add(MovimientosPredefinidos.IMPACTRUENO);
        movimientosPikachu.add(MovimientosPredefinidos.PLACAJE);
        movimientosPikachu.add(MovimientosPredefinidos.ATAQUE_RAPIDO);
        movimientosPikachu.add(MovimientosPredefinidos.RAYO);

        // Movimientos Charmander
        ArrayList<Movimiento> movimientosCharmander = new ArrayList<>();
        movimientosCharmander.add(MovimientosPredefinidos.ASCUAS);
        movimientosCharmander.add(MovimientosPredefinidos.PLACAJE);
        movimientosCharmander.add(MovimientosPredefinidos.LLAMARADA);

        // Movimientos Squirtle
        ArrayList<Movimiento> movimientosSquirtle = new ArrayList<>();
        movimientosSquirtle.add(MovimientosPredefinidos.PISTOLA_AGUA);
        movimientosSquirtle.add(MovimientosPredefinidos.PLACAJE);
        movimientosSquirtle.add(MovimientosPredefinidos.HIDROBOMBA);

        // Movimientos Bulbasaur
        ArrayList<Movimiento> movimientosBulbasaur = new ArrayList<>();
        movimientosBulbasaur.add(MovimientosPredefinidos.HOJA_AFILADA);
        movimientosBulbasaur.add(MovimientosPredefinidos.PLACAJE);
        movimientosBulbasaur.add(MovimientosPredefinidos.DRENADORAS);

        // Movimientos Gastly
        ArrayList<Movimiento> movimientosGastly = new ArrayList<>();
        movimientosGastly.add(MovimientosPredefinidos.BOLA_SOMBRA);
        movimientosGastly.add(MovimientosPredefinidos.HIPNOSIS);
        movimientosGastly.add(MovimientosPredefinidos.CONFUSION);

        // Movimientos Abra
        ArrayList<Movimiento> movimientosAbra = new ArrayList<>();
        movimientosAbra.add(MovimientosPredefinidos.CONFUSION);
        movimientosAbra.add(MovimientosPredefinidos.PSIQUICO);
        movimientosAbra.add(MovimientosPredefinidos.DESEO_CURA);

        // Movimientos Eevee
        ArrayList<Movimiento> movimientosEevee = new ArrayList<>();
        movimientosEevee.add(MovimientosPredefinidos.PLACAJE);
        movimientosEevee.add(MovimientosPredefinidos.ATAQUE_RAPIDO);
        movimientosEevee.add(MovimientosPredefinidos.DESEO_CURA);

        // Movimientos Growlithe
        ArrayList<Movimiento> movimientosGrowlithe = new ArrayList<>();
        movimientosGrowlithe.add(MovimientosPredefinidos.ASCUAS);
        movimientosGrowlithe.add(MovimientosPredefinidos.LLAMARADA);
        movimientosGrowlithe.add(MovimientosPredefinidos.PLACAJE);

        // Movimientos Magnemite
        ArrayList<Movimiento> movimientosMagnemite = new ArrayList<>();
        movimientosMagnemite.add(MovimientosPredefinidos.IMPACTRUENO);
        movimientosMagnemite.add(MovimientosPredefinidos.RAYO);
        movimientosMagnemite.add(MovimientosPredefinidos.PROTECCION);

        // Movimientos Meowth
        ArrayList<Movimiento> movimientosMeowth = new ArrayList<>();
        movimientosMeowth.add(MovimientosPredefinidos.PLACAJE);
        movimientosMeowth.add(MovimientosPredefinidos.ATAQUE_RAPIDO);
        movimientosMeowth.add(MovimientosPredefinidos.DESEO_CURA);

        // ========== CREACIÓN DE POKÉMON ==========
        int id = 1;

        // 1. Pikachu (id 1)
        Stats statsPikachu = new Stats(89, 55, 40, 50, 50, 90);
        Pokemon pikachu = new Pokemon(
                id++, "Pikachu", 42, 15000, 89,
                tipoPokemon.ELECTRICO, Estado.NORMAL.getNombre(),
                statsPikachu, Estado.NORMAL, 100
        );
        for (Movimiento m : movimientosPikachu) {
            pikachu.aprenderMovimiento(m);
        }
        pokemons.add(pikachu);

        // 2. Charmander (id 2)
        Stats statsCharmander = new Stats(85, 52, 43, 60, 50, 65);
        Pokemon charmander = new Pokemon(
                id++, "Charmander", 35, 8000, 85,
                tipoPokemon.FUEGO, Estado.NORMAL.getNombre(),
                statsCharmander, Estado.NORMAL, 100
        );
        for (Movimiento m : movimientosCharmander) {
            charmander.aprenderMovimiento(m);
        }
        pokemons.add(charmander);

        // 3. Squirtle (id 3)
        Stats statsSquirtle = new Stats(88, 48, 65, 50, 64, 43);
        Pokemon squirtle = new Pokemon(
                id++, "Squirtle", 36, 9000, 88,
                tipoPokemon.AGUA, Estado.NORMAL.getNombre(),
                statsSquirtle, Estado.NORMAL, 100
        );
        for (Movimiento m : movimientosSquirtle) {
            squirtle.aprenderMovimiento(m);
        }
        pokemons.add(squirtle);

        // 4. Bulbasaur (id 4)
        Stats statsBulbasaur = new Stats(82, 49, 49, 65, 65, 45);
        Pokemon bulbasaur = new Pokemon(
                id++, "Bulbasaur", 34, 7500, 82,
                tipoPokemon.PLANTA, Estado.NORMAL.getNombre(),
                statsBulbasaur, Estado.NORMAL, 100
        );
        for (Movimiento m : movimientosBulbasaur) {
            bulbasaur.aprenderMovimiento(m);
        }
        pokemons.add(bulbasaur);

        // 5. Gastly (id 5)
        Stats statsGastly = new Stats(78, 35, 30, 100, 35, 80);
        Pokemon gastly = new Pokemon(
                id++, "Gastly", 35, 8500, 78,
                tipoPokemon.FANTASMA, Estado.NORMAL.getNombre(),
                statsGastly, Estado.NORMAL, 100
        );
        for (Movimiento m : movimientosGastly) {
            gastly.aprenderMovimiento(m);
        }
        pokemons.add(gastly);

        // 6. Abra (id 6)
        Stats statsAbra = new Stats(70, 20, 15, 105, 55, 90);
        Pokemon abra = new Pokemon(
                id++, "Abra", 30, 6000, 70,
                tipoPokemon.PSIQUICO, Estado.NORMAL.getNombre(),
                statsAbra, Estado.NORMAL, 100
        );
        for (Movimiento m : movimientosAbra) {
            abra.aprenderMovimiento(m);
        }
        pokemons.add(abra);

        // 7. Eevee (id 7)
        Stats statsEevee = new Stats(95, 55, 50, 45, 65, 55);
        Pokemon eevee = new Pokemon(
                id++, "Eevee", 40, 12000, 95,
                tipoPokemon.NORMAL, Estado.NORMAL.getNombre(),
                statsEevee, Estado.NORMAL, 100
        );
        for (Movimiento m : movimientosEevee) {
            eevee.aprenderMovimiento(m);
        }
        pokemons.add(eevee);

        // 8. Growlithe (id 8)
        Stats statsGrowlithe = new Stats(92, 70, 45, 70, 50, 60);
        Pokemon growlithe = new Pokemon(
                id++, "Growlithe", 39, 11000, 92,
                tipoPokemon.FUEGO, Estado.NORMAL.getNombre(),
                statsGrowlithe, Estado.NORMAL, 100
        );
        for (Movimiento m : movimientosGrowlithe) {
            growlithe.aprenderMovimiento(m);
        }
        pokemons.add(growlithe);

        // 9. Magnemite (id 9)
        Stats statsMagnemite = new Stats(82, 35, 70, 95, 55, 45);
        Pokemon magnemite = new Pokemon(
                id++, "Magnemite", 36, 9500, 82,
                tipoPokemon.ELECTRICO, Estado.NORMAL.getNombre(),
                statsMagnemite, Estado.NORMAL, 100
        );
        for (Movimiento m : movimientosMagnemite) {
            magnemite.aprenderMovimiento(m);
        }
        pokemons.add(magnemite);

        // 10. Meowth (id 10)
        Stats statsMeowth = new Stats(85, 45, 35, 40, 40, 90);
        Pokemon meowth = new Pokemon(
                id++, "Meowth", 38, 10500, 85,
                tipoPokemon.NORMAL, Estado.NORMAL.getNombre(),
                statsMeowth, Estado.NORMAL, 100
        );
        for (Movimiento m : movimientosMeowth) {
            meowth.aprenderMovimiento(m);
        }
        pokemons.add(meowth);
    }

    public List<Pokemon> getTodos() {
        return new ArrayList<>(pokemons);
    }

    public Pokemon getPokemon(int index) {
        if (index >= 0 && index < pokemons.size()) {
            return pokemons.get(index);
        }
        return null;
    }

    public Pokemon getPokemonPorId(int id) {
        for (Pokemon p : pokemons) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public Pokemon getPokemonPorNombre(String nombre) {
        for (Pokemon p : pokemons) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public int getCantidad() {
        return pokemons.size();
    }
}