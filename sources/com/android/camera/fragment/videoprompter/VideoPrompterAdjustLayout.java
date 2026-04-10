package com.android.camera.fragment.videoprompter;

import A3.C0676e;
import K2.j;
import V3.InterfaceC1065d0;
import Y.d;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import com.android.camera.R;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface;
import java.util.Collection;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ViewProperty;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class VideoPrompterAdjustLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GradientDrawable f15051a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15052c;
    public final int d;
    public final float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f15053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f15054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f15056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public E2.b f15057j;

    public class a extends TransitionListener {
        public a() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            VideoPrompterAdjustLayout.this.f15056i = false;
        }
    }

    public class b extends TransitionListener {
        public b() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onComplete(Object obj) {
            super.onComplete(obj);
            VideoPrompterAdjustLayout.this.f15056i = false;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            super.onUpdate(obj, collection);
            float floatValue = UpdateInfo.findByName(collection, "height").getFloatValue();
            VideoPrompterAdjustLayout videoPrompterAdjustLayout = VideoPrompterAdjustLayout.this;
            if (videoPrompterAdjustLayout.f15057j == null || floatValue >= C3290b.E()) {
                return;
            }
            E2.b bVar = videoPrompterAdjustLayout.f15057j;
            bVar.getClass();
            InterfaceC1065d0.impl().ifPresent(new C0676e(bVar.f2107a, 2));
            videoPrompterAdjustLayout.f15057j = null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f15060a;
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f15061c;
        public static final /* synthetic */ c[] d;

        static {
            c cVar = new c("STATE_IDLE", 0);
            f15060a = cVar;
            c cVar2 = new c("STATE_SHRINK", 1);
            b = cVar2;
            c cVar3 = new c("STATE_EXPAND", 2);
            f15061c = cVar3;
            d = new c[]{cVar, cVar2, cVar3};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) d.clone();
        }
    }

    public VideoPrompterAdjustLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f15054g = c.f15060a;
        this.f15055h = 0;
        this.f15051a = (GradientDrawable) ResourcesCompat.getDrawable(getResources(), R.drawable.bg_video_prompter_adjust, null);
        boolean zH = Y.a.f10219f.h();
        MiThemeOperationPopUpNewStyleInterface operationPopUpNewStyle = MiThemeCompat.getImpl().getOperationPopUpNewStyle();
        GradientDrawable gradientDrawable = this.f15051a;
        operationPopUpNewStyle.setPrompterPaintDrawable(gradientDrawable, zH);
        setBackground(gradientDrawable);
        this.b = context.getResources().getDimensionPixelSize(R.dimen.dr8);
        this.f15052c = context.getResources().getDimensionPixelSize(R.dimen.dr9);
        this.d = getResources().getDimensionPixelSize(R.dimen.dsb);
        this.e = context.getResources().getDimensionPixelSize(R.dimen.drc);
        this.f15053f = context.getResources().getDimensionPixelSize(R.dimen.drg);
    }

    public final void a(int i10) {
        View childAt = getChildAt(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
        marginLayoutParams.setMarginStart(C3290b.n().b.A());
        marginLayoutParams.setMarginEnd(C3290b.n().b.A());
        childAt.setLayoutParams(marginLayoutParams);
        childAt.setRotation(i10);
        if (b()) {
            childAt.setTranslationY(this.d);
        } else {
            childAt.setTranslationY(0.0f);
        }
    }

    public final boolean b() {
        int i10 = this.f15055h;
        return i10 == 90 || i10 == 270;
    }

    public final void c(int i10) {
        this.f15055h = i10;
        this.f15056i = true;
        a(i10);
        AnimState animState = new AnimState("height");
        ViewProperty viewProperty = ViewProperty.HEIGHT;
        AnimState animStateAdd = animState.add(viewProperty, 0.0d);
        AnimState animStateAdd2 = new AnimState("height").add(viewProperty, b() ? this.f15052c : this.b);
        AnimConfig ease = new AnimConfig().setEase(-2, 0.9f, 0.3f);
        AnimConfig ease2 = new AnimConfig().setEase(6, 200.0f);
        c cVar = this.f15054g;
        c cVar2 = c.f15061c;
        if (cVar == cVar2) {
            this.f15054g = c.b;
            Folme.useAt(this).state().fromTo(animStateAdd2, animStateAdd, ease.addListeners(new b()));
            return;
        }
        this.f15054g = cVar2;
        Folme.useAt(this).state().fromTo(animStateAdd, animStateAdd2, ease);
        if (i10 != 0 && i10 != 180) {
            this.f15056i = false;
            return;
        }
        AnimState animState2 = new AnimState("fromY1");
        ViewProperty viewProperty2 = ViewProperty.TRANSLATION_Y;
        AnimState animStateAdd3 = animState2.add(viewProperty2, this.e);
        AnimState animStateK = j.k("toY1", viewProperty2, 0.0d);
        AnimState animStateAdd4 = new AnimState("fromY2").add(viewProperty2, this.f15053f);
        AnimState animStateK2 = j.k("toY2", viewProperty2, 0.0d);
        AnimState animState3 = new AnimState("fromAlpha");
        ViewProperty viewProperty3 = ViewProperty.ALPHA;
        AnimState animStateAdd5 = animState3.add(viewProperty3, 0.0d);
        AnimState animStateK3 = j.k("toAlpha", viewProperty3, 1.0d);
        Folme.useAt(findViewById(R.id.adjust_text_size_container)).state().fromTo(animStateAdd5, animStateK3, ease2.setDelay(50L)).fromTo(animStateAdd3, animStateK, ease.setDelay(10L));
        Folme.useAt(findViewById(R.id.adjust_text_speed_container)).state().fromTo(animStateAdd5, animStateK3, ease2.setDelay(100L)).fromTo(animStateAdd4, animStateK2, ease.setDelay(20L).addListeners(new a()));
    }

    public final void d() {
        boolean zH = Y.a.f10219f.h();
        ((TextView) findViewById(R.id.adjust_text_size_title)).setTextColor(d.f10231c.a(R.color.video_prompter_adjust_tv_color, zH));
        ((TextView) findViewById(R.id.adjust_text_speed_tip)).setTextColor(d.f10231c.a(R.color.video_prompter_adjust_tv_color, zH));
    }
}
