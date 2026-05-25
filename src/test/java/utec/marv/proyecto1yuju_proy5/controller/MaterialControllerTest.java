package utec.marv.proyecto1yuju_proy5.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import utec.marv.proyecto1yuju_proy5.dto.MaterialDtos.MaterialResponse;
import utec.marv.proyecto1yuju_proy5.entity.MaterialType;
import utec.marv.proyecto1yuju_proy5.security.CustomUserDetailsService;
import utec.marv.proyecto1yuju_proy5.security.JwtService;
import utec.marv.proyecto1yuju_proy5.security.SecurityErrorWriter;
import utec.marv.proyecto1yuju_proy5.service.MaterialService;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MaterialController.class)
class MaterialControllerTest {
    @Autowired private MockMvc mockMvc;
    @MockitoBean private MaterialService materialService;
    @MockitoBean private JwtService jwtService;
    @MockitoBean private CustomUserDetailsService userDetailsService;
    @MockitoBean private SecurityErrorWriter securityErrorWriter;

    @Test
    @WithMockUser
    void shouldReturnMaterialsWhenListingPublicEndpoint() throws Exception {
        when(materialService.findAll(null)).thenReturn(List.of(new MaterialResponse(1L, "DBP", "Notes",
                MaterialType.PDF, "Backend", BigDecimal.TEN, "url", null, true, 1L, "ana")));

        mockMvc.perform(get("/api/v1/materials"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("DBP"));
    }
}
