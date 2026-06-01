package com.onebrain.Cupom.repository;

import com.onebrain.Cupom.domain.Cupom;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CupomRepository extends JpaRepository<Cupom, Long> {
}
