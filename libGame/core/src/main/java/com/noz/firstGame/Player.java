package com.noz.firstGame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.utils.viewport.FitViewport;
 
public class Player extends Sprite {
 
    private float speed = 4f;
    private float velocityY = 0f;
    private final float gravity = -9.8f;
    private final float jumpVelocity = 5f;
    private boolean isGrounded = true;
 
    public Player() {
        super(new Texture("player.png"));
        setSize(1, 1);
        setPosition(0, 0);
    }
 
    public void input(FitViewport viewport) {
        float delta = Gdx.graphics.getDeltaTime();
 
        // Left / Right movement
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            this.translateX(-speed * delta);
        }
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            this.translateX(speed * delta);
        }
 
        // Jump
        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) && isGrounded) {
            velocityY = jumpVelocity;
            isGrounded = false;
        }
 
        // Apply gravity
        velocityY += gravity * delta;
        this.translateY(velocityY * delta);
 
        // Ground check
        if (this.getY() <= 0) {
            this.setY(0);
            velocityY = 0;
            isGrounded = true;
        }
 
        // Clamp to viewport width
        if (this.getX() < 0) setX(0);
        if (this.getX() > viewport.getWorldWidth() - this.getWidth()) {
            setX(viewport.getWorldWidth() - this.getWidth());
        }
    }
}
