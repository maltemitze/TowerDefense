package Main;

import javax.swing.JFrame;

public class Game extends JFrame
{

    public Game()
    {
        setSize(640,640);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        GameScreen gameScreen = new GameScreen();
        add(gameScreen);


    }
    public static void main(String[] args)
    {
        Game game = new Game();
    }
}
