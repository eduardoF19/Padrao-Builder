package padroescriacao.builder;

public class CarroBuilder {

    private Carro carro;

    public CarroBuilder() {
        carro = new Carro();
    }

    public Carro build() {

        if (carro.getPlaca().equals("")) {
            throw new IllegalArgumentException("Placa inválida");
        }

        if (carro.getModelo().equals("")) {
            throw new IllegalArgumentException("Modelo inválido");
        }

        return carro;
    }

    public CarroBuilder setPlaca(String placa) {
        carro.setPlaca(placa);
        return this;
    }

    public CarroBuilder setModelo(String modelo) {
        carro.setModelo(modelo);
        return this;
    }

    public CarroBuilder setMarca(String marca) {
        carro.setMarca(marca);
        return this;
    }

    public CarroBuilder setAno(int ano) {
        carro.setAno(ano);
        return this;
    }

    public CarroBuilder setCor(String cor) {
        carro.setCor(cor);
        return this;
    }

    public CarroBuilder setMotor(String motor) {
        carro.setMotor(motor);
        return this;
    }
}