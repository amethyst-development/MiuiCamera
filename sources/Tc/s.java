package Tc;

import A.C0593m1;
import A.T3;
import V3.InterfaceC1065d0;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.android.camera.R;
import com.android.camera.features.mode.capture.A;
import com.android.camera.log.Log;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;

/* JADX INFO: loaded from: classes6.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f8572a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8573c;
    public double d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f8576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f8577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f8578j;

    public class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RelativeLayout f8580c;
        public final RelativeLayout.LayoutParams d;
        public final RelativeLayout.LayoutParams e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final RelativeLayout.LayoutParams f8581f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final ImageView f8582g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ImageView f8583h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final ImageView f8584i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Context f8585j;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f8579a = 104;
        public final int[] b = {-1, -1, 0};

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f8586k = false;

        public a(Context context, FragmentMimojiBottomList fragmentMimojiBottomList, RelativeLayout relativeLayout) {
            this.f8585j = context;
            this.f8580c = relativeLayout;
            ImageView imageView = new ImageView(context);
            this.f8582g = imageView;
            imageView.setImageResource(R.drawable.mimoji_delete_cv);
            imageView.setContentDescription(context.getString(R.string.fut));
            imageView.setTag(202);
            imageView.setOnClickListener(fragmentMimojiBottomList);
            ImageView imageView2 = new ImageView(context);
            this.f8583h = imageView2;
            imageView2.setImageResource(R.drawable.mimoji_edit_cv);
            imageView2.setContentDescription(context.getString(R.string.fv4));
            imageView2.setTag(201);
            imageView2.setOnClickListener(fragmentMimojiBottomList);
            ImageView imageView3 = new ImageView(context);
            this.f8584i = imageView3;
            imageView3.setImageResource(R.drawable.ic_mimoji_emoji_quick_cv);
            imageView3.setContentDescription(context.getString(R.string.fip));
            imageView3.setTag(204);
            imageView3.setOnClickListener(fragmentMimojiBottomList);
            ImageView imageView4 = this.f8582g;
            A.g(imageView4, false);
            A.e(imageView4);
            ImageView imageView5 = this.f8583h;
            A.g(imageView5, false);
            A.e(imageView5);
            ImageView imageView6 = this.f8584i;
            A.g(imageView6, false);
            A.e(imageView6);
            M.i.m(imageView, imageView2, imageView3);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.cd1);
            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.cd1);
            this.d = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize2);
            this.e = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize2);
            this.f8581f = new RelativeLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize2);
        }

        public static void b(boolean z4) {
            int i10 = z4 ? 1 : 3;
            if (((Boolean) InterfaceC1065d0.impl().map(new C0593m1(8)).orElse(Boolean.FALSE)).booleanValue()) {
                InterfaceC1065d0.impl().ifPresent(new T3(i10, 4));
            }
        }

        public final void a(int i10, int i11, int i12) {
            boolean z4 = this.f8586k;
            ImageView imageView = this.f8584i;
            ImageView imageView2 = this.f8582g;
            ImageView imageView3 = this.f8583h;
            if (!z4) {
                RelativeLayout relativeLayout = this.f8580c;
                relativeLayout.addView(imageView3);
                relativeLayout.addView(imageView2);
                relativeLayout.addView(imageView);
                this.f8586k = true;
            }
            s sVar = s.this;
            if (sVar.f8575g || sVar.f8574f) {
                return;
            }
            int[] iArr = this.b;
            if (iArr[2] > 0) {
                if (imageView2 != null && imageView3 != null) {
                    this.f8579a = 104;
                    Property property = View.SCALE_X;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property, 1.0f, 0.0f);
                    Property property2 = View.SCALE_Y;
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property2, 1.0f, 0.0f);
                    Property property3 = View.ALPHA;
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property3, 1.0f, 0.0f);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView3, "translationX", 0.0f, (float) (sVar.f8578j ? sVar.f8572a : sVar.d));
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView3, "translationY", 0.0f, sVar.f8573c);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                    animatorSet.setDuration(120L);
                    animatorSet.addListener(new p(this));
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView2, "translationX", 0.0f, (float) (sVar.f8578j ? sVar.d : sVar.f8572a)), ObjectAnimator.ofFloat(imageView2, "translationY", 0.0f, sVar.f8573c));
                    animatorSet2.setDuration(120L);
                    animatorSet2.addListener(new q(this));
                    AnimatorSet animatorSet3 = new AnimatorSet();
                    animatorSet3.playTogether(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property2, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property3, 1.0f, 0.0f), ObjectAnimator.ofFloat(imageView, "translationY", 0.0f, sVar.f8573c));
                    animatorSet3.setDuration(120L);
                    animatorSet3.addListener(new r(this));
                    animatorSet3.start();
                    animatorSet.start();
                    animatorSet2.start();
                }
                b(true);
                return;
            }
            this.f8579a = 103;
            int i13 = sVar.e - i10;
            Context context = this.f8585j;
            int dimensionPixelSize = i13 < context.getResources().getDimensionPixelSize(R.dimen.cfe) * 3 ? sVar.e - (context.getResources().getDimensionPixelSize(R.dimen.cfe) * 3) : i10;
            iArr[0] = dimensionPixelSize;
            iArr[1] = i11;
            Property property4 = View.SCALE_X;
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property4, 0.0f, 1.0f);
            Property property5 = View.SCALE_Y;
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property5, 0.0f, 1.0f);
            Property property6 = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(imageView3, (Property<ImageView, Float>) property6, 0.0f, 1.0f);
            boolean z7 = sVar.f8578j;
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(imageView3, "translationX", 0.0f, (float) (z7 ? sVar.d : sVar.f8572a));
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(imageView3, "translationY", 0.0f, sVar.b);
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.playTogether(objectAnimatorOfFloat6, objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat10);
            animatorSet4.setDuration(200L);
            animatorSet4.setInterpolator(new DecelerateInterpolator());
            animatorSet4.addListener(new m(this, i11, dimensionPixelSize));
            AnimatorSet animatorSet5 = new AnimatorSet();
            animatorSet5.playTogether(ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property4, 0.0f, 1.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property5, 0.0f, 1.0f), ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property6, 0.0f, 1.0f), ObjectAnimator.ofFloat(imageView2, "translationX", 0.0f, (float) (z7 ? sVar.f8572a : sVar.d)), ObjectAnimator.ofFloat(imageView2, "translationY", 0.0f, sVar.b));
            animatorSet5.setDuration(200L);
            animatorSet5.addListener(new n(this, i11, dimensionPixelSize));
            AnimatorSet animatorSet6 = new AnimatorSet();
            animatorSet6.playTogether(ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property4, 0.0f, 1.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property5, 0.0f, 1.0f), ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property6, 0.0f, 1.0f), ObjectAnimator.ofFloat(imageView, "translationY", 0.0f, sVar.b));
            animatorSet6.setDuration(200L);
            animatorSet6.addListener(new o(this, i11, dimensionPixelSize));
            animatorSet6.start();
            animatorSet4.start();
            animatorSet5.start();
            b(false);
        }
    }

    public final void a(int i10, int i11) {
        a aVar = this.f8577i;
        if (-2 == i10 && -2 == i11) {
            if (aVar.f8579a == 103) {
                aVar.a(i10, i11, aVar.hashCode());
                return;
            }
            return;
        }
        int dimensionPixelSize = this.f8576h.getResources().getDimensionPixelSize(R.dimen.cff);
        double d = ((double) dimensionPixelSize) * 1.5d;
        this.d = d;
        this.f8572a = -d;
        this.b = -dimensionPixelSize;
        this.f8573c = dimensionPixelSize / 2;
        Log.i("BubbleEditMimojiPresenter", "calculate vector leftMove:" + this.f8572a + " rightMove:" + this.d + "  topMove:" + this.b + "  downMove:" + this.f8573c, new Object[0]);
        aVar.a(i10, i11, aVar.hashCode());
    }
}
