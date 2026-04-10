package B9;

import A.C0594m2;
import Cd.f;
import I9.e;
import P9.B;
import We.s;
import com.android.camera.data.data.o;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.util.ArrayList;
import java.util.Objects;
import lf.InterfaceC2906a;
import n9.C3012E;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1081a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [K4.u.<clinit>():void, Nf.j.onRenderBefore(com.faceunity.core.entity.FURenderInputData):void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.2.onItemRangeInserted(int, int):void, com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers.Companion.checkNotMainThread():void, com.xiaomi.camera.location.a.<init>(android.app.Application):void] */
    public /* synthetic */ a(int i10) {
        this.f1081a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        String strZ;
        String str;
        boolean z4 = false;
        switch (this.f1081a) {
            case 0:
                return new C9.b();
            case 1:
                return new e();
            case 2:
                if (Z.a.f().O() && Z.a.f().g("pref_ai_audio_new", false)) {
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case 3:
                return ((Y.b) ((ArrayList) Y.b.b()).get(Y.b.a())).b;
            case 4:
                return C0594m2.b("pref_retain_ultra_pixel_params_key", false);
            case 5:
                C3012E c3012e = C3012E.f26691a;
                if (!C3012E.f() || (strZ = o.z()) == null) {
                    return "none";
                }
                switch (strZ.hashCode()) {
                    case -1580965257:
                        return !strZ.equals("watermark_westcoast3_evil_queen") ? "none" : "evil_queen";
                    case -1224641772:
                        str = "watermark_off";
                        break;
                    case -160935892:
                        str = "watermark_westcoast";
                        break;
                    case -62498093:
                        return !strZ.equals("watermark_leica") ? "none" : "lecia";
                    case 287270949:
                        return !strZ.equals("watermark_westcoast3_snow_white") ? "none" : "snow_white";
                    case 690545791:
                        return !strZ.equals("watermark_film") ? "none" : "film";
                    case 1097632449:
                        return !strZ.equals("watermark_regular") ? "none" : "regular";
                    case 1598236601:
                        return !strZ.equals("watermark_leica_100th") ? "none" : "lecia_100th";
                    case 1975030609:
                        return !strZ.equals("watermark_punch_in") ? "none" : "punch_in";
                    default:
                        return "none";
                }
                strZ.equals(str);
                return "none";
            case 6:
                String strG = B.g(-1898253120, "\uf495\uf4ad\uf4a8\uf4b8\uf4ac\uf4ab\uf4b3\uf4a4\uf483\uf4ac\uf48d\uf49a\uf4b5\uf4a9\uf4f6\uf48c\uf4b9\uf4b0\uf4b4\uf4ac\uf497\uf4f7\uf4a1\uf4f8\uf490\uf4f0\uf4aa\uf4f8\uf4aa\uf499\uf4ba\uf499");
                String strG2 = B.g(-1898253120, "\uf4f7\uf487\uf495\uf48f\uf4a9\uf4a8\uf499\uf4ac\uf481\uf4b3\uf493\uf489\uf4aa\uf4b4\uf498\uf487\uf4f5\uf491\uf48a\uf4a7\uf4aa\uf489\uf4a7\uf4b5\uf4b2\uf481\uf4b2\uf4ab\uf491\uf49a\uf4af\uf4b2");
                Objects.requireNonNull(strG, "secretKey cannot be null.");
                Objects.requireNonNull(strG2, "applicationKey cannot be null.");
                f fVar = new f();
                fVar.f1716a = strG;
                fVar.b = strG2;
                B.g(-1898253120, "\uf4a2\uf4b5\uf4a9\uf4ac\uf4a4\uf4e8\uf4ee\uf4ee\uf4ee\uf4e9");
                return new Pa.c(fVar);
            case 7:
                return "saveCover failed";
            case 8:
                return s.f9920a;
            default:
                return CrashlyticsWorkers.Companion.checkNotMainThread$lambda$0();
        }
    }
}
