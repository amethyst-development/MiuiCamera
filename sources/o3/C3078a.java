package o3;

import A.C0561g;
import V3.InterfaceC1065d0;
import com.android.camera.log.Log;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

/* JADX INFO: renamed from: o3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3078a implements SingleOnSubscribe<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SingleEmitter<Boolean> f27052a;

    public final void a(boolean z4) {
        SingleEmitter<Boolean> singleEmitter = this.f27052a;
        if (singleEmitter == null || singleEmitter.isDisposed()) {
            Log.d("AsyncUILoadOnSubscribe", "submit fail.", new Object[0]);
        } else if (((Boolean) InterfaceC1065d0.impl().map(new C0561g(21)).orElse(Boolean.FALSE)).booleanValue()) {
            this.f27052a.onSuccess(Boolean.valueOf(z4));
        }
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter<Boolean> singleEmitter) throws Exception {
        Log.d("AsyncUILoadOnSubscribe", "subscribe", new Object[0]);
        this.f27052a = singleEmitter;
        a(false);
    }
}
