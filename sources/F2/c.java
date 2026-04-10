package F2;

import A.E1;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import b3.C1343c;
import com.android.camera.R;
import com.android.camera.fragment.watermark.wmSettingV1.WatermarkTopAdapter;
import com.android.camera2.compat.theme.custom.mm.cinemaster.adapter.CineManuallyAdapter;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2650a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.Adapter f2651c;
    public final /* synthetic */ View d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ c(WatermarkTopAdapter watermarkTopAdapter, RecyclerView recyclerView, boolean z4) {
        this.f2651c = watermarkTopAdapter;
        this.d = recyclerView;
        this.b = z4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.cinemaster.adapter.CineManuallyAdapter.e(com.android.camera2.compat.theme.custom.mm.cinemaster.adapter.CineManuallyAdapter, boolean, android.view.View, android.widget.LinearLayout$LayoutParams):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        RecyclerView recyclerView;
        Context context;
        switch (this.f2650a) {
            case 0:
                g gVar = (g) obj;
                WatermarkTopAdapter watermarkTopAdapter = (WatermarkTopAdapter) this.f2651c;
                watermarkTopAdapter.getClass();
                if (gVar.b && (recyclerView = (RecyclerView) this.d) != null && (context = watermarkTopAdapter.f15072c) != null) {
                    boolean z4 = this.b;
                    Bitmap bitmapB = C1343c.b(context, z4 ? R.drawable.wm_image_menu_icon_more_black : R.drawable.wm_image_menu_icon_more_normal);
                    int i10 = z4 ? R.color.alpha12_black : R.color.white_alpha_12;
                    if (bitmapB != null) {
                        gVar.f2658c = C1343c.a(bitmapB, watermarkTopAdapter.f15072c.getResources().getDimensionPixelSize(R.dimen.e03), watermarkTopAdapter.f15072c.getResources().getDimensionPixelSize(R.dimen.e02), watermarkTopAdapter.f15072c.getColor(i10));
                    }
                    recyclerView.post(new E1(watermarkTopAdapter, 2));
                    break;
                }
                break;
            default:
                ((CineManuallyAdapter) this.f2651c).lambda$onBindViewHolder$0(this.b, this.d, (LinearLayout.LayoutParams) obj);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ c(CineManuallyAdapter cineManuallyAdapter, boolean z4, View view) {
        this.f2651c = cineManuallyAdapter;
        this.b = z4;
        this.d = view;
    }
}
