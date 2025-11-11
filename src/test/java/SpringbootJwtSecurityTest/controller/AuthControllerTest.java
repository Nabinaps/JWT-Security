package SpringbootJwtSecurityTest.controller;
import SpringbootJwtSecurityTest.entity.User;
import SpringbootJwtSecurityTest.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class AuthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

//    @Autowired(required = false)
//    private RoleRepository roleRepository;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
//        if (roleRepository != null) roleRepository.deleteAll();

        // create a user with username=admin and password=password
        User u = new User();
        u.setUsername("admin");
        u.setPassword(passwordEncoder.encode("password"));
        u.setEmail("admin@test.com");
        userRepository.save(u);
    }

    @Test
    void login_success_returnsToken() throws Exception {
        String body = """
                {"username":"admin","password":"password"}
                """;

        mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists());
    }

    @Test
    void login_badCredentials_returns401() throws Exception {
        String body = """
                {"username":"admin","password":"wrong"}
                """;
        mockMvc.perform(post("/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body))
                .andExpect(status().isUnauthorized());
    }
}
