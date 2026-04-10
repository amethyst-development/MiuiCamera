package Ed;

import Wb.f;
import We.s;
import android.util.SparseArray;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.faceunity.core.faceunity.FUSceneKit;
import com.xiaomi.camera.cloudfilter.FilterRepository;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2223a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Ed.b.<init>(Ed.c):void, K4.u.<clinit>():void, Nf.j.onSurfaceDestroy():void, S0.r.<clinit>():void, Tb.j.<clinit>():void, Y9.d.<clinit>():void, com.android.camera2.compat.theme.custom.mm.top.editor.TopEditor.initData.2.onItemRangeInserted(int, int):void] */
    public /* synthetic */ a(int i10) {
        this.f2223a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f2223a) {
            case 0:
                return FUSceneKit.INSTANCE.getInstance();
            case 1:
                return Boolean.valueOf(o.i());
            case 2:
                return Boolean.valueOf(o.K());
            case 3:
                return Boolean.valueOf(h.w0());
            case 4:
                return new FilterRepository();
            case 5:
                return Boolean.valueOf(f.c("debug.force.upgrade", false));
            case 6:
                if (Y9.d.f10293a == null) {
                    l.n("app");
                    throw null;
                }
                Bg.l lVar = new Bg.l();
                new SparseArray(4);
                return lVar;
            case 7:
                return "onSurfaceDestroy";
            default:
                return s.f9920a;
        }
    }
}
