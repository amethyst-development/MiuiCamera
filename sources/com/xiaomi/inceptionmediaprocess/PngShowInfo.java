package com.xiaomi.inceptionmediaprocess;

/* JADX INFO: loaded from: classes4.dex */
public class PngShowInfo {
    public int display_height;
    public int display_width;
    public String png_path;
    public int position_x;
    public int position_y;
    public long start_show_time;
    public long stop_show_time;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PngShowInfo() {
        this.png_path = new String();
    }

    public PngShowInfo(String str, long j10, long j11, int i10, int i11, int i12, int i13) {
        new String();
        this.png_path = str;
        this.start_show_time = j10;
        this.stop_show_time = j11;
        this.display_width = i10;
        this.display_height = i11;
        this.position_x = i12;
        this.position_y = i13;
    }
}
