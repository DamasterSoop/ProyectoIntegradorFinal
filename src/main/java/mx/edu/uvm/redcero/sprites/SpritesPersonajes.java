package mx.edu.uvm.redcero.sprites;

import java.awt.image.BufferedImage;

/** Bombera y sombras de humo. */
@SuppressWarnings("java:S1192") // Los renglones repetidos son parte de cada dibujo.
public final class SpritesPersonajes {

    public static final BufferedImage BOMBERA_1 = Sprite.crear(
            "......kkkk......",
            "....kkrrrrkk....",
            "...krrryyrrrk...",
            "...krrryyrrrk...",
            "..kRRRRRRRRRRk..",
            "...kssssssssk...",
            "...ksskssksk....",
            "....kssssssk....",
            "...kRrrrrrrRk...",
            "..krryyyyyyrrk..",
            "..ksrrrrrrrrsk..",
            "..kkyyyyyyyykk..",
            "...krrrrrrrrk...",
            "...kbbk..kbbk...",
            "...kkkk..kkkk...",
            "................");

    public static final BufferedImage BOMBERA_2 = Sprite.crear(
            "......kkkk......",
            "....kkrrrrkk....",
            "...krrryyrrrk...",
            "...krrryyrrrk...",
            "..kRRRRRRRRRRk..",
            "...kssssssssk...",
            "...ksskssksk....",
            "....kssssssk....",
            "...kRrrrrrrRk...",
            "..krryyyyyyrrk..",
            "..ksrrrrrrrrsk..",
            "..kkyyyyyyyykk..",
            "...krrrrrrrrk...",
            "....kbbkkbbk....",
            "....kkkk.kkk....",
            "................");

    public static final BufferedImage SOMBRA_1 = Sprite.crear(
            "................",
            "....kkkkkkk.....",
            "..kkgggggggkk...",
            ".kgggggggggggk..",
            ".kggwwgggwwggk..",
            ".kggwrgggwrggk..",
            "kgggggggggggggk.",
            "kggggkkkkkggggk.",
            "kgGgggggggggGgk.",
            "kgggggggggggggg.",
            ".kgggGgggGgggk..",
            ".kggggggggggGk..",
            "..kGgGGggGGgk...",
            "..kGk.kGk.kGk...",
            "...k...k...k....",
            "................");

    public static final BufferedImage SOMBRA_2 = Sprite.crear(
            "................",
            "....kkkkkkk.....",
            "..kkgggggggkk...",
            ".kgggggggggggk..",
            ".kggwwgggwwggk..",
            ".kggwrgggwrggk..",
            "kgggggggggggggk.",
            "kggggkkkkkggggk.",
            "kgGgggggggggGgk.",
            "kgggggggggggggg.",
            ".kgggGgggGgggk..",
            ".kggggggggggGk..",
            "..kGgGGggGGgk...",
            ".kGk.kGk.kGk....",
            "..k...k...k.....",
            "................");

    private SpritesPersonajes() {
    }
}
