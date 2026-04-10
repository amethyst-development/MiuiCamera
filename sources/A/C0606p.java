package A;

import M0.f;
import V3.InterfaceC1061b0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.ActivityBase;
import com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase;
import com.xiaomi.mimoji.common.module.MimojiModule;
import java.util.function.Predicate;

/* JADX INFO: renamed from: A.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0606p implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f361a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.ActivityBase.Zh():int, com.xiaomi.microfilm.dualcam.mode.DualVideoModuleBase.hasRemoteCamera():boolean, com.xiaomi.mimoji.common.module.MimojiModule.lambda$stopScreenLight$13():void, f0.B.j():void, p3.s.d(androidx.fragment.app.FragmentActivity, androidx.fragment.app.Fragment, V3.a0, androidx.fragment.app.FragmentTransaction):void] */
    public /* synthetic */ C0606p(int i10) {
        this.f361a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f361a) {
            case 0:
                int i10 = ActivityBase.f11951V0;
                return ((com.android.camera.module.J) obj).getModuleState().isCreated();
            case 1:
                return ((y2.b) obj).s();
            case 2:
                return ((f.a) obj).f5074c == 1000;
            case 3:
                return DualVideoModuleBase.lambda$hasRemoteCamera$67((f.a) obj);
            case 4:
                return MimojiModule.lambda$stopScreenLight$9((FragmentActivity) obj);
            default:
                return ((Fragment) obj) instanceof InterfaceC1061b0;
        }
    }
}
