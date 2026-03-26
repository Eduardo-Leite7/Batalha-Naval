/*
Criadores:
Eduardo Leite Ribeiro
Camila Santos de Barros
 */

import java.util.Scanner;
public class MAIN {
    public static void main(String[] args){
        //SCANNER ÚNICO
        try (Scanner sc = new Scanner(System.in)) {
            
            System.out.println("=== BATALHA NAVAL ===");
            
            //LER E VALIDAR TAMANHO DO TABULEIRO PERSONALIZADO
            int linhas, colunas;
                    while (true) {
                        System.out.println("Digite o numero de linhas do tabuleiro (minimo 2 ou 3): ");
                        linhas = lerIntSeguro(sc);
                        System.out.println("Digite o numero de colunas do tabuleiro (minimo 2 ou 3)");
                        colunas = lerIntSeguro(sc);
                        
                     //VALIDAÇÃO (PELO MENOS TEM QUE SER 2X3 ou 3X2)
                     
                     if (linhas >= 2 && colunas >=2 && (linhas * colunas) >= 6) {
                         break;
                     } else {
                         System.out.println("Tamanho invalido, o tabuleiro deve ter pelo menos 2x3 (ou 3x2) e ao menos 5 celulas. Tente novamente");
                     }
                    }
            System.out.println("\nTamanho aceito " + linhas + "x" + colunas + "\n");
            
            //CRIAR JOGADORES E TABULEIRO
            System.out.println("Nome do jogador 1: ");
            String nome1 = sc.next();
            System.out.println("Nome do Jogador 2: ");
            String nome2 = sc.next();
            
            Jogador jogador1 = new Jogador(nome1, linhas, colunas);
            Jogador jogador2 = new Jogador(nome2, linhas, colunas);
            
            //POSICIONAMENTO DOS NAVIOS
            System.out.println("\n=== Posicionamento de navios: " + nome1 + " ===");
            System.out.println("Peca para o/a " + nome2 + " olhar para o outro lado");
            jogador1.posicionarNavios(sc);
            solicitarEnter(sc);
            
            //pular linhas para as escolhas do player anterior não ficar a mostra
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            
            System.out.println("\n=== Posicionamento de navios: " + nome2 + " ===");
            System.out.println("Peca para o " + nome2 + " olhar para o outro lado");
            jogador2.posicionarNavios(sc);
            solicitarEnter(sc);
            
            //pular linhas para as escolhas do player anterior não ficar a mostra
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            
            //TURNOS ALTERNADOS (LOOP)
            Jogador [] jogadores = new Jogador[] {jogador1, jogador2};
            int indexAtual = 0;
            
            boolean jogoAtivo = true;
            while (jogoAtivo) {
                Jogador atacante = jogadores[indexAtual];
                Jogador defensor = jogadores[1 - indexAtual];
                
                System.out.println("\n--- Eh a vez de: " + atacante.getNome() + " ---");
                atacante.mostrarTabuleiros();
                
                //ATACAR
                String resultado = atacante.atacar(sc, defensor);
                System.out.println("Resultado: " + resultado);
                
                //CHECAR SE O DEFENSOR PERDEU TODOS OS NAVIOS
                if (defensor.perdeu()) {
                    System.out.println("\n=======================================");
                    System.out.println("FIM DE JOGO! Vencedor: " + atacante.getNome());
                    System.out.println("Parabens!!!");
                    System.out.println("=======================================");
                    jogoAtivo = false;
                    break;
                }
                
                //ALTERNAR JOGADOR
                indexAtual = 1 - indexAtual;
                
                System.out.println("\nPressione ENTER e passe para o proximo jogador (evita que fiquem olhando a tela).");
                solicitarEnter(sc);
                
                //pular linhas para as escolhas do player anterior não ficar a mostra
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
            System.out.println("PARA PLAYER NÃO VER...");
                
            }
            
            System.out.println("\nObrigado por jogar!");
        }
    }
    
    //FUNÇÕES AUXILIARES
    private static int lerIntSeguro(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.println("Entrada invalida. Digite um numero inteiro: ");
        }
        return sc.nextInt();
    }
    
    private static void solicitarEnter(Scanner sc) {
        sc.nextLine();
        System.out.println("Pressione ENTER para continuar...");
        sc.nextLine();
    }        
}

