package ru.samsung.studio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;

public class ScreenGame implements Screen {

    MyGdxGame myGdxGame;
    Bird bird;
    BitmapFont font;
    ShapeRenderer shapeRenderer;
    float timeSurvived = 0;

    int tubeCount = 3;
    Tube[] tubes;

    ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        bird = new Bird(0, MyGdxGame.SCR_HEIGHT / 2, 10, 250, 200);
        font = new BitmapFont();
        font.getData().setScale(3f);
        shapeRenderer = new ShapeRenderer();

        initTubes();
    }

    private void initTubes() {
        tubes = new Tube[tubeCount];
        for (int i = 0; i < tubeCount; i++) {
            tubes[i] = new Tube(tubeCount, i);
        }
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            bird.onClick();
        }

        bird.fly();
        timeSurvived += delta;

        for (Tube tube : tubes) {
            tube.move();
            if (tube.isHit(bird)) {
                timeSurvived = 0;
                initTubes();
                break;
            }
        }

        if (((int) timeSurvived / 30) % 2 == 0) {
            ScreenUtils.clear(0.4f, 0.7f, 1f, 1);
        } else {
            ScreenUtils.clear(0.08f, 0.08f, 0.25f, 1);
        }

        myGdxGame.camera.update();

        // 1. Рисуем зелёные трубы (без картинок)
        shapeRenderer.setProjectionMatrix(myGdxGame.camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        for (Tube tube : tubes) {
            tube.draw(shapeRenderer);
        }
        shapeRenderer.end();

        // 2. Рисуем птичку и таймер
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();
        bird.draw(myGdxGame.batch);
        font.draw(myGdxGame.batch, "Time: " + (int) timeSurvived, 30, MyGdxGame.SCR_HEIGHT - 30);
        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        bird.dispose();
        font.dispose();
        shapeRenderer.dispose();
    }
}
