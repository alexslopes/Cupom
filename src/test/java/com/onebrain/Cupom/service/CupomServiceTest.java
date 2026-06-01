package com.onebrain.Cupom.service;

import com.onebrain.Cupom.domain.Cupom;
import com.onebrain.Cupom.exception.CupomAlreadyDeletedException;
import com.onebrain.Cupom.exception.InvalidCupomException;
import com.onebrain.Cupom.repository.CupomRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CupomServiceTest {

    @Autowired
    private CupomRepository repository;

    @Test
    void criarCupomValido() {
        CupomService service = new CupomService(repository);

        Cupom Cupom = new Cupom();
        Cupom.setCode("ABC123");
        Cupom.setDescription("Teste");
        Cupom.setDiscountValue(10.0);
        Cupom.setExpirationDate(LocalDate.now().plusDays(5));
        Cupom.setPublished(true);

        Cupom salvo = service.create(Cupom);

        assertNotNull(salvo.getId());
        assertEquals("ABC123", salvo.getCode());
    }

    @Test
    void cupomComCodigoInvalido() {
        CupomService service = new CupomService(repository);

        Cupom Cupom = new Cupom();
        Cupom.setCode("ABC@1231");
        Cupom.setDescription("Teste");
        Cupom.setDiscountValue(10.0);
        Cupom.setExpirationDate(LocalDate.now().plusDays(5));

        assertThrows(InvalidCupomException.class, () -> service.create(Cupom));
    }

    @Test
    void criarCupomComDescontoMenorQueMinimo() {
        CupomService service = new CupomService(repository);

        Cupom Cupom = new Cupom();
        Cupom.setCode("ABC123");
        Cupom.setDescription("Teste");
        Cupom.setDiscountValue(0.1);
        Cupom.setExpirationDate(LocalDate.now().plusDays(5));

        assertThrows(InvalidCupomException.class, () -> service.create(Cupom));
    }

    @Test
    void criarCupomComDataExpirada() {
        CupomService service = new CupomService(repository);

        Cupom Cupom = new Cupom();
        Cupom.setCode("ABC123");
        Cupom.setDescription("Teste");
        Cupom.setDiscountValue(10.0);
        Cupom.setExpirationDate(LocalDate.now().minusDays(1));

        assertThrows(InvalidCupomException.class, () -> service.create(Cupom));
    }

    @Test
    void softDelete() {
        CupomService service = new CupomService(repository);

        Cupom Cupom = new Cupom();
        Cupom.setCode("ABC123");
        Cupom.setDescription("Teste");
        Cupom.setDiscountValue(10.0);
        Cupom.setExpirationDate(LocalDate.now().plusDays(5));

        Cupom salvo = service.create(Cupom);
        service.delete(salvo.getId());

        Cupom deletado = repository.findById(salvo.getId()).get();
        assertTrue(deletado.isDeleted());
    }

    @Test
    void deletarCupomJaDeletado() {
        CupomService service = new CupomService(repository);

        Cupom Cupom = new Cupom();
        Cupom.setCode("ABC123");
        Cupom.setDescription("Teste");
        Cupom.setDiscountValue(10.0);
        Cupom.setExpirationDate(LocalDate.now().plusDays(5));

        Cupom salvo = service.create(Cupom);
        service.delete(salvo.getId());

        assertThrows(CupomAlreadyDeletedException.class, () -> service.delete(salvo.getId()));
    }
}
