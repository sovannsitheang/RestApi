package kh.edu.istad.restapi.service;


import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {


    UserResponse updateById(UUID id, UserUpdateRequest userUpdateRequest);


    UserResponse create(UserCreateRequest userCreateRequest);

    Page<UserResponse> getAllWithPaging(int pageNumber, int pageSize);


    // logic here

    List<UserResponse> getAll();

    UserResponse getById(UUID id);

}