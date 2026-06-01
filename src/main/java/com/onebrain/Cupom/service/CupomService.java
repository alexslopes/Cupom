package com.onebrain.Cupom.service;

import com.onebrain.Cupom.domain.Cupom;
import com.onebrain.Cupom.exception.CupomAlreadyDeletedException;
import com.onebrain.Cupom.exception.InvalidCupomException;
import com.onebrain.Cupom.repository.CupomRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class CupomService {

    private final CupomRepository repository;

    public CupomService(CupomRepository repository) {
        this.repository = repository;
    }

    public Cupom create(Cupom coupon) {
        coupon.setCode(coupon.getCode().replaceAll("[^a-zA-Z0-9]", ""));
        if (coupon.getCode().length() != 6) {
            throw new InvalidCupomException("Código deve ter 6 caracteres.");
        }

        if (coupon.getDiscountValue() < 0.5) {
            throw new InvalidCupomException("Desconto mínimo é 0.5.");
        }

        if (coupon.getExpirationDate().isBefore(LocalDate.now())) {
            throw new InvalidCupomException("Data de expiração não pode ser inferior a data atual.");
        }

        return repository.save(coupon);
    }

    public void delete(Long id) {
        Cupom coupon = repository.findById(id)
                .orElseThrow(() -> new InvalidCupomException("Cupom não encontrado"));

        if (coupon.isDeleted()) {
            throw new CupomAlreadyDeletedException("Cupom já foi deletado.");
        }

        coupon.setDeleted(true);
        repository.save(coupon);
    }
}

