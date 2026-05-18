package ras.AguaTarifaAPI.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ras.AguaTarifaAPI.entity.TabelaTarifaria;

import java.util.List;
import java.util.Optional;

@Repository
public interface TabelaTarifariaRepository extends JpaRepository<TabelaTarifaria, Long> {
    Optional<TabelaTarifaria> findByAtivaTrue();

    @Query("SELECT t FROM TabelaTarifaria t LEFT JOIN FETCH t.categorias WHERE t.id = :id AND t.ativa = true")
    Optional<TabelaTarifaria> findByIdAtivaComCategorias(Long id);
}
