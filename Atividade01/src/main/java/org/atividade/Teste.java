package org.atividade;

public class Teste {
    public static void main(String[] args) {
        Veiculo veiculo01 = new Veiculo();
        veiculo01.setPlaca("AB1D123");
        veiculo01.setMarca("Volkswagen");
        veiculo01.setModelo("Gol");
        veiculo01.setCor("Azul");
        veiculo01.setVelocMax(180f);
        veiculo01.setQtdRodas(4);
        veiculo01.getMotor().setQtdPist(4);
        veiculo01.getMotor().setPotencia(100);

        Veiculo veiculo02 = new Veiculo();
        veiculo02.setPlaca("XX0101");
        veiculo02.setMarca("Toyota");
        veiculo02.setModelo("Corolla 25");
        veiculo02.setCor("Preto");
        veiculo02.setVelocMax(190f);
        veiculo02.setQtdRodas(4);
        veiculo02.getMotor().setQtdPist(4);
        veiculo02.getMotor().setPotencia(150);

        Veiculo veiculo03 = new Veiculo();
        veiculo03.setPlaca("XX0102");
        veiculo03.setMarca("Fiat");
        veiculo03.setModelo("Ducato");
        veiculo03.setCor("Branco");
        veiculo03.setVelocMax(190f);
        veiculo03.setQtdRodas(4);
        veiculo03.getMotor().setQtdPist(4);
        veiculo03.getMotor().setPotencia(180);

        Veiculo veiculo04 = new Veiculo();
        veiculo04.setPlaca("MN0152");
        veiculo04.setMarca("Fiat");
        veiculo04.setModelo("Uno");
        veiculo04.setCor("Vermelho");
        veiculo04.setVelocMax(200f);
        veiculo04.setQtdRodas(4);
        veiculo04.getMotor().setQtdPist(5);
        veiculo04.getMotor().setPotencia(200);

        Veiculo veiculo05 = new Veiculo();
        veiculo05.setPlaca("MC0102");
        veiculo05.setMarca("Fiat");
        veiculo05.setModelo("Cronos");
        veiculo05.setCor("Cinza");
        veiculo05.setVelocMax(160f);
        veiculo05.setQtdRodas(4);
        veiculo05.getMotor().setQtdPist(5);
        veiculo05.getMotor().setPotencia(100);

        System.out.println("Veiculo 1 - StringBuilder:");
        StringBuilder v1 = new StringBuilder();
        v1.append("Placa: ").append(veiculo01.getPlaca()).append("\n")
                .append("Marca: ").append(veiculo01.getMarca()).append("\n")
                .append("Modelo: ").append(veiculo01.getModelo()).append("\n")
                .append("Cor: ").append(veiculo01.getCor()).append("\n")
                .append("Velocidade máxima: ").append(veiculo01.getVelocMax()).append("\n")
                .append("Quantidade de rodas: ").append(veiculo01.getQtdRodas()).append("\n")
                .append("Quantidade pistão: ").append(veiculo01.getMotor().getQtdPist()).append("\n")
                .append("Potência: ").append(veiculo01.getMotor().getPotencia());
        System.out.println(v1.toString());
        System.out.println("_____________________________________________________________________");

        System.out.println("Veiculo 2 - StringBuilder:");
        StringBuilder v2 = new StringBuilder();
        v2.append("Placa: ").append(veiculo02.getPlaca()).append("\n")
                .append("Marca: ").append(veiculo02.getMarca()).append("\n")
                .append("Modelo: ").append(veiculo02.getModelo()).append("\n")
                .append("Cor: ").append(veiculo02.getCor()).append("\n")
                .append("Velocidade máxima: ").append(veiculo02.getVelocMax()).append("\n")
                .append("Quantidade de rodas: ").append(veiculo02.getQtdRodas()).append("\n")
                .append("Quantidade pistão: ").append(veiculo02.getMotor().getQtdPist()).append("\n")
                .append("Potência: ").append(veiculo02.getMotor().getPotencia());
        System.out.println(v2.toString());
        System.out.println("_____________________________________________________________________");

        System.out.println("Veiculo 3 - StringBuilder:");
        StringBuilder v3 = new StringBuilder();
        v3.append("Placa: ").append(veiculo03.getPlaca()).append("\n")
                .append("Marca: ").append(veiculo03.getMarca()).append("\n")
                .append("Modelo: ").append(veiculo03.getModelo()).append("\n")
                .append("Cor: ").append(veiculo03.getCor()).append("\n")
                .append("Velocidade máxima: ").append(veiculo03.getVelocMax()).append("\n")
                .append("Quantidade de rodas: ").append(veiculo03.getQtdRodas()).append("\n")
                .append("Quantidade pistão: ").append(veiculo03.getMotor().getQtdPist()).append("\n")
                .append("Potência: ").append(veiculo03.getMotor().getPotencia());
        System.out.println(v3.toString());
        System.out.println("_____________________________________________________________________");

        System.out.println("Veiculo 4 - StringBuilder:");
        StringBuilder v4 = new StringBuilder();
        v4.append("Placa: ").append(veiculo04.getPlaca()).append("\n")
                .append("Marca: ").append(veiculo04.getMarca()).append("\n")
                .append("Modelo: ").append(veiculo04.getModelo()).append("\n")
                .append("Cor: ").append(veiculo04.getCor()).append("\n")
                .append("Velocidade máxima: ").append(veiculo04.getVelocMax()).append("\n")
                .append("Quantidade de rodas: ").append(veiculo04.getQtdRodas()).append("\n")
                .append("Quantidade pistão: ").append(veiculo04.getMotor().getQtdPist()).append("\n")
                .append("Potência: ").append(veiculo04.getMotor().getPotencia());
        System.out.println(v4.toString());
        System.out.println("_____________________________________________________________________");

        System.out.println("Veiculo 5 - StringBuilder:");
        StringBuilder v5 = new StringBuilder();
        v5.append("Placa: ").append(veiculo05.getPlaca()).append("\n")
                .append("Marca: ").append(veiculo05.getMarca()).append("\n")
                .append("Modelo: ").append(veiculo05.getModelo()).append("\n")
                .append("Cor: ").append(veiculo05.getCor()).append("\n")
                .append("Velocidade máxima: ").append(veiculo05.getVelocMax()).append("\n")
                .append("Quantidade de rodas: ").append(veiculo05.getQtdRodas()).append("\n")
                .append("Quantidade pistão: ").append(veiculo05.getMotor().getQtdPist()).append("\n")
                .append("Potência: ").append(veiculo05.getMotor().getPotencia());
        System.out.println(v5.toString());
        System.out.println("_____________________________________________________________________");
    }
}