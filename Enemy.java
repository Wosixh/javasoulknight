import java.awt.Graphics;
import java.awt.Color;

public class Enemy {
    private int x;
    private int y;
    private int speed = 2;
    private String name;
    private int health;
    private int damage;
    Enemy(int x, int y, String name, int health, int damage) {
        this.x = x;
        this.y = y;
        this.name = name;
        this.health = health;
        this.damage = damage;
    }
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) {
            health = 0;
        }
    }
    public int getHealth() {
        return health;
    }
    public String getName(){
        return name;
    }
    public boolean isAlive() {
        return health > 0;
    }
    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(x, y, 30, 30);
    }
    public void moveToPLayer(int playerX, int playerY) {
        if (x < playerX) {
            x += speed;
        } else if (x > playerX) {
            x -= speed;
        }
        if (y < playerY) {
            y += speed;
        } else if (y > playerY) {
            y -= speed;
        }
    }
}