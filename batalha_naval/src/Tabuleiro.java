// Parte/Código da Camila Santos

public class Tabuleiro {

    private int linhas;
    private int colunas;
    
    // Matriz que guarda o estado do tabuleiro
    //   0 = vazio (água)
    //   1 = navio (não atingido)
    //   2 = navio atingido
    //  -1 = tiro na água (erro)
    private int[][] grid;

    // Constantes retornadas dos tiros (receberTiro)
    
    public static final int TIRO_FORA = -2;   
    public static final int JA_ATIRADO = -1;  
    public static final int AGUA = 0;       
    public static final int ACERTO = 1;      

    // Construtor: criação do tabuleiro que anteriormente se inicializou como 0
    
    public Tabuleiro(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;
        this.grid = new int[linhas][colunas];

        // i = contador de linhas
        // j = contador de colunas
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                this.grid[i][j] = 0;
            }
        }
    }

    // Verificação se as coordenadas estão dentro do limite do tabuleiro
    public boolean dentroDoLimite(int linha, int coluna) {
        return linha >= 0 && linha < linhas && coluna >= 0 && coluna < colunas;
    }

    // true se a célula estiver livre, para o player colocar o seu navio
    public boolean podeColocarNavio(int linha, int coluna) {
        if (!dentroDoLimite(linha, coluna)) {
            return false;
        }
        return this.grid[linha][coluna] == 0;
    }

    // Parte onde o player define onde ficará seus navios && limites
    
    public void colocarNavio(int linha, int coluna) {
        if (!dentroDoLimite(linha, coluna)) {
            throw new IllegalArgumentException("Coordenada fora do tabuleiro");
        }
        if (!podeColocarNavio(linha, coluna)) {
            throw new IllegalStateException("Não eh possivel colocar navio nessa posicao");
        }
        this.grid[linha][coluna] = 1; 
    }

    // Parte que contabiliza o tiro no tabuleiro e atualiza o grid.
    
    public int receberTiro(int linha, int coluna) {
        if (!dentroDoLimite(linha, coluna)) {
            return TIRO_FORA;
        }

        int valor = this.grid[linha][coluna];

        // Se já foi atacado antes: valor == 2 (tiro no navio) ou valor == -1 (tiro na água)
        if (valor == 2 || valor == -1) {
            return JA_ATIRADO;
        }

        if (valor == 1) { // acertou o navio
            this.grid[linha][coluna] = 2; // marca tiro no navio
            return ACERTO;
        } else { // valor == 0 (acertou na água)
            this.grid[linha][coluna] = -1; // marca tiro na água
            return AGUA;
        }
    }

    // Marca um acerto no próprio grid / tabuleiro (mapaDeTiros de um jogador)
    public void marcarAcerto(int linha, int coluna) {
        if (dentroDoLimite(linha, coluna)) {
            this.grid[linha][coluna] = 2;
        }
    }

    // Marca um erro (água) no próprio grid
    public void marcarErro(int linha, int coluna) {
        if (dentroDoLimite(linha, coluna)) {
            this.grid[linha][coluna] = -1;
        }
    }

        // Imprime o tabuleiro
        public void imprimirParaPlayers() {
        
        System.out.print("   ");
        for (int c = 0; c < colunas; c++) {
            System.out.printf("%3d", c);
        }
        System.out.println();

        // Imprime cada linha
        for (int r = 0; r < linhas; r++) {
            System.out.printf("%3d", r);
            for (int c = 0; c < colunas; c++) {
                int val = grid[r][c];
                String simbolo;
                if (val == 0) {
                    simbolo = "~";       // água
                } else if (val == 1) {
                    simbolo = "N";       // navio
                } else if (val == 2) {
                    simbolo = "X";       // navio atingido
                } else {
                    simbolo = "O"; // tiro na água
                }
                System.out.printf("%3s", simbolo);
            }
            System.out.println();
        }
    }

    // Imprime o mapa de tiros && esconde navios não atingidos
    public void imprimirMapaDeTiros() {
        
        System.out.print("   ");
        for (int c = 0; c < colunas; c++) {
            System.out.printf("%3d", c);
        }
        System.out.println();

        
        for (int r = 0; r < linhas; r++) {
            System.out.printf("%3d", r);
            for (int c = 0; c < colunas; c++) {
                int val = grid[r][c];
                String simbolo;
                //  ~ para esconder os navios
                if (val == 0 || val == 1) {
                    simbolo = "~"; 
                } else if (val == 2) {
                    simbolo = "X"; // acerto
                } else {
                    simbolo = "O"; // erro (água atingida)
                }
                System.out.printf("%3s", simbolo);
            }
            System.out.println();
        }
    }

    
    public int valorDaCelula(int linha, int coluna) {
        if (!dentroDoLimite(linha, coluna)) {
            throw new IllegalArgumentException("Coordenada fora do tabuleiro");
        }
        return this.grid[linha][coluna];
    }

    // Getters básicos (auxiliado pela IA)
    public int getLinhas() {
        return linhas;
    }

    public int getColunas() {
        return colunas;
    }
}
