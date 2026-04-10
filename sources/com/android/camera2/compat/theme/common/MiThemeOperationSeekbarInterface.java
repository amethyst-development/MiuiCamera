package com.android.camera2.compat.theme.common;

import android.content.Context;
import android.view.View;
import b0.C1289b0;
import com.android.camera.R;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.J;
import com.android.camera.ui.K;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.api.al;
import i2.InterfaceC2752h;
import i2.InterfaceC2753i;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import s5.C3316a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J0\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016J\u0018\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J(\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH&J(\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH&J(\u0010 \u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH&J(\u0010!\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH&J(\u0010\"\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eH&J(\u0010#\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020&H&J \u0010'\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001d\u001a\u00020&H&J2\u0010*\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010,\u001a\u0004\u0018\u00010)2\u0006\u0010\u001d\u001a\u00020&H&J \u0010-\u001a\u00020\u00192\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)2\u0006\u0010\u001d\u001a\u00020&H&¨\u0006.À\u0006\u0003"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationSeekbarInterface;", "", "getSeekbarDecoration", "Lcom/android/camera/ui/ISeekDecoration;", "context", "Landroid/content/Context;", "setSlideViewPadding", "", al.f19795ah, "Landroid/view/View;", TtmlNode.LEFT, "", "top", TtmlNode.RIGHT, "bottom", "getSeekbarAutoButtonGravity", "getSeekbarButtonId", "key", "setSeekbarButtonBackground", "imageView", "Lcom/android/camera/ui/ColorImageView;", "item", "Lcom/android/camera/ui/zoom/CombineSlideButtonItem;", "getSeekbarAutoSelectButtonId", "getWBSeekbarAdapter", "Lcom/android/camera/ui/ISeekAdapter;", "data", "Lcom/android/camera/data/data/ComponentData;", "mCurrentMode", "manuallyListener", "Lcom/android/camera/fragment/manually/ManuallyListener;", "getExtraHorizontalSeekbarAdapter", "getFocusSeekbarAdapter", "getApertureSeekbarAdapter1", "getApertureSeekbarAdapter", "getDepthSeekbarAdapter", "componentConfigStreet", "Lcom/android/camera/data/data/config/ComponentConfigStreet;", "Lcom/android/camera/fragment/manually/ZoomValueListener;", "getBeautyLevelSeekbarAdapter", "currentValue", "", "getFnumberSeekbarAdapter", "moduleId", "fNumber", "getExtraSliderAudioAdapter", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MiThemeOperationSeekbarInterface {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static int getSeekbarAutoButtonGravity(MiThemeOperationSeekbarInterface miThemeOperationSeekbarInterface) {
            return MiThemeOperationSeekbarInterface.super.getSeekbarAutoButtonGravity();
        }

        @Deprecated
        public static int getSeekbarAutoSelectButtonId(MiThemeOperationSeekbarInterface miThemeOperationSeekbarInterface) {
            return MiThemeOperationSeekbarInterface.super.getSeekbarAutoSelectButtonId();
        }

        @Deprecated
        public static int getSeekbarButtonId(MiThemeOperationSeekbarInterface miThemeOperationSeekbarInterface, int i10) {
            return MiThemeOperationSeekbarInterface.super.getSeekbarButtonId(i10);
        }

        @Deprecated
        public static void setSeekbarButtonBackground(MiThemeOperationSeekbarInterface miThemeOperationSeekbarInterface, ColorImageView imageView, C3316a item) {
            l.f(imageView, "imageView");
            l.f(item, "item");
            MiThemeOperationSeekbarInterface.super.setSeekbarButtonBackground(imageView, item);
        }

        @Deprecated
        public static void setSlideViewPadding(MiThemeOperationSeekbarInterface miThemeOperationSeekbarInterface, View view, int i10, int i11, int i12, int i13) {
            l.f(view, "view");
            MiThemeOperationSeekbarInterface.super.setSlideViewPadding(view, i10, i11, i12, i13);
        }
    }

    J getApertureSeekbarAdapter(Context context, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h);

    J getApertureSeekbarAdapter1(Context context, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h);

    J getBeautyLevelSeekbarAdapter(Context context, String str, InterfaceC2753i interfaceC2753i);

    J getDepthSeekbarAdapter(Context context, C1289b0 c1289b0, int i10, InterfaceC2753i interfaceC2753i);

    J getExtraHorizontalSeekbarAdapter(Context context, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h);

    J getExtraSliderAudioAdapter(Context context, String str, InterfaceC2753i interfaceC2753i);

    J getFnumberSeekbarAdapter(Context context, int i10, com.android.camera.data.data.c cVar, String str, InterfaceC2753i interfaceC2753i);

    J getFocusSeekbarAdapter(Context context, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h);

    default int getSeekbarAutoButtonGravity() {
        return 1;
    }

    default int getSeekbarAutoSelectButtonId() {
        return 0;
    }

    default int getSeekbarButtonId(int key) {
        switch (key) {
            case 1:
            case 2:
            default:
                return R.drawable.ic_manu_auto_new;
            case 3:
                return R.drawable.ic_beauty_off_new;
            case 4:
            case 7:
                return R.drawable.ic_beauty_out_reset_new;
            case 5:
                return R.drawable.ic_beauty_compare_new;
            case 6:
                return R.drawable.ic_duration_infinity_new;
        }
    }

    K getSeekbarDecoration(Context context);

    J getWBSeekbarAdapter(Context context, com.android.camera.data.data.c cVar, int i10, InterfaceC2752h interfaceC2752h);

    default void setSeekbarButtonBackground(ColorImageView imageView, C3316a item) {
        l.f(imageView, "imageView");
        l.f(item, "item");
        if (item.f28245m) {
            imageView.setBackgroundResource(R.drawable.ic_button_bg);
        } else {
            imageView.setBackgroundResource(item.f28244l);
        }
    }

    default void setSlideViewPadding(View view, int left, int top, int right, int bottom) {
        l.f(view, "view");
        view.setPadding(left, top, right, bottom);
    }
}
