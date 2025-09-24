package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.Distribution;
import com.Feeding.Schoolfedding.dto.request.CreateDistributionDTO;
import com.Feeding.Schoolfedding.dto.response.DistributionResponseDTO;
import com.Feeding.Schoolfedding.repository.DistributionRepository;
import com.Feeding.Schoolfedding.service.DistributionWorkflowService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/distributions")
public class DistributionController extends BasicCrudController<Distribution> {
    private final DistributionWorkflowService service;
    public DistributionController(DistributionRepository repo, DistributionWorkflowService service) {
        super(repo); this.service = service;
    }

    @PostMapping("/distribute")
    public DistributionResponseDTO distribute(@Valid @RequestBody CreateDistributionDTO dto) {
        return service.distribute(dto);
    }
}
