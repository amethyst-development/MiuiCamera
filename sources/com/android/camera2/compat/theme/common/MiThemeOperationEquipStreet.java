package com.android.camera2.compat.theme.common;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.street.ui.FragmentEquipStreetNew;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationEquipStreet;", "Lcom/android/camera2/compat/theme/common/MiThemeOperationEquipStreetInterface;", "<init>", "()V", "getFragment", "Lcom/android/camera/features/mode/street/ui/FragmentEquipStreetNew;", "getZoomRingItem", "", al.f19795ah, "Landroid/view/View;", "isSelect", "", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MiThemeOperationEquipStreet implements MiThemeOperationEquipStreetInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationEquipStreetInterface
    public void getZoomRingItem(View view, boolean isSelect) {
        l.f(view, "view");
        if (!isSelect) {
            view.setBackground(null);
            return;
        }
        Drawable drawable = AppCompatResources.getDrawable(view.getContext(), R.drawable.bg_equip_street_ring_item_selected);
        if (drawable != null) {
            drawable.setColorFilter(Y.a.e(o.x(), true));
        }
        view.setBackground(drawable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getFragment()Lcom/android/camera/features/mode/street/ui/BaseFragmentEquipStreet; */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationEquipStreetInterface
    public FragmentEquipStreetNew getFragment() {
        return new FragmentEquipStreetNew();
    }
}
