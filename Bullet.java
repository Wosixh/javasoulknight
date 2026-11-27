public class Bullet {
    private double x;
    private double y;
    private double velX;
    private double velY;
    private int speed = 8;
    private int damage = 5;
    private int size = 8;
    public Bullet(int startX, int startY, int targX, int targY) {
        this.x = startX;
        this.y = startY;
        this.velX = targX;
        this.velY = targY;
    }
    
}