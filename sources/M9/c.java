package M9;

import Jg.i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f5193a;
    public static final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f5194c;
    public static final c d;
    public static final c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f5195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f5196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f5197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f5198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f5199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ c[] f5200k;

    static {
        c cVar = new c("UNSPECIFIED", 0);
        f5193a = cVar;
        c cVar2 = new c("GOING_TO_SETTINGS", 1);
        b = cVar2;
        c cVar3 = new c("GOING_TO_CAPTURE_INTENT_DONE_REVIEW", 2);
        f5194c = cVar3;
        c cVar4 = new c("GOING_TO_WORKSPACE", 3);
        d = cVar4;
        c cVar5 = new c("GOING_TO_GALLERY", 4);
        e = cVar5;
        c cVar6 = new c("GOING_TO_MIUI_EXTRA_PHOTO", 5);
        f5195f = cVar6;
        c cVar7 = new c("GOING_TO_QRCODE_DETAIL", 6);
        f5196g = cVar7;
        c cVar8 = new c("GOING_TO_IMAGE_CROP", 7);
        f5197h = cVar8;
        c cVar9 = new c("GOING_TO_LIVE_MUSIC", 8);
        f5198i = cVar9;
        c cVar10 = new c("GOING_TO_INSTANT_PHOTO", 9);
        f5199j = cVar10;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10};
        f5200k = cVarArr;
        i.l(cVarArr);
    }

    public c() {
        throw null;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f5200k.clone();
    }
}
