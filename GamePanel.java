import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;


public class GamePanel extends JPanel implements KeyListener, MouseListener {
    private Enemy enemy1;
    private Enemy enemy2;
    private ArrayList<Bullet> bullets = new ArrayList<>();
    private int playerX = 370;
    private int playerY = 250;
    private int playerHealth = 100;
    private int maxHealth = 100;
    private long lastDamageTime = 0; //время послденего получения урона
    private int damageCooldown = 1000; //кулдаун атаки
    private int playerSpeed = 5;
    private boolean up = false;
    private boolean down = false;
    private boolean left = false;
    private boolean right = false;
    private Timer timer; //таймер для того чтобы каждый раз проврерять нажата клавиша или нет
    public GamePanel() {
        enemy1 = new Enemy(200, 100 , "slime", 15, 10, 3);
        enemy2 = new Enemy(400, 100 , "zombi", 15, 10, 2);
        addMouseListener(this);
        addKeyListener(this); //обработчик нажатий
        setFocusable(true); //получает нажатия клавиатуры
        timer = new Timer(16, e -> updateGame()); //стрелочка это лямбда выражение, озн. действ. которое нужно сделать
        timer.start();
    }
    public void updateGame() {
        if (up) playerY -= playerSpeed;
        if (down) playerY += playerSpeed;
        if (left) playerX -= playerSpeed;
        if (right) playerX += playerSpeed;
        if (playerX < 0) {
            playerX = 0;
        }
        if (playerY < 0) {
            playerY = 0;
        }
        if (playerX > getWidth() - 60) {
            playerX = getWidth() - 60;
        }
        if (playerY > getHeight() - 130) {
            playerY = getHeight() - 130;
        }
        enemy1.moveToPLayer(playerX, playerY);
        enemy2.moveToPLayer(playerX, playerY); //каждый раз после таймера враги получают координаты игрока
        for (int i = 0; i < bullets.size(); i++) {//с первой пули и смотрим есть ли еще
            bullets.get(i).updatePl();
        }
        checkCollisions();
        if (playerHealth <= 0) {
            timer.stop();
            System.out.println("GAME OVER!");
        }
        checkbulletCollisions();
        for (int i = bullets.size() - 1; i >= 0; i--) {//начинаем с послденей пули
            Bullet bullet = bullets.get(i);
            bullet.updatePl();//пуля двигается
            if (bullet.isOutOfBounds(getWidth(), getHeight())) {
                bullets.remove(i);
            }
        }
        repaint();
    }
    @Override 
    protected void paintComponent(Graphics g) { //когда нужно рисовать панель
        super.paintComponent(g);
        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, 1280, 720);
        g.setColor(Color.YELLOW);
        g.fillOval(playerX , playerY, 60, 60);
        g.setColor(Color.ORANGE);
        g.fillRect(playerX + 10, playerY + 60, 40, 70);
        g.setColor(Color.RED);
        g.drawString("HP: " + playerHealth, 20, 20);
        for (Bullet bullet : bullets) {
            bullet.draw(g);
        }
        if (enemy1.isAlive()) {
            enemy1.draw(g);
        }
        if (enemy2.isAlive()) {
            enemy2.draw(g);
        }
    }
    @Override 
    public void keyTyped(KeyEvent e) {

    }
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
            up = true;
        }
        if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
            down = true;
        }
        if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
            left = true;
        }
        if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
            right = true;
        }
    }
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_W || key == KeyEvent.VK_UP) {
            up = false;
        }
        if (key == KeyEvent.VK_S || key == KeyEvent.VK_DOWN) {
            down = false;
        }
        if (key == KeyEvent.VK_A || key == KeyEvent.VK_LEFT) {
            left = false;
        }
        if (key == KeyEvent.VK_D || key == KeyEvent.VK_RIGHT) {
            right = false;
        }
    }
    public boolean isColliding(int x1, int y1, int x2, int y2) {
        return (x1 < x2 + 30) && (x1 + 30 > x2) && (y1 < y2 + 30) && (y1 + 30 > y2); //пересекаются ли персонажи и враги
    }
    public void checkCollisions() { // проверка столкновений
        long curTime = System.currentTimeMillis(); // long для больших чисел
        if (curTime - lastDamageTime < damageCooldown) {
            return; // не проверяем столкновения пока задержка не кончилась
        }
        if (isColliding(playerX, playerY, enemy1.getX(), enemy1.getY())) {
            playerHealth -= enemy1.getDamage(); // если косаются то отнимается урон
            lastDamageTime = curTime;
        } else if (isColliding(playerX, playerY, enemy2.getX(), enemy2.getY())) {
            playerHealth -= enemy2.getDamage(); // аналогично
            lastDamageTime = curTime;
        }
        if (playerHealth < 0) {
            playerHealth = 0;
        }
    }
    public void shoot(int targX, int targY) {
        double dx = targX - playerX;
        double dy = targY - playerY;
        double lenth = Math.sqrt(dx * dx + dy * dy);
        if (lenth == 0) {
            return;
        }
        double velX = dx / lenth;
        double velY = dy / lenth;
        bullets.add(new Bullet(playerX, playerY, velX, velY));
    }
    @Override 
    public void mousePressed(MouseEvent e) { //е это переменная где хранится информация о событии мыши
        if (e.getButton() == MouseEvent.BUTTON1) {
            bullets.add(new Bullet(playerX + 21, playerY + 21, e.getX(), e.getY()));//коорд курсора
        }
    }
    @Override 
    public void mouseReleased(MouseEvent e) {

    }
    @Override 
    public void mouseClicked(MouseEvent e) {

    }
    @Override 
    public void mouseEntered(MouseEvent e) {

    }
    @Override 
    public void mouseExited(MouseEvent e) {
        
    }
    public void checkbulletCollisions() {
        for (int i = bullets.size() - 1; i >= 0; i--) {//-1 тк индексация с 0
            Bullet bullet = bullets.get(i);
            if (enemy1.isAlive() && isColliding((int) bullet.getX(), (int) bullet.getY(), enemy1.getX(), enemy1.getY())) {
                enemy1.takeDamage(bullet.getDamage());
                bullets.remove(i);//remove удаляет из списка элемент
                if (enemy1.isDead()) {
                    System.out.println("Первый враг погиб!");
                }
            } else if (enemy2.isAlive() && isColliding((int) bullet.getX(), (int) bullet.getY(), enemy2.getX(), enemy2.getY())) {
                enemy2.takeDamage(bullet.getDamage());
                bullets.remove(i);//remove удаляет из списка элемент
                if (enemy2.isDead()) {
                    System.out.println("Второй враг погиб!");
                }
            }
        }
    }
}