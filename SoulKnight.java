public class SoulKnight {
    public static void main(String[] args) {
        Player mage = new Player("Mage", 100, 50);
        Room room = new Room();
        room.addEnemy(new Enemy(200, 100 , "slime", 15, 10, 3));
        room.addEnemy(new Enemy(400, 500, "zombi", 70, 25, 2));
        room.showEnemies();
        mage.attack(room.getEnemies().get(0));
        if (room.getEnemies().get(0).getHealth() == 0) {
            room.getEnemies().remove(0);
        }
        if (room.isCleared()) {
            System.out.println("Комната зачищена, можно двигаться дальше!");
        } else {
            System.out.println("Врагов осталось: " + room.getEnemies().size());
            System.out.println("Продолжай сражаться!");
        }
        new GameWindow();
    }
}