import java.awt.*;


public class Bullet {
    private double x;
    private double y;
    private double velX;
    private double velY;
    private int speed = 8;
    private int damage = 5;
    private int size = 8;
    public Bullet(int startX, int startY, double targX, double targY) {//коорд курсора
        this.x = startX;
        this.y = startY;
        double dx = targX - startX;
        double dy = targY - startY;
        double dist = Math.sqrt(dx * dx + dy * dy);
        if (dist == 0) {
            dist = 1;
        }
        velX = (dx / dist) * speed;
        velY = (dy /  dist) * speed;
    }
    public void updatePl() {
        x += velX;
        y += velY;
    }
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval((int) x, (int) y, size, size);
    }
    public boolean isOutOfBounds(int width, int height) {
        return (x < 0) || (y < 0) || (x > width) || (y > height);
    }
    public boolean hits(Enemy enemy) {
        return (x + size >= enemy.getX()) && (x <= enemy.getX() + 30) && (y + size >= enemy.getY()) && (y <= enemy.getY() + 30);
    }
    public int getDamage() {
        return damage;
    }
    public int getX() {
        return (int) x;
    }
    public int getY() {
        return (int) y;
    }
}