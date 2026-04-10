package M;

import android.view.View;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import com.android.camera.ui.C1585p;
import io.reactivex.Completable;
import miuix.animation.Folme;
import miuix.animation.ITouchStyle;
import miuix.animation.IVisibleStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.property.ValueProperty;
import miuix.animation.property.ViewProperty;
import q9.C3188a;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    public class a extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Runnable f5065a;
        public final /* synthetic */ View b;

        public a(View view, Runnable runnable) {
            this.f5065a = runnable;
            this.b = view;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            Runnable runnable = this.f5065a;
            if (runnable != null) {
                runnable.run();
            }
            i.d(this.b);
        }
    }

    public static class b extends TransitionListener {
        static {
            new ValueProperty("update_property");
        }
    }

    public interface c {
        void a(float f10);

        void b();

        void onCancel();

        void onStart();
    }

    public static class d implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1585p f5066a;

        public d(C1585p c1585p) {
            this.f5066a = c1585p;
        }

        @Override // M.i.c
        public final void a(float f10) {
            C1585p c1585p = this.f5066a;
            if (c1585p != null) {
                c1585p.a(f10);
            }
        }

        @Override // M.i.c
        public final void b() {
            C1585p c1585p = this.f5066a;
            if (c1585p != null) {
                c1585p.b();
            }
        }

        @Override // M.i.c
        public final void onCancel() {
        }

        @Override // M.i.c
        public final void onStart() {
            C1585p c1585p = this.f5066a;
            if (c1585p != null) {
                c1585p.onStart();
            }
        }
    }

    public static void a(View view) {
        Completable.create(new O.a(view)).subscribe();
    }

    public static void b(View view, Runnable runnable) {
        IVisibleStyle.VisibleType visibleType = IVisibleStyle.VisibleType.SHOW;
        AnimState animState = new AnimState(visibleType);
        ViewProperty viewProperty = ViewProperty.SCALE_X;
        AnimState animStateAdd = animState.add(viewProperty, 1.0d);
        ViewProperty viewProperty2 = ViewProperty.SCALE_Y;
        AnimState animStateAdd2 = animStateAdd.add(viewProperty2, 1.0d);
        IVisibleStyle.VisibleType visibleType2 = IVisibleStyle.VisibleType.HIDE;
        AnimState animStateAdd3 = new AnimState(visibleType2).add(viewProperty, 0.0d).add(viewProperty2, 0.0d);
        AnimState animState2 = new AnimState(visibleType);
        ViewProperty viewProperty3 = ViewProperty.AUTO_ALPHA;
        Folme.useAt(view).state().fromTo(animStateAdd2, animStateAdd3, new AnimConfig().setEase(-2, 0.9f, 0.3f).setDelay(1000L)).fromTo(animState2.add(viewProperty3, 1.0d), new AnimState(visibleType2).add(viewProperty3, 0.0d), new AnimConfig().setEase(-2, 0.99f, 0.2f).setDelay(1000L).addListeners(new a(view, runnable)));
    }

    public static void c(@NonNull View view, int i10, int i11, int i12) {
        O.c hVar;
        boolean z4 = true;
        boolean z7 = false;
        if (i10 != 0) {
            if (i10 == 1) {
                z7 = true;
            } else if (i10 == 2) {
                z4 = false;
            } else {
                if (i10 != 3) {
                    throw new IllegalArgumentException("unknown direction.");
                }
                z7 = true;
                z4 = false;
            }
        }
        view.setAlpha(0.0f);
        if (z4) {
            view.setTranslationX(z7 ? i11 : -i11);
            hVar = new O.g(view);
        } else {
            view.setTranslationY(z7 ? i11 : -i11);
            hVar = new O.h(view);
        }
        hVar.f5916c = 200;
        hVar.b = i12;
        Completable.create(hVar).subscribe();
    }

    public static void d(View view) {
        if (view == null) {
            return;
        }
        Folme.clean(view);
    }

    public static void e(View view) {
        Folme.useAt(view).touch().handleTouchOf(view, new AnimConfig[0]);
    }

    public static void f(View view, TransitionListener transitionListener) {
        if (transitionListener == null) {
            Folme.useAt(view).touch().setScale(0.9f, ITouchStyle.TouchType.DOWN).handleTouchOf(view, new AnimConfig[0]);
        } else {
            Folme.useAt(view).touch().setScale(0.9f, ITouchStyle.TouchType.DOWN).handleTouchOf(view, new AnimConfig().addListeners(transitionListener));
        }
    }

    public static void g(@ColorRes int i10, View... viewArr) {
        for (View view : viewArr) {
            l(view.getResources().getColor(i10), 1.0f, view);
        }
    }

    public static void h(View... viewArr) {
        for (View view : viewArr) {
            l(view.getResources().getColor(C3188a.dialog_button_bg_pressed), 1.0f, view);
        }
    }

    public static void i(View view) {
        Folme.useAt(view).touch().handleTouchOf(view, new AnimConfig[0]);
    }

    public static void j(float f10, View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                l(0, f10, view);
            }
        }
    }

    public static void k(TransitionListener transitionListener, View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                Folme.useAt(view).touch().setScale(0.98f, ITouchStyle.TouchType.DOWN).setTint(0).handleTouchOf(view, new AnimConfig().addListeners(transitionListener));
            }
        }
    }

    public static void l(int i10, float f10, View view) {
        Folme.useAt(view).touch().setScale(f10, ITouchStyle.TouchType.DOWN).setTint(i10).handleTouchOf(view, new AnimConfig[0]);
    }

    public static void m(View... viewArr) {
        for (View view : viewArr) {
            l(855638016, 0.9f, view);
        }
    }

    public static void n(View view) {
        l(436207616, 1.0f, view);
    }
}
