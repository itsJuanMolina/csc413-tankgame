package tankrotationexample;

import tankrotationexample.game.GameWorld;

import javax.imageio.ImageIO;
import javax.sound.sampled.Clip;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.Objects;


public abstract class Resources {

    private static final Map<String, BufferedImage> sprites = new HashMap<>();
    private static final Map<String, List<BufferedImage>> animations = new HashMap<>();
    private static final Map<String, Clip> sound = new HashMap<>();


    /*
     * BufferedImage is a helper method which finds any file given the path
     * and handles any errors encountered
     */
    private static BufferedImage loadSprite(String path) throws IOException {
        return ImageIO.read(
                Objects.requireNonNull(
                        Resources.class.getClassLoader().getResource(path),
                        "Could not find %s".formatted(path)));
    }

    private static void initSprites() {
        try {
            Resources.sprites.put("green_tank", loadSprite("tank/green_tank.png"));
            Resources.sprites.put("blue_tank", loadSprite("tank/blue_tank.png"));
            Resources.sprites.put("red_tank", loadSprite("tank/red_tank.png"));
            Resources.sprites.put("bullet", loadSprite("bullet/bullet.jpg"));
            Resources.sprites.put("rocket1", loadSprite("bullet/rocket1.png"));
            Resources.sprites.put("rocket2", loadSprite("bullet/rocket2.png"));
            Resources.sprites.put("menu", loadSprite("menu/title.png"));
            Resources.sprites.put("floor", loadSprite("floor/bg.bmp"));
            Resources.sprites.put("wall", loadSprite("walls/unbreak.jpg"));
            Resources.sprites.put("break1", loadSprite("walls/break1.jpg"));
            Resources.sprites.put("break2", loadSprite("walls/break2.jpg"));
            Resources.sprites.put("break3", loadSprite("walls/break3.jpg"));
            Resources.sprites.put("health", loadSprite("powerups/health.png"));
            Resources.sprites.put("shield", loadSprite("powerups/shield.png"));
            Resources.sprites.put("speed", loadSprite("powerups/speed.png"));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static BufferedImage getSprite (String type) {
        if (!Resources.sprites.containsKey((type))) {
            throw new RuntimeException("Resource %s is missing".formatted(type));
        }
        return Resources.sprites.get(type);
    }

    public static void loadAssets() {
        initSprites();

    }
}
