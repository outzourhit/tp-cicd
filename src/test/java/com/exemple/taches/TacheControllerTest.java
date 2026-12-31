package com.exemple.taches;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(TacheController.class)
class TacheControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TacheRepository taches;

    @Test
    void laPageDAccueilRepond() throws Exception {
        when(taches.findAllByOrderByIdAsc()).thenReturn(List.of());

        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"));
    }

    @Test
    void ajouterEnregistreLaTache() throws Exception {
        mockMvc.perform(post("/taches").param("titre", "Apprendre Git"))
                .andExpect(redirectedUrl("/"));

        verify(taches).save(any(Tache.class));
    }

    @Test
    void unTitreVideNEstPasEnregistre() throws Exception {
        mockMvc.perform(post("/taches").param("titre", "   "))
                .andExpect(redirectedUrl("/"));

        verify(taches, never()).save(any(Tache.class));
    }
}

