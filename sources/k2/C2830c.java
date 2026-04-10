package k2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.android.camera.ModeEditorActivity;
import com.android.camera.R;
import com.android.camera.fragment.mode.more.EditDragLayout;
import com.android.camera.ui.AdaptiveMarqueeTextView;
import com.android.camera2.compat.theme.MiThemeCompat;
import java.util.Collection;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;

/* JADX INFO: renamed from: k2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2830c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f23127a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23128c;
    public EditDragLayout d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23130g;

    /* JADX INFO: renamed from: k2.c$a */
    public class a extends FrameLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Paint f23131a;
        public final float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f23132c;
        public final float d;
        public final float e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f23133f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final float f23134g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final float f23135h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final float f23136i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final float f23137j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f23138k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public float f23139l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f23140m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public float f23141n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public float f23142o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f23143p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public float f23144q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final AdaptiveMarqueeTextView f23145r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final ImageView f23146s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f23147t;

        /* JADX INFO: renamed from: k2.c$a$a, reason: collision with other inner class name */
        public class C0324a extends TransitionListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ boolean f23149a;

            public C0324a(boolean z4) {
                this.f23149a = z4;
            }

            @Override // miuix.animation.listener.TransitionListener
            public final void onComplete(Object obj) {
                super.onComplete(obj);
                boolean z4 = this.f23149a;
                a aVar = a.this;
                if (z4) {
                    aVar.f23145r.setTextColor(aVar.f23133f);
                } else {
                    aVar.f23145r.setTextColor(aVar.f23138k);
                }
            }

            @Override // miuix.animation.listener.TransitionListener
            public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
                UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, "currentBgRadius");
                UpdateInfo updateInfoFindByName2 = UpdateInfo.findByName(collection, "currentHeight");
                UpdateInfo updateInfoFindByName3 = UpdateInfo.findByName(collection, "currentWidth");
                UpdateInfo updateInfoFindByName4 = UpdateInfo.findByName(collection, "currentTextBottomMargin");
                UpdateInfo updateInfoFindByName5 = UpdateInfo.findByName(collection, "currentMarginTopOffset");
                UpdateInfo updateInfoFindByName6 = UpdateInfo.findByName(collection, "currentAlpha");
                if (updateInfoFindByName == null || updateInfoFindByName2 == null || updateInfoFindByName3 == null || updateInfoFindByName4 == null || updateInfoFindByName5 == null || updateInfoFindByName6 == null) {
                    return;
                }
                float floatValue = updateInfoFindByName.getFloatValue();
                a aVar = a.this;
                aVar.f23139l = floatValue;
                aVar.f23140m = updateInfoFindByName2.getFloatValue();
                aVar.f23141n = updateInfoFindByName3.getFloatValue();
                aVar.f23142o = updateInfoFindByName4.getFloatValue();
                float f10 = aVar.f23143p;
                aVar.f23143p = updateInfoFindByName5.getFloatValue();
                aVar.f23144q = updateInfoFindByName6.getFloatValue();
                aVar.f23146s.setAlpha(aVar.f23144q);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aVar.getLayoutParams();
                float f11 = marginLayoutParams.topMargin;
                float f12 = aVar.f23143p;
                marginLayoutParams.topMargin = (int) ((f11 + f12) - f10);
                marginLayoutParams.height = (int) aVar.f23140m;
                marginLayoutParams.width = (int) aVar.f23141n;
                C2830c.this.f23128c = (int) ((r7.f23128c - f12) + f10);
                ((ViewGroup.MarginLayoutParams) aVar.f23145r.getLayoutParams()).bottomMargin = (int) aVar.f23142o;
                aVar.requestLayout();
            }
        }

        public a(Context context, com.android.camera.data.data.d dVar, String str, boolean z4) {
            int i10;
            super(context);
            this.f23147t = 0.8f;
            boolean z7 = false;
            setWillNotDraw(false);
            setTag(dVar.f12804p);
            ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.eju, (ViewGroup) this, false);
            this.f23146s = (ImageView) viewGroup.findViewById(R.id.mode_icon_mm);
            this.f23145r = (AdaptiveMarqueeTextView) viewGroup.findViewById(R.id.mode_name);
            this.f23146s.setImageResource(MiThemeCompat.getImpl().getOperationTab().getResId(z4 ? dVar.d : dVar.f12793c));
            String string = getResources().getString(dVar.f12799k);
            this.f23145r.setText(string);
            if (Y.a.f10219f.h() && !(context instanceof ModeEditorActivity)) {
                z7 = true;
            }
            if (!z4) {
                Y.d.f10231c.f(this.f23146s, R.color.more_menu_pop_up_icon_bg, z7);
            }
            TextPaint paint = this.f23145r.getPaint();
            Paint.FontMetrics fontMetrics = paint.getFontMetrics();
            float fMeasureText = paint.measureText(string);
            float f10 = (fontMetrics.bottom - fontMetrics.top) + 5.0f;
            this.b = r1.getDimensionPixelSize(R.dimen.cwr);
            float dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.cws);
            this.f23132c = dimensionPixelOffset;
            this.d = dimensionPixelOffset;
            this.e = r1.getDimensionPixelSize(R.dimen.cwt);
            this.f23133f = Y.d.f10231c.a(R.color.more_mode_edit_mode_list_text_color, z7);
            this.f23134g = r1.getDimensionPixelSize(R.dimen.cwu);
            this.f23135h = MiThemeCompat.getImpl().getOperationTab().getDragCommonModeBgHeight(getContext(), f10, this.f23137j);
            this.f23137j = MiThemeCompat.getImpl().getOperationTab().getDragTextBottomMargin(getContext(), this.f23135h, f10);
            this.f23136i = Math.min(fMeasureText, this.f23145r.getMaxWidth()) + (r1.getDimensionPixelSize(R.dimen.cwv) * 2.0f);
            this.f23138k = Y.d.f10231c.a(R.color.more_mode_edit_common_list_text_color, z7);
            if (str.equals("edit_more_mode_tag")) {
                this.f23139l = this.b;
                this.f23142o = this.e;
                this.f23140m = this.f23132c;
                this.f23141n = this.d;
                i10 = this.f23133f;
            } else {
                this.f23139l = this.f23134g;
                this.f23142o = this.f23137j;
                this.f23140m = this.f23135h;
                this.f23141n = this.f23136i;
                i10 = this.f23138k;
                this.f23146s.setVisibility(8);
            }
            setLayoutParams(new FrameLayout.LayoutParams((int) this.f23141n, (int) this.f23140m));
            ((ViewGroup.MarginLayoutParams) this.f23145r.getLayoutParams()).bottomMargin = (int) this.f23142o;
            addView(viewGroup);
            this.f23131a = MiThemeCompat.getImpl().getOperationTab().getDragFloatViewBackgroundPaint(z7);
            this.f23145r.setTextColor(i10);
        }

        public final void a(boolean z4) {
            float f10 = this.f23135h;
            float f11 = this.f23132c;
            Folme.clean("anim");
            float f12 = this.f23139l;
            float f13 = this.f23140m;
            float f14 = this.f23141n;
            float f15 = this.f23142o;
            this.f23143p = 0.0f;
            Folme.useValue("anim").setTo("currentBgRadius", Float.valueOf(f12), "currentHeight", Float.valueOf(f13), "currentWidth", Float.valueOf(f14), "currentTextBottomMargin", Float.valueOf(f15), "currentMarginTopOffset", Float.valueOf(this.f23143p), "currentAlpha", Float.valueOf(z4 ? 0.0f : 1.0f)).to("currentBgRadius", Float.valueOf(z4 ? this.b : this.f23134g), "currentHeight", Float.valueOf(z4 ? f11 : f10), "currentWidth", Float.valueOf(z4 ? this.d : this.f23136i), "currentTextBottomMargin", Float.valueOf(z4 ? this.e : this.f23137j), "currentMarginTopOffset", Float.valueOf((z4 ? f13 - f11 : f13 - f10) / 2.0f), "currentAlpha", Float.valueOf(z4 ? 1.0f : 0.0f), new AnimConfig().setEase(-2, 0.9f, 0.3f).addListeners(new C0324a(z4)));
        }

        public final void b(String str) {
            TextPaint paint = this.f23145r.getPaint();
            Resources resources = this.f23145r.getResources();
            if ("edit_more_mode_tag".equals(str)) {
                paint.setTextSize(resources.getDimensionPixelSize(R.dimen.cx4));
            } else {
                paint.setTextSize(resources.getDimensionPixelSize(R.dimen.cva));
            }
        }

        @Override // android.view.View
        public final void onDraw(Canvas canvas) {
            float width = ((1.0f - this.f23147t) * getWidth()) / 2.0f;
            float height = ((1.0f - this.f23147t) * getHeight()) / 2.0f;
            float width2 = ((this.f23147t + 1.0f) * getWidth()) / 2.0f;
            float height2 = ((this.f23147t + 1.0f) * getHeight()) / 2.0f;
            float f10 = this.f23139l;
            canvas.drawRoundRect(width, height, width2, height2, f10 / 2.0f, f10 / 2.0f, this.f23131a);
            super.onDraw(canvas);
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
            super.onLayout(z4, i10, i11, i12, i13);
        }
    }
}
