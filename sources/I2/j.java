package I2;

import A.RunnableC0648x2;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryPreference;
import miuix.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WmGalleryPreference f3674a;

    public j(WmGalleryPreference wmGalleryPreference) {
        this.f3674a = wmGalleryPreference;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        WmGalleryPreference wmGalleryPreference = this.f3674a;
        LinearLayout linearLayout = wmGalleryPreference.f15107a;
        if (linearLayout != null) {
            linearLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        RecyclerView recyclerView = (RecyclerView) wmGalleryPreference.e.itemView.getParent();
        wmGalleryPreference.b = recyclerView;
        if (recyclerView != null) {
            recyclerView.post(new RunnableC0648x2(this, 6));
        }
    }
}
