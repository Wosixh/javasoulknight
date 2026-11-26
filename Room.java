import java.util.ArrayList;


public class Room{
    private ArrayList<Enemy> enemies;
    public Room() {
        enemies = new ArrayList<>();
    }
    public void addEnemy(Enemy enemy) {
        enemies.add(enemy);
    }
    public void showEnemies() {
        System.out.println("В комнате врагов: " + enemies.size());
    }
    public int getEnemyCount() {
        return enemies.size();
    }
    public ArrayList<Enemy> getEnemies() {
        return enemies;
    }
    public boolean isCleared() {
        for (int i = 0; i < enemies.size(); i++) {
            if (enemies.get(i).isAlive()) {
                return false;
            }
        }
        return true;
    }
}