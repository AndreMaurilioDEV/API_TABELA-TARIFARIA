package ras.AguaTarifaAPI.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ras.AguaTarifaAPI.entity.FaixaConsumo;

@Repository
public interface FaixaConsumoRepository extends JpaRepository<FaixaConsumo, Long> {
}
