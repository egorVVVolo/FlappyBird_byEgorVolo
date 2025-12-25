package ru.samsung.gamestudio;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import ru.samsung.gamestudio.screens.ScreenGame;
import ru.samsung.gamestudio.screens.ScreenMenu;
import ru.samsung.gamestudio.screens.ScreenRestart;
import ru.samsung.gamestudio.screens.ScreenShop;

public class MyGdxGame extends Game {
    public SpriteBatch batch;
    public OrthographicCamera camera;
    public static final int SCR_WIDTH = 1280;
    public static final int SCR_HEIGHT = 720;

    public ScreenGame screenGame;
    public ScreenMenu screenMenu;
    public ScreenRestart screenRestart;
    public ScreenShop screenShop;

    @Override
    public void create() {
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCR_WIDTH, SCR_HEIGHT);

        screenGame = new ScreenGame(this);
        screenRestart = new ScreenRestart(this);
        screenShop = new ScreenShop(this);
        screenMenu = new ScreenMenu(this);

        setScreen(screenMenu);
    }

    // --- РЕКОРДЫ ---
    public void saveHighScore(int score) {
        Preferences prefs = Gdx.app.getPreferences("FlappySettings");
        if (score > prefs.getInteger("highscore", 0)) {
            prefs.putInteger("highscore", score);
            prefs.flush();
        }
    }

    public int getHighScore() {
        return Gdx.app.getPreferences("FlappySettings").getInteger("highscore", 0);
    }

    // --- МОНЕТЫ ---
    public void addCoins(int count) {
        Preferences prefs = Gdx.app.getPreferences("FlappySettings");
        int balance = prefs.getInteger("coins", 0);
        prefs.putInteger("coins", balance + count);
        prefs.flush();
    }

    public int getCoins() {
        return Gdx.app.getPreferences("FlappySettings").getInteger("coins", 0);
    }

    // --- СКИНЫ (ПТИЦА) ---
    public String getSelectedSkin() {
        // Возвращает имя файла без расширения, например "bird_red"
        return Gdx.app.getPreferences("FlappySettings").getString("selectedSkin", "bird_yellow");
    }

    public void setSelectedSkin(String skinName) {
        Preferences prefs = Gdx.app.getPreferences("FlappySettings");
        prefs.putString("selectedSkin", skinName);
        prefs.flush();
    }

    // --- ФОНЫ ---
    public String getSelectedBackground() {
        return Gdx.app.getPreferences("FlappySettings").getString("selectedBg", "backgrounds/game_bg_day.png");
    }

    public void setSelectedBackground(String path) {
        Preferences prefs = Gdx.app.getPreferences("FlappySettings");
        prefs.putString("selectedBg", path);
        prefs.flush();
    }

    // --- ПОКУПКИ (ОБЩЕЕ) ---
    public boolean isContentPurchased(String id) {
        if (id.equals("bird_yellow") || id.equals("day_bg")) return true; // Бесплатный контент
        return Gdx.app.getPreferences("FlappySettings").getBoolean("purchased_" + id, false);
    }

    public void setContentPurchased(String id) {
        Preferences prefs = Gdx.app.getPreferences("FlappySettings");
        prefs.putBoolean("purchased_" + id, true);
        prefs.flush();
    }

    @Override
    public void dispose() {
        batch.dispose();
    }
}