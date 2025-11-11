package SpringbootJwtSecurityTest.service;

import SpringbootJwtSecurityTest.entity.User;
import SpringbootJwtSecurityTest.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Mock
    private UserRepository repo;

    @Mock
    private PasswordEncoder encoder;

    @InjectMocks
    private UserService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void register_encodesPasswordAndSaves() {
        User user = new User();
        user.setUsername("bob");
        user.setPassword("raw");

        when(encoder.encode("raw")).thenReturn("encoded");
        when(repo.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

        User saved = service.register(user);

        assertEquals("encoded", saved.getPassword());
        verify(repo, times(1)).save(saved);
    }

    @Test
    void findById_notFound_throws() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        Exception ex = assertThrows(RuntimeException.class, () -> service.findById(99L));
        assertEquals("User not found", ex.getMessage());
    }
}
