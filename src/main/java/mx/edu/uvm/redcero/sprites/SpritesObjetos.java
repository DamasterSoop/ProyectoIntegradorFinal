package mx.edu.uvm.redcero.sprites;

import java.awt.image.BufferedImage;

/** Objetos recolectables. */
@SuppressWarnings("java:S1192") // Los renglones repetidos son parte de cada dibujo.
public final class SpritesObjetos {

    public static final BufferedImage EXTINTOR = Sprite.crear(
            "................",
            "......kkk.......",
            "....kkkgkk......",
            "....k.kkk.......",
            ".....krrrk......",
            "....krwrrrk.....",
            "....krwrrrk.....",
            "....kryyyrk.....",
            "....kryyyrk.....",
            "....krrrrrk.....",
            "....krrrrrk.....",
            "....krrrrrk.....",
            "....kRRRRRk.....",
            ".....kkkkk......",
            "................",
            "................");

    public static final BufferedImage TANQUE = Sprite.crear(
            "................",
            "......kk........",
            ".....kggk.......",
            "......kk........",
            ".....kyyk.......",
            "....kyyyyk......",
            "....kywyyk......",
            "....kywyyk......",
            "....kkkkkk......",
            "....kyyyyk......",
            "....kyyyyk......",
            "....kyyyyk......",
            "....kyyyyk......",
            ".....kkkk.......",
            "................",
            "................");

    public static final BufferedImage CABLE = Sprite.crear(
            "................",
            "................",
            "................",
            "..kkk...........",
            "..kwkvvvv.......",
            "..kkk....vv.....",
            "..........v.....",
            ".........vv.....",
            "......vvvv......",
            ".....vv.........",
            ".....v..........",
            ".....vvvv..kkk..",
            "........vvvkwk..",
            "...........kkk..",
            "................",
            "................");

    private SpritesObjetos() {
    }
}
