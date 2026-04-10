package A;

import android.hardware.camera2.CaptureResult;
import android.net.Uri;
import android.util.Pair;
import com.android.camera.Camera;
import com.android.camera.fragment.watermark.wmSettingV2.custom.WmCustomEditActivity;
import com.android.camera.log.Log;
import com.xiaomi.milive.ui.LiveWorkspaceAdapter;
import com.xiaomi.mimoji.gif.FragmentGifEdit;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f208a;
    public final /* synthetic */ Object b;

    public /* synthetic */ X0(Object obj, int i10) {
        this.f208a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        Object obj2 = this.b;
        switch (this.f208a) {
            case 0:
                E3.i iVar = (E3.i) obj;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                Camera camera = (Camera) obj2;
                camera.getClass();
                if (iVar.b()) {
                    ((com.android.camera.module.J) iVar.get()).onModuleReuse(camera);
                }
                return iVar;
            case 1:
                CaptureResult captureResult = (CaptureResult) obj;
                B3.b bVar = (B3.b) obj2;
                bVar.getClass();
                ArrayList arrayList = bVar.b;
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                if (!bVar.e) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb2 = B3.b.f1061g ? new StringBuilder() : null;
                    boolean z4 = bVar.f1064f.get();
                    long j10 = 0;
                    int i10 = 0;
                    long jCurrentTimeMillis2 = 0;
                    while (i10 < arrayList.size()) {
                        B3.d dVar = (B3.d) arrayList.get(i10);
                        if (dVar != null) {
                            if (dVar.e() > 0 && dVar.d == j10) {
                                dVar.d = ((long) dVar.e()) + jCurrentTimeMillis;
                            }
                            if (jCurrentTimeMillis - dVar.d >= dVar.d()) {
                                dVar.d = jCurrentTimeMillis;
                                if (!dVar.h() || !z4) {
                                    if (sb2 != null) {
                                        jCurrentTimeMillis2 = System.currentTimeMillis();
                                    }
                                    if (dVar.i(captureResult)) {
                                        if (dVar.h()) {
                                            arrayList2.add(Integer.valueOf(i10));
                                        }
                                        if (sb2 != null) {
                                            sb2.append(dVar.f());
                                            sb2.append("-");
                                            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                                            sb2.append(" | ");
                                        }
                                    }
                                }
                            }
                        }
                        i10++;
                        j10 = 0;
                    }
                    if (sb2 != null) {
                        Log.d("ASDInterceptorChain", sb2.toString(), new Object[0]);
                    }
                }
                return arrayList2;
            case 2:
                String str = (String) obj;
                int i11 = WmCustomEditActivity.f15159r;
                WmCustomEditActivity wmCustomEditActivity = (WmCustomEditActivity) obj2;
                wmCustomEditActivity.getClass();
                Uri uri = Cb.a.f1708a;
                return new Pair(str, Boolean.valueOf(Cb.a.a(wmCustomEditActivity.f15163i.getContext(), str.replace(" ", ""))));
            case 3:
                String str2 = (String) obj;
                LiveWorkspaceAdapter liveWorkspaceAdapter = (LiveWorkspaceAdapter) obj2;
                liveWorkspaceAdapter.getClass();
                Uri uri2 = Cb.a.f1708a;
                return new Pair(str2, Boolean.valueOf(Cb.a.a(liveWorkspaceAdapter.e.getContext(), str2)));
            default:
                return ((FragmentGifEdit) obj2).f19462j.getResult();
        }
    }
}
