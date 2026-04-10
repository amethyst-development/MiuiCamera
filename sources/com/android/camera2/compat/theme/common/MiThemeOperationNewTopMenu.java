package com.android.camera2.compat.theme.common;

import A.C0628t2;
import A.H0;
import A.K0;
import A.U3;
import A3.C0693i0;
import A3.C0745z;
import F1.C0863b;
import O1.v;
import V3.B;
import V3.InterfaceC1086o;
import We.s;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.room.FtsOptions;
import b0.D;
import b0.W;
import c4.i;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.features.mode.capture.A;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.api.al;
import f0.j0;
import g6.C2634a;
import java.util.List;
import kotlin.Metadata;
import lf.l;
import p2.C3132a;
import p2.c;
import p2.d;
import p2.e;
import r2.C3211a;
import r2.h;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u0012\u001a\u00020\rH\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0010\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\u001e\u001a\u00020\rH\u0016J \u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\rH\u0016J \u0010%\u001a\u00020&2\u0006\u0010!\u001a\u00020&2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\rH\u0016J\b\u0010'\u001a\u00020\rH\u0016J\u0018\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0016J8\u0010.\u001a\u00020)2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+H\u0016J0\u00106\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u0005H\u0016J0\u00109\u001a\u00020)2\u0006\u0010:\u001a\u00020+2\u0006\u0010;\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\r2\u0006\u0010>\u001a\u00020\rH\u0016J\u0018\u0010?\u001a\u00020\r2\u0006\u0010;\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\rH\u0016J\u001a\u0010A\u001a\u0004\u0018\u00010B2\u0006\u0010C\u001a\u00020\r2\u0006\u0010D\u001a\u00020\rH\u0016J\u0010\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020\rH\u0016J*\u0010H\u001a\u00020)2\b\u0010I\u001a\u0004\u0018\u00010J2\u0006\u0010K\u001a\u00020L2\u0006\u0010>\u001a\u00020\r2\u0006\u0010;\u001a\u00020\u0005H\u0016J \u0010M\u001a\u00020N2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020\rH\u0016J \u0010Q\u001a\u00020N2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020\rH\u0016J \u0010R\u001a\u00020N2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020\rH\u0016J\"\u0010S\u001a\u0004\u0018\u00010N2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020\rH\u0016J\u0018\u0010T\u001a\u00020B2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\rH\u0016J&\u0010U\u001a\u0004\u0018\u00010F2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010V\u001a\u0004\u0018\u00010W2\u0006\u0010P\u001a\u00020\rH\u0016¨\u0006X"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationNewTopMenu;", "Lcom/android/camera2/compat/theme/common/MiThemeOperationNewTopMenuInterface;", "<init>", "()V", "supportShine", "", "getShineType", "", "getMenuItemSize", "Landroid/util/Size;", "context", "Landroid/content/Context;", "getMenuExpandedSize", "", "itemsCount", "getMenuBgColor", "changeColor", "getMenuBgRadius", "getMenuItemLayout", "isSettingEntranceInMenu", "getSlideSwitchBackgroundPainter", "Landroid/graphics/Paint;", "getSlideSwitchSelectPainter", "getSlideSwitchBackgroundRadius", "getSlideSwitchSelectRadius", "getSlideSwitchOffColor", "getSlideSwitchOnColor", "getMenuItemActiveColor", "getExpandMenuSelectBg", "Landroid/graphics/drawable/Drawable;", "getExpandMenuItemLayout", "setFlashIconTopBarBuilderResource", "Lcom/android/camera/fragment/modeui/topconfig/TopItemResource$Builder;", "builder", "componentFlash", "Lcom/android/camera/data/data/config/ComponentConfigFlash;", "mode", "setFlashIconMenuBuilderResource", "Lcom/android/camera/fragment/modeui/topconfig/ExtraTopConfigResource$Builder;", "getCreateFilter", "updateBottomPopBackground", "", "v", "Landroid/view/View;", "insetDrawable", "Landroid/graphics/drawable/InsetDrawable;", "getEvUpdater", "iv", "Landroid/widget/ImageView;", "tv", "Lcom/android/camera/ui/StrokeAdaptiveTextView;", "tvSymbol", "value", "", "updateCustomViewEntranceItemCvlensFour", "Landroid/widget/TextView;", "bokehOpened", "updateTipNightLayout", al.f19795ah, "isActivated", "isClicked", "lastAnimId", "animResId", "getAnimResId", "mLastExpTime", "getUpdater", "Lcom/android/camera/fragment/modeui/panelentrance/CustomViewEntranceItem$UpdateListener;", "onRes", "offRes", "getClickListener", "Landroid/view/View$OnClickListener;", "configKey", "updateAnimation", "lottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "item", "Lcom/android/camera/fragment/modeui/panelentrance/CustomJsonViewEntranceItem;", "createNearRangeItem", "Lcom/android/camera/fragment/modeui/panelentrance/BasePanelEntranceItem;", "key", "modeIndex", "createDepthExpandItem", "createSuperMoonItem", "createSdsrItem", "getSdsrUpdater", "getSdsrClickListener", "componentData", "Lcom/android/camera/data/data/config/ComponentConfigSdsr;", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MiThemeOperationNewTopMenu implements MiThemeOperationNewTopMenuInterface {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void getClickListener$lambda$11(int i10, View view) {
        Object tag = view.getTag();
        p2.e eVar = tag instanceof p2.e ? (p2.e) tag : null;
        if (eVar == null) {
            return;
        }
        boolean z4 = eVar.f27385m;
        final boolean z7 = !z4;
        if (i10 == 167) {
            B.impl().ifPresent(new K0(new C0863b(2), 20));
        } else if (i10 == 232) {
            B.impl().ifPresent(new C0693i0(new l() { // from class: com.android.camera2.compat.theme.common.e
                @Override // lf.l
                public final Object invoke(Object obj) {
                    return MiThemeOperationNewTopMenu.getClickListener$lambda$11$lambda$4(z7, (B) obj);
                }
            }, 13));
        } else if (i10 == 250) {
            B.impl().ifPresent(new C0745z(new l() { // from class: com.android.camera2.compat.theme.common.f
                @Override // lf.l
                public final Object invoke(Object obj) {
                    return MiThemeOperationNewTopMenu.getClickListener$lambda$11$lambda$6(z7, (B) obj);
                }
            }, 16));
        }
        eVar.f27385m = z7;
        Resources resources = Global.getApplication().getResources();
        String string = i10 != 167 ? i10 != 232 ? i10 != 250 ? "" : resources.getString(R.string.fyr) : resources.getString(R.string.gdn) : resources.getString(R.string.gln);
        kotlin.jvm.internal.l.c(string);
        String string2 = resources.getString(R.string.gt0, string);
        kotlin.jvm.internal.l.e(string2, "getString(...)");
        String string3 = resources.getString(R.string.gsz, string);
        kotlin.jvm.internal.l.e(string3, "getString(...)");
        if (z4) {
            string2 = string3;
        }
        view.setContentDescription(string2);
        eVar.f27382j = string2;
        ImageView imageView = (ImageView) view;
        A.f(imageView, eVar);
        if (C0628t2.f402f.d) {
            imageView.postDelayed(new g(view, 0), 400L);
        }
        if (i10 == 167) {
            imageView.setEnabled(false);
        } else if (i10 == 232 || i10 == 250) {
            InterfaceC1086o.impl().ifPresent(new A3.B(new v(2), 17));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s getClickListener$lambda$11$lambda$2(B it) {
        kotlin.jvm.internal.l.f(it, "it");
        it.i7(167);
        return s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s getClickListener$lambda$11$lambda$4(boolean z4, B it) {
        kotlin.jvm.internal.l.f(it, "it");
        it.B1(232, z4 ? "expand" : FtsOptions.TOKENIZER_SIMPLE);
        return s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s getClickListener$lambda$11$lambda$6(boolean z4, B it) {
        kotlin.jvm.internal.l.f(it, "it");
        it.B1(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, z4 ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
        return s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getClickListener$lambda$11$lambda$8(View view) {
        ((ImageView) view).sendAccessibilityEvent(128);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s getClickListener$lambda$11$lambda$9(InterfaceC1086o it) {
        kotlin.jvm.internal.l.f(it, "it");
        it.hidePopUpTip();
        return s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getEvUpdater$lambda$1(View view, Context context, StrokeAdaptiveTextView strokeAdaptiveTextView, float f10) {
        RelativeLayout relativeLayout;
        boolean z4 = strokeAdaptiveTextView.getLineHeight() > strokeAdaptiveTextView.getMeasuredHeight() && f10 != 0.0f;
        if (view == null || context == null || (relativeLayout = (RelativeLayout) view.findViewById(R.id.ev_value_layout)) == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            boolean z7 = C3593b.f29847h;
            boolean zV1 = C3593b.C0436b.f29857a.v1();
            int i10 = R.dimen.bdv;
            if (!zV1 && !z4) {
                i10 = R.dimen.bdw;
            }
            marginLayoutParams.bottomMargin = context.getResources().getDimensionPixelSize(i10);
            relativeLayout.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSdsrClickListener$lambda$19(W w5, final int i10, View view, View view2) {
        Object tag;
        String componentValue = w5 != null ? w5.getComponentValue(i10) : null;
        final com.android.camera.data.data.d dVarG = w5 != null ? w5.g(i10) : null;
        if (w5 != null) {
            w5.setComponentValue(i10, dVarG != null ? dVarG.f12804p : null);
        }
        ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.tip_image) : null;
        final Boolean boolValueOf = w5 != null ? Boolean.valueOf(w5.isSwitchOn(i10)) : null;
        if (view == null || (tag = view.getTag()) == null) {
            return;
        }
        Boolean bool = Boolean.TRUE;
        ((C3132a) tag).b(kotlin.jvm.internal.l.a(boolValueOf, bool));
        view.setActivated(kotlin.jvm.internal.l.a(boolValueOf, bool));
        if (!kotlin.jvm.internal.l.a(componentValue, dVarG != null ? dVarG.f12804p : null)) {
            if (imageView != null) {
                imageView.setImageResource(dVarG != null ? dVarG.f12793c : 0);
            }
            if (imageView != null) {
                imageView.setContentDescription(view.getResources().getString(dVarG != null ? dVarG.f12801m : 0));
            }
        }
        if (C0628t2.f402f.d) {
            view.postDelayed(new U3(view, 14), 400L);
        }
        B.impl().ifPresent(new H0(new l() { // from class: com.android.camera2.compat.theme.common.a
            @Override // lf.l
            public final Object invoke(Object obj) {
                return MiThemeOperationNewTopMenu.getSdsrClickListener$lambda$19$lambda$17(dVarG, i10, boolValueOf, (B) obj);
            }
        }, 16));
        A.g(imageView, kotlin.jvm.internal.l.a(boolValueOf, bool));
        A.e(view);
        G4.a.e("attr_sdsr", dVarG != null ? dVarG.f12804p : null, "click", "icon");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s getSdsrClickListener$lambda$19$lambda$17(com.android.camera.data.data.d dVar, int i10, Boolean bool, B configChanges) {
        kotlin.jvm.internal.l.f(configChanges, "configChanges");
        Boolean boolValueOf = null;
        configChanges.E1(dVar != null ? dVar.f12804p : null);
        W w5 = (W) Z.a.a().v(W.class);
        boolean z4 = false;
        if (w5 != null) {
            boolValueOf = Boolean.valueOf(com.android.camera.data.data.h.J(i10) >= ((float) w5.f11242f));
        }
        Boolean bool2 = Boolean.TRUE;
        if (kotlin.jvm.internal.l.a(boolValueOf, bool2) && (w5.h(i10) || (kotlin.jvm.internal.l.a(bool, bool2) && !w5.b && w5.d))) {
            z4 = true;
        }
        configChanges.v1(8, z4);
        return s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSdsrUpdater$lambda$14(int i10, MiThemeOperationNewTopMenu miThemeOperationNewTopMenu, View view) {
        Boolean boolValueOf;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.l.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 8388691;
        W w5 = (W) Z.a.a().v(W.class);
        j0 j0Var = (j0) Z.a.i().v(j0.class);
        boolean z4 = true;
        boolean z7 = j0Var != null && j0Var.f21890a && com.android.camera.data.data.h.M0();
        Boolean boolValueOf2 = w5 != null ? Boolean.valueOf(w5.isSwitchOn(i10)) : null;
        if (w5 != null) {
            if (w5.b ? com.android.camera.data.data.h.J(i10) < w5.f11242f || w5.e || z7 : !kotlin.jvm.internal.l.a(boolValueOf2, Boolean.TRUE) || w5.e || z7) {
                z4 = false;
            }
            boolValueOf = Boolean.valueOf(z4);
        } else {
            boolValueOf = null;
        }
        Object tag = view.getTag();
        kotlin.jvm.internal.l.d(tag, "null cannot be cast to non-null type com.android.camera.fragment.modeui.panelentrance.BasePanelEntranceItem");
        Boolean bool = Boolean.TRUE;
        ((C3132a) tag).b(kotlin.jvm.internal.l.a(boolValueOf2, bool));
        view.setActivated(kotlin.jvm.internal.l.a(boolValueOf2, bool));
        view.setVisibility(kotlin.jvm.internal.l.a(boolValueOf, bool) ? 0 : 8);
        view.setAlpha(1.0f);
        ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
        String componentValue = w5 != null ? w5.getComponentValue(i10) : null;
        List<com.android.camera.data.data.d> items = w5 != null ? w5.getItems() : null;
        if (items != null) {
            for (com.android.camera.data.data.d dVar : items) {
                if (kotlin.jvm.internal.l.a(dVar.f12804p, componentValue)) {
                    imageView.setImageResource(dVar.f12793c);
                    imageView.setContentDescription(view.getResources().getString(dVar.f12801m));
                }
            }
        }
        view.setOnClickListener(miThemeOperationNewTopMenu.getSdsrClickListener(view, w5, i10));
        A.g(imageView, kotlin.jvm.internal.l.a(boolValueOf2, Boolean.TRUE));
        A.e(view);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public C3132a createDepthExpandItem(Context context, int i10, int i11) {
        kotlin.jvm.internal.l.f(context, "context");
        Resources resources = context.getResources();
        String string = resources.getString(R.string.gt0, resources.getString(R.string.gdn));
        kotlin.jvm.internal.l.e(string, "getString(...)");
        String string2 = resources.getString(R.string.gsz, resources.getString(R.string.gdn));
        kotlin.jvm.internal.l.e(string2, "getString(...)");
        boolean zL0 = com.android.camera.data.data.h.l0();
        e.a aVar = new e.a(i10);
        aVar.d = R.drawable.ic_vector_depth_expand_tip;
        aVar.e = R.drawable.ic_vector_depth_expand_tip_off;
        if (!zL0) {
            string = string2;
        }
        aVar.f27397i = string;
        aVar.f27404p = 10;
        aVar.f27392a = getClickListener(232);
        aVar.f27398j = zL0;
        aVar.f27402n = 1;
        return new p2.e(aVar);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public C3132a createNearRangeItem(Context context, int i10, int i11) {
        kotlin.jvm.internal.l.f(context, "context");
        Resources resources = context.getResources();
        String string = resources.getString(R.string.gt0, resources.getString(R.string.gln));
        kotlin.jvm.internal.l.e(string, "getString(...)");
        String string2 = resources.getString(R.string.gsz, resources.getString(R.string.gln));
        kotlin.jvm.internal.l.e(string2, "getString(...)");
        boolean zF0 = com.android.camera.data.data.h.F0(163);
        e.a aVar = new e.a(i10);
        aVar.d = R.drawable.ic_vector_near_range_tip_cv;
        aVar.e = R.drawable.ic_vector_near_range_tip_off_cv;
        if (!zF0) {
            string = string2;
        }
        aVar.f27397i = string;
        aVar.f27404p = 5;
        aVar.f27392a = getClickListener(167);
        aVar.f27398j = zF0;
        aVar.f27402n = 1;
        return new p2.e(aVar);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public C3132a createSdsrItem(Context context, int i10, int i11) {
        kotlin.jvm.internal.l.f(context, "context");
        W w5 = (W) Z.a.a().v(W.class);
        if (w5 == null || !w5.f11240a) {
            return null;
        }
        d.a aVar = new d.a(i10);
        aVar.f27412s = R.layout.e7y;
        aVar.f27402n = 7;
        aVar.f27413t = getSdsrUpdater(context, i11);
        aVar.f27399k = true;
        aVar.f27398j = w5.isSwitchOn(i11);
        aVar.f27404p = 35;
        return new p2.d(aVar);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public C3132a createSuperMoonItem(Context context, int i10, int i11) {
        kotlin.jvm.internal.l.f(context, "context");
        Resources resources = context.getResources();
        String string = resources.getString(R.string.gt0, resources.getString(R.string.fyr));
        kotlin.jvm.internal.l.e(string, "getString(...)");
        String string2 = resources.getString(R.string.gsz, resources.getString(R.string.fyr));
        kotlin.jvm.internal.l.e(string2, "getString(...)");
        boolean zM0 = com.android.camera.data.data.h.M0();
        e.a aVar = new e.a(i10);
        aVar.d = R.drawable.ic_vector_super_moon_tip;
        aVar.e = R.drawable.ic_vector_super_moon_tip_off;
        if (!zM0) {
            string = string2;
        }
        aVar.f27397i = string;
        aVar.f27404p = 30;
        aVar.f27392a = getClickListener(ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
        aVar.f27398j = zM0;
        aVar.f27402n = 1;
        return new p2.e(aVar);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public List<com.android.camera.data.data.d> filterShineForBeauty(List<com.android.camera.data.data.d> list, boolean z4) {
        return super.filterShineForBeauty(list, z4);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getAnimResId(boolean isActivated, int mLastExpTime) {
        return 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public View.OnClickListener getClickListener(final int configKey) {
        return new View.OnClickListener() { // from class: com.android.camera2.compat.theme.common.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MiThemeOperationNewTopMenu.getClickListener$lambda$11(configKey, view);
            }
        };
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getCreateFilter() {
        return R.drawable.ic_filter_input_mm;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public void getEvUpdater(ImageView iv, final StrokeAdaptiveTextView tv2, StrokeAdaptiveTextView tvSymbol, final float value, final Context context, final View v2) {
        kotlin.jvm.internal.l.f(iv, "iv");
        kotlin.jvm.internal.l.f(tv2, "tv");
        kotlin.jvm.internal.l.f(tvSymbol, "tvSymbol");
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(v2, "v");
        tv2.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.be0));
        tvSymbol.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.bdz));
        if (value == 0.0f) {
            tv2.setVisibility(8);
            tvSymbol.setVisibility(8);
            iv.setVisibility(0);
            iv.setImageResource(R.drawable.ic_config_street_ev_cv);
            A.g(iv, false);
        } else {
            tv2.setText(String.valueOf(Math.abs(value)));
            tvSymbol.setText(value > 0.0f ? "+" : "-");
            iv.setVisibility(8);
            tv2.setVisibility(0);
            tvSymbol.setVisibility(0);
            tv2.setTextColor(o.x());
            tvSymbol.setTextColor(o.x());
        }
        tv2.post(new Runnable() { // from class: com.android.camera2.compat.theme.common.h
            @Override // java.lang.Runnable
            public final void run() {
                MiThemeOperationNewTopMenu.getEvUpdater$lambda$1(v2, context, tv2, value);
            }
        });
        A.e(v2);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getExpandMenuItemLayout() {
        return R.layout.e77;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public Drawable getExpandMenuSelectBg(Context context) {
        kotlin.jvm.internal.l.f(context, "context");
        return null;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getMenuBgColor(boolean changeColor) {
        return Y.d.f10231c.a(R.color.top_menu_background_withe_line, changeColor);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getMenuBgRadius(Context context) {
        kotlin.jvm.internal.l.f(context, "context");
        return context.getResources().getDimensionPixelSize(R.dimen.doj);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getMenuExpandedSize(int itemsCount) {
        return itemsCount;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getMenuItemActiveColor(boolean changeColor) {
        return o.x();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getMenuItemLayout() {
        return R.layout.edq;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public Size getMenuItemSize(Context context) {
        kotlin.jvm.internal.l.f(context, "context");
        return new Size(context.getResources().getDimensionPixelSize(R.dimen.dp8), context.getResources().getDimensionPixelSize(R.dimen.dox));
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public View.OnClickListener getSdsrClickListener(final View view, final W w5, final int i10) {
        return new View.OnClickListener() { // from class: com.android.camera2.compat.theme.common.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MiThemeOperationNewTopMenu.getSdsrClickListener$lambda$19(w5, i10, view, view2);
            }
        };
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public c.b getSdsrUpdater(Context context, final int i10) {
        kotlin.jvm.internal.l.f(context, "context");
        return new c.b() { // from class: com.android.camera2.compat.theme.common.b
            @Override // p2.c.b
            public final void a(View view) {
                MiThemeOperationNewTopMenu.getSdsrUpdater$lambda$14(i10, this, view);
            }
        };
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int[] getShineType() {
        return new int[0];
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public Paint getSlideSwitchBackgroundPainter(Context context, boolean changeColor) {
        kotlin.jvm.internal.l.f(context, "context");
        Paint paint = new Paint(1);
        int iA = Y.d.f10231c.a(R.color.background_normal_cv, changeColor);
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.dhx);
        paint.setColor(iA);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(dimensionPixelSize);
        return paint;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getSlideSwitchBackgroundRadius(Context context) {
        kotlin.jvm.internal.l.f(context, "context");
        return context.getResources().getDimensionPixelSize(R.dimen.dlq);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getSlideSwitchOffColor(boolean changeColor) {
        return Y.d.f10231c.a(R.color.icon_foreground_normal_cv, changeColor);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getSlideSwitchOnColor(boolean changeColor) {
        return Y.d.f10231c.a(R.color.black, changeColor);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public Paint getSlideSwitchSelectPainter(boolean changeColor) {
        Paint paint = new Paint(1);
        paint.setColor(o.x());
        paint.setStyle(Paint.Style.FILL);
        return paint;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getSlideSwitchSelectRadius(Context context) {
        kotlin.jvm.internal.l.f(context, "context");
        return context.getResources().getDimensionPixelSize(R.dimen.dhn);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public int getTopBarSelectColor() {
        return super.getTopBarSelectColor();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public c.b getUpdater(int i10, int i11) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public boolean isSettingEntranceInMenu() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public C3211a.C0391a setFlashIconMenuBuilderResource(C3211a.C0391a builder, D componentFlash, int i10) {
        int iQ = -1;
        kotlin.jvm.internal.l.f(builder, "builder");
        kotlin.jvm.internal.l.f(componentFlash, "componentFlash");
        if (!componentFlash.e) {
            String componentValue = componentFlash.getComponentValue(i10);
            componentValue.getClass();
            switch (componentValue) {
                case "0":
                    iQ = componentFlash.q();
                    break;
                case "1":
                case "101":
                    iQ = i.f11670a.j(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                    break;
                case "2":
                case "107":
                    iQ = componentFlash.r();
                    break;
                case "3":
                case "103":
                case "105":
                case "108":
                    iQ = componentFlash.f11183g ? i.f11670a.u(ExifInterface.GPS_MEASUREMENT_3D) : i.f11670a.j(ExifInterface.GPS_MEASUREMENT_3D);
                    break;
                case "104":
                    iQ = i.f11670a.u("104");
                    break;
            }
        } else {
            iQ = componentFlash.q();
        }
        builder.f27810a = iQ;
        return builder;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public h.a setFlashIconTopBarBuilderResource(h.a builder, D componentFlash, int i10) {
        kotlin.jvm.internal.l.f(builder, "builder");
        kotlin.jvm.internal.l.f(componentFlash, "componentFlash");
        builder.f27844a = componentFlash.v(i10);
        return builder;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public void setTopSelectBg(View view) {
        super.setTopSelectBg(view);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public boolean supportShine() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public void updateAnimation(LottieAnimationView lottieAnimationView, p2.b item, int i10, boolean z4) {
        kotlin.jvm.internal.l.f(item, "item");
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public void updateBottomPopBackground(View v2, InsetDrawable insetDrawable) {
        kotlin.jvm.internal.l.f(v2, "v");
        kotlin.jvm.internal.l.f(insetDrawable, "insetDrawable");
        v2.setBackground(insetDrawable);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void updateCustomViewEntranceItemCvlensFour(View v2, ImageView iv, TextView tv2, Context context, boolean bokehOpened) {
        boolean z4;
        kotlin.jvm.internal.l.f(v2, "v");
        kotlin.jvm.internal.l.f(iv, "iv");
        kotlin.jvm.internal.l.f(tv2, "tv");
        kotlin.jvm.internal.l.f(context, "context");
        String strI0 = com.android.camera.data.data.v.i0();
        boolean z7 = true;
        if (strI0 == null || strI0.length() == 0) {
            z4 = true;
        } else {
            Float fValueOf = null;
            try {
                if (Cg.l.D(strI0)) {
                    fValueOf = Float.valueOf(Float.parseFloat(strI0));
                }
            } catch (NumberFormatException unused) {
            }
            if (fValueOf == null || fValueOf.floatValue() != 1000.0f) {
                z4 = false;
            }
        }
        ViewGroup.LayoutParams layoutParams = iv.getLayoutParams();
        kotlin.jvm.internal.l.d(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (com.android.camera.data.data.v.E()) {
            int dimensionPixelSize = iv.getResources().getDimensionPixelSize(R.dimen.d8d);
            layoutParams2.width = dimensionPixelSize;
            layoutParams2.height = dimensionPixelSize;
            tv2.setText("");
            iv.setImageResource(R.drawable.ic_vector_bokeh_auto);
            tv2.setVisibility(8);
        } else if (z4 || !bokehOpened) {
            int dimensionPixelSize2 = iv.getResources().getDimensionPixelSize(R.dimen.d8d);
            layoutParams2.width = dimensionPixelSize2;
            layoutParams2.height = dimensionPixelSize2;
            tv2.setText("");
            iv.setImageResource(R.drawable.ic_vector_bokeh_cv);
            tv2.setVisibility(8);
        } else {
            layoutParams2.width = iv.getResources().getDimensionPixelSize(R.dimen.bel);
            layoutParams2.height = iv.getResources().getDimensionPixelSize(R.dimen.bek);
            iv.setImageResource(R.drawable.ic_vector_bokeh_cv_selected);
            tv2.setText(strI0);
            tv2.setVisibility(0);
            tv2.setTextColor(o.x());
        }
        iv.setLayoutParams(layoutParams2);
        if ((!bokehOpened || z4) && !com.android.camera.data.data.v.E()) {
            z7 = false;
        }
        A.g(iv, z7);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationNewTopMenuInterface
    public void updateTipNightLayout(View view, boolean isActivated, boolean isClicked, int lastAnimId, int animResId) {
        kotlin.jvm.internal.l.f(view, "view");
        ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
        TextView textView = (TextView) view.findViewById(R.id.tip_text);
        if (isActivated) {
            imageView.setImageResource(R.drawable.ic_vector_night_tip_cv);
            C2634a.f(textView, null, 700);
            textView.setVisibility(0);
        } else {
            imageView.setImageResource(R.drawable.ic_layer_drawable_night_tip);
            textView.setVisibility(8);
        }
        A.g(imageView, isActivated);
        A.e(view);
    }
}
