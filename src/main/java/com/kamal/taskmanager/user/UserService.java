package com.kamal.taskmanager.user;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder)
    {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse register(AuthRequest request)
    {
        if (repository.findByEmail(request.email()).isPresent()){
            throw new EmailAlreadyExistsException(request.email());
        }
        User user = new User();
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        User saved =  repository.save(user);
        return new UserResponse(saved.getId(), saved.getEmail());
    }


}

/* findByEmail(...).isPresent() Why: we check for a duplicate first so the user gets a clear message, not a raw database error from the unique constraint.
passwordEncoder.encode(...) Why: only the BCrypt hash is stored, so the real password is never saved.
 */