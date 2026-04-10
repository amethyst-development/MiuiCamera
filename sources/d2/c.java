package d2;

import android.content.Context;
import androidx.core.math.MathUtils;
import com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM;
import f0.C2292E;
import i2.InterfaceC2753i;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class c extends ExtraSliderBeautyLevelAdapterMM {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.android.camera.data.data.c f20624a;

    public c(Context context, com.android.camera.data.data.c cVar, String str, InterfaceC2753i interfaceC2753i) {
        super(context, str, interfaceC2753i);
        this.f20624a = cVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    @Override // com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM, com.android.camera.ui.AbstractC1571c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isStopPoint(int i10) {
        int i11;
        boolean zContains = false;
        if (this.mValidBeautyLevel != null && i10 >= 0) {
            if (!needVirtual()) {
                if (needSample()) {
                    i11 = this.mSampleInterval * i10;
                } else if (i10 <= this.mValidBeautyLevel.size() - 1) {
                    i11 = i10;
                }
                zContains = Arrays.asList(!((C2292E) this.f20624a).f21757f ? C2292E.f21754l : C2292E.f21753k).contains(this.mValidBeautyLevel.get(MathUtils.clamp(i11, 0, this.mValidBeautyLevel.size() - 1)));
            } else if (!isIndexVirtual(i10)) {
                i11 = i10 / this.mRealInterval;
                zContains = Arrays.asList(!((C2292E) this.f20624a).f21757f ? C2292E.f21754l : C2292E.f21753k).contains(this.mValidBeautyLevel.get(MathUtils.clamp(i11, 0, this.mValidBeautyLevel.size() - 1)));
            }
        }
        return zContains || isFlagPosition(i10);
    }
}
