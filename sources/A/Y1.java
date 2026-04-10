package A;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.android.camera.Camera;
import com.android.camera.fragment.beauty.BaseTemplateFragment;
import com.android.camera.fragment.beauty.SubEffectIndicatorLayout;
import com.android.camera.fragment.smartComposition.FragmentSmartComposition;
import com.android.camera.ui.ColorImageView;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughDrawable;
import com.xiaomi.microfilm.vlog.mode.LiveModuleSubVV;
import f0.C2299a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f215a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f216c;

    public /* synthetic */ Y1(int i10, Object obj, Object obj2) {
        this.f215a = i10;
        this.b = obj;
        this.f216c = obj2;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.fragment.smartComposition.FragmentSmartComposition.wc(com.android.camera.fragment.smartComposition.FragmentSmartComposition, f0.a, V3.B):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.f216c;
        Object obj3 = this.b;
        switch (this.f215a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                ((V3.j1) obj).z3((String[]) obj3, (int[]) obj2);
                break;
            case 1:
                V3.B b = (V3.B) obj;
                f0.d0 d0Var = (f0.d0) obj3;
                String str = d0Var.b.get(4);
                String strB = d0Var.B(4);
                List<com.android.camera.data.data.d> list = (List) obj2;
                Iterator<com.android.camera.data.data.d> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().f12804p.equals(strB)) {
                            str = strB;
                        }
                    }
                }
                b.lh(list, 4, str);
                break;
            case 2:
                com.android.camera.fragment.beauty.H h10 = (com.android.camera.fragment.beauty.H) obj;
                int i10 = SubEffectIndicatorLayout.f13662m;
                SubEffectIndicatorLayout subEffectIndicatorLayout = (SubEffectIndicatorLayout) obj3;
                ColorImageView colorImageView = new ColorImageView(subEffectIndicatorLayout.getContext().getApplicationContext());
                M.i.n(colorImageView);
                colorImageView.setImageResource(h10.b);
                int andIncrement = ((AtomicInteger) obj2).getAndIncrement();
                colorImageView.setTag(h10);
                subEffectIndicatorLayout.addView(colorImageView);
                if (h10.f13638c) {
                    com.android.camera.fragment.beauty.t tVar = subEffectIndicatorLayout.f13663a;
                    if (tVar != null) {
                        ((BaseTemplateFragment) tVar).Di(h10, 3);
                    }
                    subEffectIndicatorLayout.c(andIncrement, false);
                    subEffectIndicatorLayout.a(colorImageView, h10.d, true);
                } else {
                    subEffectIndicatorLayout.a(colorImageView, h10.d, false);
                }
                colorImageView.setOnClickListener(subEffectIndicatorLayout);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) colorImageView.getLayoutParams();
                if (marginLayoutParams != null && andIncrement != 0) {
                    marginLayoutParams.setMarginStart(subEffectIndicatorLayout.f13668i);
                }
                colorImageView.setRotation(0);
                break;
            case 3:
                ((MainTopBar) obj3).lambda$onMeterClick$9((View) obj2, (b0.K) obj);
                break;
            case 4:
                ((StrikethroughDrawable) obj).drawStrikethrough((Canvas) obj3, (PorterDuffColorFilter) obj2);
                break;
            case 5:
                ((V3.e1) obj).expandExtraView((b0.V) obj3, (View) obj2, 237, 4);
                break;
            case 6:
                LiveModuleSubVV.lambda$onNewUriArrived$12((String) obj3, (Uri) obj2, (Y3.g) obj);
                break;
            default:
                ((V3.B) obj).n4(((C2299a) obj2).getComponentDataItem(((FragmentSmartComposition) obj3).mCurrentMode, "off"));
                break;
        }
    }
}
