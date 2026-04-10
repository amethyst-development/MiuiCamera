package V9;

import Jg.i;
import Wb.f;
import We.s;
import com.android.camera.log.Log;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9004a = new a();
    public static final boolean b = f.c("camera.ocr.mutexoff", false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f9005c = new LinkedHashSet();
    public static G3.a d;

    /* JADX INFO: renamed from: V9.a$a, reason: collision with other inner class name */
    public static final class C0115a {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9006a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f9007c;
        public static final /* synthetic */ b[] d;

        static {
            b bVar = new b("LONG_TERM", 0);
            f9006a = bVar;
            b bVar2 = new b("SHORT_TERM", 1);
            b = bVar2;
            b bVar3 = new b("FOCUS", 2);
            f9007c = bVar3;
            b[] bVarArr = {bVar, bVar2, bVar3};
            d = bVarArr;
            i.l(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f9008c;
        public static final c d;
        public static final c e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final c f9009f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final c f9010g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final c f9011h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final c f9012i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final c f9013j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final c f9014k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f9015l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final c f9016m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final c f9017n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final c f9018o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final c f9019p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f9020q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final c f9021r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public static final c f9022s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final c f9023t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final /* synthetic */ c[] f9024u;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f9025a;

        static {
            b bVar = b.f9006a;
            c cVar = new c("OCR_CONTENT_DISPLAYING", 0, bVar);
            b = cVar;
            c cVar2 = new c("TILT_SHIFT", 1, bVar);
            f9008c = cVar2;
            c cVar3 = new c("JUMP_TO_GALLERY", 2, bVar);
            d = cVar3;
            c cVar4 = new c("BLACK_FRAME", 3, bVar);
            e = cVar4;
            c cVar5 = new c("FOLD_MUTEX", 4, bVar);
            f9009f = cVar5;
            c cVar6 = new c("TOP_MENU", 5, bVar);
            f9010g = cVar6;
            b bVar2 = b.b;
            c cVar7 = new c("AI_TIP", 6, bVar2);
            f9011h = cVar7;
            c cVar8 = new c("QR_CODE_TIP", 7, bVar2);
            f9012i = cVar8;
            c cVar9 = new c("SHUTTER_RECORDING", 8, bVar2);
            f9013j = cVar9;
            c cVar10 = new c("MULTI_CAPTURE", 9, bVar2);
            f9014k = cVar10;
            c cVar11 = new c("TIME_BURST", 10, bVar2);
            f9015l = cVar11;
            c cVar12 = new c("BEAUTY_PANEL", 11, bVar2);
            f9016m = cVar12;
            c cVar13 = new c("ZOOM_PANEL", 12, bVar2);
            f9017n = cVar13;
            c cVar14 = new c("ZOOMING", 13, bVar2);
            f9018o = cVar14;
            c cVar15 = new c("EV_PANEL", 14, bVar2);
            f9019p = cVar15;
            c cVar16 = new c("MORE_MODE_POPUP", 15, bVar2);
            f9020q = cVar16;
            b bVar3 = b.f9007c;
            c cVar17 = new c("FOCUS_TOUCH", 16, bVar3);
            f9021r = cVar17;
            c cVar18 = new c("FOCUS_FACE", 17, bVar3);
            f9022s = cVar18;
            c cVar19 = new c("FOCUS_TRACK", 18, bVar3);
            f9023t = cVar19;
            c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, cVar9, cVar10, cVar11, cVar12, cVar13, cVar14, cVar15, cVar16, cVar17, cVar18, cVar19};
            f9024u = cVarArr;
            i.l(cVarArr);
        }

        public c(String str, int i10, b bVar) {
            this.f9025a = bVar;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f9024u.clone();
        }

        public final void a() {
            a aVar = a.f9004a;
            if (a.b) {
                return;
            }
            synchronized (aVar) {
                try {
                    LinkedHashSet linkedHashSet = a.f9005c;
                    if (linkedHashSet.add(this)) {
                        Log.d("OCRMutex", "add: added=" + this + ", all=" + linkedHashSet, new Object[0]);
                        G3.a aVar2 = a.d;
                        if (aVar2 != null) {
                            aVar2.d(false);
                        }
                    }
                    s sVar = s.f9920a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void b(boolean z4) {
            synchronized (a.f9004a) {
                try {
                    LinkedHashSet linkedHashSet = a.f9005c;
                    if (linkedHashSet.remove(this)) {
                        Log.d("OCRMutex", "remove: removed=" + this + ", remaining=" + linkedHashSet, new Object[0]);
                        G3.a aVar = a.d;
                        if (aVar != null) {
                            aVar.d(z4);
                        }
                    }
                    s sVar = s.f9920a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean a() {
        boolean z4;
        synchronized (f9004a) {
            if (!f9005c.isEmpty()) {
                z4 = !b();
            }
        }
        return z4;
    }

    public static final boolean b() {
        boolean z4;
        synchronized (f9004a) {
            try {
                LinkedHashSet linkedHashSet = f9005c;
                if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        if (((c) it.next()).f9025a != b.f9007c) {
                            break;
                        }
                    }
                }
                z4 = f9005c.contains(c.f9021r);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z4;
    }
}
