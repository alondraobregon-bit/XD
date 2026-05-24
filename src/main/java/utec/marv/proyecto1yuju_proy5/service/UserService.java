package utec.marv.proyecto1yuju_proy5.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utec.marv.proyecto1yuju_proy5.dto.UserResponse;
import utec.marv.proyecto1yuju_proy5.exception.ResourceNotFoundException;
import utec.marv.proyecto1yuju_proy5.mapper.ApiMapper;
import utec.marv.proyecto1yuju_proy5.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final ApiMapper mapper;

    @Transactional(readOnly = true)
    public List<UserResponse> findAll() {
        return userRepository.findAll().stream().map(mapper::toUserResponse).toList();
    }

    @Transactional(readOnly = true)
    public UserResponse findById(Long id) {
        return userRepository.findById(id).map(mapper::toUserResponse)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
