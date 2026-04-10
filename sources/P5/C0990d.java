package P5;

import M0.f;
import androidx.fragment.app.FragmentActivity;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.xiaomi.mimoji.common.module.MimojiModule;
import java.util.ArrayList;
import java.util.function.Predicate;

/* JADX INFO: renamed from: P5.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0990d implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7043a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [P5.g.s():java.lang.Byte, com.android.camera.Camera.ac(com.android.camera.module.loader.base.StartControl):void, com.android.camera2.compat.theme.custom.mm.top.TopBarUtils.isConfigMultiCamRelelect():boolean, com.xiaomi.mimoji.common.module.MimojiModule.startScreenLight(int, int):boolean] */
    public /* synthetic */ C0990d(int i10) {
        this.f7043a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f7043a) {
            case 0:
                return ((ArrayList) obj).size() > 0;
            case 1:
                return TopBarUtils.lambda$isConfigMultiCamRelelect$119((f.a) obj);
            case 2:
                return MimojiModule.lambda$startScreenLight$6((FragmentActivity) obj);
            default:
                return ((Integer) obj).intValue() != 240;
        }
    }
}
