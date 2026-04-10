package Eg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes6.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H f2429a;
    public static final H b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ H[] f2430c;

    static {
        H h10 = new H(com.android.camera.data.data.c.VALUE_SELECT_DEFAULT, 0);
        f2429a = h10;
        H h11 = new H("LAZY", 1);
        H h12 = new H("ATOMIC", 2);
        b = h12;
        H[] hArr = {h10, h11, h12, new H("UNDISPATCHED", 3)};
        f2430c = hArr;
        Jg.i.l(hArr);
    }

    public H() {
        throw null;
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f2430c.clone();
    }
}
