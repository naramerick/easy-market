package com.nara.marketapi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;

@SpringBootTest
@AutoConfigureMockMvc
public class ProdutoValidationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void deveRetornarErroQuandoNomeEstiverVazio() throws Exception {

        mockMvc.perform(post("/api/produtos")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":\"   \",\"preco\":5.00,\"quantidade\":10}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.nome").value("O nome do produto é obrigatório."));

    }

    @Test
    public void deveRetornarErroQuandoPrecoForNegativo() throws Exception {

        mockMvc.perform(post("/api/produtos")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":\"Biscoito\",\"preco\":-5.00,\"quantidade\":10}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.preco").value("O preço deve ser maior que zero."));

    }

    @Test
    public void deveRetornarErroQuandoQuantidadeForNegativa() throws Exception {

        mockMvc.perform(post("/api/produtos")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":\"Biscoito\",\"preco\":5.00,\"quantidade\":-10}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.quantidade").value("A quantidade não pode ser negativa."));

    }

    @Test
    public void deveAceitarQuantidadeIgualAZero() throws Exception {

        mockMvc.perform(post("/api/produtos")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":\"Biscoito\",\"preco\":5.00,\"quantidade\":0 }"))
            .andExpect(status().isOk());

    }

    @Test 
    public void deveRetornarErroQuandoNomeForNulo() throws Exception {
        mockMvc.perform(post("/api/produtos")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":null,\"preco\":5.00,\"quantidade\":0 }"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.nome").value("O nome do produto é obrigatório."));
    }

    @Test
    public void deveRetornarErroQuandoPrecoForZero() throws Exception {
        mockMvc.perform(post("/api/produtos")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":\"Biscoito\",\"preco\":0.00,\"quantidade\":10 }"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.preco").value("O preço deve ser maior que zero."));
    }

    @Test 
    public void deveRetornarErroQuandoPrecoForNulo() throws Exception {
        mockMvc.perform(post("/api/produtos")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":\"Biscoito\",\"preco\":null,\"quantidade\":10}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.preco").value("O preço é obrigatório."));
    }

    @Test
    public void deveRetornarErroQuandoPrecoForNegativoNoPut() throws Exception {
        mockMvc.perform(put("/api/produtos/1")
        .contentType(APPLICATION_JSON)
        .content("{\"nome\":\"Biscoito\",\"preco\":-5.00,\"quantidade\":10}"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.preco").value("O preço deve ser maior que zero."));

    }

    @Test 
    public void deveRetornarErroQuandoNomeEstiverVazioNoPut() throws Exception {
        mockMvc.perform(put("/api/produtos/1")
        .contentType(APPLICATION_JSON)
        .content("{\"nome\":\"    \",\"preco\": 5.00,\"quantidade\":10}"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.nome").value("O nome do produto é obrigatório."));
    }

    @Test 
    public void deveRetornarErroQuandoNomeEstiverNuloNoPut() throws Exception {
        mockMvc.perform(put("/api/produtos/1")
        .contentType(APPLICATION_JSON)
        .content("{\"nome\":null,\"preco\": 5.00,\"quantidade\":10}"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.nome").value("O nome do produto é obrigatório."));
    }

    @Test
    public void deveRetornarErroQuandoPrecoForZeroNoPut() throws Exception {
        mockMvc.perform(put("/api/produtos/1")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":\"Biscoito\",\"preco\":0.00,\"quantidade\":10 }"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.preco").value("O preço deve ser maior que zero."));
    }

    @Test
    public void deveRetornarErroQuandoPrecoForNuloNoPut() throws Exception {
        mockMvc.perform(put("/api/produtos/1")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":\"Biscoito\",\"preco\":null,\"quantidade\":10}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.preco").value("O preço é obrigatório."));
    }

    @Test
    public void deveRetornarErroQuandoQuantidadeForNegativaNoPut() throws Exception {

        mockMvc.perform(put("/api/produtos/1")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":\"Biscoito\",\"preco\":5.00,\"quantidade\":-10}"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.quantidade").value("A quantidade não pode ser negativa."));

    }

    @Test
    public void deveAceitarQuantidadeIgualAZeroNoPut() throws Exception {

        mockMvc.perform(put("/api/produtos/1")
            .contentType(APPLICATION_JSON)
            .content("{\"nome\":\"Biscoito\",\"preco\":5.00,\"quantidade\":0 }"))
            .andExpect(status().isOk());

    }

    @Test void deveCadastrarProdutoQuandoDadosForemValidos() throws Exception {

        mockMvc.perform(post("/api/produtos")
        .contentType(APPLICATION_JSON)
        .content("{\"nome\":\"Biscoito\",\"preco\":5.00,\"quantidade\":0 }"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Biscoito"));

    }

    @Test
    public void deveAtualizarProdutoQuandoDadosForemValidos() throws Exception {

        mockMvc.perform(put("/api/produtos/1")
        .contentType(APPLICATION_JSON)
        .content("{\"nome\":\"Arroz Integral\",\"preco\":8.50,\"quantidade\":20}"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Arroz Integral"));
    }

    @Test 
    public void deveRetornar404QuandoProdutoNaoExistirNoPut() throws Exception {

        mockMvc.perform(put("/api/produtos/59")
        .contentType(APPLICATION_JSON)
        .content("{\"nome\":\"Arroz Integral\",\"preco\":8.50,\"quantidade\":20}"))
        .andExpect(status().isNotFound());

    }

    @Test 
    public void deveRetornar404QuandoProdutoNaoExistirNoGet() throws Exception {

        mockMvc.perform(get("/api/produtos/59"))
        .andExpect(status().isNotFound());

    }

    @Test 
    public void deveRetornar404QuandoProdutoNaoExistirNoDelete() throws Exception {

        mockMvc.perform(delete("/api/produtos/59"))
        .andExpect(status().isNotFound());

    }

}
