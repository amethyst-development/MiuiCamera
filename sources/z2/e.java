package z2;

import android.view.Choreographer;
import com.android.camera.fragment.softlight.FragmentSoftlight;
import io.reactivex.FlowableEmitter;
import ya.f;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30554a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f30554a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f30554a) {
            case 0:
                ((FragmentSoftlight.a) this.b).f14643a.e.setAlpha(1.0f);
                break;
            default:
                Choreographer choreographer = Choreographer.getInstance();
                final f fVar = (f) this.b;
                choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: ya.a
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j10) {
                        Choreographer choreographer2 = Choreographer.getInstance();
                        final f fVar2 = fVar;
                        choreographer2.postFrameCallback(new Choreographer.FrameCallback() { // from class: ya.b
                            @Override // android.view.Choreographer.FrameCallback
                            public final void doFrame(long j11) {
                                FlowableEmitter<Integer> flowableEmitter = fVar2.f30346n;
                                if (flowableEmitter != null) {
                                    flowableEmitter.onNext(1);
                                }
                            }
                        });
                    }
                });
                break;
        }
    }
}
