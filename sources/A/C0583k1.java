package A;

import com.android.camera.Camera;
import io.reactivex.functions.Action;

/* JADX INFO: renamed from: A.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0583k1 implements Action {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f329a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0583k1(Object obj, int i10) {
        this.f329a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Action
    public final void run() {
        int i10 = this.f329a;
        Object obj = this.b;
        switch (i10) {
            case 0:
                Camera camera = (Camera) obj;
                if (!camera.f11952A0) {
                    camera.sf(camera.Si().f18266i, true);
                }
                break;
            default:
                ((ya.f) obj).f30349q = false;
                break;
        }
    }
}
