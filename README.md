# Herança e Polimorfismo em Java

# Parte 1: Herança

## O que é
**Herança** permite que uma classe (a **filha**, subclasse) reaproveite atributos e métodos de outra (a **mãe**, superclasse), criando uma relação do tipo **"é um"**.

- Um `Cachorro` **é um** `Animal`.
- Um `Gerente` **é um** `Funcionario`.

Em Java usa-se a palavra `extends`:

```java
class Animal {
    protected String nome;

    Animal(String nome) {
        this.nome = nome;
    }

    void emitirSom() {
        System.out.println("Som genérico");
    }
}

class Cachorro extends Animal {
    Cachorro(String nome) {
        super(nome);                 // chama o construtor da mãe
    }

    @Override
    void emitirSom() {               // sobrescreve o método da mãe
        System.out.println(nome + " diz: Au au!");
    }
}
```

## Regras importantes

- Java só permite **herança simples**: uma classe estende **uma única** classe. (Para "várias heranças" use interfaces.)
- Toda classe herda, direta ou indiretamente, de **`Object`**. É de lá que vêm `toString()`, `equals()` e `hashCode()`.
- **Construtores não são herdados**, mas o da filha **sempre chama o da mãe** primeiro.
- Atributos `private` da mãe **não são acessíveis** diretamente na filha. Use `protected` ou getters.

## `super`
| Uso | Para quê |
|---|---|
| `super(...)` | Chamar o construtor da mãe (precisa ser a **primeira linha** do construtor) |
| `super.metodo()` | Chamar a versão da mãe de um método sobrescrito |
| `super.atributo` | Acessar atributo da mãe (visível) |

```java
@Override
void emitirSom() {
    super.emitirSom();               // executa o da mãe antes
    System.out.println("Au au!");
}
```

## Ordem de execução dos construtores
Ao criar `new Filho()`, a execução vai **de cima para baixo** na hierarquia: primeiro `Avo`, depois `Pai`, depois `Filho`.

```java
class Avo   { Avo()   { System.out.println("Avo"); } }
class Pai extends Avo   { Pai()   { System.out.println("Pai"); } }
class Filho extends Pai { Filho() { System.out.println("Filho"); } }

new Filho();   // Avo, Pai, Filho
```
Se a mãe não tiver construtor sem parâmetros, a filha **precisa** chamar `super(...)` explicitamente.

## Modificadores e herança
| Modificador | Efeito |
|---|---|
| `protected` | Visível na subclasse (e no mesmo pacote) |
| `final` em classe | Impede que ela seja herdada (`final class X`) |
| `final` em método | Impede que seja sobrescrito |
| `abstract` | Obriga as filhas a implementarem |
| `sealed` (Java 17+) | Restringe **quais** classes podem herdar |

---

# Parte 2: Polimorfismo

## O que é
**Polimorfismo** ("muitas formas") é a capacidade de tratar objetos de classes diferentes **pela mesma interface**, e cada um responder à sua maneira.

```java
Animal a1 = new Cachorro("Rex");
Animal a2 = new Gato("Mimi");

a1.emitirSom();   // Rex diz: Au au!
a2.emitirSom();   // Mimi diz: Miau!
```

A variável é do tipo `Animal` (tipo **estático**), mas quem decide qual método roda é o **objeto real** (tipo **dinâmico**), em tempo de execução. Isso se chama **ligação dinâmica** (*dynamic binding*).

## Polimorfismo na prática
```java
Animal[] animais = { new Cachorro("Rex"), new Gato("Mimi"), new Animal("Bicho") };

for (Animal a : animais) {
    a.emitirSom();                   // cada um responde do seu jeito
}
```
Adicionar um `Passaro` não exige mudar o laço. É o princípio **Aberto/Fechado** (O do SOLID).

## Dois tipos de polimorfismo

| | Sobrescrita (*override*) | Sobrecarga (*overload*) |
|---|---|---|
| O que é | Filha redefine método da mãe | Mesmo nome, parâmetros diferentes |
| Onde | Classes diferentes (herança) | Mesma classe |
| Assinatura | **Igual** | **Diferente** |
| Decidido | Em **execução** | Em **compilação** |
| Anotação | `@Override` | Nenhuma |

```java
// Sobrecarga
int somar(int a, int b)            { return a + b; }
double somar(double a, double b)   { return a + b; }
int somar(int a, int b, int c)     { return a + b + c; }
```

> Sempre use `@Override`: se você errar o nome ou os parâmetros, o compilador avisa.

## Upcasting, downcasting e `instanceof`

```java
Animal a = new Cachorro("Rex");   // upcasting (automático, seguro)

// a.buscarBolinha();             // ERRO: Animal não conhece esse método

if (a instanceof Cachorro c) {    // pattern matching (Java 16+)
    c.buscarBolinha();            // downcasting seguro
}

Cachorro c2 = (Cachorro) a;       // downcasting manual (pode lançar ClassCastException)
```

Regra: o **tipo da variável** define o que você pode chamar; o **tipo do objeto** define qual versão roda.

---

# Herança, interface ou composição?

- **Herança** (`extends`): relação "é um" com código compartilhado.
- **Interface** (`implements`): define um **contrato**; uma classe pode implementar várias.
- **Composição**: relação "tem um" (um `Carro` **tem um** `Motor`). Muitas vezes é melhor que herança.

> Princípio de projeto: **"prefira composição à herança"**. Herança cria acoplamento forte: mudar a mãe pode quebrar todas as filhas. Use herança só quando a relação "é um" for realmente verdadeira.

```java
interface Voador { void voar(); }

class Passaro extends Animal implements Voador {
    Passaro(String nome) { super(nome); }
    public void voar() { System.out.println(nome + " voando"); }
}
```

---

## Erros comuns
1. Esquecer o `super(...)` quando a mãe não tem construtor padrão.
2. Usar herança só para reaproveitar código, sem relação "é um".
3. Tentar chamar método exclusivo da filha por uma variável do tipo da mãe.
4. Confundir sobrescrita com sobrecarga.
5. Hierarquias profundas demais (mais de 3 ou 4 níveis dificultam a manutenção).
6. Downcasting sem checar com `instanceof`.

---

# Exemplo prático: venda de ingressos de cinema

O arquivo `Cinema.java` aplica herança e polimorfismo em um programa de venda de ingressos com caixas de diálogo gráficas (`JOptionPane`).

## Hierarquia de classes

- `Ingresso` é a classe mãe e guarda o valor unitário, o nome do filme, o áudio e a quantidade.
- `MeiaEntrada` herda de `Ingresso` e calcula o total pela quantidade de ingressos.
- `IngressoFamilia` herda de `Ingresso` e usa a quantidade como número de pessoas.
- `Audio` é um `enum` com as opções `DUBLADO` e `LEGENDADO`.

O método `valorReal()` é sobrescrito nas subclasses. Assim, ao percorrer uma lista de `Ingresso`, cada objeto calcula seu total de acordo com seu tipo.

## Preços e regras

- Inteira: **R$ 50,00 por pessoa**.
- Meia entrada: **R$ 25,00 por pessoa**.
- Família: **R$ 60,00 por pessoa**.
- Ingressos família para mais de três pessoas recebem **5% de desconto** sobre o total.

O programa solicita o filme, o áudio, o tipo de ingresso e a quantidade de pessoas. Antes de registrar cada ingresso, mostra uma prévia com a quantidade, o valor unitário e o preço final para confirmação. Ao final, exibe os ingressos confirmados e o total da compra.

Entradas vazias ou quantidades inválidas são rejeitadas. Fechar uma caixa de diálogo durante o preenchimento cancela a execução; fechar a confirmação não registra aquele ingresso.

## Como executar o exemplo de cinema

Com Java 11 ou superior e em um ambiente com interface gráfica:

```bash
java Cinema.java
```

Também é possível compilar e executar em duas etapas:

```bash
javac Cinema.java
java Cinema
```

# Arquivos que acompanham este resumo
- `Cinema.java`: exemplo executável de herança, polimorfismo e venda interativa de ingressos.
- `ExemploHeranca.java`: exemplo executável.
- `GabaritoHeranca.java`: soluções dos exercícios. Tente sozinho antes!

# Exercícios

## Exercício 1: Hierarquia de veículos
Crie `Veiculo` (marca, ano) com o método `descrever()`. Crie `Carro` (portas) e `Moto` (cilindradas) que **sobrescrevem** `descrever()` usando `super.descrever()`. Teste com uma lista de `Veiculo`.

## Exercício 2: Folha de pagamento
Crie `Colaborador` (nome, salarioBase) com o método `calcularSalario()`. Crie `Diretor` (bônus de 50%) e `Analista` (bônus de 10%). Em uma lista de `Colaborador`, **some a folha total** usando polimorfismo.

**Desafio:** adicione `Estagiario` (sem bônus) sem alterar o código da soma.

## Exercício 3: Ordem dos construtores
Sem rodar, diga o que será impresso:

```java
class Avo   { Avo()   { System.out.println("Avo"); } }
class Pai extends Avo   { Pai()   { System.out.println("Pai"); } }
class Filho extends Pai { Filho() { System.out.println("Filho"); } }

new Filho();
```
Depois confirme rodando. O que muda se `Pai` tiver só um construtor com parâmetro?

## Exercício 4: Sobrecarga
Crie a classe `Matematica` com três métodos `somar`: dois `int`, dois `double` e três `int`. Chame cada um e descubra o que acontece com `somar(2, 3.5)`.

## Exercício 5: `instanceof`
Crie `Pet`, `Cao` (método `buscar()`) e `Felino` (método `arranhar()`). Percorra uma lista de `Pet`; se for `Cao`, chame `buscar()`; se for `Felino`, chame `arranhar()`. Conte quantos de cada tipo existem.

## Exercício 6: Pergunta de fixação
Por que **não** é uma boa ideia criar `class Pilha extends ArrayList`? O que seria melhor usar? (Dica: composição.)

---

## Como executar no VS Code
1. Salve os arquivos na mesma pasta e abra a pasta no VS Code.
2. Clique no ▶ acima do `main`, ou use `java ExemploHeranca.java`.

> O `instanceof` com variável (`a instanceof Cachorro c`) exige **Java 16+**.


---

##### Desenvolvedor: Leanderson Viana 