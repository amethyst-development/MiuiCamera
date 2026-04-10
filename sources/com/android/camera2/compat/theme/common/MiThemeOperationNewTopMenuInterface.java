package com.android.camera2.compat.theme.common;

import Xe.k;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.Size;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import b0.D;
import b0.W;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.data.data.o;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p2.C3132a;
import p2.c;
import r2.C3211a;
import r2.h;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\rH&J\u0010\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u001b\u001a\u00020\rH&J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0003H&J\b\u0010\u001d\u001a\u00020\u0003H&J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\"\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010#\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0003H&J\u0010\u0010$\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0003H&J\u0012\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u0014\u001a\u00020\u0015H&J\b\u0010'\u001a\u00020\rH&J \u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\rH&J \u0010.\u001a\u00020/2\u0006\u0010*\u001a\u00020/2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\rH&J\b\u00100\u001a\u00020\rH&J\u0018\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u00112\u0006\u00103\u001a\u000204H&J8\u00105\u001a\u00020\u000f2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020<2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u0011H&J0\u0010=\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u00112\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020>2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u0003H&J0\u0010@\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010A\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u00032\u0006\u0010C\u001a\u00020\r2\u0006\u0010D\u001a\u00020\rH&J\u0018\u0010E\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\rH&J\u001a\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u00020\r2\u0006\u0010J\u001a\u00020\rH&J\u001a\u0010K\u001a\u0004\u0018\u00010H2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010L\u001a\u00020\rH&J\u0010\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\rH&J&\u0010P\u001a\u0004\u0018\u00010N2\b\u00102\u001a\u0004\u0018\u00010\u00112\b\u0010Q\u001a\u0004\u0018\u00010R2\u0006\u0010L\u001a\u00020\rH&J*\u0010S\u001a\u00020\u000f2\b\u0010T\u001a\u0004\u0018\u00010U2\u0006\u0010V\u001a\u00020W2\u0006\u0010D\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u0003H&J \u0010X\u001a\u00020Y2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010Z\u001a\u00020\r2\u0006\u0010L\u001a\u00020\rH&J \u0010[\u001a\u00020Y2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010Z\u001a\u00020\r2\u0006\u0010L\u001a\u00020\rH&J \u0010\\\u001a\u00020Y2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010Z\u001a\u00020\r2\u0006\u0010L\u001a\u00020\rH&J\"\u0010]\u001a\u0004\u0018\u00010Y2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010Z\u001a\u00020\r2\u0006\u0010L\u001a\u00020\rH&¨\u0006^À\u0006\u0003"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationNewTopMenuInterface;", "", "supportShine", "", "getShineType", "", "filterShineForBeauty", "", "Lcom/android/camera/data/data/ComponentDataItem;", "items", "", "isMenuEntry", "getTopBarSelectColor", "", "setTopSelectBg", "", al.f19795ah, "Landroid/view/View;", "getMenuItemSize", "Landroid/util/Size;", "context", "Landroid/content/Context;", "getMenuExpandedSize", "itemsCount", "getMenuBgColor", "changeColor", "getMenuBgRadius", "getMenuItemLayout", "getMenuItemActiveColor", "isSettingEntranceInMenu", "getSlideSwitchBackgroundPainter", "Landroid/graphics/Paint;", "getSlideSwitchSelectPainter", "getSlideSwitchBackgroundRadius", "getSlideSwitchSelectRadius", "getSlideSwitchOnColor", "getSlideSwitchOffColor", "getExpandMenuSelectBg", "Landroid/graphics/drawable/Drawable;", "getExpandMenuItemLayout", "setFlashIconTopBarBuilderResource", "Lcom/android/camera/fragment/modeui/topconfig/TopItemResource$Builder;", "builder", "componentFlash", "Lcom/android/camera/data/data/config/ComponentConfigFlash;", "mode", "setFlashIconMenuBuilderResource", "Lcom/android/camera/fragment/modeui/topconfig/ExtraTopConfigResource$Builder;", "getCreateFilter", "updateBottomPopBackground", "v", "insetDrawable", "Landroid/graphics/drawable/InsetDrawable;", "getEvUpdater", "iv", "Landroid/widget/ImageView;", "tv", "Lcom/android/camera/ui/StrokeAdaptiveTextView;", "tvSymbol", "value", "", "updateCustomViewEntranceItemCvlensFour", "Landroid/widget/TextView;", "bokehOpened", "updateTipNightLayout", "isActivated", "isClicked", "lastAnimId", "animResId", "getAnimResId", "mLastExpTime", "getUpdater", "Lcom/android/camera/fragment/modeui/panelentrance/CustomViewEntranceItem$UpdateListener;", "onRes", "offRes", "getSdsrUpdater", "modeIndex", "getClickListener", "Landroid/view/View$OnClickListener;", "configKey", "getSdsrClickListener", "componentData", "Lcom/android/camera/data/data/config/ComponentConfigSdsr;", "updateAnimation", "lottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "item", "Lcom/android/camera/fragment/modeui/panelentrance/CustomJsonViewEntranceItem;", "createNearRangeItem", "Lcom/android/camera/fragment/modeui/panelentrance/BasePanelEntranceItem;", "key", "createDepthExpandItem", "createSuperMoonItem", "createSdsrItem", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MiThemeOperationNewTopMenuInterface {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static List<com.android.camera.data.data.d> filterShineForBeauty(MiThemeOperationNewTopMenuInterface miThemeOperationNewTopMenuInterface, List<com.android.camera.data.data.d> list, boolean z4) {
            return MiThemeOperationNewTopMenuInterface.super.filterShineForBeauty(list, z4);
        }

        @Deprecated
        public static int getTopBarSelectColor(MiThemeOperationNewTopMenuInterface miThemeOperationNewTopMenuInterface) {
            return MiThemeOperationNewTopMenuInterface.super.getTopBarSelectColor();
        }

        @Deprecated
        public static void setTopSelectBg(MiThemeOperationNewTopMenuInterface miThemeOperationNewTopMenuInterface, View view) {
            l.f(view, "view");
            MiThemeOperationNewTopMenuInterface.super.setTopSelectBg(view);
        }
    }

    C3132a createDepthExpandItem(Context context, int i10, int i11);

    C3132a createNearRangeItem(Context context, int i10, int i11);

    C3132a createSdsrItem(Context context, int i10, int i11);

    C3132a createSuperMoonItem(Context context, int i10, int i11);

    default List<com.android.camera.data.data.d> filterShineForBeauty(List<com.android.camera.data.data.d> items, boolean isMenuEntry) {
        ArrayList arrayList = null;
        if (isMenuEntry) {
            if (items != null) {
                arrayList = new ArrayList();
                for (Object obj : items) {
                    if (k.D(getShineType(), ((com.android.camera.data.data.d) obj).f12799k)) {
                        arrayList.add(obj);
                    }
                }
            }
        } else if (items != null) {
            arrayList = new ArrayList();
            for (Object obj2 : items) {
                if (!k.D(getShineType(), ((com.android.camera.data.data.d) obj2).f12799k)) {
                    arrayList.add(obj2);
                }
            }
        }
        return arrayList;
    }

    int getAnimResId(boolean isActivated, int mLastExpTime);

    View.OnClickListener getClickListener(int configKey);

    int getCreateFilter();

    void getEvUpdater(ImageView iv, StrokeAdaptiveTextView tv2, StrokeAdaptiveTextView tvSymbol, float value, Context context, View v2);

    int getExpandMenuItemLayout();

    Drawable getExpandMenuSelectBg(Context context);

    int getMenuBgColor(boolean changeColor);

    int getMenuBgRadius(Context context);

    int getMenuExpandedSize(int itemsCount);

    int getMenuItemActiveColor(boolean changeColor);

    int getMenuItemLayout();

    Size getMenuItemSize(Context context);

    View.OnClickListener getSdsrClickListener(View view, W w5, int i10);

    c.b getSdsrUpdater(Context context, int i10);

    int[] getShineType();

    Paint getSlideSwitchBackgroundPainter(Context context, boolean changeColor);

    int getSlideSwitchBackgroundRadius(Context context);

    int getSlideSwitchOffColor(boolean changeColor);

    int getSlideSwitchOnColor(boolean changeColor);

    Paint getSlideSwitchSelectPainter(boolean changeColor);

    int getSlideSwitchSelectRadius(Context context);

    default int getTopBarSelectColor() {
        return o.x();
    }

    c.b getUpdater(int i10, int i11);

    boolean isSettingEntranceInMenu();

    C3211a.C0391a setFlashIconMenuBuilderResource(C3211a.C0391a c0391a, D d, int i10);

    h.a setFlashIconTopBarBuilderResource(h.a aVar, D d, int i10);

    default void setTopSelectBg(View view) {
        l.f(view, "view");
        view.setBackground(null);
    }

    boolean supportShine();

    void updateAnimation(LottieAnimationView lottieAnimationView, p2.b bVar, int i10, boolean z4);

    void updateBottomPopBackground(View v2, InsetDrawable insetDrawable);

    void updateCustomViewEntranceItemCvlensFour(View v2, ImageView iv, TextView tv2, Context context, boolean bokehOpened);

    void updateTipNightLayout(View view, boolean isActivated, boolean isClicked, int lastAnimId, int animResId);
}
