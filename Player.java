public class Player {
    private String name;
    private int health;
    private int damage;
    Player(String name, int health, int damage) {
        this.name = name;
        this.health = health;
        this.damage = damage;
    }
    void attack(Enemy enemy) {
        enemy.takeDamage(damage);
        System.out.println(name + " атаковал " + enemy.getName() + "!");
        System.out.println("Здоровье " + enemy.getName() + " : " + enemy.getHealth());
    }
    public void takeDamage(int damage) {
        if (damage < 0) {
            return;
        }
        health -= damage;
        if (health < 0) {
            health = 0;
        }
    }
    public int getHealth() {
        return health;
    }
    public String getName() {
        return name;
    }
}