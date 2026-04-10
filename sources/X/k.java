package X;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f10007a = {"key_video_bokeh_blur_null", "key_video_bokeh_blur_ratio", "key_video_bokeh_spin_ratio", "key_video_bokeh_zoom_ratio", "key_video_bokeh_color_point_ratio"};

    public static int a(String str) {
        str.getClass();
        switch (str) {
            case "key_video_bokeh_zoom_ratio":
            case "key_video_bokeh_color_point_ratio":
            case "key_video_bokeh_spin_ratio":
            case "key_video_bokeh_blur_ratio":
                return 60;
            default:
                return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(String str) {
        byte b;
        switch (str.hashCode()) {
            case -1992095791:
                b = !str.equals("key_video_bokeh_color_point_retention") ? (byte) -1 : (byte) 4;
                break;
            case -1468874271:
                if (str.equals("key_video_bokeh_zoom_ratio")) {
                    b = 2;
                    break;
                }
                break;
            case -902532899:
                if (str.equals("key_video_bokeh_blur_null")) {
                    b = 5;
                    break;
                }
                break;
            case 678742590:
                if (str.equals("key_video_bokeh_color_point_ratio")) {
                    b = 3;
                    break;
                }
                break;
            case 1414809360:
                if (str.equals("key_video_bokeh_spin_ratio")) {
                    b = 1;
                    break;
                }
                break;
            case 2089357173:
                if (str.equals("key_video_bokeh_blur_ratio")) {
                    b = 0;
                    break;
                }
                break;
        }
        if (b == 0) {
            return 6;
        }
        if (b == 1) {
            return 4;
        }
        if (b == 2) {
            return 3;
        }
        if (b != 3) {
            return b != 4 ? 0 : 1;
        }
        return 2;
    }
}
