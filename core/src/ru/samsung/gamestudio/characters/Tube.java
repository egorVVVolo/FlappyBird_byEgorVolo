package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;
import static ru.samsung.gamestudio.MyGdxGame.SCR_WIDTH;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import java.util.Random;

public class Tube {
    Texture textureUpperTube;
    Texture textureDownTube;
    Random random;

    public float x;
    public float gapY;
    public float startGapY;

    int distanceBetweenTubes;
    boolean isPointReceived;

    float speed = 10;
    float speedY = 3f;
    float moveRange = 120f;
    final int width = 200;
    final int height = 700;
    int gapHeight = 400;
    int padding = 100;

    boolean isMoving;

    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();


        this.isMoving = (tubeIdx + 1) % 3 == 0;

        textureUpperTube = new Texture("tubes/tube_flipped.png");
        textureDownTube = new Texture("tubes/tube.png");

        distanceBetweenTubes = (SCR_WIDTH + width) / (tubeCount - 1);
        reset(tubeIdx);
    }


    public void reset(int tubeIdx) {
        x = distanceBetweenTubes * tubeIdx + SCR_WIDTH;
        gapY = gapHeight / 2 + padding + random.nextInt(SCR_HEIGHT - 2 * (padding + gapHeight / 2));
        startGapY = gapY;
        isPointReceived = false;
    }

    public void draw(Batch batch) {
        batch.draw(textureUpperTube, x, gapY + gapHeight / 2, width, height);
        batch.draw(textureDownTube, x, gapY - gapHeight / 2 - height, width, height);
    }

    public void move() {
        x -= speed;


        if (isMoving) {
            gapY += speedY;
            if (Math.abs(gapY - startGapY) > moveRange) {
                speedY = -speedY;
            }
        }

        if (x < -width) {
            reset(0);
            x = SCR_WIDTH + distanceBetweenTubes - width;
        }
    }

    public boolean isHit(Bird bird) {
        float p = 15;
        if (bird.y + p <= gapY - gapHeight / 2 && bird.x + bird.width - p >= x && bird.x + p <= x + width)
            return true;
        if (bird.y + bird.height - p >= gapY + gapHeight / 2 && bird.x + bird.width - p >= x && bird.x + p <= x + width)
            return true;
        return false;
    }

    public boolean needAddPoint(Bird bird) {
        return !isPointReceived && bird.x > x + width;
    }

    public void setPointReceived() {
        isPointReceived = true;
    }

    public void dispose() {
        textureDownTube.dispose();
        textureUpperTube.dispose();
    }
}