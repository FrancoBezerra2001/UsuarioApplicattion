@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test") // Garante o uso do application-test.properties (H2)
class UserIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Test
    void deveRetornarDetalhesDoUsuarioViaRest() throws Exception {
        // Cenário: Persistindo um usuário real no banco H2
        User user = new User(null, "Fulano", "fulano@email.com");
        user = userRepository.save(user);

        // Ação e Verificação da requisição HTTP
        mockMvc.perform(get("/users/" + user.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Fulano"))
                .andExpect(jsonPath("$.email").value("fulano@email.com"));
    }
}