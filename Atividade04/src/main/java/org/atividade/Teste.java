package org.atividade;

public class Teste {
    public static void main(String[] args) {
        Passeio passeio1 = new Passeio(
                "AB1D458",
                "Volkswagen",
                "Gol",
                "Azul",
                1.80f,
                4,
                new Motor(4, 100),
                6
        );

        Passeio passeio2 = new Passeio(
                "XX1010",
                "Volkswagen",
                "Gol",
                "Vermelho",
                1.80f,
                4,
                new Motor(6, 150),
                4
        );

        Passeio passeio3 = new Passeio(
                "ZB1010",
                "Volkswagen",
                "Gol",
                "Cinza",
                1.60f,
                4,
                new Motor(6, 130),
                4
        );

        Passeio passeio4 = new Passeio(
                "XX1010",
                "Volkswagen",
                "Gol",
                "Amarelo",
                2.00f,
                4,
                new Motor(6, 180),
                4
        );

        Passeio passeio5 = new Passeio(
                "XX1078",
                "Volkswagen",
                "Gol",
                "Preto",
                1.20f,
                4,
                new Motor(6, 90),
                6
        );

        Carga carga1 = new Carga(
                "ABC078",
                "Volkswagen",
                "Sedan",
                "Preto",
                0.12f,
                4,
                new Motor(6, 90),
                450,
                1280
        );

        Carga carga2 = new Carga(
                "ABC093",
                "Volkswagen",
                "Sedan",
                "Cinza",
                0.1f,
                4,
                new Motor(4, 100),
                420,
                1200
        );

        Carga carga3 = new Carga(
                "ABC094",
                "Volkswagen",
                "Sedan",
                "Prata",
                0.13f,
                4,
                new Motor(8, 160),
                480,
                1300
        );

        Carga carga4 = new Carga(
                "ABC095",
                "Volkswagen",
                "Sedan",
                "Vermelho",
                0.10f,
                4,
                new Motor(4, 110),
                400,
                1150
        );

        Carga carga5 = new Carga(
                "ABC093",
                "Volkswagen",
                "Sedan",
                "Verde Prata",
                0.13f,
                4,
                new Motor(4, 100),
                420,
                1200
        );

        System.out.println("\nPasseio1");
        System.out.println("Placa "+passeio1.getPlaca());
        System.out.println("Marca "+passeio1.getMarca());
        System.out.println("Modelo "+passeio1.getModelo());
        System.out.println("Cor "+passeio1.getCor());
        System.out.println("Quantidade Rodas "+passeio1.getQtdRodas());
        System.out.println("Velocidade maxima "+passeio1.getVelocMax());
        System.out.println("Passageiros "+passeio1.getQtdPassageiros());
        System.out.println("Potencia "+passeio1.getMotor().getPotencia());
        System.out.println("Qtd Pist "+passeio1.getMotor().getQtdPist());
        System.out.printf("Calcula velocidade maxima %.2f",passeio1.calcVel(passeio1.getVelocMax()));
        System.out.println("\n_____________________________________________________________________");

        System.out.println("\nPasseio2");
        System.out.println("Placa "+passeio2.getPlaca());
        System.out.println("Marca "+passeio2.getMarca());
        System.out.println("Modelo "+passeio2.getModelo());
        System.out.println("Cor "+passeio2.getCor());
        System.out.println("Quantidade Rodas "+passeio2.getQtdRodas());
        System.out.println("Velocidade maxima "+passeio2.getVelocMax());
        System.out.println("Passageiros "+passeio2.getQtdPassageiros());
        System.out.println("Potencia "+passeio2.getMotor().getPotencia());
        System.out.println("Qtd Pist "+passeio2.getMotor().getQtdPist());
        System.out.printf("Calcula velocidade maxima  %.2f",passeio2.calcVel(passeio2.getVelocMax()));
        System.out.println("\n_____________________________________________________________________");

        System.out.println("\nPasseio3");
        System.out.println("Placa "+passeio3.getPlaca());
        System.out.println("Marca "+passeio3.getMarca());
        System.out.println("Modelo "+passeio3.getModelo());
        System.out.println("Cor "+passeio3.getCor());
        System.out.println("Quantidade Rodas "+passeio3.getQtdRodas());
        System.out.println("Velocidade maxima "+passeio3.getVelocMax());
        System.out.println("Passageiros "+passeio3.getQtdPassageiros());
        System.out.println("Potencia "+passeio3.getMotor().getPotencia());
        System.out.println("Qtd Pist "+passeio3.getMotor().getQtdPist());
        System.out.printf("Calcula velocidade maxima %.2f",passeio3.calcVel(passeio3.getVelocMax()));
        System.out.println("\n_____________________________________________________________________");

        System.out.println("\nPasseio4");
        System.out.println("Placa "+passeio4.getPlaca());
        System.out.println("Marca "+passeio4.getMarca());
        System.out.println("Modelo "+passeio4.getModelo());
        System.out.println("Cor "+passeio4.getCor());
        System.out.println("Quantidade Rodas "+passeio4.getQtdRodas());
        System.out.println("Velocidade maxima "+passeio4.getVelocMax());
        System.out.println("Passageiros "+passeio4.getQtdPassageiros());
        System.out.println("Potencia "+passeio4.getMotor().getPotencia());
        System.out.println("Qtd Pist "+passeio4.getMotor().getQtdPist());
        System.out.printf("Calcula velocidade maxima %.2f",passeio4.calcVel(passeio4.getVelocMax()));
        System.out.println("\n_____________________________________________________________________");

        System.out.println("\nPasseio5");
        System.out.println("Placa "+passeio5.getPlaca());
        System.out.println("Marca "+passeio5.getMarca());
        System.out.println("Modelo "+passeio5.getModelo());
        System.out.println("Cor "+passeio5.getCor());
        System.out.println("Quantidade Rodas "+passeio5.getQtdRodas());
        System.out.println("Velocidade maxima "+passeio5.getVelocMax());
        System.out.println("Passageiros "+passeio5.getQtdPassageiros());
        System.out.println("Potencia "+passeio5.getMotor().getPotencia());
        System.out.println("Qtd Pist "+passeio5.getMotor().getQtdPist());
        System.out.printf("Calcula velocidade maxima %.2f",passeio5.calcVel(passeio5.getVelocMax()));
        System.out.println("\n_____________________________________________________________________");

        System.out.println("\nCarga1");
        System.out.println("Placa "+carga1.getPlaca());
        System.out.println("Marca "+carga1.getMarca());
        System.out.println("Modelo "+carga1.getModelo());
        System.out.println("Cor "+carga1.getCor());
        System.out.println("Quantidade Rodas "+carga1.getQtdRodas());
        System.out.println("Velocidade maxima "+carga1.getVelocMax());
        System.out.println("Carga Max "+carga1.getCargaMax());
        System.out.println("Tara "+carga1.getTara());
        System.out.println("Potencia "+carga1.getMotor().getPotencia());
        System.out.println("Qtd Pist "+carga1.getMotor().getQtdPist());
        System.out.printf("Calcula velocidade maxima %.2f",carga1.calcVel(carga1.getVelocMax()));
        System.out.println("\n_____________________________________________________________________");

        System.out.println("\nCarga2");
        System.out.println("Placa "+carga2.getPlaca());
        System.out.println("Marca "+carga2.getMarca());
        System.out.println("Modelo "+carga2.getModelo());
        System.out.println("Cor "+carga2.getCor());
        System.out.println("Quantidade Rodas "+carga2.getQtdRodas());
        System.out.println("Velocidade maxima "+carga2.getVelocMax());
        System.out.println("Carga Max "+carga2.getCargaMax());
        System.out.println("Tara "+carga2.getTara());
        System.out.println("Potencia "+carga2.getMotor().getPotencia());
        System.out.println("Qtd Pist "+carga2.getMotor().getQtdPist());
        System.out.printf("Calcula velocidade maxima %.2f",carga2.calcVel(carga2.getVelocMax()));
        System.out.println("\n_____________________________________________________________________");

        System.out.println("\nCarga3");
        System.out.println("Placa "+carga3.getPlaca());
        System.out.println("Marca "+carga3.getMarca());
        System.out.println("Modelo "+carga3.getModelo());
        System.out.println("Cor "+carga3.getCor());
        System.out.println("Quantidade Rodas "+carga3.getQtdRodas());
        System.out.println("Velocidade maxima "+carga3.getVelocMax());
        System.out.println("Carga Max "+carga3.getCargaMax());
        System.out.println("Tara "+carga3.getTara());
        System.out.println("Potencia "+carga3.getMotor().getPotencia());
        System.out.println("Qtd Pist "+carga3.getMotor().getQtdPist());
        System.out.printf("Calcula velocidade maxima %.2f",carga3.calcVel(carga3.getVelocMax()));
        System.out.println("\n_____________________________________________________________________");

        System.out.println("\nCarga4");
        System.out.println("Placa "+carga4.getPlaca());
        System.out.println("Marca "+carga4.getMarca());
        System.out.println("Modelo "+carga4.getModelo());
        System.out.println("Cor "+carga4.getCor());
        System.out.println("Quantidade Rodas "+carga4.getQtdRodas());
        System.out.println("Velocidade maxima "+carga4.getVelocMax());
        System.out.println("Carga Max "+carga4.getCargaMax());
        System.out.println("Tara "+carga4.getTara());
        System.out.println("Potencia "+carga4.getMotor().getPotencia());
        System.out.println("Qtd Pist "+carga4.getMotor().getQtdPist());
        System.out.printf("Calcula velocidade maxima %.2f",carga4.calcVel(carga4.getVelocMax()));
        System.out.println("\n_____________________________________________________________________");

        System.out.println("\nCarga5");
        System.out.println("Placa "+carga5.getPlaca());
        System.out.println("Marca "+carga5.getMarca());
        System.out.println("Modelo "+carga5.getModelo());
        System.out.println("Cor "+carga5.getCor());
        System.out.println("Quantidade Rodas "+carga5.getQtdRodas());
        System.out.println("Velocidade maxima "+carga5.getVelocMax());
        System.out.println("Carga Max "+carga5.getCargaMax());
        System.out.println("Tara "+carga5.getTara());
        System.out.println("Potencia "+carga5.getMotor().getPotencia());
        System.out.println("Qtd Pist "+carga5.getMotor().getQtdPist());
        System.out.printf("Calcula velocidade maxima %.2f",carga5.calcVel(carga5.getVelocMax()));
        System.out.println("\n_____________________________________________________________________");
    }


}