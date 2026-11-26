/**
 * Exemplo de Herança e Polimorfismo em Java.
 *
 * Executar (Java 16+): java ExemploHeranca.java
 */
public class ExemploHeranca {

    public static void main(String[] args) {

        // ===== 1. HERANÇA BÁSICA =====
        System.out.println("=== Herança ===");
        Cachorro rex = new Cachorro("Rex");
        rex.dormir();            // herdado de Animal
        rex.emitirSom();         // sobrescrito em Cachorro
        rex.buscarBolinha();     // exclusivo de Cachorro

        // ===== 2. POLIMORFISMO =====
        System.out.println("\n=== Polimorfismo ===");
        Animal[] animais = {
            new Cachorro("Rex"),
            new Gato("Mimi"),
            new Passaro("Piu"),
            new Animal("Bicho")
        };

        for (Animal a : animais) {
            a.emitirSom();       // cada objeto responde do seu jeito
        }

        // ===== 3. TIPO ESTÁTICO vs TIPO DINÂMICO =====
        System.out.println("\n=== Estático vs dinâmico ===");
        Animal a = new Cachorro("Thor");   // upcasting
        a.emitirSom();                     // roda a versão de Cachorro
        // a.buscarBolinha();              // ERRO: Animal não conhece esse método

        // ===== 4. INSTANCEOF + DOWNCASTING =====
        System.out.println("\n=== instanceof ===");
        for (Animal animal : animais) {
            if (animal instanceof Cachorro c) {
                c.buscarBolinha();
            } else if (animal instanceof Voador v) {
                v.voar();
            } else {
                System.out.println(animal.getNome() + ": nada de especial");
            }
        }

        // ===== 5. SUPER.METODO() =====
        System.out.println("\n=== super.metodo() ===");
        Filhote filhote = new Filhote("Bolt");
        filhote.emitirSom();

        // ===== 6. ORDEM DOS CONSTRUTORES =====
        System.out.println("\n=== Ordem dos construtores ===");
        new Nivel3();

        // ===== 7. SOBRECARGA =====
        System.out.println("\n=== Sobrecarga ===");
        Calculadora calc = new Calculadora();
        System.out.println("somar(2, 3)       = " + calc.somar(2, 3));
        System.out.println("somar(2.5, 3.5)   = " + calc.somar(2.5, 3.5));
        System.out.println("somar(1, 2, 3)    = " + calc.somar(1, 2, 3));
        System.out.println("somar(2, 3.5)     = " + calc.somar(2, 3.5)); // vai para a de double

        // ===== 8. MÉTODOS DE Object (toString) =====
        System.out.println("\n=== toString herdado de Object ===");
        System.out.println(rex);
    }
}

/* ---------- SUPERCLASSE ---------- */
class Animal {
    protected String nome;

    Animal(String nome) {
        this.nome = nome;
    }

    public String getNome() { return nome; }

    void emitirSom() {
        System.out.println(nome + " faz um som genérico");
    }

    void dormir() {
        System.out.println(nome + " está dormindo");
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{nome=" + nome + "}";
    }
}

/* ---------- SUBCLASSES ---------- */
class Cachorro extends Animal {
    Cachorro(String nome) {
        super(nome);
    }

    @Override
    void emitirSom() {
        System.out.println(nome + " diz: Au au!");
    }

    void buscarBolinha() {
        System.out.println(nome + " buscou a bolinha");
    }
}

class Gato extends Animal {
    Gato(String nome) {
        super(nome);
    }

    @Override
    void emitirSom() {
        System.out.println(nome + " diz: Miau!");
    }
}

interface Voador {
    void voar();
}

class Passaro extends Animal implements Voador {
    Passaro(String nome) {
        super(nome);
    }

    @Override
    void emitirSom() {
        System.out.println(nome + " diz: Piu piu!");
    }

    @Override
    public void voar() {
        System.out.println(nome + " está voando");
    }
}

/* ---------- USANDO super.metodo() ---------- */
class Filhote extends Cachorro {
    Filhote(String nome) {
        super(nome);
    }

    @Override
    void emitirSom() {
        super.emitirSom();                    // versão do Cachorro
        System.out.println(nome + " (filhote) também late fininho!");
    }
}

/* ---------- ORDEM DOS CONSTRUTORES ---------- */
class Nivel1 {
    Nivel1() { System.out.println("Construtor Nivel1"); }
}

class Nivel2 extends Nivel1 {
    Nivel2() { System.out.println("Construtor Nivel2"); }
}

class Nivel3 extends Nivel2 {
    Nivel3() { System.out.println("Construtor Nivel3"); }
}

/* ---------- SOBRECARGA ---------- */
class Calculadora {
    int somar(int a, int b)           { return a + b; }
    double somar(double a, double b)  { return a + b; }
    int somar(int a, int b, int c)    { return a + b + c; }
}

/*
 * ================= EXPERIMENTOS =================
 * 1. Remova o @Override de Gato.emitirSom() e escreva "emitirsom" (minúsculo).
 *    O que acontece com e sem a anotação?
 * 2. Declare "final" em Animal.dormir() e tente sobrescrevê-lo em Gato.
 * 3. Declare "final class Gato" e tente criar uma classe que estenda Gato.
 * 4. Tente (Cachorro) animais[1] e veja o ClassCastException.
 * 5. Crie a classe Peixe (que não faz som) sem alterar o laço do main.
 */
