package A3;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Message;
import android.util.Size;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.fragment.mode.FragmentMoreModeBase;
import com.android.camera.module.SuperMoonModule;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.xiaomi.onetrack.api.al;
import java.io.File;
import java.util.ArrayList;
import java.util.function.Consumer;
import yc.C3720b;

/* JADX INFO: renamed from: A3.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0730u implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f824a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f825c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0730u(S3.a aVar, Object obj, int i10) {
        this.f824a = i10;
        this.b = aVar;
        this.f825c = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f824a) {
            case 0:
                V3.c1 c1Var = (V3.c1) obj;
                ActivityBase activityBase = ((Q0) this.b).f565a;
                String strValueOf = String.valueOf(173);
                Bundle bundle = (Bundle) this.f825c;
                c1Var.alertRecommendDescTip("mutex_hdr_quality", 0, activityBase.getString(R.string.g24, new Object[]{b0.b1.c(Integer.parseInt(bundle.getString(strValueOf))), bundle.getString(String.valueOf(174))}), com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                return;
            case 1:
                C3720b.a aVar = (C3720b.a) obj;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(((com.xiaomi.cam.watermark.b) this.b).f18246a);
                sb2.append(File.separator);
                String str = aVar.f30393a;
                if (str == null) {
                    kotlin.jvm.internal.l.n(al.f19770I);
                    throw null;
                }
                sb2.append(str);
                Bitmap bitmapA = Ge.g.a(sb2.toString());
                if (bitmapA != null) {
                    Size size = aVar.b;
                    if (size == null) {
                        kotlin.jvm.internal.l.n("gridSize");
                        throw null;
                    }
                    He.a aVar2 = new He.a();
                    aVar2.e = bitmapA;
                    RectF rectF = aVar.f30394c;
                    if (rectF == null) {
                        kotlin.jvm.internal.l.n("displayRect");
                        throw null;
                    }
                    aVar2.f3502c = rectF;
                    String str2 = aVar.d;
                    if (str2 == null) {
                        kotlin.jvm.internal.l.n("type");
                        throw null;
                    }
                    aVar2.d = str2;
                    aVar2.f3501a = 0;
                    aVar2.b = size.getHeight() * size.getWidth();
                    aVar2.f3503f = bitmapA.getWidth() / size.getWidth();
                    aVar2.f3504g = bitmapA.getHeight() / size.getHeight();
                    ((ArrayList) this.f825c).add(aVar2);
                    return;
                }
                return;
            case 2:
                ((SuperMoonModule) this.b).lambda$handleMessage$16((Message) this.f825c, (V3.B) obj);
                return;
            case 3:
                ((MainTopBar) this.b).lambda$updateRatio$60((String) this.f825c, (b0.U) obj);
                return;
            default:
                FragmentMoreModeBase fragmentMoreModeBase = (FragmentMoreModeBase) this.b;
                fragmentMoreModeBase.getClass();
                if (((V3.E0) obj).e1((String) this.f825c)) {
                    fragmentMoreModeBase.f14382f = null;
                    return;
                }
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0730u(com.xiaomi.cam.watermark.b bVar, Size size, RectF rectF, ArrayList arrayList) {
        this.f824a = 1;
        this.b = bVar;
        this.f825c = arrayList;
    }
}
