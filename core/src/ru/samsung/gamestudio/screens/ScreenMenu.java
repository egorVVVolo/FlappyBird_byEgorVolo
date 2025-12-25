package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.components.PointCounter;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenMenu implements Screen {
    MyGdxGame myGdxGame;
    MovingBackground background;


    TextButton buttonStart;
    TextButton buttonShop;
    TextButton buttonExit;

    PointCounter highscoreDisplay;

    public ScreenMenu(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        background = new MovingBackground("backgrounds/restart_bg.png");


        buttonStart = new TextButton(100, 450, "Play");
        buttonShop = new TextButton(100, 300, "Shop");
        buttonExit = new TextButton(100, 150, "Exit");


        highscoreDisplay = new PointCounter(600, 600);
        highscoreDisplay.setColor(Color.GOLD);
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {

        if (Gdx.input.justTouched()) {
            Vector3 touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));

            if (buttonStart.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
            }


            if (buttonShop.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenShop);
            }

            if (buttonExit.isHit((int) touch.x, (int) touch.y)) {
                Gdx.app.exit();
            }
        }


        ScreenUtils.clear(0, 0, 0, 1);
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);

        buttonStart.draw(myGdxGame.batch);
        buttonShop.draw(myGdxGame.batch);
        buttonExit.draw(myGdxGame.batch);


        highscoreDisplay.draw(myGdxGame.batch, "Highscore: ", myGdxGame.getHighScore());

        myGdxGame.batch.end();
    }

    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        background.dispose();
        buttonStart.dispose();
        buttonShop.dispose();
        buttonExit.dispose();
        highscoreDisplay.dispose();
    }
}