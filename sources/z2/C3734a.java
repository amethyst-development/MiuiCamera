package z2;

import android.graphics.Canvas;
import com.android.camera.ui.AbstractC1571c;
import com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM;

/* JADX INFO: renamed from: z2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3734a extends ExtraSliderBeautyLevelAdapterMM {
    @Override // com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM, com.android.camera.ui.AbstractC1571c.a
    public final void draw(AbstractC1571c.a.C0217a c0217a, int i10, Canvas canvas, boolean z4, int i11, float f10, int i12) {
        super.draw(c0217a, i10, canvas, z4, i11, f10, i12);
        if (z4) {
            return;
        }
        if (i10 == 0 || i10 == getCount() - 1) {
            drawText(canvas, false, mapPositionToValue(i10));
        }
    }
}
