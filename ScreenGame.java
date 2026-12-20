package ru.samsung.gamestudio;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.utils.ScreenUtils;

public class ScreenGame implements Screen {

    MyGdxGame myGdxGame;
    Bird bird;

    ScreenGame(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;
        bird = new Bird(0, MyGdxGame.SCR_HEIGHT / 2, 10, 250, 200);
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

        ScreenUtils.clear(1, 0, 0, 1);

        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);

        myGdxGame.batch.begin();
        bird.draw(myGdxGame.batch);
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
    }

    //счётчик выживания
    BitmapFont font = new BitmapFont();
    float timeSurvived = 0;

    timeSurvived += delta;

font.getData().setScale(3f); // шрифт будет больше
font.draw(myGdxGame.batch, "Time: " + (int) timeSurvived, 30, MyGdxGame.SCR_HEIGHT - 30);

// переключение дня и ночи
if (((int) timeSurvived / 30) % 2 == 0) {
        ScreenUtils.clear(0.4f, 0.7f, 1f, 1);   // День
    } else {
        ScreenUtils.clear(0.08f, 0.08f, 0.25f, 1); // Ночь
    }


}