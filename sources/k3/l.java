package k3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f23215a;
    public static final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f23216c;
    public static final l d;
    public static final l e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f23217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f23218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l f23219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l f23220i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final l f23221j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final l f23222k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ l[] f23223l;

    static {
        l lVar = new l("UNKNOWN", 0);
        f23215a = lVar;
        l lVar2 = new l("INIT", 1);
        b = lVar2;
        l lVar3 = new l("ANGLE_CHANGE", 2);
        f23216c = lVar3;
        l lVar4 = new l("DEVICE_STATE_CHANGE", 3);
        d = lVar4;
        l lVar5 = new l("ROTATION_CHANGE", 4);
        e = lVar5;
        l lVar6 = new l("PREVIEW_RECT_CHANGE", 5);
        f23217f = lVar6;
        l lVar7 = new l("PREVIEW_RECT_SCALE", 6);
        f23218g = lVar7;
        l lVar8 = new l("FACING_CHANGE", 7);
        f23219h = lVar8;
        l lVar9 = new l("CONDITIONS_CHANGE", 8);
        f23220i = lVar9;
        l lVar10 = new l("GALLERY_OPEN", 9);
        f23221j = lVar10;
        l lVar11 = new l("LAPTOP_SWITCH", 10);
        l lVar12 = new l("FLIP_SWITCH", 11);
        f23222k = lVar12;
        f23223l = new l[]{lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, lVar8, lVar9, lVar10, lVar11, lVar12};
    }

    public l() {
        throw null;
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f23223l.clone();
    }
}
