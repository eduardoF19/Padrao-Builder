package padroescriacao.builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarroTest {

    @Test
    void deveRetornarExcecaoParaCarroSemPlaca() {

        try {
            CarroBuilder carroBuilder = new CarroBuilder();
            carroBuilder
                    .setModelo("Civic")
                    .build();

            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Placa inválida", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaCarroSemModelo() {

        try {
            CarroBuilder carroBuilder = new CarroBuilder();
            carroBuilder
                    .setPlaca("ABC-1234")
                    .build();

            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Modelo inválido", e.getMessage());
        }
    }

    @Test
    void deveCriarCarroComSucesso() {

        Carro carro = new CarroBuilder()
                .setPlaca("ABC-1234")
                .setModelo("Civic")
                .setMarca("Honda")
                .setAno(2020)
                .setCor("Preto")
                .setMotor("2.0")
                .build();

        assertNotNull(carro);
        assertEquals("Civic", carro.getModelo());
    }
}