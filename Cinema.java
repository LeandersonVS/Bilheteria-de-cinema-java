import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Hierarquia de ingressos de cinema: Ingresso, MeiaEntrada e IngressoFamilia.
 *
 * Executar (Java 11+): java Cinema.java
 */
public class Cinema {

    private static final double VALOR_INTEIRA = 50.00;
    private static final double VALOR_MEIA_ENTRADA = 25.00;
    private static final double VALOR_FAMILIA = 60.00;

    public static void main(String[] args) {
        List<Ingresso> ingressos = new ArrayList<>();

        while (true) {
            String nomeFilme;
            while (true) {
                nomeFilme = JOptionPane.showInputDialog(
                        null,
                        "Digite o nome do filme:",
                        "Venda de ingressos",
                        JOptionPane.QUESTION_MESSAGE);

                if (nomeFilme == null) {
                    return;
                }

                nomeFilme = nomeFilme.trim();
                if (!nomeFilme.isBlank()) {
                    break;
                }
                JOptionPane.showMessageDialog(
                        null,
                        "O nome do filme não pode ficar vazio.",
                        "Entrada inválida",
                        JOptionPane.WARNING_MESSAGE);
            }

            String[] opcoesAudio = {"Dublado", "Legendado"};
            int opcaoAudio = JOptionPane.showOptionDialog(
                    null,
                    "Escolha o áudio:",
                    "Tipo de áudio",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opcoesAudio,
                    opcoesAudio[0]);
            if (opcaoAudio == JOptionPane.CLOSED_OPTION) {
                return;
            }
            Audio audio = opcaoAudio == 0 ? Audio.DUBLADO : Audio.LEGENDADO;

            String[] opcoesIngresso = {
                "Inteira - " + formatarValor(VALOR_INTEIRA),
                "Meia entrada - " + formatarValor(VALOR_MEIA_ENTRADA),
                "Família - " + formatarValor(VALOR_FAMILIA) + " por pessoa"
            };
            int opcaoIngresso = JOptionPane.showOptionDialog(
                    null,
                    "Escolha o tipo de ingresso:",
                    "Tipo de ingresso",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opcoesIngresso,
                    opcoesIngresso[0]);
            if (opcaoIngresso == JOptionPane.CLOSED_OPTION) {
                return;
            }

            Ingresso ingresso;
            if (opcaoIngresso == 1) {
                int quantidade = lerQuantidade("Quantas pessoas pagarão meia entrada?");
                if (quantidade == 0) {
                    return;
                }
                ingresso = new MeiaEntrada(VALOR_MEIA_ENTRADA, nomeFilme, audio, quantidade);
            } else if (opcaoIngresso == 2) {
                int numeroPessoas = lerQuantidade("Quantas pessoas fazem parte do ingresso família?");
                if (numeroPessoas == 0) {
                    return;
                }
                ingresso = new IngressoFamilia(VALOR_FAMILIA, nomeFilme, audio, numeroPessoas);
            } else {
                int quantidade = lerQuantidade("Quantas pessoas pagarão inteira?");
                if (quantidade == 0) {
                    return;
                }
                ingresso = new Ingresso(VALOR_INTEIRA, nomeFilme, audio, quantidade);
            }

            int confirmarIngresso = JOptionPane.showConfirmDialog(
                    null,
                    "Confira os dados e o preço antes de confirmar:\n\n" + ingresso
                            + "\n\nDeseja confirmar este ingresso?",
                    "Confirmar ingresso",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (confirmarIngresso == JOptionPane.YES_OPTION) {
                ingressos.add(ingresso);
                JOptionPane.showMessageDialog(
                        null,
                        "Ingresso adicionado:\n" + ingresso,
                        "Venda registrada",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(
                        null,
                        "Ingresso não adicionado.",
                        "Venda cancelada",
                        JOptionPane.INFORMATION_MESSAGE);
            }

            int continuar = JOptionPane.showConfirmDialog(
                    null,
                    "Deseja adicionar outro ingresso?",
                    "Continuar",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (continuar != JOptionPane.YES_OPTION) {
                break;
            }
        }

        if (ingressos.isEmpty()) {
            JOptionPane.showMessageDialog(
                    null,
                    "Nenhum ingresso foi confirmado.",
                    "Resumo da compra",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        double total = 0;
        StringBuilder resumo = new StringBuilder("=== Resumo da compra ===\n");
        for (Ingresso ingresso : ingressos) {
            total += ingresso.valorReal();
            resumo.append(ingresso).append("\n");
        }

        resumo.append(String.format("%nTotal arrecadado: R$ %.2f", total));
        JOptionPane.showMessageDialog(
                null,
                resumo.toString(),
                "Resumo da compra",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static int lerQuantidade(String mensagem) {
        while (true) {
            String resposta = JOptionPane.showInputDialog(
                    null,
                    mensagem,
                    "Quantidade de pessoas",
                    JOptionPane.QUESTION_MESSAGE);
            if (resposta == null) {
                return 0;
            }

            try {
                int quantidade = Integer.parseInt(resposta.trim());
                if (quantidade >= 1) {
                    return quantidade;
                }
            } catch (NumberFormatException exception) {
                // Exibe a mesma validação para texto e números inválidos.
            }

            JOptionPane.showMessageDialog(
                    null,
                    "Digite um número inteiro maior ou igual a 1.",
                    "Entrada inválida",
                    JOptionPane.WARNING_MESSAGE);
        }
    }

    private static String formatarValor(double valor) {
        return String.format("R$ %.2f", valor);
    }
}

/* ---------- Enum: dublado ou legendado ---------- */
enum Audio {
    DUBLADO, LEGENDADO
}

/* ---------- Classe mãe ---------- */
class Ingresso {
    private final double valor;
    private final String nomeFilme;
    private final Audio audio;
    private final int quantidade;

    public Ingresso(double valor, String nomeFilme, Audio audio) {
        this(valor, nomeFilme, audio, 1);
    }

    public Ingresso(double valor, String nomeFilme, Audio audio, int quantidade) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor não pode ser negativo");
        }
        if (nomeFilme == null || nomeFilme.isBlank()) {
            throw new IllegalArgumentException("Nome do filme obrigatório");
        }
        if (audio == null) {
            throw new IllegalArgumentException("Informe se é dublado ou legendado");
        }
        if (quantidade < 1) {
            throw new IllegalArgumentException("A quantidade deve ser pelo menos 1");
        }
        this.valor = valor;
        this.nomeFilme = nomeFilme;
        this.audio = audio;
        this.quantidade = quantidade;
    }

    public double getValor() { return valor; }
    public String getNomeFilme() { return nomeFilme; }
    public Audio getAudio() { return audio; }
    public int getQuantidade() { return quantidade; }

    // Ingresso comum: paga o valor inteiro
    public double valorReal() {
        return valor * quantidade;
    }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | quantidade: %d | valor unitário: R$ %.2f | valor real: R$ %.2f",
                getClass().getSimpleName(), nomeFilme, audio, quantidade, valor, valorReal());
    }
}

/* ---------- Meia entrada: metade do valor ---------- */
class MeiaEntrada extends Ingresso {

    public MeiaEntrada(double valor, String nomeFilme, Audio audio) {
        super(valor, nomeFilme, audio);
    }

    public MeiaEntrada(double valor, String nomeFilme, Audio audio, int quantidade) {
        super(valor, nomeFilme, audio, quantidade);
    }

    @Override
    public double valorReal() {
        return getValor() * getQuantidade();
    }
}

/* ---------- Ingresso família: valor x pessoas, 5% off se > 3 ---------- */
class IngressoFamilia extends Ingresso {

    public IngressoFamilia(double valor, String nomeFilme, Audio audio, int numeroPessoas) {
        super(valor, nomeFilme, audio, numeroPessoas);
    }

    public int getNumeroPessoas() { return getQuantidade(); }

    @Override
    public double valorReal() {
        double total = getValor() * getNumeroPessoas();
        if (getNumeroPessoas() > 3) {
            total = total * 0.95;          // 5% de desconto
        }
        return total;
    }
}

