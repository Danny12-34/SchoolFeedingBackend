package com.Feeding.Schoolfedding.service;

import com.Feeding.Schoolfedding.domain.entity.*;
import com.Feeding.Schoolfedding.domain.enums.RequestStatus;
import com.Feeding.Schoolfedding.dto.request.CreateRequestDTO;
import com.Feeding.Schoolfedding.dto.response.RequestResponseDTO;
import com.Feeding.Schoolfedding.repository.*;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RequestWorkflowService {
    private final SchoolRepository schoolRepo;
    private final FoodItemRepository foodRepo;
    private final RequestRepository requestRepo;
    private final RequestItemRepository requestItemRepo;
    private final ModelMapper mapper;

    @Transactional
    public RequestResponseDTO createRequest(CreateRequestDTO dto) {
        School school = schoolRepo.findById(dto.getSchoolId()).orElseThrow();
        Request req = Request.builder()
                .school(school)
                .urgency(dto.getUrgency())
                .status(RequestStatus.SUBMITTED)
                .build();
        requestRepo.save(req);
        dto.getItems().forEach(i -> {
            FoodItem fi = foodRepo.findById(i.getFoodItemId()).orElseThrow();
            RequestItem ri = RequestItem.builder().request(req).foodItem(fi).quantity(i.getQuantity()).build();
            requestItemRepo.save(ri);
            req.getItems().add(ri);
        });
        requestRepo.save(req);
        RequestResponseDTO out = mapper.map(req, RequestResponseDTO.class);
        out.setSchoolId(req.getSchool().getId());
        return out;
    }
}
