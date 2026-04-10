package org.jcodec.containers.mp4.boxes;

/* JADX INFO: loaded from: classes7.dex */
public class MovieExtendsBox extends NodeBox {
    public MovieExtendsBox(b bVar) {
        super(bVar);
    }

    public static MovieExtendsBox createMovieExtendsBox() {
        return new MovieExtendsBox(new b(fourcc()));
    }

    public static String fourcc() {
        return "mvex";
    }
}
