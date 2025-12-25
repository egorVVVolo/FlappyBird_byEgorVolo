package ru.samsung.gamestudio.components;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

public class PointCounter {

    int x, y;
    BitmapFont font;

    public PointCounter(int x, int y) {
        this.x = x;
        this.y = y;

        font = new BitmapFont();
        font.getData().setScale(5f);
        font.setColor(Color.WHITE);
    }


    public void setColor(Color color) {
        font.setColor(color);
    }

    public void draw(Batch batch, String title, int countOfPoints) {
        font.draw(batch, title + countOfPoints, x, y);
    }

    public void dispose() {
        font.dispose();
    }
}