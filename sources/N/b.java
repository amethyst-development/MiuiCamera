package N;

import com.android.camera.log.Log;
import com.android.camera.ui.AbstractC1567a;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import java.lang.ref.SoftReference;
import miuix.animation.listener.TransitionListener;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements CompletableOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CompletableEmitter f5578a;
    public AbstractC1567a b;

    public static class a extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SoftReference<b> f5579a;

        public a(N.a aVar) {
            this.f5579a = new SoftReference<>(aVar);
        }

        public final void a() {
            b bVar = this.f5579a.get();
            if (bVar == null) {
                Log.w("AnimEndTransitionListen", "onComplete: subScribe is null, returning.", new Object[0]);
                return;
            }
            bVar.a(bVar.b);
            CompletableEmitter completableEmitter = bVar.f5578a;
            if (completableEmitter != null) {
                completableEmitter.onComplete();
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            a();
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            a();
        }
    }

    public abstract void a(AbstractC1567a abstractC1567a);

    @Override // io.reactivex.CompletableOnSubscribe
    public void subscribe(CompletableEmitter completableEmitter) throws Exception {
        this.f5578a = completableEmitter;
    }
}
