package Eh;

import A.P;
import Dh.b;
import Ih.j;
import Ih.k;
import Ih.o;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import androidx.core.view.WindowInsetsCompat;
import java.lang.ref.WeakReference;
import java.util.Collection;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.IFolme;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ValueProperty;
import miuix.animation.property.ViewProperty;
import miuix.animation.utils.EaseManager;
import miuix.appcompat.app.AlertDialog;
import miuix.core.util.SystemProperties;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Eh.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f2498g = new a("animY", 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2499a;
    public IFolme b;
    public float d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WindowInsetsAnimationController f2501f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2500c = false;
    public int e = 0;

    public class a extends ValueProperty<e> {
        @Override // miuix.animation.property.ValueProperty, miuix.animation.property.FloatProperty
        public final float getValue(Object obj) {
            return ((e) obj).d;
        }

        @Override // miuix.animation.property.ValueProperty, miuix.animation.property.FloatProperty
        public final void setValue(Object obj, float f10) {
            ((e) obj).d = f10;
        }
    }

    public class b extends ViewOnLayoutChangeListenerC0033e {
        public final /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, View view2, int i10) {
            super(view, view2);
            this.e = i10;
        }

        @Override // Eh.e.ViewOnLayoutChangeListenerC0033e, android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            Insets insets;
            super.onLayoutChange(view, i10, i11, i12, i13, i14, i15, i16, i17);
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets != null) {
                boolean zIsVisible = rootWindowInsets.isVisible(WindowInsets.Type.ime());
                insets = rootWindowInsets.getInsets(WindowInsets.Type.ime());
                Insets insets2 = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars());
                if (zIsVisible) {
                    e.this.e = insets.bottom - insets2.bottom;
                }
            } else {
                insets = null;
            }
            Context context = view.getContext();
            if (!k.j(context) || k.h(context)) {
                return;
            }
            Display displayA = o.a(context);
            Point point = this.d;
            displayA.getRealSize(point);
            Rect rect = this.f2508c;
            if (rect.left == 0 && rect.right == point.x) {
                if (rect.top >= ((int) (point.y * 0.2f))) {
                    int i18 = this.e + (insets != null ? insets.bottom : 0);
                    View view2 = this.b.get();
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        if (marginLayoutParams.bottomMargin != i18) {
                            marginLayoutParams.bottomMargin = i18;
                            view2.setLayoutParams(marginLayoutParams);
                        }
                    }
                }
            }
        }
    }

    public class c implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f2503a;
        public final /* synthetic */ AlertDialog.d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ b f2504c;

        public c(View view, boolean z4, AlertDialog.d dVar, b bVar) {
            this.f2503a = view;
            this.b = dVar;
            this.f2504c = bVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            e eVar = e.this;
            View view2 = this.f2503a;
            Rect rectD = e.d(eVar, view2);
            if (eVar.f2499a) {
                Log.i("PhoneDialogAnim", "onLayoutChange: contentView.height > 0, contentViewMargins: " + rectD);
            }
            int height = view2.getHeight() + rectD.bottom;
            e.e(height, view);
            e.f(eVar, view, height, this.b, this.f2504c);
            view.setVisibility(0);
        }
    }

    public class d implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AlertDialog.d f2505a;
        public final /* synthetic */ b b;

        public d(boolean z4, AlertDialog.d dVar, b bVar) {
            this.f2505a = dVar;
            this.b = bVar;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            view.removeOnLayoutChangeListener(this);
            e eVar = e.this;
            Rect rectD = e.d(eVar, view);
            if (eVar.f2499a) {
                Log.i("PhoneDialogAnim", "onLayoutChange: contentView.height <= 0, contentViewMargins: " + rectD);
            }
            int i18 = (i13 - i11) + rectD.bottom;
            e.e(i18, view);
            e.f(eVar, view, i18, this.f2505a, this.b);
        }
    }

    /* JADX INFO: renamed from: Eh.e$e, reason: collision with other inner class name */
    public class ViewOnLayoutChangeListenerC0033e implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<View> f2507a;
        public final WeakReference<View> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Rect f2508c = new Rect();
        public final Point d = new Point();

        public ViewOnLayoutChangeListenerC0033e(View view, View view2) {
            this.f2507a = new WeakReference<>(view.getRootView());
            this.b = new WeakReference<>(view2);
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            View view2 = this.f2507a.get();
            if (view2 != null) {
                view2.getWindowVisibleDisplayFrame(this.f2508c);
            }
        }
    }

    public class f extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<b.a> f2509a;
        public WeakReference<View> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f2510c;

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            j.a(this.f2510c);
            View view = this.b.get();
            if (view != null) {
                view.setTag("hide");
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            View view = this.b.get();
            if (view != null) {
                view.setTag(null);
            }
            j.b(this.f2510c);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            View view = this.b.get();
            if (view != null) {
                view.setTag(null);
            }
            b.a aVar = this.f2509a.get();
            if (aVar != null) {
                aVar.end();
            } else {
                Log.d("PhoneDialogAnim", "onComplete mOnDismiss get null");
            }
            j.b(this.f2510c);
        }
    }

    public class g extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<AlertDialog.d> f2511a;
        public b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final WeakReference<View> f2512c;
        public final int d = j.b.getAndIncrement();

        public g(AlertDialog.d dVar, b bVar, View view) {
            this.f2511a = new WeakReference<>(dVar);
            this.b = bVar;
            this.f2512c = new WeakReference<>(view);
        }

        public final void a() {
            View view = this.f2512c.get();
            if (view != null) {
                view.setTag(null);
                b bVar = this.b;
                if (bVar != null) {
                    view.removeOnLayoutChangeListener(bVar);
                    this.b = null;
                }
            }
            AlertDialog.d dVar = this.f2511a.get();
            if (dVar != null) {
                dVar.onShowAnimComplete();
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            j.a(this.d);
            View view = this.f2512c.get();
            if (view != null) {
                view.setTag("show");
                b bVar = this.b;
                if (bVar != null) {
                    view.addOnLayoutChangeListener(bVar);
                }
            }
            AlertDialog.d dVar = this.f2511a.get();
            if (dVar != null) {
                dVar.onShowAnimStart();
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            a();
            this.f2511a.clear();
            this.f2512c.clear();
            j.b(this.d);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            WindowInsets rootWindowInsets;
            a();
            WeakReference<View> weakReference = this.f2512c;
            View view = weakReference.get();
            if (view != null && Build.VERSION.SDK_INT >= 30 && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                boolean zIsVisible = rootWindowInsets.isVisible(WindowInsets.Type.ime());
                Insets insets = rootWindowInsets.getInsets(WindowInsets.Type.ime());
                Insets insets2 = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars());
                e eVar = e.this;
                if (zIsVisible) {
                    eVar.e = insets.bottom - insets2.bottom;
                } else {
                    eVar.e = 0;
                }
                if (eVar.f2499a) {
                    StringBuilder sbH = P.h("onAnimationEnd: isImeVisible = ", ", mImeHeight = ", zIsVisible);
                    sbH.append(eVar.e);
                    Log.d("PhoneDialogAnim", sbH.toString());
                    Log.d("PhoneDialogAnim", "onAnimationEnd: imeInsets = " + insets);
                    Log.d("PhoneDialogAnim", "onAnimationEnd: navigationBarInsets = " + insets2);
                    Log.d("PhoneDialogAnim", "onAnimationEnd: newValue = 0");
                }
            }
            this.f2511a.clear();
            weakReference.clear();
            j.b(this.d);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            WindowInsets rootWindowInsets;
            View view = this.f2512c.get();
            if (view == null) {
                return;
            }
            int i10 = Build.VERSION.SDK_INT;
            e eVar = e.this;
            if (i10 >= 30 && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                boolean zIsVisible = rootWindowInsets.isVisible(WindowInsets.Type.ime());
                Insets insets = rootWindowInsets.getInsets(WindowInsets.Type.ime());
                Insets insets2 = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars());
                if (!zIsVisible || eVar.f2500c) {
                    eVar.e = 0;
                } else {
                    eVar.e = insets.bottom - insets2.bottom;
                }
                if (eVar.f2499a) {
                    StringBuilder sbH = P.h("onAnimationEnd: isImeVisible = ", ", mImeHeight = ", zIsVisible);
                    sbH.append(eVar.e);
                    Log.d("PhoneDialogAnim", sbH.toString());
                    Log.d("PhoneDialogAnim", "onAnimationEnd: imeInsets = " + insets);
                    Log.d("PhoneDialogAnim", "onAnimationEnd: navigationBarInsets = " + insets2);
                    Log.d("PhoneDialogAnim", "onAnimationEnd: newValue = 0");
                }
            }
            UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, e.f2498g);
            if (updateInfoFindBy != null) {
                view.setTranslationY(updateInfoFindBy.getFloatValue() - eVar.e);
            }
        }
    }

    public class h extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<View> f2513a;

        public h(View view) {
            this.f2513a = new WeakReference<>(view);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            WindowInsets rootWindowInsets;
            View view = this.f2513a.get();
            if (view == null) {
                return;
            }
            int i10 = Build.VERSION.SDK_INT;
            e eVar = e.this;
            if (i10 >= 30 && (rootWindowInsets = view.getRootWindowInsets()) != null) {
                boolean zIsVisible = rootWindowInsets.isVisible(WindowInsets.Type.ime());
                Insets insets = rootWindowInsets.getInsets(WindowInsets.Type.ime());
                Insets insets2 = rootWindowInsets.getInsets(WindowInsets.Type.navigationBars());
                if (!zIsVisible || eVar.f2500c) {
                    eVar.e = 0;
                } else {
                    eVar.e = insets.bottom - insets2.bottom;
                }
                if (eVar.f2499a) {
                    StringBuilder sbH = P.h("onAnimationEnd: isImeVisible = ", ", mImeHeight = ", zIsVisible);
                    sbH.append(eVar.e);
                    Log.d("PhoneDialogAnim", sbH.toString());
                    Log.d("PhoneDialogAnim", "onAnimationEnd: imeInsets = " + insets);
                    Log.d("PhoneDialogAnim", "onAnimationEnd: navigationBarInsets = " + insets2);
                }
            }
            UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, e.f2498g);
            if (updateInfoFindBy != null) {
                view.setTranslationY(updateInfoFindBy.getFloatValue() - eVar.e);
            }
        }
    }

    public e() {
        this.f2499a = false;
        String str = "";
        try {
            String str2 = SystemProperties.get("log.tag.alertdialog.ime.debug.enable");
            if (str2 != null) {
                str = str2;
            }
        } catch (Exception e) {
            Log.i("PhoneDialogAnim", "can not access property log.tag.alertdialog.ime.enable, debug mode disabled", e);
        }
        this.f2499a = TextUtils.equals(com.xiaomi.onetrack.util.a.f20365i, str);
    }

    public static Rect d(e eVar, View view) {
        eVar.getClass();
        Rect rect = new Rect();
        if (view == null) {
            rect.left = 0;
            rect.top = 0;
            rect.right = 0;
            rect.bottom = 0;
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                rect.left = marginLayoutParams.leftMargin;
                rect.top = marginLayoutParams.topMargin;
                rect.right = marginLayoutParams.rightMargin;
                rect.bottom = marginLayoutParams.bottomMargin;
            }
        }
        return rect;
    }

    public static void e(int i10, View view) {
        view.animate().cancel();
        view.setTranslationY(i10);
    }

    public static void f(e eVar, View view, int i10, AlertDialog.d dVar, b bVar) {
        eVar.getClass();
        AnimConfig animConfig = new AnimConfig();
        animConfig.setEase(EaseManager.getStyle(-2, 0.82f, 0.3f));
        animConfig.addListeners(eVar.new g(dVar, bVar, view));
        if (eVar.b == null) {
            eVar.b = Folme.use(eVar);
        }
        IFolme iFolme = eVar.b;
        Float fValueOf = Float.valueOf(i10);
        a aVar = f2498g;
        iFolme.setTo(aVar, fValueOf).to(aVar, Float.valueOf(0), animConfig);
    }

    @Override // Eh.b
    public final void a(View view, View view2, miuix.appcompat.app.h hVar) {
        if ("hide".equals(view.getTag())) {
            return;
        }
        int height = view.getHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        AnimConfig animConfig = new AnimConfig();
        animConfig.setEase(FolmeEase.decelerate(1.5f, 200L));
        f fVar = new f();
        fVar.f2509a = new WeakReference<>(hVar);
        fVar.b = new WeakReference<>(view);
        fVar.f2510c = j.b.getAndIncrement();
        animConfig.addListeners(fVar);
        animConfig.addListeners(new h(view));
        if (this.b == null) {
            this.b = Folme.use(this);
        }
        if (Build.VERSION.SDK_INT < 30 || view.getTranslationY() >= 0.0f) {
            Folme.use(view).to(ViewProperty.TRANSLATION_Y, Integer.valueOf(height), animConfig);
        } else {
            this.b.to(f2498g, Float.valueOf(height), animConfig);
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null && !k.j(view.getContext())) {
                windowInsetsController.controlWindowInsetsAnimation(WindowInsetsCompat.Type.ime(), -1L, null, null, new Eh.h(this, view, height, animConfig));
            }
        }
        Eh.a.c(view2);
    }

    @Override // Eh.b
    public final void b() {
        IFolme iFolme = this.b;
        if (iFolme != null) {
            iFolme.cancel();
        }
    }

    @Override // Eh.b
    public final void c(View view, View view2, boolean z4, AlertDialog.d dVar) {
        if ("show".equals(view.getTag())) {
            return;
        }
        this.e = 0;
        int i10 = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).bottomMargin;
        if (view.getScaleX() != 1.0f) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        b bVar = Build.VERSION.SDK_INT >= 30 ? new b(view, view2, i10) : null;
        if (view.getHeight() > 0) {
            view.addOnLayoutChangeListener(new c(view, z4, dVar, bVar));
            view.setVisibility(4);
            view.setAlpha(1.0f);
        } else {
            view.addOnLayoutChangeListener(new d(z4, dVar, bVar));
        }
        Eh.a.i(view2);
    }
}
