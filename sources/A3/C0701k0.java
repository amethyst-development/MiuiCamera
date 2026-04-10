package A3;

import android.text.TextUtils;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCinemasterProcess;
import java.util.function.Predicate;

/* JADX INFO: renamed from: A3.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0701k0 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f707a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C0701k0(Object obj, int i10) {
        this.f707a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f707a) {
            case 0:
                return !TextUtils.isEmpty((String) this.b);
            case 1:
                return ((Me.t) obj).a() == ((De.d) this.b);
            default:
                return ((FragmentCinemasterProcess) this.b).lambda$onRemoteCameraStateChanged$16((I0.c) obj);
        }
    }
}
