import javax.swing.*;


public class GameWindow extends JFrame {
    public GameWindow() {
        setTitle("Soul Knight");
        setSize(1280, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //действие при закрытии окна
        setLocationRelativeTo(null); //окно по центру
        GamePanel panel = new GamePanel();
        add(panel);
        setVisible(true); //окно видимое
        SwingUtilities.invokeLater(() -> { //когда появится возм. выполн. след. действ. в потоке интерфейса попроси игр. модель получить фокус
            panel.requestFocusInWindow(); //попросить панель получить фокус клавиатуры
        });
    }
}