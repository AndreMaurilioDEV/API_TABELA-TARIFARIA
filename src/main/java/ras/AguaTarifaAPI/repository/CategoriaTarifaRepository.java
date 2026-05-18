package ras.AguaTarifaAPI.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ras.AguaTarifaAPI.entity.CategoriaTarifa;
import ras.AguaTarifaAPI.entity.enums.CategoriaEnum;

import java.util.Optional;

@Repository
public interface CategoriaTarifaRepository extends JpaRepository<CategoriaTarifa, Long> {

    @Query("""
        SELECT c FROM CategoriaTarifa c
        JOIN FETCH c.faixas f
        WHERE c.tabelaTarifaria.id = :tabelaId
          AND c.categoria = :categoria
          AND c.tabelaTarifaria.ativa = true
        ORDER BY f.inicio ASC
    """)
    Optional<CategoriaTarifa> findByTabelaIdAndCategoria(Long tabelaId, CategoriaEnum categoria);
}
