package com.learn.userservice;

import com.learn.userservice.exception.UserDuplicationException;
import com.learn.userservice.exception.UserNotFoundException;
import com.learn.userservice.exception.UserValidationException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
class UserService {
    private final UserRepository userRepository;

    @Transactional
    public User createUser(User user) {
        if (user == null) throw new UserValidationException("User cannot be null");
        user.setId(null);
        user.setName(user.getName().trim());
        user.setEmail(user.getEmail().trim().toLowerCase());
        user.setPhone(user.getPhone().trim());

        if (userRepository.existsByEmail(user.getEmail())) throw new UserDuplicationException("Email already exists");
        if (userRepository.existsByPhone(user.getPhone())) throw new UserDuplicationException("Phone already exists");

        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public UserProfileInternalDto getUserByIdInternal(Long id) {
        User user = getUserById(id);
        return new UserProfileInternalDto(user.getId(), user.getName(),
                user.getCreditScore(), user.getAnnualIncome(),
                user.getTotalAssets()
        );
    }
}
