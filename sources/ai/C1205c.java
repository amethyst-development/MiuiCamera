package ai;

import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import miuix.animation.physics.DynamicAnimation;
import miuix.animation.physics.SpringAnimation;
import miuix.animation.property.FloatProperty;
import miuix.internal.view.CheckBoxAnimatedStateListDrawable;

/* JADX INFO: renamed from: ai.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(api = 21)
public final class C1205c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10902a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10903c = 1.0f;
    public final C1203a d;
    public final C1203a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C1203a f10904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CheckBoxAnimatedStateListDrawable f10905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SpringAnimation f10906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SpringAnimation f10907i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SpringAnimation f10908j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final SpringAnimation f10909k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final SpringAnimation f10910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SpringAnimation f10911m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final SpringAnimation f10912n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final SpringAnimation f10913o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final SpringAnimation f10914p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final SpringAnimation f10915q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f10916r;

    /* JADX INFO: renamed from: ai.c$a */
    public class a implements DynamicAnimation.OnAnimationUpdateListener {
        public a() {
        }

        @Override // miuix.animation.physics.DynamicAnimation.OnAnimationUpdateListener
        public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f10, float f11) {
            C1205c c1205c = C1205c.this;
            CheckBoxAnimatedStateListDrawable checkBoxAnimatedStateListDrawable = c1205c.f10905g;
            checkBoxAnimatedStateListDrawable.f25671c = c1205c.f10903c;
            checkBoxAnimatedStateListDrawable.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: ai.c$b */
    public class b extends FloatProperty<CheckBoxAnimatedStateListDrawable> {
        public b() {
            super(RtspHeaders.SCALE);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(CheckBoxAnimatedStateListDrawable checkBoxAnimatedStateListDrawable) {
            return C1205c.this.f10905g.f25671c;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(CheckBoxAnimatedStateListDrawable checkBoxAnimatedStateListDrawable, float f10) {
            C1205c.this.f10905g.f25671c = f10;
        }
    }

    /* JADX INFO: renamed from: ai.c$c, reason: collision with other inner class name */
    public class C0168c extends FloatProperty<CheckBoxAnimatedStateListDrawable> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(CheckBoxAnimatedStateListDrawable checkBoxAnimatedStateListDrawable) {
            return checkBoxAnimatedStateListDrawable.d;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(CheckBoxAnimatedStateListDrawable checkBoxAnimatedStateListDrawable, float f10) {
            CheckBoxAnimatedStateListDrawable checkBoxAnimatedStateListDrawable2 = checkBoxAnimatedStateListDrawable;
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            checkBoxAnimatedStateListDrawable2.d = f10;
        }
    }

    /* JADX INFO: renamed from: ai.c$d */
    public class d extends FloatProperty<C1205c> {
        public d() {
            super(RtspHeaders.SCALE);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(C1205c c1205c) {
            return C1205c.this.f10903c;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(C1205c c1205c, float f10) {
            C1205c c1205c2 = C1205c.this;
            c1205c2.d.f10899g = f10;
            c1205c2.e.f10899g = f10;
            c1205c2.f10904f.f10899g = f10;
            c1205c2.f10903c = f10;
        }
    }

    /* JADX INFO: renamed from: ai.c$e */
    public class e extends FloatProperty<C1203a> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // miuix.animation.property.FloatProperty
        public final float getValue(C1203a c1203a) {
            return c1203a.e.getAlpha() / 255;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, float] */
        @Override // miuix.animation.property.FloatProperty
        public final void setValue(C1203a c1203a, float f10) {
            C1203a c1203a2 = c1203a;
            if (f10 > 1.0f) {
                f10 = 1.0f;
            }
            if (f10 < 0.0f) {
                f10 = 0.0f;
            }
            c1203a2.setAlpha((int) (f10 * 255.0f));
        }
    }

    public C1205c(CheckBoxAnimatedStateListDrawable checkBoxAnimatedStateListDrawable, boolean z4, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        C1204b c1204b = new C1204b(this, 0);
        a aVar = new a();
        b bVar = new b();
        C0168c c0168c = new C0168c("ContentAlpha");
        d dVar = new d();
        e eVar = new e("Alpha");
        this.f10902a = i13;
        this.b = i14;
        this.f10916r = z4;
        C1203a c1203a = new C1203a(i10, i13, i14, i15, i16, i17);
        this.d = c1203a;
        c1203a.setAlpha(i13);
        C1203a c1203a2 = new C1203a(i11, i13, i14);
        this.e = c1203a2;
        c1203a2.setAlpha(0);
        C1203a c1203a3 = new C1203a(i12, i13, i14);
        this.f10904f = c1203a3;
        c1203a3.setAlpha(255);
        this.f10905g = checkBoxAnimatedStateListDrawable;
        SpringAnimation springAnimation = new SpringAnimation(this, dVar, 0.85f);
        this.f10906h = springAnimation;
        springAnimation.getSpring().setStiffness(986.96f);
        this.f10906h.getSpring().setDampingRatio(0.99f);
        this.f10906h.getSpring().setFinalPosition(0.85f);
        this.f10906h.setMinimumVisibleChange(0.002f);
        this.f10906h.addUpdateListener(aVar);
        SpringAnimation springAnimation2 = new SpringAnimation(this, dVar, 1.0f);
        this.f10909k = springAnimation2;
        springAnimation2.getSpring().setStiffness(986.96f);
        this.f10909k.getSpring().setDampingRatio(0.6f);
        this.f10909k.setMinimumVisibleChange(0.002f);
        this.f10909k.addUpdateListener(new ai.d(this));
        SpringAnimation springAnimation3 = new SpringAnimation(checkBoxAnimatedStateListDrawable, c0168c, 0.5f);
        this.f10912n = springAnimation3;
        springAnimation3.getSpring().setStiffness(986.96f);
        this.f10912n.getSpring().setDampingRatio(0.99f);
        this.f10912n.setMinimumVisibleChange(0.00390625f);
        this.f10912n.addUpdateListener(c1204b);
        SpringAnimation springAnimation4 = new SpringAnimation(c1203a2, eVar, 0.1f);
        this.f10907i = springAnimation4;
        springAnimation4.getSpring().setStiffness(986.96f);
        this.f10907i.getSpring().setDampingRatio(0.99f);
        this.f10907i.setMinimumVisibleChange(0.00390625f);
        this.f10907i.addUpdateListener(c1204b);
        SpringAnimation springAnimation5 = new SpringAnimation(c1203a2, eVar, 0.0f);
        this.f10908j = springAnimation5;
        springAnimation5.getSpring().setStiffness(986.96f);
        this.f10908j.getSpring().setDampingRatio(0.99f);
        this.f10908j.setMinimumVisibleChange(0.00390625f);
        this.f10908j.addUpdateListener(c1204b);
        SpringAnimation springAnimation6 = new SpringAnimation(c1203a3, eVar, 1.0f);
        this.f10910l = springAnimation6;
        springAnimation6.getSpring().setStiffness(986.96f);
        this.f10910l.getSpring().setDampingRatio(0.7f);
        this.f10910l.setMinimumVisibleChange(0.00390625f);
        this.f10910l.addUpdateListener(c1204b);
        SpringAnimation springAnimation7 = new SpringAnimation(checkBoxAnimatedStateListDrawable, c0168c, 1.0f);
        this.f10913o = springAnimation7;
        springAnimation7.getSpring().setStiffness(438.64f);
        this.f10913o.getSpring().setDampingRatio(0.6f);
        this.f10913o.setMinimumVisibleChange(0.00390625f);
        this.f10913o.addUpdateListener(c1204b);
        SpringAnimation springAnimation8 = new SpringAnimation(c1203a3, eVar, 0.0f);
        this.f10911m = springAnimation8;
        springAnimation8.getSpring().setStiffness(986.96f);
        this.f10911m.getSpring().setDampingRatio(0.99f);
        this.f10911m.setMinimumVisibleChange(0.00390625f);
        this.f10911m.addUpdateListener(c1204b);
        SpringAnimation springAnimation9 = new SpringAnimation(checkBoxAnimatedStateListDrawable, bVar, 1.0f);
        this.f10914p = springAnimation9;
        springAnimation9.getSpring().setStiffness(438.64f);
        this.f10914p.getSpring().setDampingRatio(0.6f);
        this.f10914p.setMinimumVisibleChange(0.002f);
        this.f10914p.addUpdateListener(c1204b);
        if (z4) {
            this.f10914p.setStartVelocity(5.0f);
        } else {
            this.f10914p.setStartVelocity(10.0f);
        }
        SpringAnimation springAnimation10 = new SpringAnimation(checkBoxAnimatedStateListDrawable, bVar, 0.3f);
        this.f10915q = springAnimation10;
        springAnimation10.getSpring().setStiffness(986.96f);
        this.f10915q.getSpring().setDampingRatio(0.99f);
        this.f10915q.setMinimumVisibleChange(0.002f);
        this.f10915q.addUpdateListener(aVar);
    }
}
