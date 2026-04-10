package com.android.camera2.compat.theme.common;

import P5.C0992e;
import P9.B;
import W0.i;
import W0.j;
import W0.k;
import W0.m;
import W0.o;
import W0.p;
import W0.q;
import W0.r;
import W0.s;
import W0.t;
import W0.u;
import W0.x;
import W0.y;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.data.data.w;
import com.android.camera.features.mode.capture.A;
import com.android.camera.features.mode.cinematic.CinematicFlareAdapter;
import com.android.camera.fragment.O;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.MakeupSingleCheckAdapter;
import com.android.camera.fragment.beauty.z;
import com.android.camera.fragment.dialog.BaseDialogFragment;
import com.android.camera.fragment.diraudio.DirectionAudioItemAdapter;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenu1;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenu2;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.log.Log;
import com.android.camera.ui.AdaptiveTextView;
import com.android.camera.ui.ColorImageView;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import com.android.camera2.compat.theme.custom.mm.beauty.BeautyProcessRing;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.mlkit.common.MlKitException;
import defpackage.C0491;
import f0.C2293F;
import f0.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J\u0018\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0016J.\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0018\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!H\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J@\u0010&\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u00142\n\u0010'\u001a\u0006\u0012\u0002\b\u00030(2\u0006\u0010)\u001a\u00020\u001a2\n\u0010*\u001a\u00060+R\u00020,2\u0006\u0010-\u001a\u00020!2\u0006\u0010.\u001a\u00020!H\u0016J\b\u0010/\u001a\u00020\u001aH\u0016J\b\u00100\u001a\u00020\u001aH\u0016J\u0018\u00101\u001a\u0012\u0012\u0004\u0012\u00020302j\b\u0012\u0004\u0012\u000203`4H\u0016J\u0018\u00105\u001a\u0012\u0012\u0004\u0012\u00020302j\b\u0012\u0004\u0012\u000203`4H\u0016J\u0012\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u00020!H\u0016J\u0018\u00109\u001a\u00020#2\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020!H\u0016J\b\u0010=\u001a\u00020\u001aH\u0016J\b\u0010>\u001a\u00020\u001aH\u0016¨\u0006?"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationPopUpNewStyle;", "Lcom/android/camera2/compat/theme/common/MiThemeOperationPopUpNewStyleInterface;", "<init>", "()V", "getPanelItemStyle", "Lcom/android/camera/fragment/beauty/PanelItemStyle;", "initEffectNameItemView", "Lcom/android/camera/fragment/IEffectNameItemView;", "itemView", "Landroid/view/View;", "getCvLensBottomMenu", "Lcom/android/camera/fragment/modeselector/menu/FragmentBottomMenuBase;", "itemCreator", "Lcom/android/camera/fragment/modeselector/menu/FragmentBottomMenuBase$ItemCreator;", "data", "Lcom/android/camera/data/data/ComponentData;", "getShineBottomMenu", "getCVLensAdapter", "Lcom/android/camera2/compat/theme/custom/cv/cvlens/CvLensAdapter;", "context", "Landroid/content/Context;", "componentData", "getCinematicFlareAdapter", "getDirectionAudioAdapter", "Lcom/android/camera/fragment/diraudio/DirectionAudioItemAdapter;", "selectIndex", "", "", "Lcom/android/camera/data/data/ComponentDataItem;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/android/camera/fragment/beauty/BaseImageTextAdapter$OnItemSelectListener;", "getMakeupTextColorForSelection", "isItemSelected", "", "applyTintFilter", "", "colorImageView", "Lcom/android/camera/ui/ColorImageView;", "setDataView", "item", "Lcom/android/camera/data/data/TypeItem;", "position", "viewHolder", "Lcom/android/camera/fragment/beauty/MakeupSingleCheckAdapter$SingleCheckViewHolder;", "Lcom/android/camera/fragment/beauty/MakeupSingleCheckAdapter;", "isSelected", "isAIOrNone", "getBeautyProcessRingTag", "getButtonsBg", "getBackBeautyFilterInfo", "Ljava/util/ArrayList;", "Lcom/android/camera/effect/FilterInfo;", "Lkotlin/collections/ArrayList;", "getVideoCustomBackFilterInfo", "getLcLooksDescFragment", "Lcom/android/camera/fragment/dialog/BaseDialogFragment;", "isFilter", "setPrompterPaintDrawable", "mPaintDrawable", "Landroid/graphics/drawable/GradientDrawable;", "changeColor", "getBeautyNeDrawable", "getBeautyAIDrawable", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MiThemeOperationPopUpNewStyle implements MiThemeOperationPopUpNewStyleInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public void applyTintFilter(ColorImageView colorImageView) {
        l.f(colorImageView, "colorImageView");
        colorImageView.setColorFilter(Y.a.e(colorImageView.getContext().getColor(R.color.top_config_color_mm_light), false));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public ArrayList<P0.d> getBackBeautyFilterInfo() {
        y[] yVarArr;
        y[] yVarArr2;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        ArrayList<P0.d> arrayList = new ArrayList<>();
        P0.d dVar = new P0.d(P0.d.f6479w, R.string.fcm, R.drawable.color_effect_new_image_none, 0);
        dVar.f6484f = 1;
        arrayList.add(dVar);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int[] iArrT0 = c3593b.e.T0();
        boolean zAnyMatch = Arrays.stream(iArrT0).anyMatch(new k(1));
        C0491 c0491 = c3593b.e;
        if (zAnyMatch) {
            yVarArr2 = P0.a.f6402D0.b;
        } else {
            y[] yVarArrC = x.c(iArrT0);
            boolean z7 = c0491.U0() == 5;
            if (Arrays.stream(iArrT0).anyMatch(new D5.e(2))) {
                yVarArr = (z7 ? P0.a.f6413a0 : P0.a.d).b;
            } else if (Arrays.stream(iArrT0).anyMatch(new W0.l(1))) {
                if (z7) {
                    yVarArrC = x.c(new int[]{2});
                }
                yVarArr = (z7 ? P0.a.f6417d0 : P0.a.f6421g).b;
            } else if (Arrays.stream(iArrT0).anyMatch(new m(1))) {
                yVarArr = (z7 ? P0.a.f6428j0 : P0.a.f6429k).b;
            } else if (Arrays.stream(iArrT0).anyMatch(new o(1))) {
                yVarArr = P0.a.f6401C0.b;
            } else if (Arrays.stream(iArrT0).anyMatch(new p(1))) {
                yVarArr = P0.a.f6404F0.b;
            } else if (Arrays.stream(iArrT0).anyMatch(new q(1))) {
                yVarArr = P0.a.f6405G0.b;
            } else if (Arrays.stream(iArrT0).anyMatch(new r(1))) {
                yVarArr = P0.a.f6406H0.b;
            } else {
                yVarArr = (z7 ? P0.a.f6422g0 : P0.a.f6425i).b;
            }
            y[] yVarArr3 = (y[]) Arrays.copyOf(yVarArrC, yVarArrC.length + yVarArr.length);
            System.arraycopy(yVarArr, 0, yVarArr3, yVarArrC.length, yVarArr.length);
            yVarArr2 = yVarArr3;
        }
        x.i(yVarArr2, arrayList);
        int i17 = 76;
        if (c0491.U0() != 6) {
            int length = yVarArr2.length;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            int i23 = 1;
            while (i18 < length) {
                y yVar = yVarArr2[i18];
                int iOrdinal = yVar.ordinal();
                if (iOrdinal == 69) {
                    i21 = 24;
                    i10 = i22;
                    i11 = R.string.fcb;
                    i12 = R.drawable.color_effect_image_vivid;
                    i13 = 47;
                } else if (iOrdinal == 73) {
                    i21 = 26;
                    i12 = R.drawable.color_effect_image_nature;
                    i11 = R.string.g4u;
                    i10 = i22;
                    i13 = 25;
                } else if (iOrdinal != i17) {
                    switch (iOrdinal) {
                        case 57:
                            i22 = R.raw.lut_normal_flower_dream;
                            i11 = R.string.f_j;
                            i12 = R.drawable.master_filter_color_flowers_dream;
                            i21 = 7;
                            i13 = 8;
                            i10 = i22;
                            break;
                        case 58:
                            i23 = 44;
                            i11 = R.string.fcc;
                            i12 = R.drawable.color_effect_image_warm_blue;
                            i21 = 9;
                            i13 = i23;
                            i10 = i22;
                            break;
                        case 59:
                            i23 = 45;
                            i11 = R.string.fbd;
                            i12 = R.drawable.color_effect_image_forest_green;
                            i21 = 10;
                            i13 = i23;
                            i10 = i22;
                            break;
                        case 60:
                            i11 = R.string.fby;
                            i12 = R.drawable.color_effect_image_negative_film;
                            i13 = 10;
                            i10 = i22;
                            i21 = 11;
                            break;
                        case 61:
                            i11 = R.string.fba;
                            i12 = R.drawable.color_effect_image_distinct;
                            i13 = 9;
                            i21 = 8;
                            i10 = i22;
                            break;
                        default:
                            switch (iOrdinal) {
                                case 79:
                                    i11 = R.string.fb0;
                                    i12 = R.drawable.color_effect_image_600_f;
                                    i21 = 12;
                                    i10 = i22;
                                    i13 = 11;
                                    break;
                                case 80:
                                    i21 = 13;
                                    i11 = R.string.fb2;
                                    i12 = R.drawable.color_effect_image_bf_70;
                                    i13 = 12;
                                    i10 = i22;
                                    break;
                                case 81:
                                    i23 = 56;
                                    i11 = R.string.fc7;
                                    i12 = R.drawable.color_effect_image_r_600;
                                    i21 = 14;
                                    i13 = i23;
                                    i10 = i22;
                                    break;
                                case 82:
                                    i11 = R.string.fc6;
                                    i12 = R.drawable.color_effect_image_p_100f;
                                    i13 = 57;
                                    i10 = i22;
                                    i21 = 15;
                                    break;
                                case 83:
                                    i13 = 46;
                                    i12 = R.drawable.color_effect_image_f_50;
                                    i11 = R.string.fc8;
                                    i10 = i22;
                                    i21 = 16;
                                    break;
                                case 84:
                                    i21 = 17;
                                    i13 = 38;
                                    i12 = R.drawable.color_effect_image_c_64;
                                    i11 = R.string.fbh;
                                    i10 = i22;
                                    break;
                                case 85:
                                    i21 = 18;
                                    i12 = R.drawable.color_effect_image_v_5207;
                                    i11 = R.string.fb1;
                                    i10 = i22;
                                    i13 = 15;
                                    break;
                                case 86:
                                    i21 = 19;
                                    i12 = R.drawable.color_effect_image_h_400;
                                    i11 = R.string.fbe;
                                    i10 = i22;
                                    i13 = 16;
                                    break;
                                case 87:
                                    i21 = 20;
                                    i13 = 58;
                                    i12 = R.drawable.color_effect_image_p_160nc;
                                    i11 = R.string.fbw;
                                    i10 = i22;
                                    break;
                                case 88:
                                    i21 = 21;
                                    i13 = 59;
                                    i12 = R.drawable.color_effect_image_p_400h;
                                    i11 = R.string.fbi;
                                    i10 = i22;
                                    break;
                                case 89:
                                    i21 = 22;
                                    i19 = R.string.fc4;
                                    i20 = R.drawable.color_effect_image_c_50d;
                                    i23 = 70;
                                    i11 = i19;
                                    i12 = i20;
                                    i13 = i23;
                                    i10 = i22;
                                    break;
                                case 90:
                                    i21 = 23;
                                    i22 = R.string.fbk;
                                    i13 = 69;
                                    i12 = R.drawable.color_effect_image_g_200;
                                    i11 = R.string.fc_;
                                    i10 = i22;
                                    break;
                                default:
                                    i11 = i19;
                                    i12 = i20;
                                    i13 = i23;
                                    i10 = i22;
                                    break;
                            }
                            break;
                    }
                } else {
                    i13 = 14;
                    i12 = R.drawable.video_filter_blackgold;
                    i11 = R.string.fb3;
                    i10 = R.raw.lut_normal_blackgold;
                    i21 = 25;
                }
                if (i11 == 0 || i12 == 0) {
                    i20 = i12;
                } else {
                    arrayList.add(new P0.d("NORMAL", 10, yVar.ordinal(), i11, i12, i21, i13));
                    Log.d("FilterFactory", "LUT resourceId=" + i10, new Object[0]);
                    i20 = 0;
                    i11 = 0;
                    i13 = 0;
                }
                i18++;
                i22 = i10;
                i19 = i11;
                i23 = i13;
                i17 = 76;
            }
        } else if (Arrays.stream(c0491.T0()).anyMatch(new r(0)) || Arrays.stream(c0491.T0()).anyMatch(new s(0))) {
            x.h(yVarArr2, arrayList);
        } else if (Arrays.stream(c0491.T0()).anyMatch(new t(0))) {
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            int i27 = 1;
            for (y yVar2 : yVarArr2) {
                int iOrdinal2 = yVar2.ordinal();
                if (iOrdinal2 == 69) {
                    i26 = 11;
                    i14 = R.string.fcb;
                    i15 = R.drawable.color_effect_image_vivid;
                    i16 = 47;
                } else if (iOrdinal2 == 73) {
                    i15 = R.drawable.color_effect_image_nature;
                    i14 = R.string.g4u;
                    i26 = 10;
                    i16 = 25;
                } else if (iOrdinal2 == 76) {
                    i16 = 14;
                    i15 = R.drawable.video_filter_blackgold;
                    i14 = R.string.fb3;
                    i26 = 12;
                } else if (iOrdinal2 == 90) {
                    i16 = 69;
                    i15 = R.drawable.color_effect_image_g_200;
                    i14 = R.string.fc_;
                    i26 = 7;
                } else if (iOrdinal2 == 230) {
                    i26 = 1;
                    i16 = 73;
                    i14 = R.string.fb8;
                    i15 = R.drawable.color_effect_image_cc;
                } else if (iOrdinal2 != 231) {
                    switch (iOrdinal2) {
                        case 83:
                            i16 = 46;
                            i15 = R.drawable.color_effect_image_f_50;
                            i14 = R.string.fc8;
                            i26 = 9;
                            break;
                        case 84:
                            i16 = 38;
                            i15 = R.drawable.color_effect_image_c_64;
                            i14 = R.string.fbh;
                            i26 = 6;
                            break;
                        case 85:
                            i15 = R.drawable.color_effect_image_v_5207;
                            i14 = R.string.fb1;
                            i16 = 39;
                            i26 = 5;
                            break;
                        case 86:
                            i26 = 3;
                            i27 = 40;
                            i15 = R.drawable.color_effect_image_h_400;
                            i14 = R.string.fbe;
                            i16 = i27;
                            break;
                        case 87:
                            i26 = 4;
                            i16 = 58;
                            i15 = R.drawable.color_effect_image_p_160nc;
                            i14 = R.string.fbw;
                            break;
                        case 88:
                            i16 = 59;
                            i15 = R.drawable.color_effect_image_p_400h;
                            i14 = R.string.fbi;
                            i26 = 8;
                            break;
                        default:
                            i14 = i24;
                            i15 = i25;
                            i16 = i27;
                            break;
                    }
                } else {
                    i14 = R.string.fbx;
                    i15 = R.drawable.color_effect_image_nc;
                    i16 = 72;
                    i26 = 2;
                }
                if (i14 == 0 || i15 == 0) {
                    i24 = i14;
                    i25 = i15;
                    i27 = i16;
                } else {
                    arrayList.add(new P0.d("NORMAL", 10, yVar2.ordinal(), i14, i15, i26, i16));
                    i24 = 0;
                    i25 = 0;
                    i27 = 0;
                }
            }
        } else {
            x.k(yVarArr2, arrayList);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public int getBeautyAIDrawable() {
        return R.drawable.ic_vector_beauty_ai;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public int getBeautyNeDrawable() {
        return R.drawable.ic_effect_off;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public int getBeautyProcessRingTag() {
        return BeautyProcessRing.NONE;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public int getButtonsBg() {
        return A.a();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public CvLensAdapter getCVLensAdapter(Context context, com.android.camera.data.data.c componentData) {
        l.f(context, "context");
        l.f(componentData, "componentData");
        return new CvLensAdapter(context, componentData);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public CvLensAdapter getCinematicFlareAdapter(Context context, com.android.camera.data.data.c componentData) {
        l.f(context, "context");
        l.f(componentData, "componentData");
        return new CinematicFlareAdapter(context, componentData);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public FragmentBottomMenuBase getCvLensBottomMenu(FragmentBottomMenuBase.a itemCreator, com.android.camera.data.data.c cVar) {
        l.f(itemCreator, "itemCreator");
        C2293F c2293f = (C2293F) Z.a.i().v(C2293F.class);
        FragmentBottomMenu2 fragmentBottomMenu2 = new FragmentBottomMenu2(itemCreator);
        if (c2293f != null) {
            fragmentBottomMenu2.d = c2293f.f21761a == 64 ? v.U() ? O9.f.cv_lens_title : O9.f.beauty_lens : (!v.d0() || c2293f.b < 3) ? O9.f.beauty_lens_none : O9.f.cv_lens_title;
        }
        return fragmentBottomMenu2;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public DirectionAudioItemAdapter getDirectionAudioAdapter(Context context, int i10, List<? extends com.android.camera.data.data.d> componentData, BaseImageTextAdapter.a listener) {
        l.f(context, "context");
        l.f(componentData, "componentData");
        l.f(listener, "listener");
        return new DirectionAudioItemAdapter(context, i10, componentData, listener);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public BaseDialogFragment getLcLooksDescFragment(boolean isFilter) {
        return null;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public int getMakeupTextColorForSelection(Context context, boolean isItemSelected) {
        l.f(context, "context");
        return context.getColor(R.color.white);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public z getPanelItemStyle() {
        return new z();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public FragmentBottomMenuBase getShineBottomMenu(FragmentBottomMenuBase.a itemCreator) {
        l.f(itemCreator, "itemCreator");
        FragmentBottomMenu1 fragmentBottomMenu1 = new FragmentBottomMenu1(itemCreator);
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        if (d0Var != null) {
            fragmentBottomMenu1.Ac(d0Var.f21814m0, d0Var.A(), X3.e.class);
        }
        return fragmentBottomMenu1;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x02a3  */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList<P0.d> getVideoCustomBackFilterInfo() {
        y[] yVarArr;
        int i10;
        int i11;
        int i12;
        boolean z4;
        ArrayList<P0.d> arrayList = new ArrayList<>();
        int i13 = P0.d.f6479w;
        int i14 = R.string.fcm;
        int i15 = R.drawable.video_filter_image_none;
        P0.d dVar = new P0.d(i13, R.string.fcm, R.drawable.video_filter_image_none, 0);
        dVar.f6486h = B.d(7, 0);
        dVar.f6484f = 1;
        arrayList.add(dVar);
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int[] iArrT0 = c3593b.e.T0();
        boolean zAnyMatch = Arrays.stream(iArrT0).anyMatch(new s(1));
        C0491 c0491 = c3593b.e;
        if (zAnyMatch) {
            yVarArr = P0.a.f6402D0.b;
        } else {
            boolean z10 = c0491.U0() == 5;
            if (Arrays.stream(iArrT0).anyMatch(new t(1))) {
                yVarArr = (z10 ? P0.a.f6450u0 : P0.a.f6449u).b;
            } else if (Arrays.stream(iArrT0).anyMatch(new u(1))) {
                yVarArr = (z10 ? P0.a.f6453w0 : P0.a.f6454x).b;
            } else if (Arrays.stream(iArrT0).anyMatch(new W0.v(1))) {
                yVarArr = (z10 ? P0.a.f6399A0 : P0.a.f6411Y).b;
            } else if (Arrays.stream(iArrT0).anyMatch(new W0.d(2))) {
                yVarArr = P0.a.f6401C0.b;
            } else if (Arrays.stream(iArrT0).anyMatch(new C0992e(3))) {
                yVarArr = P0.a.f6404F0.b;
            } else if (Arrays.stream(iArrT0).anyMatch(new W0.f(2))) {
                yVarArr = P0.a.f6405G0.b;
            } else if (Arrays.stream(iArrT0).anyMatch(new W0.g(2))) {
                yVarArr = P0.a.f6406H0.b;
            } else {
                yVarArr = (z10 ? P0.a.f6457y0 : P0.a.f6409V).b;
            }
        }
        if (c0491.U0() != 6) {
            int i16 = 0;
            int i17 = 0;
            int i18 = 1;
            for (y yVar : yVarArr) {
                int iOrdinal = yVar.ordinal();
                if (iOrdinal != 190) {
                    switch (iOrdinal) {
                        case 177:
                            i14 = R.string.guz;
                            i15 = R.drawable.master_filter_fr_500_mm;
                            i17 = 141;
                            i18 = 48;
                            z4 = false;
                            i16 = 7;
                            i12 = i14;
                            i11 = i15;
                            i10 = i18;
                            break;
                        case 178:
                            i16 = 8;
                            i14 = R.string.guy;
                            i15 = R.drawable.master_filter_fe_250_mm;
                            i17 = 142;
                            i18 = 49;
                            break;
                        case 179:
                            i16 = 9;
                            i14 = R.string.gv4;
                            i15 = R.drawable.master_filter_literature_art_mm;
                            i17 = 138;
                            i18 = 21;
                            break;
                        case 180:
                            i16 = 10;
                            i14 = R.string.gv3;
                            i15 = R.drawable.master_filter_green_night_mm;
                            i17 = 137;
                            i18 = 22;
                            break;
                        case 181:
                            i16 = 11;
                            i14 = R.string.gv8;
                            i15 = R.drawable.master_filter_orange_honey_mm;
                            i17 = 139;
                            i18 = 23;
                            break;
                        case 182:
                            i16 = 12;
                            i14 = R.string.gv2;
                            i15 = R.drawable.master_filter_filene_mm;
                            i17 = 136;
                            i18 = 50;
                            break;
                        case 183:
                            i16 = 13;
                            i14 = R.string.gv9;
                            i15 = R.drawable.master_filter_romance_mm;
                            i17 = 140;
                            i18 = 24;
                            break;
                        case 184:
                            i16 = 14;
                            i14 = R.string.gux;
                            i15 = R.drawable.master_filter_classical_mm;
                            i17 = 135;
                            i18 = 51;
                            break;
                        case 185:
                            i16 = 15;
                            i14 = R.string.fc3;
                            i15 = R.drawable.master_filter_bbp_mm;
                            i17 = 121;
                            i18 = 52;
                            break;
                        case 186:
                            i16 = 16;
                            i14 = R.string.fc0;
                            i15 = R.drawable.master_filter_mistery_mm;
                            i17 = 122;
                            i18 = 53;
                            break;
                        case 187:
                            i16 = 17;
                            i14 = R.string.fc5;
                            i15 = R.drawable.video_filter_orange;
                            i17 = 111;
                            i18 = 54;
                            break;
                        default:
                            switch (iOrdinal) {
                                case 203:
                                    i17 = 129;
                                    z4 = true;
                                    i16 = 1;
                                    i12 = R.string.fbr;
                                    i11 = R.drawable.master_filter_vivid_mm;
                                    i10 = 2;
                                    break;
                                case 204:
                                    i17 = 130;
                                    z4 = true;
                                    i12 = R.string.fbp;
                                    i11 = R.drawable.master_filter_natrural_mm;
                                    i16 = 2;
                                    i10 = 3;
                                    break;
                                case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                    i17 = 131;
                                    i10 = 4;
                                    z4 = true;
                                    i12 = R.string.fbv;
                                    i11 = R.drawable.master_filter_color_monochrome_mm;
                                    i16 = 3;
                                    break;
                                case 206:
                                    i17 = 132;
                                    i16 = 4;
                                    z4 = true;
                                    i12 = R.string.fbu;
                                    i11 = R.drawable.master_filter_color_monochrome_high_contrast_mm;
                                    i10 = 5;
                                    break;
                                case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                                    i17 = 133;
                                    z4 = true;
                                    i12 = R.string.fbn;
                                    i11 = R.drawable.master_filter_color_sepia_mm;
                                    i16 = 5;
                                    i10 = 6;
                                    break;
                                case 208:
                                    i17 = 134;
                                    z4 = true;
                                    i10 = 7;
                                    i12 = R.string.fbm;
                                    i11 = R.drawable.master_filter_color_blue_mm;
                                    i16 = 6;
                                    break;
                            }
                            break;
                    }
                    if (i12 != 0 || i11 == 0) {
                        i14 = i12;
                        i15 = i11;
                        i18 = i10;
                    } else {
                        P0.d dVar2 = new P0.d(z4 ? "LEICA" : "NORMAL", 7, yVar.ordinal(), i12, i11, i16, i10);
                        dVar2.f6486h = B.d(7, i17);
                        arrayList.add(dVar2);
                        i14 = 0;
                        i15 = 0;
                        i18 = 0;
                    }
                } else {
                    i16 = 18;
                    i14 = R.string.gva;
                    i15 = R.drawable.video_filter_summer_day;
                    i17 = 102;
                    i18 = 55;
                }
                z4 = false;
                i12 = i14;
                i11 = i15;
                i10 = i18;
                if (i12 != 0) {
                    i14 = i12;
                    i15 = i11;
                    i18 = i10;
                }
            }
        } else if (Arrays.stream(c0491.T0()).anyMatch(new i(0)) || Arrays.stream(c0491.T0()).anyMatch(new j(0))) {
            x.j(1, yVarArr, arrayList);
        } else if (Arrays.stream(c0491.T0()).anyMatch(new k(0))) {
            x.m(1, yVarArr, arrayList);
        } else {
            x.l(1, yVarArr, arrayList);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public O initEffectNameItemView(View itemView) {
        l.f(itemView, "itemView");
        com.android.camera.fragment.r rVar = new com.android.camera.fragment.r();
        AdaptiveTextView adaptiveTextView = (AdaptiveTextView) itemView.findViewById(R.id.effect_item_text);
        if (adaptiveTextView != null) {
            rVar.f14548a = adaptiveTextView;
        } else {
            ViewGroup viewGroup = itemView instanceof ViewGroup ? (ViewGroup) itemView : null;
            if (viewGroup != null) {
                AdaptiveTextView adaptiveTextView2 = new AdaptiveTextView(viewGroup.getContext());
                adaptiveTextView2.setId(R.id.effect_item_text);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(adaptiveTextView2.getResources().getDimensionPixelSize(R.dimen.ddc), -2);
                layoutParams.topMargin = adaptiveTextView2.getResources().getDimensionPixelSize(R.dimen.de0);
                layoutParams.gravity = 1;
                adaptiveTextView2.setLayoutParams(layoutParams);
                adaptiveTextView2.setMaxLines(2);
                adaptiveTextView2.setTextSize(0, adaptiveTextView2.getResources().getDimensionPixelSize(R.dimen.ddm));
                adaptiveTextView2.setEllipsize(TextUtils.TruncateAt.END);
                adaptiveTextView2.setGravity(1);
                adaptiveTextView2.setTextColor(ContextCompat.getColor(adaptiveTextView2.getContext(), R.color.white));
                adaptiveTextView2.setShadowLayer(adaptiveTextView2.getResources().getFloat(R.dimen.ddx), 0.0f, 0.0f, ContextCompat.getColor(adaptiveTextView2.getContext(), R.color.alpha70_black));
                adaptiveTextView2.setFocusable(false);
                rVar.f14548a = adaptiveTextView2;
                viewGroup.addView(adaptiveTextView2);
            }
        }
        return rVar;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public void setDataView(Context context, w<?> item, int i10, MakeupSingleCheckAdapter.SingleCheckViewHolder viewHolder, boolean z4, boolean z7) {
        l.f(context, "context");
        l.f(item, "item");
        l.f(viewHolder, "viewHolder");
        Y.a aVar = Y.a.f10219f;
        boolean zH = aVar.h();
        viewHolder.mBeautyProcessRing.setColor(z4 ? zH ? R.color.top_config_color_mm_light : R.color.top_config_color_mm : zH ? R.color.alpha24_black : R.color.white_alpha_60);
        viewHolder.mText.setTextColor(aVar.f(R.color.white));
        if (z7 && z4) {
            viewHolder.mBeautyProcessRing.updateProcessColor(com.android.camera.data.data.o.x());
            ColorImageView mBase = viewHolder.mBase;
            l.e(mBase, "mBase");
            applyTintFilter(mBase);
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationPopUpNewStyleInterface
    public void setPrompterPaintDrawable(GradientDrawable mPaintDrawable, boolean changeColor) {
        l.f(mPaintDrawable, "mPaintDrawable");
        mPaintDrawable.setColor(Y.d.f10231c.a(R.color.video_prompter_adjust_bg_color, changeColor));
        mPaintDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
    }
}
