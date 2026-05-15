package com.noz.firstGame;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Main implements ApplicationListener {

    private FitViewport viewport;
    private SpriteBatch batch;

    private Texture backgroundImage;
    private Sprite background;

    private Player player;
    private Enemy enemy;

    private BitmapFont font;
    private int score = 0;
    private float wait = 0f;

    @Override
    public void create() {
        viewport = new FitViewport(8, 5);

        batch = new SpriteBatch();

        // Background
        backgroundImage = new Texture("background.png");
        background = new Sprite(backgroundImage);
        background.setSize(8, 5);
        background.setPosition(0, 0);

        // Player and Enemy
        player = new Player();
        enemy = new Enemy(viewport);

        // Font for score
        font = new BitmapFont();
        font.getData().setScale(0.05f);
    }

    @Override
    public void render() {
        float delta = Gdx.graphics.getDeltaTime();

        // Input + physics
        player.input(viewport);

        // Enemy update - returns true if it passed safely
        if (enemy.update()) {
            score++;
            Gdx.graphics.setTitle("Score: " + score);
        }

        // Collision detection with wait timer
        if (wait > 0) {
            wait -= delta;
        }

        Rectangle playerHitbox = player.getBoundingRectangle();
        Rectangle enemyHitbox = enemy.getBoundingRectangle();

        if (wait <= 0 && playerHitbox.overlaps(enemyHitbox)) {
            score--;  // Lose a point for hitting the enemy
            wait = 1f; // 1 second cooldown
            // Reset player to start position as penalty
            player.setPosition(0, 0);
            Gdx.graphics.setTitle("Score: " + score);
        }

        // Draw
        ScreenUtils.clear(Color.BLACK);
        viewport.apply();
        batch.setProjectionMatrix(viewport.getCamera().combined);

        batch.begin();
        background.draw(batch);
        player.draw(batch);
        enemy.draw(batch);
        font.draw(batch, "Score: " + score, 6f, 4.8f);
        batch.end();
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void dispose() {
        batch.dispose();
        backgroundImage.dispose();
        font.dispose();
    }
}