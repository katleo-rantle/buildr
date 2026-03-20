package org.katleo.buildr.company.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.katleo.buildr.company.dto.CompanyRequest;
import org.katleo.buildr.company.dto.CompanyResponse;
import org.katleo.buildr.company.service.CompanyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminCompanyController {

    private final CompanyService companyService;

    @PostMapping("/companies")
    public ResponseEntity<CompanyResponse> create(@RequestBody @Valid CompanyRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(companyService.provisionNewCompany(request));
    }

}
