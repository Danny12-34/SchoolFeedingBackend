package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.Request;
import com.Feeding.Schoolfedding.dto.request.CreateRequestDTO;
import com.Feeding.Schoolfedding.dto.response.RequestResponseDTO;
import com.Feeding.Schoolfedding.repository.RequestRepository;
import com.Feeding.Schoolfedding.service.RequestWorkflowService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/requests")
public class RequestController extends BasicCrudController<Request> {
    private final RequestWorkflowService service;
    public RequestController(RequestRepository repo, RequestWorkflowService service) {
        super(repo); this.service = service;
    }

    @PostMapping("/submit")
    public RequestResponseDTO submit(@Valid @RequestBody CreateRequestDTO dto) {
        return service.createRequest(dto);
    }
}
