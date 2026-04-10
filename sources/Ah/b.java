package Ah;

import Ih.k;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import miuix.animation.Folme;
import miuix.animation.IHoverStyle;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f997a;
    public final ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f998c;
    public final LinearLayout d;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f999f = 0.6f;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ LinearLayout f1000a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a(LinearLayout linearLayout) {
            this.f1000a = linearLayout;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LinearLayout linearLayout = this.f1000a;
            Folme.useAt(linearLayout).touch().setScale(1.0f, new ITouchStyle.TouchType[0]).setAlpha(b.this.f999f, ITouchStyle.TouchType.DOWN).setAlpha(1.0f, ITouchStyle.TouchType.UP).clearTintColor().handleTouchOf(linearLayout, new AnimConfig[0]);
            Folme.useAt(linearLayout).hover().setAlpha(1.0f, new IHoverStyle.HoverType[0]).setEffect(IHoverStyle.HoverEffect.FLOATED_WRAPPED).handleHoverOf(linearLayout, new AnimConfig[0]);
        }
    }

    public b(LinearLayout linearLayout) {
        this.d = linearLayout;
        Context context = linearLayout.getContext();
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        View.inflate(context, C3113a.j.miuix_appcompat_action_menu_item_child_layout, linearLayout);
        ImageView imageView = (ImageView) linearLayout.findViewById(C3113a.h.action_menu_item_child_icon);
        this.b = imageView;
        this.f998c = (TextView) linearLayout.findViewById(C3113a.h.action_menu_item_child_text);
        imageView.setForceDarkAllowed(false);
        this.f997a = context.getResources().getDisplayMetrics().densityDpi;
        c();
        linearLayout.post(new a(linearLayout));
    }

    public final void a(Configuration configuration) {
        int i10 = configuration.densityDpi;
        if (i10 != this.f997a) {
            this.f997a = i10;
            ImageView imageView = this.b;
            int iC = k.c(imageView.getContext(), 28.0f);
            imageView.setLayoutParams(new LinearLayout.LayoutParams(iC, iC));
            b(this.e);
        }
        if ((configuration.uiMode & 48) != (this.d.getResources().getConfiguration().uiMode & 48)) {
            c();
        }
    }

    public final void b(boolean z4) {
        this.e = z4;
        TextView textView = this.f998c;
        if (z4) {
            textView.setTextSize(1, 16.0f);
        } else {
            textView.setTextSize(1, 11.0f);
        }
    }

    public final void c() {
        Resources resources = this.d.getContext().getResources();
        this.f999f = (resources == null || resources.getConfiguration() == null || (resources.getConfiguration().uiMode & 48) != 32) ? 0.6f : 0.53f;
    }
}
