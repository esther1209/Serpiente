



package Game;


import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {
    static final int ANCHO = 600;
    static final int ALTO = 600;
    static final int TAMANO_CUADRO = 25;
    static final int UNIDADES = (ANCHO * ALTO) / (TAMANO_CUADRO * TAMANO_CUADRO);
    static int DELAY = 150; // Velocidad inicial (ms)

    final int x[] = new int[UNIDADES];
    final int y[] = new int[UNIDADES];
    int cuerpo = 6;
    int comidaComida;
    int comidaX;
    int comidaY;
    char direccion = 'R';
    boolean corriendo = false;
    boolean menu = true; // NUEVO: menú inicial
    Timer timer;
    Random random;

    static int maxPuntaje = 0; // NUEVO: récord

    GamePanel() {
        random = new Random();
        this.setPreferredSize(new Dimension(ANCHO, ALTO));
        this.setBackground(Color.blue);
        this.setFocusable(true);
        this.addKeyListener(new MyKeyAdapter());
    }

    public void iniciarJuego() {
        x[0] = 0; y[0] = 0; // reiniciar cabeza
        cuerpo = 6;
        comidaComida = 0;
        direccion = 'R';
        DELAY = 150; // Reiniciar velocidad
        nuevaComida();
        corriendo = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (menu) {
            dibujarMenu(g);
        } else {
            dibujarJuego(g);
        }
    }

    public void dibujarMenu(Graphics g) {
        g.setColor(Color.black);
        g.setFont(new Font("Comic Sans MS", Font.BOLD, 50));
        FontMetrics fm = getFontMetrics(g.getFont());
        g.drawString("🐍 SNAKE GAME", (ANCHO - fm.stringWidth("🐍 SNAKE GAME")) / 4, ALTO / 4);
        

        g.setFont(new Font("Comic Sans MS", Font.PLAIN, 30));
        g.drawString("Presiona ENTER para empezar", 100, ALTO / 2);
        g.drawString("Presiona ESC para salir", 150, (ALTO / 2) + 50);

        g.setFont(new Font("Showcard Gothic", Font.PLAIN, 25));
        g.drawString("Récord máximo: " + maxPuntaje, (ANCHO / 2) - 100, ALTO - 50);
    
      Graphics2D g2d = (Graphics2D) g;
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.3f)); 
        g2d.setColor(Color.black); 
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("ESTHER SÁNCHEZ", ANCHO - 200, ALTO - 20); 
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
    
    }
    

    public void dibujarJuego(Graphics g) {
        if (corriendo) {
            g.setColor(Color.red);
            g.fillOval(comidaX, comidaY, TAMANO_CUADRO, TAMANO_CUADRO);

            for (int i = 0; i < cuerpo; i++) {
                if (i == 0) {
                    g.setColor(Color.green); 
                } else {
                    // colores aleatorios en el cuerpo
                    g.setColor(new Color(random.nextInt(200), random.nextInt(200), random.nextInt(200)));
                }
                g.fillRect(x[i], y[i], TAMANO_CUADRO, TAMANO_CUADRO);
            }

            // Puntaje
            g.setColor(Color.black);
            g.setFont(new Font("Ink Free", Font.BOLD, 25));
            g.drawString("Puntos: " + comidaComida, 10, 25);

            
        } else {
            gameOver(g);
        }
    }

    public void nuevaComida() {
        comidaX = random.nextInt((int)(ANCHO / TAMANO_CUADRO)) * TAMANO_CUADRO;
        comidaY = random.nextInt((int)(ALTO / TAMANO_CUADRO)) * TAMANO_CUADRO;
    }

    public void mover() {
        for (int i = cuerpo; i > 0; i--) {
            x[i] = x[i-1];
            y[i] = y[i-1];
        }
        switch (direccion) {
            case 'U': y[0] -= TAMANO_CUADRO; break;
            case 'D': y[0] += TAMANO_CUADRO; break;
            case 'L': x[0] -= TAMANO_CUADRO; break;
            case 'R': x[0] += TAMANO_CUADRO; break;
        }
    }

    public void checarComida() {
        if ((x[0] == comidaX) && (y[0] == comidaY)) {
            cuerpo++;
            comidaComida++;
            nuevaComida();

            // Aumentar velocidad cada 5 comidas
            if (comidaComida % 5 == 0 && DELAY > 50) {
                DELAY -= 10;
                timer.setDelay(DELAY);
            }
        }
    }

    public void checarColisiones() {
        for (int i = cuerpo; i > 0; i--) {
            if ((x[0] == x[i]) && (y[0] == y[i])) corriendo = false;
        }
        if (x[0] < 0 || x[0] >= ANCHO || y[0] < 0 || y[0] >= ALTO) corriendo = false;

        if (!corriendo) timer.stop();
    }

    public void gameOver(Graphics g) {
        if (comidaComida > maxPuntaje) {
            maxPuntaje = comidaComida;
        }

        g.setColor(Color.red);
        g.setFont(new Font("Ink Free", Font.BOLD, 40));
        g.drawString("Puntos: " + comidaComida, (ANCHO / 2) - 80, ALTO / 3);

        g.setColor(Color.white);
        g.setFont(new Font("Ink Free", Font.BOLD, 70));
        g.drawString("GAME OVER", (ANCHO / 2) - 200, ALTO / 2);

        g.setFont(new Font("Ink Free", Font.PLAIN, 25));
        g.drawString("ENTER = Reiniciar | ESC = Salir", (ANCHO / 2) - 150, (ALTO / 2) + 100);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (corriendo) {
            mover();
            checarComida();
            checarColisiones();
        }
        repaint();
    }

    public class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            if (menu) {
                if (key == KeyEvent.VK_ENTER) {
                    menu = false;
                    iniciarJuego();
                } else if (key == KeyEvent.VK_ESCAPE) {
                    System.exit(0);
                }
            } else if (corriendo) {
                switch (key) {
                    case KeyEvent.VK_LEFT: if (direccion != 'R') direccion = 'L'; break;
                    case KeyEvent.VK_RIGHT: if (direccion != 'L') direccion = 'R'; break;
                    case KeyEvent.VK_UP: if (direccion != 'D') direccion = 'U'; break;
                    case KeyEvent.VK_DOWN: if (direccion != 'U') direccion = 'D'; break;
                }
            } else {
                // Reinicio tras Game Over
                if (key == KeyEvent.VK_ENTER) {
                    iniciarJuego();
                } else if (key == KeyEvent.VK_ESCAPE) {
                    menu = true;
                    repaint();
                }
            }
        }
    }
}




