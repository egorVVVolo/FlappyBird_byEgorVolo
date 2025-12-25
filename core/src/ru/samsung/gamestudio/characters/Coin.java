package ru.samsung.gamestudio.characters;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import ru.samsung.gamestudio.MyGdxGame;

public class Coin {
    public float x, y;
    public int width = 70;
    public int height = 70;

    private Texture texture;
    private TextureRegion[] animationFrames;
    private int frameCounter = 0;
    private final int FRAME_SPEED = 6;

    public boolean isCollected = false;

    public Coin() {

        texture = new Texture("coin.png");

        int frameCount = 5;
        int frameWidth = texture.getWidth() / frameCount;
        int frameHeight = texture.getHeight();

        animationFrames = new TextureRegion[frameCount];
        for (int i = 0; i < frameCount; i++) {
            animationFrames[i] = new TextureRegion(texture, i * frameWidth, 0, frameWidth, frameHeight);
        }

        reappear();
    }

    public void reappear() {
        x = MyGdxGame.SCR_WIDTH + MathUtils.random(500, 2000);
        y = MathUtils.random(150, MyGdxGame.SCR_HEIGHT - 150);
        isCollected = false;
    }

    public void move(float speed) {
        x -= speed;
        if (x < -width) reappear();
    }

    public void draw(Batch batch) {
        if (!isCollected) {
            TextureRegion currentFrame = animationFrames[(frameCounter / FRAME_SPEED) % animationFrames.length];
            batch.draw(currentFrame, x, y, width, height);

            frameCounter++;
        }
    }

    public boolean isHit(Bird bird) {
        if (isCollected) return false;
        return x < bird.x + bird.width && x + width > bird.x &&
                y < bird.y + bird.height && y + height > bird.y;
    }

    public void dispose() {
        if (texture != null) texture.dispose();
    }
}