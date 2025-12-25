package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.characters.*;
import ru.samsung.gamestudio.components.*;

public class ScreenGame implements Screen {
    MyGdxGame myGdxGame;
    Bird bird;
    PointCounter pointCounter;
    MovingBackground background;
    Tube[] tubes;
    Coin coin;
    int gamePoints;
    boolean isGameOver;

    public ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        pointCounter = new PointCounter(MyGdxGame.SCR_WIDTH - 400, MyGdxGame.SCR_HEIGHT - 60);

        tubes = new Tube[3];
        for (int i = 0; i < 3; i++) tubes[i] = new Tube(3, i);

        coin = new Coin();
    }

    @Override
    public void show() {
        gamePoints = 0;
        isGameOver = false;


        if (background != null) background.dispose();
        background = new MovingBackground(myGdxGame.getSelectedBackground());


        if (bird != null) bird.dispose();

        bird = new Bird(50, MyGdxGame.SCR_HEIGHT / 2, 150, 120, myGdxGame.getSelectedSkin());

        for (int i = 0; i < 3; i++) tubes[i].reset(i);
        coin.reappear();
    }

    @Override
    public void render(float delta) {
        if (isGameOver) {
            myGdxGame.saveHighScore(gamePoints);
            myGdxGame.screenRestart.gamePoints = gamePoints;
            myGdxGame.setScreen(myGdxGame.screenRestart);
            return;
        }

        if (Gdx.input.justTouched()) bird.onClick();

        background.move();
        bird.fly();


        coin.move(10);
        if (coin.isHit(bird)) {
            coin.isCollected = true;
            myGdxGame.addCoins(1);
        }

        if (!bird.isInField()) isGameOver = true;

        for (Tube tube : tubes) {
            tube.move();
            if (tube.isHit(bird)) isGameOver = true;
            else if (tube.needAddPoint(bird)) {
                gamePoints++;
                tube.setPointReceived();
            }
        }

        ScreenUtils.clear(0, 0, 0, 1);
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);
        bird.draw(myGdxGame.batch);
        for (Tube tube : tubes) tube.draw(myGdxGame.batch);
        coin.draw(myGdxGame.batch);
        pointCounter.draw(myGdxGame.batch, "Score: ", gamePoints);
        myGdxGame.batch.end();
    }

    @Override public void hide() {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void resize(int width, int height) {}

    @Override
    public void dispose() {
        if(bird!=null) bird.dispose();
        if(background!=null) background.dispose();
        pointCounter.dispose();
        for (Tube tube : tubes) tube.dispose();
        coin.dispose();
    }
}