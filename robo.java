public class Robo {
    //ATRIBUTO DO ROBO 
    private int x;
    private int y;
    private String cor;

public Robo(String cor) {
        this.cor = cor;
        this.x = 0;
        this.y = 0;
    }

   
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    // Método para exibir a posição atual do robô(o atributo do robo )
    public void mostrarPosicao() {e
        System.out.println("Robô " + cor + " está na posição (" + x + ", " + y + ")");
    }
}
    // Método para mover o robô
    public void mover(String direcao) throws MovimentoInvalidoException {
        int novoX = x;
        int novoY = y;

    public void mover(int direcao) throws MovimentoInvalidoException {
        int novoX = x;
        int novoY = y;

        // Atualiza posição de a acordo com a direção
        switch (direcao.toLowerCase()) {
            case "up":
                novoY += 1;
                break;
            case "down":
                novoY -= 1;
                break;
            case "right":
                novoX += 1;
                break;
            case "left":
                novoX -= 1;
                break;
            default:
                throw new MovimentoInvalidoException("Comando inválido: " + direcao);
        }

        // Verifica se vai pra uma coordenada negativa(porque pode levar o robo para fora do limite(x<0 ou y<0))
        if (novoX < 0 || novoY < 0) {
            throw new MovimentoInvalidoException("Movimento inválido: " + direcao + 
                " — posição negativa não permitida!");
        }

        // Se estiver tudo certo, atualiza a posição
        this.x = novoX;
        this.y = novoY;
        mostrarPosicao();
    }
}
    //  Novo método mover(int direcao)
    public void mover(int direcao) throws MovimentoInvalidoException {
        switch (direcao) {
            case 1:
                mover("up");
                break;
            case 2:
                mover("down");
                break;
            case 3:
                mover("right");
                break;
            case 4:
                mover("left");
                break;
            default:
                throw new MovimentoInvalidoException("Código inválido: " + direcao);
        }
    }
     // vereficar onde ta a comida
    public boolean encontrouComida(int
    comidaX,int comidaY){
             return this.x  == comidaX && this.y == comidaY;
    }
