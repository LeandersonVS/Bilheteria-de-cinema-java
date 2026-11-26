import java.util.ArrayList;
import java.util.List;

/**
 * Gabarito dos exercícios de Herança e Polimorfismo.
 * Só consulte depois de tentar sozinho.
 *
 * Executar (Java 16+): java GabaritoHeranca.java
 */
public class GabaritoHeranca {

    public static void main(String[] args) {

        // ===== EXERCÍCIO 1: Veículos =====
        System.out.println("=== Exercício 1 ===");
        List<Veiculo> veiculos = List.of(
            new Veiculo("Genérico", 2000),
            new Carro("Toyota", 2022, 4),
            new Moto("Honda", 2021, 300)
        );
        for (Veiculo v : veiculos) {
            System.out.println(v.descrever());
        }

        // ===== EXERCÍCIO 2: Folha de pagamento =====
        System.out.println("\n=== Exercício 2 ===");
        List<Colaborador> equipe = new ArrayList<>();
        equipe.add(new Diretor("Ana", 10000));
        equipe.add(new Analista("Bruno", 5000));
        equipe.add(new Estagiario("Carla", 2000));   // desafio: nenhuma mudança na soma

        double folha = 0;
        for (Colaborador c : equipe) {
            System.out.printf("%s: R$ %.2f%n", c.getNome(), c.calcularSalario());
            folha += c.calcularSalario();
        }
        System.out.printf("Folha total: R$ %.2f%n", folha);

        // ===== EXERCÍCIO 3: Ordem dos construtores =====
        System.out.println("\n=== Exercício 3 ===");
        System.out.println("Saída esperada: Avo, Pai, Filho");
        new Filho();

        // ===== EXERCÍCIO 4: Sobrecarga =====
        System.out.println("\n=== Exercício 4 ===");
        Matematica m = new Matematica();
        System.out.println(m.somar(2, 3));        // int, int
        System.out.println(m.somar(2.5, 3.5));    // double, double
        System.out.println(m.somar(1, 2, 3));     // três int
        System.out.println(m.somar(2, 3.5));      // 5.5: o int vira double automaticamente

        // ===== EXERCÍCIO 5: instanceof =====
        System.out.println("\n=== Exercício 5 ===");
        List<Pet> pets = List.of(new Cao("Rex"), new Felino("Mimi"),
                                 new Cao("Thor"), new Felino("Nina"), new Cao("Bolt"));
        int caes = 0;
        int felinos = 0;

        for (Pet p : pets) {
            if (p instanceof Cao c) {
                c.buscar();
                caes++;
            } else if (p instanceof Felino f) {
                f.arranhar();
                felinos++;
            }
        }
        System.out.println("Cães: " + caes + " | Felinos: " + felinos);
    }
}

/* ---------- EXERCÍCIO 1 ---------- */
class Veiculo {
    protected String marca;
    protected int ano;

    Veiculo(String marca, int ano) {
        this.marca = marca;
        this.ano = ano;
    }

    String descrever() {
        return marca + " (" + ano + ")";
    }
}

class Carro extends Veiculo {
    private final int portas;

    Carro(String marca, int ano, int portas) {
        super(marca, ano);
        this.portas = portas;
    }

    @Override
    String descrever() {
        return "Carro: " + super.descrever() + ", " + portas + " portas";
    }
}

class Moto extends Veiculo {
    private final int cilindradas;

    Moto(String marca, int ano, int cilindradas) {
        super(marca, ano);
        this.cilindradas = cilindradas;
    }

    @Override
    String descrever() {
        return "Moto: " + super.descrever() + ", " + cilindradas + "cc";
    }
}

/* ---------- EXERCÍCIO 2 ---------- */
class Colaborador {
    private final String nome;
    private final double salarioBase;

    Colaborador(String nome, double salarioBase) {
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    String getNome() { return nome; }
    protected double getSalarioBase() { return salarioBase; }

    double calcularSalario() {
        return salarioBase;
    }
}

class Diretor extends Colaborador {
    Diretor(String nome, double salarioBase) { super(nome, salarioBase); }

    @Override
    double calcularSalario() {
        return getSalarioBase() * 1.50;
    }
}

class Analista extends Colaborador {
    Analista(String nome, double salarioBase) { super(nome, salarioBase); }

    @Override
    double calcularSalario() {
        return getSalarioBase() * 1.10;
    }
}

class Estagiario extends Colaborador {
    Estagiario(String nome, double salarioBase) { super(nome, salarioBase); }
    // Sem bônus: herda calcularSalario() da mãe
}

/* ---------- EXERCÍCIO 3 ----------
 * Saída: Avo, Pai, Filho (de cima para baixo na hierarquia).
 *
 * Se Pai tivesse SÓ um construtor com parâmetro, por exemplo
 * Pai(String x), o Filho() não compilaria: o Java tenta inserir
 * super() automaticamente e não encontra um construtor sem
 * parâmetros. A solução é chamar super("valor") explicitamente
 * na primeira linha do construtor de Filho.
 */
class Avo {
    Avo() { System.out.println("Avo"); }
}

class Pai extends Avo {
    Pai() { System.out.println("Pai"); }
}

class Filho extends Pai {
    Filho() { System.out.println("Filho"); }
}

/* ---------- EXERCÍCIO 4 ---------- */
class Matematica {
    int somar(int a, int b)           { return a + b; }
    double somar(double a, double b)  { return a + b; }
    int somar(int a, int b, int c)    { return a + b + c; }
}

/* ---------- EXERCÍCIO 5 ---------- */
class Pet {
    protected String nome;

    Pet(String nome) { this.nome = nome; }
}

class Cao extends Pet {
    Cao(String nome) { super(nome); }

    void buscar() {
        System.out.println(nome + " buscou a bolinha");
    }
}

class Felino extends Pet {
    Felino(String nome) { super(nome); }

    void arranhar() {
        System.out.println(nome + " arranhou o sofá");
    }
}

/* ---------- EXERCÍCIO 6 (resposta) ----------
 * Pilha extends ArrayList é má ideia porque:
 *  1. Pilha NÃO "é um" ArrayList: uma pilha só deveria permitir
 *     push, pop e peek, mas herdaria add(index, x), remove(index),
 *     set, sort... e quebraria a regra LIFO.
 *  2. Herança expõe toda a API da mãe (violação de encapsulamento).
 *  3. Acopla a Pilha à implementação da ArrayList.
 *
 * O melhor é usar COMPOSIÇÃO: a Pilha TEM uma lista interna
 * (private) e expõe apenas os métodos push, pop e peek.
 * (No JDK, a própria Stack estende Vector, hoje considerado um
 * erro de design; prefira ArrayDeque.)
 */
