package U1;

import A3.C0;
import A3.C0665b0;
import L0.C0916h;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.R;
import com.android.camera.log.Log;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class n implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FrameLayout f8756a;
    public ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f8757c;
    public ImageView d;
    public ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f8758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ImageView f8759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FrameLayout f8760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f8761i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public View f8762j;

    public static void b(ViewGroup viewGroup, int i10, int i11, int i12, int i13) {
        for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
            View childAt = viewGroup.getChildAt(i14);
            int i15 = childAt.getTag() instanceof p2.c ? ((p2.c) childAt.getTag()).e : -1;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (i15 == 5 || layoutParams.gravity != 8388691) {
                int i16 = layoutParams.gravity;
                if (i16 == 8388693) {
                    layoutParams.bottomMargin = i10 * i12;
                    layoutParams.leftMargin = 0;
                    layoutParams.rightMargin = 0;
                    childAt.setLayoutParams(layoutParams);
                    if (childAt.getVisibility() == 0) {
                        i12++;
                    }
                } else if (i16 == 81) {
                    layoutParams.bottomMargin = i10 * i13;
                    layoutParams.leftMargin = 0;
                    layoutParams.rightMargin = 0;
                    childAt.setLayoutParams(layoutParams);
                    if (childAt.getVisibility() == 0) {
                        i13++;
                    }
                }
            } else {
                layoutParams.bottomMargin = i10 * i11;
                layoutParams.leftMargin = 0;
                layoutParams.rightMargin = 0;
                childAt.setLayoutParams(layoutParams);
                if (childAt.getVisibility() == 0) {
                    i11++;
                }
            }
        }
    }

    public int a() {
        return 0;
    }

    @Override // U1.g
    public final void initView(View view) {
        this.f8762j = view;
        this.f8756a = (FrameLayout) view.findViewById(R.id.panel_entrance_root);
        this.f8758f = (ImageView) view.findViewById(R.id.popup_center_tip_image);
        this.b = (ImageView) view.findViewById(R.id.popup_left_tip_image);
        this.f8757c = (ImageView) view.findViewById(R.id.popup_left_tip_extra_image);
        this.d = (ImageView) view.findViewById(R.id.popup_right_tip_image);
        this.e = (ImageView) view.findViewById(R.id.popup_right_tip_extra_image);
        this.f8759g = (ImageView) view.findViewById(R.id.popup_right_tip_high_image);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.custom_panel_entrance_root);
        this.f8760h = frameLayout;
        frameLayout.removeAllViews();
        FrameLayout frameLayout2 = (FrameLayout) view.findViewById(R.id.dynamic_panel_entrance_root);
        this.f8761i = frameLayout2;
        frameLayout2.removeAllViews();
    }

    @Override // U1.g
    public void updateLayout() {
        if (this.f8762j == null) {
            return;
        }
        Log.d("NormalModeBottomTipsLayout", "NormalModeBottomTipsLayout update layout", new Object[0]);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8762j.getLayoutParams();
        layoutParams.bottomMargin = a() + C3290b.i();
        layoutParams.width = C3290b.g(6).width();
        layoutParams.gravity = 81;
        this.f8762j.setLayoutParams(layoutParams);
        this.f8762j.setMinimumHeight(this.f8762j.getResources().getDimensionPixelSize(R.dimen.cd1) * 2);
        FrameLayout frameLayout = this.f8760h;
        if (frameLayout == null) {
            return;
        }
        int dimensionPixelSize = frameLayout.getResources().getDimensionPixelSize(R.dimen.bei);
        ImageView imageView = this.b;
        int i10 = (imageView == null || !imageView.isShown()) ? 0 : 1;
        ImageView imageView2 = this.d;
        int i11 = (imageView2 == null || !imageView2.isShown()) ? 0 : 1;
        FrameLayout frameLayout2 = this.f8760h;
        View view = null;
        if (frameLayout2 != null && frameLayout2.getVisibility() == 0 && this.f8760h.getChildCount() != 0) {
            int i12 = 0;
            while (true) {
                if (i12 >= this.f8760h.getChildCount()) {
                    break;
                }
                View childAt = this.f8760h.getChildAt(i12);
                if (childAt.getTag() != null && (childAt.getTag() instanceof p2.c) && ((p2.c) childAt.getTag()).e == 5) {
                    view = childAt;
                    break;
                }
                i12++;
            }
        }
        int i13 = (((Boolean) a4.d.impl().map(new C0665b0(7)).orElse(Boolean.FALSE)).booleanValue() ? 1 : 0) + i10 + ((view == null || view.getVisibility() != 0) ? 0 : 1);
        int iIntValue = ((Integer) a4.d.impl().filter(new C0916h(3)).map(new C0(7)).orElse(0)).intValue();
        b(this.f8760h, dimensionPixelSize, i13, i11, iIntValue);
        b(this.f8761i, dimensionPixelSize, i13, i11, iIntValue);
        int dimensionPixelSize2 = this.f8760h.getResources().getDimensionPixelSize(R.dimen.bei);
        int i14 = this.d.getTag() != null ? dimensionPixelSize2 : 0;
        if (this.e.getTag() != null) {
            i14 = dimensionPixelSize2 * 2;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f8759g.getLayoutParams();
        layoutParams2.setMargins(0, 0, 0, i14);
        this.f8759g.setLayoutParams(layoutParams2);
    }
}
