package z2;

import com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM;
import com.xiaomi.camera.basic.Global;
import f0.f0;

/* JADX INFO: renamed from: z2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3735b extends ExtraSliderBeautyLevelAdapterMM {
    @Override // com.android.camera.ui.AbstractC1571c.a
    public final String mapShowTextByValue(String str, boolean z4) {
        int iMapValueToPosition = (int) mapValueToPosition(str);
        int[] iArr = ((f0) Z.a.i().v(f0.class)).f21840i;
        if (iMapValueToPosition >= iArr.length) {
            iMapValueToPosition = iArr.length - 1;
        } else if (iMapValueToPosition < 0) {
            iMapValueToPosition = 0;
        }
        return Global.getApplication().getString(iArr[iMapValueToPosition]);
    }
}
