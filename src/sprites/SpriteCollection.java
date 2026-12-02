package sprites;


import java.util.ArrayList;
import java.util.List;
import biuoop.DrawSurface;

/**
 * Class of collection of sprites.
 */
public class SpriteCollection {

    private List<Sprite> sprite;

/**
 * Constractor.
 */
    public SpriteCollection() {
        this.sprite = new ArrayList<Sprite>();
    }

/**
 * Add sprite.
 * @param s new sprite.
 */
   public void addSprite(Sprite s) {
    sprite.add(s);
   }

/**
 * Remove sprite from the list.
 * @param s the sprite to remove.
 */
    public void removeSprite(Sprite s) {
        this.sprite.remove(s);
    }

/**
 * call timePassed() on all sprites.
 */
   public void notifyAllTimePassed() {
    for (int i = 0; i < sprite.size(); i++) {
        sprite.get(i).timePassed();
    }
   }

/**
 * call drawOn(d) on all sprites.
 * @param d drawSurface.
 */
   public void drawAllOn(DrawSurface d) {
    for (int i = 0; i < sprite.size(); i++) {
        sprite.get(i).drawOn(d);
    }
   }
}
