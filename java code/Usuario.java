import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Usuario.java
public abstract class Usuario {
    private String nome;
    private String email;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }

    public abstract double calcularDesconto(double valor);
}

class Cliente extends Usuario {
    public Cliente(String nome, String email) {
        super(nome, email);
    }

    @Override
    public double calcularDesconto(double valor) {
        return valor; // sem desconto
    }
}

class ClienteVIP extends Usuario {
    public ClienteVIP(String nome, String email) {
        super(nome, email);
    }

    @Override
    public double calcularDesconto(double valor) {
        return valor * 0.90; // 10% de desconto
    }
}


