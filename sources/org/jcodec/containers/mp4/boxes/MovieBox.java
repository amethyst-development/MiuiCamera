package org.jcodec.containers.mp4.boxes;

/* JADX INFO: loaded from: classes7.dex */
public class MovieBox extends NodeBox {
    public MovieBox(b bVar) {
        super(bVar);
    }

    public static MovieBox createMovieBox() {
        return new MovieBox(new b(fourcc()));
    }

    public static String fourcc() {
        return "moov";
    }

    private MovieHeaderBox getMovieHeader() {
        return (MovieHeaderBox) NodeBox.findFirst(this, MovieHeaderBox.class, "mvhd");
    }

    public int getTimescale() {
        return getMovieHeader().getTimescale();
    }

    public TrakBox[] getTracks() {
        return (TrakBox[]) NodeBox.findAll(this, TrakBox.class, "trak");
    }

    public boolean isPureRefMovie() {
        boolean zIsPureRef = true;
        for (TrakBox trakBox : getTracks()) {
            zIsPureRef &= trakBox.isPureRef();
        }
        return zIsPureRef;
    }

    public long rescale(long j10, long j11) {
        return (j10 * ((long) getTimescale())) / j11;
    }
}
