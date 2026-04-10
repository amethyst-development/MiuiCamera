package G2;

import H.m;
import J.e;
import com.android.camera.fragment.watermark.wmSettingV1.fragment.FragmentWatermarkBase;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2993a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2994c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ b(int i10, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2993a = i10;
        this.b = obj;
        this.f2994c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2993a) {
            case 0:
                FragmentWatermarkBase fragmentWatermarkBase = (FragmentWatermarkBase) this.b;
                if (fragmentWatermarkBase.isAdded()) {
                    float scaleX = fragmentWatermarkBase.f15080a.getScaleX();
                    int degree = fragmentWatermarkBase.getDegree();
                    boolean z4 = ((AtomicBoolean) this.e).get();
                    ((e) this.f2994c).e((m) this.d, scaleX, degree, z4);
                }
                break;
            default:
                ((MediaSourceEventListener.EventDispatcher) this.b).lambda$loadCompleted$1((MediaSourceEventListener) this.f2994c, (LoadEventInfo) this.d, (MediaLoadData) this.e);
                break;
        }
    }
}
