/*
Criadores:
Eduardo Leite Ribeiro
Camila Santos de Barros

PARTE DO EDUARDO
CLASSE - JOGADOR
*/

import java.util.Scanner;
public class Jogador {
    private String nome;
    private Tabuleiro meuTabuleiro;
    private Tabuleiro mapaDeTiros;
    private int naviosRestantes;
    private int colocados;
    private static final int TOTAL_NAVIOS = 5;
    
    //CONSTRUTOR DO TABULEIRO DO TAMANHO MENCIONADO
    public Jogador(String nome, int linhas, int colunas){
        this.nome = nome;
        this.meuTabuleiro = new Tabuleiro(linhas,colunas);
        this.mapaDeTiros = new Tabuleiro(linhas, colunas);
        this.naviosRestantes = TOTAL_NAVIOS;
        
    }
    
    //POSICIONAR NAVIOS
    public void posicionarNavios(Scanner sc) {
        System.out.println ("Jogador " + nome + " - Posicione seus " + TOTAL_NAVIOS + " navios (tamanho de 1x1)");
        
        while (colocados < TOTAL_NAVIOS) {
            meuTabuleiro.imprimirParaPlayers();
            System.out.printf("Navios posicionados: %d/%d\n", colocados, TOTAL_NAVIOS);
            
            System.out.print("Digite linha: ");
            int linha = lerInteiroSeguro(sc);
            System.out.print("Digite coluna: ");
            int coluna = lerInteiroSeguro(sc);
            
            //VALIDAÇÃO DE LIMITES
            if (!meuTabuleiro.dentroDoLimite(linha, coluna)) {
                System.out.println("Coordenada fora do tabuleiro. Tente novamente.");
                continue;
            }
            
            //VERIFICAR SE JA TEM NAVIO ALI
            if (!meuTabuleiro.podeColocarNavio(linha, coluna)) {
                System.out.println("Ja existe um navio nessa posicao. Escolha outra.");
                continue;
            }
            
            //AO PASSAR DA VALIDAÇÃO
            meuTabuleiro.colocarNavio(linha, coluna);
            colocados++;
        }
        
        System.out.println("Todos os navios posicionados para " + nome + "!\n");
    }
    
    //ATACAR OPONENTE
    public String atacar(Scanner sc, Jogador oponente) {
        System.out.println(nome + ", eh a sua vez de atacar");
        mapaDeTiros.imprimirMapaDeTiros();
        
        while (true) {
            System.out.print("Digite linha do ataque: ");
            int linhas = lerInteiroSeguro(sc);
            System.out.print("Digite coluna do ataque: ");
            int coluna = lerInteiroSeguro(sc);
            
            //VALIDAÇÃO DE LIMITES 
            if (!mapaDeTiros.dentroDoLimite(linhas, coluna)) {
                System.out.println("Coordenada fora do tabuleiro. Tente novamente");
                continue;
                
            }
            
            //VERIFICAR SE JA FOI ATIRADO EM TAL OPÇÃO
            int resultado = oponente.meuTabuleiro.receberTiro(linhas, coluna);
            
            if (resultado == -2) {
                System.out.println("Coordenada invalida (fora do tabuleiro. Tente novamente");
            } else if (resultado == -1) {
                System.out.println("Voce ja atirou essa posicao antes. Escolha outra.");
            } else if (resultado == 0) {
                mapaDeTiros.marcarErro(linhas, coluna);
                return "Agua!";
            } else if (resultado == 1) {
                mapaDeTiros.marcarAcerto(linhas, coluna);
                oponente.decrementarNavios();
                return "Acertou! Navio destruido";
            } else {
                return "Resultado Inesperado: " + resultado;
            }
        }
    }
    
    //PERDEU
    public boolean perdeu(){
        return this.naviosRestantes <= 0;
    }
    
    //MOSTRAR TABULEIRO NOS TURNOS
    public void mostrarTabuleiros(){
        System.out.println("---- " + nome + " ----");
        System.out.println("Seu tabuleiro");
        meuTabuleiro.imprimirParaPlayers();
        System.out.println("\nSeu mapa de tiros:");
        mapaDeTiros. imprimirMapaDeTiros();
    }
    
    //AUXILIAR PARA DECRETAR NAVIOS ACERTADOS
    private void decrementarNavios() {
        this.naviosRestantes = Math.max(0, this.naviosRestantes - 1);
    }
    
    //AUXILIAR NA LEITURA DE INTEIROS (Auxiliado pela IA)
    private int lerInteiroSeguro(Scanner sc) {
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Entrada invalida. Digite um numero inteiro: ");
        }
        return sc.nextInt();
    }
    
    //GATTERS (Auxiliado pela IA)
    public String getNome() { return nome; }
    public int getNaviosRestantes() { return naviosRestantes; }
}

