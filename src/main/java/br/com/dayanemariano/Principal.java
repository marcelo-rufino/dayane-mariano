package br.com.dayanemariano;

public class Principal {
    public static void main(String[] args) {
        Paciente paciente1 = new Paciente("João", "21975757272");
        Paciente paciente2 = new Paciente("Maria", "21986865252");
        Paciente paciente3 = new Paciente("Ana", "21963635656");


        System.out.println(paciente1.getNome());

        System.out.println(paciente1.getTelefone());
    }
}
