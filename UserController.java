package com.nivi.userapi;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;
    public UserController(UserService service) { this.service = service; }

    @GetMapping public List<User> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public User getOne(@PathVariable Long id) { return service.getById(id); }
    @PostMapping public User create(@Valid @RequestBody User u) { return service.create(u); }
    @PutMapping("/{id}") public User update(@PathVariable Long id, @Valid @RequestBody User u) { return service.update(id, u); }
    @DeleteMapping("/{id}") public String delete(@PathVariable Long id) { service.delete(id); return "Deleted!"; }
}
