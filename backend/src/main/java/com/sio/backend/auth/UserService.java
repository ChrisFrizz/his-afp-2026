package com.sio.backend.auth;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
class UserService {

    private final UserRepository users;
    private final RefreshTokenRepository tokens;
    private final PasswordEncoder encoder;


    UserService(UserRepository users,
                RefreshTokenRepository tokens,
                PasswordEncoder encoder) {
        this.users = users;
        this.tokens = tokens;
        this.encoder = encoder;
    }

    List<UserResponseDTO> findAll(){
        return users.findAllByOrderByUsernameAsc()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private User find(Integer id){
        return users.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Utente non trovato"));
    }

    private void check(User u, String username, UserRole role, boolean active){
        if (u.getUsername().equals(username) && (!active || role != u.getRole()))
            throw new IllegalArgumentException("Non puoi disabilitare o cambiare ruolo al tuo account");
    }

    private UserResponseDTO toDTO(User u){
        return new UserResponseDTO(
                u.getId(),
                u.getUsername(),
                u.getRole(),
                u.isActive());
    }

    @Transactional
    public UserResponseDTO create(UserCreateDTO req){

        String username = req.username().trim();
        if (users.existsByUsername(username))
            throw new IllegalArgumentException("Username già in uso");

        User u = new User();
        u.setUsername(username);
        u.setPassword(encoder.encode(req.password()));
        u.setRole(req.role());
        u.setActive(true);

        return toDTO(users.save(u));
    }

    @Transactional
    public UserResponseDTO update(Integer id, UserUpdateDTO req, String username){

        User u = find(id);
        check(u, username, u.getRole(), req.isActive());

        u.setRole(req.role());
        u.setActive(req.isActive());
        if (req.password() != null)
            u.setPassword(encoder.encode(req.password()));
        if (!req.isActive()) tokens.revokeAllByUserId(id);

        return toDTO(u);
    }

    @Transactional
    public UserResponseDTO setStatus(Integer id, boolean active, String username) {

        User u = find(id);
        check(u, username, u.getRole(), active);
        u.setActive(active);
        if (!active) tokens.revokeAllByUserId(id);

        return toDTO(u);
    }
}
