package ru.samsung.gamestudio.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import ru.samsung.gamestudio.MyGdxGame;

public class Bird {
    public float x, y;
    public float velocityY = 0;
    public float gravity = -0.7f;
    public float jumpForce = 12f;
    public int width, height;

    private Texture textureSheet;
    private TextureRegion[] animationFrames;
    private float stateTime;

    public Bird(int x, int y, int width, int height, String skinName) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;


        try {
            textureSheet = new Texture("birds/" + skinName + ".png");
        } catch (Exception e) {
            textureSheet = new Texture("birds/bird_yellow.png");
        }

        int FRAME_COLS = 4;
        int FRAME_ROWS = 1;

        TextureRegion[][] tmp = TextureRegion.split(textureSheet,
                textureSheet.getWidth() / FRAME_COLS,
                textureSheet.getHeight() / FRAME_ROWS);

        animationFrames = new TextureRegion[FRAME_COLS * FRAME_ROWS];
        int index = 0;
        for (int i = 0; i < FRAME_ROWS; i++) {
            for (int j = 0; j < FRAME_COLS; j++) {
                animationFrames[index++] = tmp[i][j];
            }
        }
    }

    public void onClick() {
        velocityY = jumpForce;
    }

    public void fly() {
        velocityY += gravity;
        y += velocityY;
    }

    public boolean isInField() {
        return y > 0 && y < MyGdxGame.SCR_HEIGHT;
    }

    public void setY(float y) {
        this.y = y;
        this.velocityY = 0;
    }

    public void draw(Batch batch) {
        stateTime += 0.15f;

        int currentFrameNum = (int) stateTime % animationFrames.length;
        TextureRegion currentFrame = animationFrames[currentFrameNum];

        float rotation = velocityY * 2.0f;

        batch.draw(currentFrame,
                x, y,
                width / 2f, height / 2f,
                width, height,
                1, 1,
                rotation);
    }

    public void dispose() {
        textureSheet.dispose();
    }
}