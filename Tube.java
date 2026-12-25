package ru.samsung.studio;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import java.util.Random;

public class Tube {

    Random random;
    int x, gapY;
    int distanceBetweenTubes;

    final int gapHeight = 520;
    final int padding = 50;
    final int width = 200;
    final int height = 700;
    int speed = 10;

    public Tube(int tubeCount, int tubeIdx) {
        random = new Random();
        gapY = gapHeight / 2 + padding + random.nextInt(MyGdxGame.SCR_HEIGHT - 2 * padding - gapHeight);
        distanceBetweenTubes = (MyGdxGame.SCR_WIDTH + width) / (tubeCount - 1);
        x = distanceBetweenTubes * tubeIdx + MyGdxGame.SCR_WIDTH;
    }

    public void draw(ShapeRenderer shapeRenderer) {
        shapeRenderer.setColor(Color.FOREST); // Зелёный цвет труб
        shapeRenderer.rect(x, gapY + gapHeight / 2, width, height);          // Верхняя труба
        shapeRenderer.rect(x, gapY - gapHeight / 2 - height, width, height); // Нижняя труба
    }

    public void move() {
        x -= speed;
        if (x < -width) {
            x = MyGdxGame.SCR_WIDTH + distanceBetweenTubes;
            gapY = gapHeight / 2 + padding + random.nextInt(MyGdxGame.SCR_HEIGHT - 2 * padding - gapHeight);
        }
    }

    public boolean isHit(Bird bird) {
        if (bird.getY() <= gapY - gapHeight / 2 && bird.getX() + bird.getWidth() >= x && bird.getX() <= x + width) {
            return true;
        }
        if (bird.getY() + bird.getHeight() >= gapY + gapHeight / 2 && bird.getX() + bird.getWidth() >= x && bird.getX() <= x + width) {
            return true;
        }
        return false;
    }
}
