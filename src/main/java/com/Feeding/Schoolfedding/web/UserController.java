package com.Feeding.Schoolfedding.web;

import com.Feeding.Schoolfedding.domain.entity.User;
import com.Feeding.Schoolfedding.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController extends BasicCrudController<User> {
    public UserController(UserRepository repo) { super(repo); }
}
