package com.nivi.userapi;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }
    public List<User> getAll() { return repo.findAll(); }
    public User getById(Long id) { return repo.findById(id).orElseThrow(() -> new RuntimeException("User not found: " + id)); }
    public User create(User u) { return repo.save(u); }
    public User update(Long id, User u) {
        User old = getById(id);
        old.setName(u.getName()); old.setEmail(u.getEmail()); old.setRole(u.getRole());
        return repo.save(old);
    }
    public void delete(Long id) { repo.deleteById(id); }
}
