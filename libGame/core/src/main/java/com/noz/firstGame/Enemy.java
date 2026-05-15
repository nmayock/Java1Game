package com.noz.firstGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

public class Enemy extends Sprite {

    private float speedX;
    private FitViewport viewport;

    public Enemy(FitViewport viewport) {
        super(new Texture("enemy.png"));
        this.viewport = viewport;
        setSize(1, 1);
        spawn();
    }

    private void spawn() {
        // Random speed between 2 and 5
        float randomSpeed = MathUtils.random(2f, 5f);

        // Randomly come from left or right
        if (MathUtils.randomBoolean()) {
            // Come from the right, move left
            setPosition(viewport.getWorldWidth(), 0);
            speedX = -randomSpeed;
        } else {
            // Come from the left, move right
            setPosition(-getWidth(), 0);
            speedX = randomSpeed;
        }
    }

    public boolean update() {
        float delta = Gdx.graphics.getDeltaTime();
        this.translateX(speedX * delta);

        // If enemy goes off either side, respawn and return true (scored!)
        if (this.getX() + this.getWidth() < 0 || this.getX() > viewport.getWorldWidth()) {
            spawn();
            return true;
        }
        return false;
    }
}