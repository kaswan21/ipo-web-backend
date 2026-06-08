package com.ipo.ipomanagementplatform.controller;

import com.ipo.ipomanagementplatform.dto.IpoRequestDto;
import com.ipo.ipomanagementplatform.dto.IpoResponseDto;
import com.ipo.ipomanagementplatform.entity.IpoStatus;
import com.ipo.ipomanagementplatform.service.IpoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/ipos")
public class IpoController {

    private final IpoService ipoService;

    public IpoController(IpoService ipoService) {
        this.ipoService = ipoService;
    }

    @PostMapping
    public ResponseEntity<IpoResponseDto> createIpo(@Valid @RequestBody IpoRequestDto requestDto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ipoService.createIpo(requestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<IpoResponseDto> getIpoById(@PathVariable Long id) {
        return ResponseEntity.ok(ipoService.getIpoById(id));
    }

    @GetMapping
    public ResponseEntity<List<IpoResponseDto>> getAllIpos() {
        return ResponseEntity.ok(ipoService.getAllIpos());
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<IpoResponseDto>> getIposByStatus(@PathVariable IpoStatus status) {
        return ResponseEntity.ok(ipoService.getIposByStatus(status));
    }

    @GetMapping("/company/{companyId}")
    public ResponseEntity<List<IpoResponseDto>> getIposByCompanyId(@PathVariable Long companyId) {
        return ResponseEntity.ok(ipoService.getIposByCompanyId(companyId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IpoResponseDto> updateIpo(
            @PathVariable Long id,
            @Valid @RequestBody IpoRequestDto requestDto
    ) {
        return ResponseEntity.ok(ipoService.updateIpo(id, requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIpo(@PathVariable Long id) {
        ipoService.deleteIpo(id);
        return ResponseEntity.noContent().build();
    }
}
