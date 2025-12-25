package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.*;

public class ScreenShop implements Screen {
    MyGdxGame myGdxGame;
    MovingBackground background;
    PointCounter coinDisplay;


    TextButton btnYellow, btnRed, btnBlue;
    TextButton btnBgDay, btnBgNight;
    TextButton btnBack;

    public ScreenShop(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        background = new MovingBackground("backgrounds/restart_bg.png");


        coinDisplay = new PointCounter(580, 680);
        coinDisplay.setColor(Color.GOLD);



        btnYellow = new TextButton(100, 520, "Yellow (Free)");
        btnRed = new TextButton(100, 350, "Red (15)");
        btnBlue = new TextButton(100, 180, "Blue (15)");


        btnBgDay = new TextButton(750, 520, "Day BG (Free)");
        btnBgNight = new TextButton(750, 350, "Night BG (25)");


        btnBack = new TextButton(750, 100, "Back");
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector3 touch = myGdxGame.camera.unproject(new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0));


            if (btnYellow.isHit((int)touch.x, (int)touch.y)) {
                myGdxGame.setSelectedSkin("bird_yellow");
            }
            if (btnRed.isHit((int)touch.x, (int)touch.y)) {
                tryBuy("bird_red", 15, true);
            }
            if (btnBlue.isHit((int)touch.x, (int)touch.y)) {
                tryBuy("bird_blue", 15, true);
            }


            if (btnBgDay.isHit((int)touch.x, (int)touch.y)) {
                myGdxGame.setSelectedBackground("backgrounds/game_bg_day.png");
            }
            if (btnBgNight.isHit((int)touch.x, (int)touch.y)) {
                tryBuy("bg_night", 25, false);
            }


            if (btnBack.isHit((int)touch.x, (int)touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenMenu);
            }
        }

        ScreenUtils.clear(0, 0, 0, 1);
        myGdxGame.batch.begin();
        background.draw(myGdxGame.batch);

        btnYellow.draw(myGdxGame.batch);
        btnRed.draw(myGdxGame.batch);
        btnBlue.draw(myGdxGame.batch);

        btnBgDay.draw(myGdxGame.batch);
        btnBgNight.draw(myGdxGame.batch);

        btnBack.draw(myGdxGame.batch);

        coinDisplay.draw(myGdxGame.batch, "Coins: ", myGdxGame.getCoins());
        myGdxGame.batch.end();
    }

    private void tryBuy(String itemId, int price, boolean isSkin) {
        if (myGdxGame.isContentPurchased(itemId)) {
            if (isSkin) myGdxGame.setSelectedSkin(itemId);
            else {
                if(itemId.equals("bg_night")) myGdxGame.setSelectedBackground("backgrounds/game_bg_night.png");
            }
        } else if (myGdxGame.getCoins() >= price) {
            myGdxGame.addCoins(-price);
            myGdxGame.setContentPurchased(itemId);

            if (isSkin) myGdxGame.setSelectedSkin(itemId);
            else {
                if(itemId.equals("bg_night")) myGdxGame.setSelectedBackground("backgrounds/game_bg_night.png");
            }
        }
    }

    @Override public void show() {}
    @Override public void resize(int width, int height) {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}
    @Override
    public void dispose() {
        background.dispose();
        coinDisplay.dispose();
    }
}