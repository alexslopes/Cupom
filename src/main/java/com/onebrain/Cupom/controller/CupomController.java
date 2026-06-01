package com.onebrain.Cupom.controller;

import com.onebrain.Cupom.domain.Cupom;
import com.onebrain.Cupom.service.CupomService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cupons")
public class CupomController {

    private final CupomService service;

    public CupomController(CupomService service) {
        this.service = service;
    }

    @PostMapping
    public Cupom create(@RequestBody Cupom coupon) {
        return service.create(coupon);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}