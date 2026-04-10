package ui;

import A.C0542c0;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import miuix.animation.Folme;
import miuix.animation.FolmeObject;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ValueProperty;
import miuix.animation.utils.EaseManager;
import miuix.smooth.SmoothContainerDrawable2;
import miuix.smooth.SmoothFrameLayout2;

/* JADX INFO: renamed from: ui.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3436d implements FolmeObject {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f28851o = new a("fraction");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final c f28852p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnimConfig f28853a;
    public final AnimConfig b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Folme.ObjectFolmeImpl f28854c;
    public final View d;
    public final View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f28855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f28856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f28857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f28858i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f28859j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f28860k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f28861l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f28862m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public WindowManager.LayoutParams f28863n;

    /* JADX INFO: renamed from: ui.d$a */
    public class a extends ValueProperty<C3436d> {
        @Override // miuix.animation.property.ValueProperty, miuix.animation.property.FloatProperty
        public final float getValue(Object obj) {
            return ((C3436d) obj).f28856g;
        }

        @Override // miuix.animation.property.ValueProperty, miuix.animation.property.FloatProperty
        public final void setValue(Object obj, float f10) {
            ((C3436d) obj).f28856g = f10;
        }
    }

    /* JADX INFO: renamed from: ui.d$b */
    public class b extends ValueProperty<C3436d> {
        @Override // miuix.animation.property.ValueProperty, miuix.animation.property.FloatProperty
        public final float getValue(Object obj) {
            return ((C3436d) obj).f28857h;
        }

        @Override // miuix.animation.property.ValueProperty, miuix.animation.property.FloatProperty
        public final void setValue(Object obj, float f10) {
            ((C3436d) obj).f28857h = f10;
        }
    }

    /* JADX INFO: renamed from: ui.d$c */
    public class c extends ValueProperty<C3436d> {
        @Override // miuix.animation.property.ValueProperty, miuix.animation.property.FloatProperty
        public final float getValue(Object obj) {
            return ((C3436d) obj).f28860k;
        }

        @Override // miuix.animation.property.ValueProperty, miuix.animation.property.FloatProperty
        public final void setValue(Object obj, float f10) {
            ((C3436d) obj).f28860k = f10;
        }
    }

    /* JADX INFO: renamed from: ui.d$d, reason: collision with other inner class name */
    public class C0412d extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f28864a;

        public C0412d(View view) {
            this.f28864a = view;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onBegin(Object obj) {
            View view = C3436d.this.f28855f;
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).suppressLayout(true);
            }
            this.f28864a.setLayerType(2, null);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onCancel(Object obj) {
            this.f28864a.setLayerType(0, null);
            C3436d.this.f28861l = false;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            C3436d c3436d = C3436d.this;
            View view = c3436d.f28855f;
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).suppressLayout(false);
            }
            this.f28864a.setLayerType(0, null);
            c3436d.f28861l = false;
        }
    }

    /* JADX INFO: renamed from: ui.d$e */
    public class e extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f28865a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f28866c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f28867f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f28868g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f28869h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f28870i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final View f28871j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final float f28872k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final float f28873l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final float f28874m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f28875n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f28876o;

        public e(Rect rect, int i10, int i11) {
            new ArrayList();
            this.e = rect.left;
            this.f28867f = rect.top;
            this.f28868g = rect.right;
            this.f28869h = rect.bottom;
            Rect rectA = a(i10, i11, rect);
            this.f28865a = rectA.left;
            this.b = rectA.top;
            this.f28866c = rectA.right;
            this.d = rectA.bottom;
            this.f28870i = C3436d.this.e.getWidth();
            View view = C3436d.this.e;
            int height = view.getHeight();
            this.f28874m = 0.2f;
            int i12 = this.f28870i;
            this.f28875n = i12 == 0 ? 0.0f : height / i12;
            View rootView = view.getRootView();
            this.f28871j = rootView;
            if (rootView.getLayoutParams() instanceof WindowManager.LayoutParams) {
                C3436d.this.f28863n = (WindowManager.LayoutParams) rootView.getLayoutParams();
            } else {
                C3436d.this.f28863n = null;
            }
            float f10 = rootView.getContext().getResources().getDisplayMetrics().density;
            this.f28872k = 4.0f * f10;
            this.f28873l = f10 * 16.0f;
        }

        public final Rect a(int i10, int i11, Rect rect) {
            int i12;
            int i13;
            int i14;
            int i15;
            int iWidth = rect.width();
            int iHeight = rect.height();
            float f10 = iWidth;
            int i16 = (int) (0.15f * f10);
            int i17 = i16 / 5;
            int absoluteGravity = Gravity.getAbsoluteGravity(i10, i11) & 7;
            this.f28870i = iWidth;
            this.f28875n = iWidth == 0 ? 0.0f : iHeight / f10;
            if (absoluteGravity == 3) {
                i12 = rect.left;
                i13 = rect.right - (iWidth - i16);
            } else {
                i12 = rect.left + (iWidth - i16);
                i13 = rect.right;
            }
            int absoluteGravity2 = Gravity.getAbsoluteGravity(i10, i11) & 112;
            this.f28876o = absoluteGravity2;
            if (absoluteGravity2 == 48) {
                i14 = rect.top;
                i15 = rect.bottom - (iHeight - i17);
            } else {
                i14 = rect.top + (iHeight - i17);
                i15 = rect.bottom;
            }
            return new Rect(i12, i14, i13, i15);
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            if (TtmlNode.END.equals(obj)) {
                ((View) C3436d.this.f28855f.getParent()).setLeftTopRightBottom(this.e, this.f28867f, this.f28868g, this.f28869h);
            }
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            int i10;
            int i11;
            WindowManager.LayoutParams layoutParams;
            UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, "fraction");
            if (updateInfoFindByName != null) {
                float floatValue = updateInfoFindByName.getFloatValue();
                if (floatValue < 0.0f) {
                    floatValue = 0.0f;
                }
                int i12 = (int) (((this.e - r1) * floatValue) + this.f28865a);
                int i13 = (int) (((this.f28868g - r2) * floatValue) + this.f28866c);
                float f10 = this.f28875n;
                float f11 = this.f28874m;
                float f12 = i13 - i12;
                int iD = (int) ((C0542c0.d(f10, f11, floatValue, f11) * f12) + 0.5f);
                if (this.f28876o == 48.0f) {
                    i10 = this.b;
                    i11 = iD + i10;
                } else {
                    int i14 = this.d;
                    i10 = i14 - iD;
                    i11 = i14;
                }
                C3436d c3436d = C3436d.this;
                View view = (View) c3436d.f28855f.getParent();
                if (view == null) {
                    return;
                }
                view.setLeftTopRightBottom(i12, i10, i13, i11);
                float f13 = f12 / this.f28870i;
                View view2 = c3436d.f28855f;
                view2.setPivotX(0.0f);
                view2.setPivotY(0.0f);
                view2.setScaleX(f13);
                view2.setScaleY(f13);
                View view3 = c3436d.e;
                if (view3 instanceof SmoothFrameLayout2) {
                    float f14 = this.f28873l;
                    if (f14 != 0.0f) {
                        float f15 = this.f28872k;
                        float fD = (int) C0542c0.d(f14, f15, floatValue, f15);
                        ((SmoothFrameLayout2) view3).setCornerRadius(fD);
                        Drawable background = view3.getBackground();
                        if (background instanceof SmoothContainerDrawable2) {
                            ((SmoothContainerDrawable2) background).d(fD);
                        }
                    }
                }
                UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, C3436d.f28852p);
                if (updateInfoFindBy != null) {
                    float floatValue2 = updateInfoFindBy.getFloatValue();
                    View view4 = this.f28871j;
                    if (view4 == null || !view4.isAttachedToWindow() || (layoutParams = c3436d.f28863n) == null) {
                        return;
                    }
                    layoutParams.flags |= c3436d.f28862m;
                    layoutParams.dimAmount = floatValue2;
                    ((WindowManager) view4.getContext().getSystemService("window")).updateViewLayout(view4, c3436d.f28863n);
                }
            }
        }
    }

    static {
        new b("popupBlur", 0.1f);
        f28852p = new c("dim");
    }

    @RequiresApi(api = 29)
    public C3436d(@NonNull View view) {
        View rootView = view.getRootView();
        this.d = rootView;
        this.f28855f = rootView.findViewById(qi.e.spring_back);
        this.f28853a = new AnimConfig().setEase(EaseManager.getStyle(1, 200.0f));
        this.b = new AnimConfig().setEase(EaseManager.getStyle(-2, 0.82f, 0.33f)).addListeners(new C0412d(view));
        this.e = view;
    }

    @Override // miuix.animation.FolmeObject
    public final Folme.ObjectFolmeImpl folme() {
        return this.f28854c;
    }

    @Override // miuix.animation.FolmeObject
    public final void setFolmeImpl(Folme.ObjectFolmeImpl objectFolmeImpl) {
        this.f28854c = objectFolmeImpl;
    }
}
