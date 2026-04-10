package m;

import A.Q;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import q.C3169a;
import r.C3203e;
import r.C3206h;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import u.e;
import x.AbstractC3610b;
import y.C3648c;
import y.ChoreographerFrameCallbackC3649d;

/* JADX INFO: renamed from: m.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2938j extends Drawable implements Drawable.Callback, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f23927a = new Matrix();
    public C2932d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ChoreographerFrameCallbackC3649d f23928c;
    public float d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f23929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<o> f23930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f23931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public ImageView.ScaleType f23932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public q.b f23933j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public String f23934k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public C3169a f23935l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f23936m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public u.c f23937n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f23938o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f23939p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f23940q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f23941r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f23942s;

    /* JADX INFO: renamed from: m.j$a */
    public class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f23943a;

        public a(String str) {
            this.f23943a = str;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.n(this.f23943a);
        }
    }

    /* JADX INFO: renamed from: m.j$b */
    public class b implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f23944a;
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f23945c;

        public b(String str, String str2, boolean z4) {
            this.f23944a = str;
            this.b = str2;
            this.f23945c = z4;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.o(this.f23944a, this.b, this.f23945c);
        }
    }

    /* JADX INFO: renamed from: m.j$c */
    public class c implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f23946a;
        public final /* synthetic */ int b;

        public c(int i10, int i11) {
            this.f23946a = i10;
            this.b = i11;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.m(this.f23946a, this.b);
        }
    }

    /* JADX INFO: renamed from: m.j$d */
    public class d implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f23948a;
        public final /* synthetic */ float b;

        public d(float f10, float f11) {
            this.f23948a = f10;
            this.b = f11;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.p(this.f23948a, this.b);
        }
    }

    /* JADX INFO: renamed from: m.j$e */
    public class e implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f23950a;

        public e(int i10) {
            this.f23950a = i10;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.j(this.f23950a);
        }
    }

    /* JADX INFO: renamed from: m.j$f */
    public class f implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f23951a;

        public f(float f10) {
            this.f23951a = f10;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.s(this.f23951a);
        }
    }

    /* JADX INFO: renamed from: m.j$g */
    public class g implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C3203e f23952a;
        public final /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ z.c f23953c;

        public g(C3203e c3203e, Object obj, z.c cVar) {
            this.f23952a = c3203e;
            this.b = obj;
            this.f23953c = cVar;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.a(this.f23952a, this.b, this.f23953c);
        }
    }

    /* JADX INFO: renamed from: m.j$h */
    public class h implements ValueAnimator.AnimatorUpdateListener {
        public h() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            C2938j c2938j = C2938j.this;
            u.c cVar = c2938j.f23937n;
            if (cVar != null) {
                cVar.o(c2938j.f23928c.a());
            }
        }
    }

    /* JADX INFO: renamed from: m.j$i */
    public class i implements o {
        public i() {
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.f();
        }
    }

    /* JADX INFO: renamed from: m.j$j, reason: collision with other inner class name */
    public class C0335j implements o {
        public C0335j() {
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.h();
        }
    }

    /* JADX INFO: renamed from: m.j$k */
    public class k implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f23957a;

        public k(int i10) {
            this.f23957a = i10;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.q(this.f23957a);
        }
    }

    /* JADX INFO: renamed from: m.j$l */
    public class l implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f23958a;

        public l(int i10) {
            this.f23958a = i10;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.k(this.f23958a);
        }
    }

    /* JADX INFO: renamed from: m.j$m */
    public class m implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f23959a;

        public m(String str) {
            this.f23959a = str;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.r(this.f23959a);
        }
    }

    /* JADX INFO: renamed from: m.j$n */
    public class n implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f23960a;

        public n(String str) {
            this.f23960a = str;
        }

        @Override // m.C2938j.o
        public final void run() {
            C2938j.this.l(this.f23960a);
        }
    }

    /* JADX INFO: renamed from: m.j$o */
    public interface o {
        void run();
    }

    public C2938j() {
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = new ChoreographerFrameCallbackC3649d();
        this.f23928c = choreographerFrameCallbackC3649d;
        this.d = 1.0f;
        this.e = true;
        this.f23929f = false;
        new HashSet();
        this.f23930g = new ArrayList<>();
        h hVar = new h();
        this.f23931h = hVar;
        this.f23938o = 255;
        this.f23941r = true;
        this.f23942s = false;
        choreographerFrameCallbackC3649d.addUpdateListener(hVar);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, r.f] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, r.f] */
    public final <T> void a(C3203e c3203e, T t10, z.c<T> cVar) {
        if (this.f23937n == null) {
            this.f23930g.add(new g(c3203e, t10, cVar));
            return;
        }
        ?? r02 = c3203e.b;
        boolean zIsEmpty = true;
        if (r02 != 0) {
            r02.g(t10, cVar);
        } else {
            List<C3203e> listG = g(c3203e);
            for (int i10 = 0; i10 < listG.size(); i10++) {
                listG.get(i10).b.g(t10, cVar);
            }
            zIsEmpty = true ^ listG.isEmpty();
        }
        if (zIsEmpty) {
            invalidateSelf();
            if (t10 == p.f23984w) {
                s(this.f23928c.a());
            }
        }
    }

    public final void b() {
        C2932d c2932d = this.b;
        AbstractC3610b.a aVar = w.s.f29810a;
        Rect rect = c2932d.f23912j;
        u.e eVar = new u.e(Collections.emptyList(), c2932d, "__container", -1L, e.a.f28643a, -1L, null, Collections.emptyList(), new s.k(), 0, 0, 0, 0.0f, 0.0f, rect.width(), rect.height(), null, null, Collections.emptyList(), e.b.f28645a, null, false);
        C2932d c2932d2 = this.b;
        this.f23937n = new u.c(this, eVar, c2932d2.f23911i, c2932d2);
    }

    public final void c() {
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = this.f23928c;
        if (choreographerFrameCallbackC3649d.f30217k) {
            choreographerFrameCallbackC3649d.cancel();
        }
        this.b = null;
        this.f23937n = null;
        this.f23933j = null;
        choreographerFrameCallbackC3649d.f30216j = null;
        choreographerFrameCallbackC3649d.f30214h = -2.14748365E9f;
        choreographerFrameCallbackC3649d.f30215i = 2.14748365E9f;
        invalidateSelf();
    }

    public final void d(@NonNull Canvas canvas) {
        float f10;
        float f11;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        ImageView.ScaleType scaleType2 = this.f23932i;
        Matrix matrix = this.f23927a;
        int iSave = -1;
        if (scaleType != scaleType2) {
            if (this.f23937n == null) {
                return;
            }
            float f12 = this.d;
            float fMin = Math.min(canvas.getWidth() / this.b.f23912j.width(), canvas.getHeight() / this.b.f23912j.height());
            if (f12 > fMin) {
                f10 = this.d / fMin;
            } else {
                fMin = f12;
                f10 = 1.0f;
            }
            if (f10 > 1.0f) {
                iSave = canvas.save();
                float fWidth = this.b.f23912j.width() / 2.0f;
                float fHeight = this.b.f23912j.height() / 2.0f;
                float f13 = fWidth * fMin;
                float f14 = fHeight * fMin;
                float f15 = this.d;
                canvas.translate((fWidth * f15) - f13, (f15 * fHeight) - f14);
                canvas.scale(f10, f10, f13, f14);
            }
            matrix.reset();
            matrix.preScale(fMin, fMin);
            this.f23937n.c(canvas, matrix, this.f23938o);
            if (iSave > 0) {
                canvas.restoreToCount(iSave);
                return;
            }
            return;
        }
        if (this.f23937n == null) {
            return;
        }
        Rect bounds = getBounds();
        float fWidth2 = bounds.width() / this.b.f23912j.width();
        float fHeight2 = bounds.height() / this.b.f23912j.height();
        if (this.f23941r) {
            float fMin2 = Math.min(fWidth2, fHeight2);
            if (fMin2 < 1.0f) {
                f11 = 1.0f / fMin2;
                fWidth2 /= f11;
                fHeight2 /= f11;
            } else {
                f11 = 1.0f;
            }
            if (f11 > 1.0f) {
                iSave = canvas.save();
                float fWidth3 = bounds.width() / 2.0f;
                float fHeight3 = bounds.height() / 2.0f;
                float f16 = fWidth3 * fMin2;
                float f17 = fMin2 * fHeight3;
                canvas.translate(fWidth3 - f16, fHeight3 - f17);
                canvas.scale(f11, f11, f16, f17);
            }
        }
        matrix.reset();
        matrix.preScale(fWidth2, fHeight2);
        this.f23937n.c(canvas, matrix, this.f23938o);
        if (iSave > 0) {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(@NonNull Canvas canvas) {
        this.f23942s = false;
        if (this.f23929f) {
            try {
                d(canvas);
            } catch (Throwable unused) {
                C3648c.f30210a.getClass();
            }
        } else {
            d(canvas);
        }
        C2931c.a();
    }

    public final q.b e() {
        if (getCallback() == null) {
            return null;
        }
        q.b bVar = this.f23933j;
        if (bVar != null) {
            Drawable.Callback callback = getCallback();
            Context context = (callback != null && (callback instanceof View)) ? ((View) callback).getContext() : null;
            Context context2 = bVar.f27592a;
            if ((context != null || context2 != null) && !context2.equals(context)) {
                this.f23933j = null;
            }
        }
        if (this.f23933j == null) {
            this.f23933j = new q.b(getCallback(), this.f23934k, this.b.d);
        }
        return this.f23933j;
    }

    @MainThread
    public final void f() {
        if (this.f23937n == null) {
            this.f23930g.add(new i());
            return;
        }
        boolean z4 = this.e;
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = this.f23928c;
        if (z4 || choreographerFrameCallbackC3649d.getRepeatCount() == 0) {
            choreographerFrameCallbackC3649d.f30217k = true;
            boolean zE = choreographerFrameCallbackC3649d.e();
            Iterator it = choreographerFrameCallbackC3649d.b.iterator();
            while (it.hasNext()) {
                ((Animator.AnimatorListener) it.next()).onAnimationStart(choreographerFrameCallbackC3649d, zE);
            }
            choreographerFrameCallbackC3649d.k((int) (choreographerFrameCallbackC3649d.e() ? choreographerFrameCallbackC3649d.b() : choreographerFrameCallbackC3649d.d()));
            choreographerFrameCallbackC3649d.e = 0L;
            choreographerFrameCallbackC3649d.f30213g = 0;
            if (choreographerFrameCallbackC3649d.f30217k) {
                choreographerFrameCallbackC3649d.g(false);
                Choreographer.getInstance().postFrameCallback(choreographerFrameCallbackC3649d);
            }
        }
        if (this.e) {
            return;
        }
        j((int) (choreographerFrameCallbackC3649d.f30211c < 0.0f ? choreographerFrameCallbackC3649d.d() : choreographerFrameCallbackC3649d.b()));
        choreographerFrameCallbackC3649d.g(true);
        boolean zE2 = choreographerFrameCallbackC3649d.e();
        Iterator it2 = choreographerFrameCallbackC3649d.b.iterator();
        while (it2.hasNext()) {
            ((Animator.AnimatorListener) it2.next()).onAnimationEnd(choreographerFrameCallbackC3649d, zE2);
        }
    }

    public final List<C3203e> g(C3203e c3203e) {
        if (this.f23937n == null) {
            C3648c.b("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.f23937n.f(c3203e, 0, arrayList, new C3203e(new String[0]));
        return arrayList;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f23938o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        if (this.b == null) {
            return -1;
        }
        return (int) (r0.f23912j.height() * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        if (this.b == null) {
            return -1;
        }
        return (int) (r0.f23912j.width() * this.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @MainThread
    public final void h() {
        if (this.f23937n == null) {
            this.f23930g.add(new C0335j());
            return;
        }
        boolean z4 = this.e;
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = this.f23928c;
        if (z4 || choreographerFrameCallbackC3649d.getRepeatCount() == 0) {
            choreographerFrameCallbackC3649d.f30217k = true;
            choreographerFrameCallbackC3649d.g(false);
            Choreographer.getInstance().postFrameCallback(choreographerFrameCallbackC3649d);
            choreographerFrameCallbackC3649d.e = 0L;
            if (choreographerFrameCallbackC3649d.e() && choreographerFrameCallbackC3649d.f30212f == choreographerFrameCallbackC3649d.d()) {
                choreographerFrameCallbackC3649d.f30212f = choreographerFrameCallbackC3649d.b();
            } else if (!choreographerFrameCallbackC3649d.e() && choreographerFrameCallbackC3649d.f30212f == choreographerFrameCallbackC3649d.b()) {
                choreographerFrameCallbackC3649d.f30212f = choreographerFrameCallbackC3649d.d();
            }
        }
        if (this.e) {
            return;
        }
        j((int) (choreographerFrameCallbackC3649d.f30211c < 0.0f ? choreographerFrameCallbackC3649d.d() : choreographerFrameCallbackC3649d.b()));
        choreographerFrameCallbackC3649d.g(true);
        boolean zE = choreographerFrameCallbackC3649d.e();
        Iterator it = choreographerFrameCallbackC3649d.b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(choreographerFrameCallbackC3649d, zE);
        }
    }

    public final boolean i(C2932d c2932d) {
        if (this.b == c2932d) {
            return false;
        }
        this.f23942s = false;
        c();
        this.b = c2932d;
        b();
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = this.f23928c;
        boolean z4 = choreographerFrameCallbackC3649d.f30216j == null;
        choreographerFrameCallbackC3649d.f30216j = c2932d;
        if (z4) {
            choreographerFrameCallbackC3649d.l((int) Math.max(choreographerFrameCallbackC3649d.f30214h, c2932d.f23913k), (int) Math.min(choreographerFrameCallbackC3649d.f30215i, c2932d.f23914l));
        } else {
            choreographerFrameCallbackC3649d.l((int) c2932d.f23913k, (int) c2932d.f23914l);
        }
        float f10 = choreographerFrameCallbackC3649d.f30212f;
        choreographerFrameCallbackC3649d.f30212f = 0.0f;
        choreographerFrameCallbackC3649d.k((int) f10);
        s(choreographerFrameCallbackC3649d.getAnimatedFraction());
        u(this.d);
        v();
        ArrayList<o> arrayList = this.f23930g;
        Iterator it = new ArrayList(arrayList).iterator();
        while (it.hasNext()) {
            ((o) it.next()).run();
            it.remove();
        }
        arrayList.clear();
        c2932d.f23906a.f23993a = this.f23939p;
        return true;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        if (this.f23942s) {
            return;
        }
        this.f23942s = true;
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = this.f23928c;
        if (choreographerFrameCallbackC3649d == null) {
            return false;
        }
        return choreographerFrameCallbackC3649d.f30217k;
    }

    public final void j(int i10) {
        if (this.b == null) {
            this.f23930g.add(new e(i10));
        } else {
            this.f23928c.k(i10);
        }
    }

    public final void k(int i10) {
        if (this.b == null) {
            this.f23930g.add(new l(i10));
            return;
        }
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = this.f23928c;
        choreographerFrameCallbackC3649d.l(choreographerFrameCallbackC3649d.f30214h, i10 + 0.99f);
    }

    public final void l(String str) {
        C2932d c2932d = this.b;
        if (c2932d == null) {
            this.f23930g.add(new n(str));
            return;
        }
        C3206h c3206hC = c2932d.c(str);
        if (c3206hC == null) {
            throw new IllegalArgumentException(Q.e("Cannot find marker with name ", str, "."));
        }
        k((int) (c3206hC.b + c3206hC.f27794c));
    }

    public final void m(int i10, int i11) {
        if (this.b == null) {
            this.f23930g.add(new c(i10, i11));
        } else {
            this.f23928c.l(i10, i11 + 0.99f);
        }
    }

    public final void n(String str) {
        C2932d c2932d = this.b;
        if (c2932d == null) {
            this.f23930g.add(new a(str));
            return;
        }
        C3206h c3206hC = c2932d.c(str);
        if (c3206hC == null) {
            throw new IllegalArgumentException(Q.e("Cannot find marker with name ", str, "."));
        }
        int i10 = (int) c3206hC.b;
        m(i10, ((int) c3206hC.f27794c) + i10);
    }

    public final void o(String str, String str2, boolean z4) {
        C2932d c2932d = this.b;
        if (c2932d == null) {
            this.f23930g.add(new b(str, str2, z4));
            return;
        }
        C3206h c3206hC = c2932d.c(str);
        if (c3206hC == null) {
            throw new IllegalArgumentException(Q.e("Cannot find marker with name ", str, "."));
        }
        int i10 = (int) c3206hC.b;
        C3206h c3206hC2 = this.b.c(str2);
        if (str2 == null) {
            throw new IllegalArgumentException(Q.e("Cannot find marker with name ", str2, "."));
        }
        m(i10, (int) (c3206hC2.b + (z4 ? 1.0f : 0.0f)));
    }

    public final void p(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f11) {
        C2932d c2932d = this.b;
        if (c2932d == null) {
            this.f23930g.add(new d(f10, f11));
            return;
        }
        int iD = (int) y.f.d(c2932d.f23913k, c2932d.f23914l, f10);
        C2932d c2932d2 = this.b;
        m(iD, (int) y.f.d(c2932d2.f23913k, c2932d2.f23914l, f11));
    }

    public final void q(int i10) {
        if (this.b == null) {
            this.f23930g.add(new k(i10));
        } else {
            this.f23928c.l(i10, (int) r2.f30215i);
        }
    }

    public final void r(String str) {
        C2932d c2932d = this.b;
        if (c2932d == null) {
            this.f23930g.add(new m(str));
            return;
        }
        C3206h c3206hC = c2932d.c(str);
        if (c3206hC == null) {
            throw new IllegalArgumentException(Q.e("Cannot find marker with name ", str, "."));
        }
        q((int) c3206hC.b);
    }

    public final void s(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        C2932d c2932d = this.b;
        if (c2932d == null) {
            this.f23930g.add(new f(f10));
            return;
        }
        this.f23928c.k(y.f.d(c2932d.f23913k, c2932d.f23914l, f10));
        C2931c.a();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(@IntRange(from = 0, to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK) int i10) {
        this.f23938o = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter colorFilter) {
        C3648c.b("Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public final void start() {
        f();
    }

    @Override // android.graphics.drawable.Animatable
    @MainThread
    public final void stop() {
        this.f23930g.clear();
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = this.f23928c;
        choreographerFrameCallbackC3649d.g(true);
        boolean zE = choreographerFrameCallbackC3649d.e();
        Iterator it = choreographerFrameCallbackC3649d.b.iterator();
        while (it.hasNext()) {
            ((Animator.AnimatorListener) it.next()).onAnimationEnd(choreographerFrameCallbackC3649d, zE);
        }
    }

    public final void t(int i10) {
        this.f23928c.setRepeatCount(i10);
    }

    public final void u(float f10) {
        this.d = f10;
        v();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable);
    }

    public final void v() {
        if (this.b == null) {
            return;
        }
        float f10 = this.d;
        setBounds(0, 0, (int) (r0.f23912j.width() * f10), (int) (this.b.f23912j.height() * f10));
    }
}
