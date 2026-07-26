package org.blackbergx9.unitconverter.controller;

import org.blackbergx9.unitconverter.model.RequestData;
import org.blackbergx9.unitconverter.model.ResponseData;
import org.blackbergx9.unitconverter.service.UnitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/convert")
public class UnitController {

    private final UnitService unitService;

    UnitController(UnitService unitService) {
        this.unitService = unitService;
    }

    @PostMapping
    public ResponseEntity<ResponseData> convert(@RequestBody RequestData data) {
        return unitService.convert(data);
    }
}
