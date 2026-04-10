package Bg;

import V3.B;
import V3.InterfaceC1064d;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.Z;
import com.xiaomi.camera.module.PhotoBase;
import za.C3767a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1266a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Bg.q.z(Bg.h):Bg.f, com.xiaomi.camera.module.PhotoBase.playSoundNoPreviewThumbnail(boolean):void] */
    public /* synthetic */ o(int i10) {
        this.f1266a = i10;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f1266a) {
            case 0:
                h it = (h) obj;
                kotlin.jvm.internal.l.f(it, "it");
                return it.iterator();
            case 1:
                InterfaceC1086o p10 = (InterfaceC1086o) obj;
                kotlin.jvm.internal.l.f(p10, "p");
                p10.cd(19);
                p10.cd(3);
                return We.s.f9920a;
            case 2:
                return Boolean.valueOf(((C3767a) obj).f30669a && ((Boolean) Y9.d.b().a(Boolean.TRUE, "pref_scan_qrcode_key")).booleanValue());
            case 3:
                B configChanges = (B) obj;
                kotlin.jvm.internal.l.f(configChanges, "configChanges");
                configChanges.bd(160, false);
                return We.s.f9920a;
            case 4:
                Z obj2 = (Z) obj;
                kotlin.jvm.internal.l.f(obj2, "obj");
                return obj2.I4();
            case 5:
                InterfaceC1065d0 p11 = (InterfaceC1065d0) obj;
                kotlin.jvm.internal.l.f(p11, "p");
                if (p11.Wb(7, 254)) {
                    p11.U3(7, 254, 3);
                } else {
                    p11.U3(7, 254, 2);
                }
                return We.s.f9920a;
            case 6:
                ((ba.h) obj).c();
                return We.s.f9920a;
            default:
                return PhotoBase.playSoundNoPreviewThumbnail$lambda$5((InterfaceC1064d) obj);
        }
    }
}
