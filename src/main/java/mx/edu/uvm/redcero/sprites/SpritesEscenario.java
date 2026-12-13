package mx.edu.uvm.redcero.sprites;

import java.awt.image.BufferedImage;

/** Fuego, escombros y estaciones. */
@SuppressWarnings("java:S1192") // Los renglones repetidos son parte de cada dibujo.
public final class SpritesEscenario {

    public static final BufferedImage FUEGO_1 = Sprite.crear(
            "................",
            "......r.........",
            "......rr....r...",
            "...r.rorr..rr...",
            "...rrroor.rrr...",
            "..rroorooRrorr..",
            "..rooorooorrrr..",
            ".rroooyooooorr..",
            ".rooyyyyoooor...",
            ".rooyyyyyooorr..",
            ".rooyywwyyoor...",
            ".rroywwwwyorr...",
            "..rooywwyoor....",
            "...rroooorr.....",
            "....rrrrrr......",
            "................");

    public static final BufferedImage FUEGO_2 = Sprite.crear(
            "................",
            "........r.......",
            ".......rr.......",
            "..r...rrr..r....",
            "..rr..roor.rr...",
            "..rorrroorrrr...",
            "..roorooooorr...",
            ".rrooooyyoorr...",
            ".rooooyyyyoor...",
            ".rooyyyyyyoor...",
            ".rooyywwyyoor...",
            ".rroywwwwyorr...",
            "..rooywwyoor....",
            "...rroooorr.....",
            "....rrrrrr......",
            "................");

    public static final BufferedImage ESCOMBRO = Sprite.crear(
            "................",
            "................",
            "................",
            "................",
            "......kkk.......",
            ".....kgggk......",
            "...kkkgGGk..kk..",
            "..kmmmkkkk.kggk.",
            "..kmmmmkgggkGGk.",
            ".kkkkkkgggGGkkk.",
            ".kgggkkGGGkmmmk.",
            "kgGGGGkkkkkmmmmk",
            "kGGGGGkmmmkkkkkk",
            "kkkkkkkkkkkkkkk.",
            "................",
            "................");

    public static final BufferedImage PANEL = Sprite.crear(
            "................",
            ".kkkkkkkkkkkkkk.",
            ".kGGGGGGGGGGGGk.",
            ".kGkkkkkkkkkkGk.",
            ".kGkrrrrrrrrkGk.",
            ".kGkkkkkkkkkkGk.",
            ".kGkyyyyyyyykGk.",
            ".kGkkkkkkkkkkGk.",
            ".kGkcccccccccGk.",
            ".kGkkkkkkkkkkGk.",
            ".kGkvvvvvvvvkGk.",
            ".kGkkkkkkkkkkGk.",
            ".kGGGGGGGGGGGGk.",
            ".kkkkkkkkkkkkkk.",
            "................",
            "................");

    public static final BufferedImage FOGATA = Sprite.crear(
            "................",
            "................",
            "....ooo.........",
            "...oyyyo........",
            "..oywwyyo.......",
            "..oyw.wyo.......",
            ".kkkkkkkkkkk....",
            ".kmmmmmmmmmk....",
            ".kmkmkmkmkmk....",
            ".kmmmmmmmmmk....",
            ".kkkkkkkkkkk....",
            "..kGk....kGk....",
            "..kGk....kGk....",
            "..kkk....kkk....",
            "................",
            "................");

    public static final BufferedImage TUBERIA = Sprite.crear(
            "................",
            "......rrr.......",
            ".....r.r.r......",
            "......rrr.......",
            ".......k........",
            "kkkkkkkGkkkkkkk.",
            "gggggkGGGkggggg.",
            "GGGGGkGGGkGGGGG.",
            "GGGGGkGGGkGGGGG.",
            "kkkkkkkkkkkkkkk.",
            ".......c........",
            "......ccc.......",
            "......ccc.......",
            ".......c........",
            "................",
            "................");

    private SpritesEscenario() {
    }
}
