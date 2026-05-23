package domain.ports;

import domain.model.Pokemon;

import java.util.List;

public interface IPokemonRepository {
    Pokemon findById(int id);
    List<Pokemon> findAll();
    List<Pokemon> findByTipo(String tipo);
}
