package com.android.camera.fragment.top;

import A.C0628t2;
import A.C0644w3;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.log.Log;
import com.android.camera.ui.AdaptiveTextView;
import com.android.camera.ui.ColorCircleBackgroundView;
import com.android.camera.ui.SlideSwitchButton;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import f0.m0;
import j6.C2797b;
import java.util.ArrayList;
import java.util.List;
import r.C3203e;
import r2.C3211a;
import r2.g;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class ExtraAdapter extends RecyclerView.Adapter<CommonRecyclerViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14682a;
    public final List<r2.g> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FragmentTopMenu f14683c;
    public final FragmentTopMenu d;
    public final FragmentTopMenu e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f14684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f14685g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14686h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f14687i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14688j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f14689k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f14690l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SparseIntArray f14691m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final SparseBooleanArray f14692n;

    public ExtraAdapter(Context context, List list, FragmentTopMenu fragmentTopMenu, FragmentTopMenu fragmentTopMenu2, FragmentTopMenu fragmentTopMenu3, int i10) {
        new ArrayList();
        this.f14684f = new ArrayList();
        new ArrayList();
        this.f14689k = true;
        this.f14691m = new SparseIntArray();
        this.f14692n = new SparseBooleanArray();
        this.f14685g = context;
        this.b = list;
        this.f14683c = fragmentTopMenu;
        this.d = fragmentTopMenu2;
        this.e = fragmentTopMenu3;
        com.android.camera.data.data.o.r(Global.getApplication(), R.dimen.cf7, 0.38f);
        this.f14686h = i10;
        this.f14682a = context.getResources().getInteger(R.integer.e2s);
        Size menuItemSize = MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuItemSize(context);
        int height = menuItemSize.getHeight();
        this.f14687i = height;
        int width = menuItemSize.getWidth();
        this.f14688j = width;
        if (C3290b.T() || C3290b.X()) {
            this.f14682a = context.getResources().getInteger(R.integer.e2w);
            this.f14687i = (int) (height * 0.9f);
            this.f14688j = (int) (width * 0.9f);
        } else if (C3290b.Y()) {
            this.f14682a = context.getResources().getInteger(R.integer.e2u);
            this.f14687i = (int) (height * 0.8f);
            this.f14688j = (int) (width * 0.8f);
        }
    }

    public static void e(r2.g gVar, StringBuilder sb2, C3211a c3211a, Resources resources, View view) {
        int i10 = gVar.f27820c;
        if (i10 != 165) {
            if (i10 != 190) {
                if (i10 != 204) {
                    if (i10 != 237) {
                        if (i10 != 254) {
                            if (i10 != 521) {
                                if (i10 != 3392 && i10 != 173 && i10 != 174 && i10 != 187) {
                                    if (i10 != 188) {
                                        if (i10 != 193 && i10 != 194) {
                                            if (i10 != 213) {
                                                if (i10 != 214) {
                                                    switch (i10) {
                                                        case 208:
                                                            break;
                                                        case 209:
                                                            break;
                                                        case 210:
                                                            view.setContentDescription(resources.getText(c3211a.d));
                                                            break;
                                                        default:
                                                            if (c3211a.f27805g) {
                                                                sb2.append(ab.b);
                                                                sb2.append(resources.getString(R.string.et8));
                                                            } else {
                                                                sb2.append(ab.b);
                                                                sb2.append(resources.getString(R.string.eqs));
                                                            }
                                                            view.setContentDescription(sb2);
                                                            break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        view.setContentDescription(c3211a.e);
                        return;
                    }
                }
                sb2.append(ab.b);
                sb2.append(c3211a.e);
                view.setContentDescription(sb2);
                return;
            }
            if (c3211a.d == -1) {
                Log.e("ExtraAdapter", C0644w3.i("getContentDescriptionStringId() == -1, itemType = ", i10), new Object[0]);
                return;
            }
            sb2.append(ab.b);
            sb2.append(resources.getText(c3211a.d));
            view.setContentDescription(sb2);
            return;
        }
        int i11 = c3211a.d;
        if (i11 == -1) {
            Log.e("ExtraAdapter", C0644w3.i("getContentDescriptionStringId() == -1, itemType = ", i10), new Object[0]);
        } else {
            view.setContentDescription(resources.getText(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        int i11 = this.b.get(i10).f27820c;
        return (i11 == 184 || i11 == 185 || i11 == 248 || i11 == 270) ? 1 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bb  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        int i11;
        int i12;
        CommonRecyclerViewHolder commonRecyclerViewHolder = (CommonRecyclerViewHolder) viewHolder;
        final r2.g gVar = this.b.get(i10);
        g.b bVar = gVar.f27823h;
        if (bVar == null) {
            return;
        }
        C3211a c3211aUpdateResource = bVar.updateResource(com.android.camera.module.L.f15593a);
        gVar.b = i10;
        if (getItemViewType(i10) == 1) {
            Resources resources = commonRecyclerViewHolder.itemView.getResources();
            c3211aUpdateResource.f27806h = !c3211aUpdateResource.f27807i.disableUpdate();
            SlideSwitchButton slideSwitchButton = (SlideSwitchButton) commonRecyclerViewHolder.getView(R.id.top_config_ratio_cv);
            slideSwitchButton.setChangeColor(this.f14689k);
            Context context = this.f14685g;
            slideSwitchButton.i(context);
            slideSwitchButton.g(c3211aUpdateResource.f27807i, gVar.f27820c);
            slideSwitchButton.setEnabled(c3211aUpdateResource.f27806h);
            slideSwitchButton.setSlideSwitchListener(this.e);
            int i13 = this.b.get(gVar.b).f27820c;
            if (i13 == 173) {
                i12 = R.string.ghb;
                if (i12 > 0 && !C0628t2.f402f.d) {
                    slideSwitchButton.setContentDescription(resources.getString(i12));
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) slideSwitchButton.getLayoutParams();
                layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.dni);
                layoutParams.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.dnl);
                layoutParams.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.dnl);
                slideSwitchButton.setLayoutParams(layoutParams);
            } else if (i13 == 174) {
                i12 = R.string.ggr;
                if (i12 > 0) {
                    slideSwitchButton.setContentDescription(resources.getString(i12));
                }
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) slideSwitchButton.getLayoutParams();
                layoutParams2.height = context.getResources().getDimensionPixelSize(R.dimen.dni);
                layoutParams2.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.dnl);
                layoutParams2.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.dnl);
                slideSwitchButton.setLayoutParams(layoutParams2);
            } else {
                if (i13 == 184) {
                    i12 = R.string.gi0;
                } else if (i13 == 185) {
                    i12 = R.string.gaw;
                } else if (i13 == 187) {
                    i12 = R.string.gh2;
                } else if (i13 != 204) {
                    if (i13 != 208) {
                        if (i13 == 210) {
                            i12 = R.string.ga7;
                        } else if (i13 != 213) {
                            i12 = i13 != 226 ? i13 != 248 ? i13 != 3392 ? 0 : R.string.f17 : R.string.gpx : R.string.g6j;
                        }
                    }
                }
                if (i12 > 0) {
                }
                LinearLayout.LayoutParams layoutParams22 = (LinearLayout.LayoutParams) slideSwitchButton.getLayoutParams();
                layoutParams22.height = context.getResources().getDimensionPixelSize(R.dimen.dni);
                layoutParams22.leftMargin = context.getResources().getDimensionPixelSize(R.dimen.dnl);
                layoutParams22.rightMargin = context.getResources().getDimensionPixelSize(R.dimen.dnl);
                slideSwitchButton.setLayoutParams(layoutParams22);
            }
        }
        if (c3211aUpdateResource != null && c3211aUpdateResource.f27802a > 0) {
            Resources resources2 = commonRecyclerViewHolder.itemView.getResources();
            View view = commonRecyclerViewHolder.getView(R.id.extra_tootle_item_layout);
            LottieAnimationView lottieAnimationView = (LottieAnimationView) commonRecyclerViewHolder.getView(R.id.extra_tootle_item_image);
            view.setBackground(this.f14690l);
            View view2 = commonRecyclerViewHolder.getView(R.id.rl_item_top_config_description);
            AdaptiveTextView adaptiveTextView = (AdaptiveTextView) commonRecyclerViewHolder.getView(R.id.extra_tootle_item_text);
            if (C2797b.d("bo")) {
                adaptiveTextView.setLineSpacing(1.0f, 1.4f);
            }
            int i14 = c3211aUpdateResource.f27803c;
            if (i14 != -1) {
                adaptiveTextView.setCustomText(resources2.getText(i14));
            } else {
                adaptiveTextView.setCustomText(c3211aUpdateResource.f27804f);
            }
            boolean z4 = c3211aUpdateResource.f27806h;
            if (c3211aUpdateResource.f27808j || !z4) {
                commonRecyclerViewHolder.itemView.setAlpha(0.4f);
            } else {
                commonRecyclerViewHolder.itemView.setAlpha(1.0f);
            }
            ImageView imageView = (ImageView) commonRecyclerViewHolder.getView(R.id.iv_tag_config);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(adaptiveTextView.getText());
            e(gVar, sb2, c3211aUpdateResource, resources2, view);
            imageView.setVisibility(8);
            if (C0628t2.f402f.d) {
                commonRecyclerViewHolder.itemView.setImportantForAccessibility(1);
                view.setImportantForAccessibility(2);
                view2.setImportantForAccessibility(2);
                commonRecyclerViewHolder.itemView.setContentDescription(view.getContentDescription());
            } else {
                view.setEnabled(z4);
                view2.setEnabled(z4);
            }
            commonRecyclerViewHolder.itemView.setOnClickListener(this.f14683c);
            commonRecyclerViewHolder.itemView.setOnLongClickListener(this.d);
            M.i.i(commonRecyclerViewHolder.itemView);
            ColorCircleBackgroundView colorCircleBackgroundView = (ColorCircleBackgroundView) commonRecyclerViewHolder.getView(R.id.extra_tootle_item_image_bg);
            colorCircleBackgroundView.setVisibility(8);
            boolean z7 = (!c3211aUpdateResource.f27805g || colorCircleBackgroundView.b || view.getTag() == null || c3211aUpdateResource.b == 0) ? false : true;
            commonRecyclerViewHolder.itemView.setEnabled(z4);
            e0.q qVarF = Z.a.f();
            if (qVarF.B(qVarF.f21573r) != 229) {
                commonRecyclerViewHolder.itemView.setRotation(this.f14686h);
            }
            commonRecyclerViewHolder.itemView.setTag(gVar);
            view.setTag(gVar);
            view2.setTag(gVar);
            colorCircleBackgroundView.b(c3211aUpdateResource.f27805g);
            if (!c3211aUpdateResource.f27809k) {
                view2.setVisibility(8);
            }
            if (!c3211aUpdateResource.f27805g) {
                lottieAnimationView.cancelAnimation();
                lottieAnimationView.setImageResource(c3211aUpdateResource.f27802a);
                if (c3211aUpdateResource.f27806h) {
                    lottieAnimationView.setColorFilter(Y.a.e(Y.a.f10219f.f(R.color.white), false));
                    adaptiveTextView.setTextColor(Y.d.f10231c.a(R.color.top_menu_item_text_normal_cv, this.f14689k));
                } else {
                    lottieAnimationView.setColorFilter(Y.a.e(Y.a.f10219f.f(R.color.white_alpha_30), false));
                    adaptiveTextView.setTextColor(Y.d.f10231c.a(R.color.top_menu_item_text_normal_cv, this.f14689k));
                }
                Y.d.f10231c.c(imageView, R.drawable.vector_drawable_right_angle_timer_burst_cv, R.color.icon_foreground_normal_cv, true);
            } else if (!z7) {
                lottieAnimationView.cancelAnimation();
                lottieAnimationView.setImageResource(c3211aUpdateResource.f27802a);
                if (c3211aUpdateResource.f27806h) {
                    lottieAnimationView.setColorFilter(MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuItemActiveColor(this.f14689k));
                    adaptiveTextView.setTextColor(MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuItemActiveColor(this.f14689k));
                } else {
                    lottieAnimationView.setColorFilter(Y.a.e(Y.a.f10219f.f(R.color.white), false));
                    adaptiveTextView.setTextColor(Y.d.f10231c.a(R.color.top_menu_item_text_normal_cv, this.f14689k));
                }
                Y.d dVar = Y.d.f10231c;
                int iX = com.android.camera.data.data.o.x();
                dVar.getClass();
                Y.d.d(imageView, iX);
            }
            if (z7) {
                adaptiveTextView.setTextColor(MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuItemActiveColor(this.f14689k));
                lottieAnimationView.setImageDrawable(null);
                ViewGroup.LayoutParams layoutParams3 = lottieAnimationView.getLayoutParams();
                layoutParams3.width = this.f14685g.getResources().getDimensionPixelSize(R.dimen.dp0);
                lottieAnimationView.setLayoutParams(layoutParams3);
                lottieAnimationView.setAnimation(c3211aUpdateResource.b);
                lottieAnimationView.addValueCallback(new C3203e("**"), m.p.f23986y, new A.P(8));
                lottieAnimationView.setProgress(1.0f);
                lottieAnimationView.playAnimation();
                Y.d dVar2 = Y.d.f10231c;
                int iX2 = com.android.camera.data.data.o.x();
                dVar2.getClass();
                Y.d.d(imageView, iX2);
                return;
            }
            return;
        }
        if (c3211aUpdateResource == null || c3211aUpdateResource.b <= 0) {
            Log.w("ExtraAdapter", "onBindViewHolder: configItem = " + gVar.f27820c, new Object[0]);
            return;
        }
        Resources resources3 = commonRecyclerViewHolder.itemView.getResources();
        View view3 = commonRecyclerViewHolder.getView(R.id.extra_tootle_item_layout);
        final LottieAnimationView lottieAnimationView2 = (LottieAnimationView) commonRecyclerViewHolder.getView(R.id.extra_tootle_item_image);
        view3.setBackground(this.f14690l);
        View view4 = commonRecyclerViewHolder.getView(R.id.rl_item_top_config_description);
        AdaptiveTextView adaptiveTextView2 = (AdaptiveTextView) commonRecyclerViewHolder.getView(R.id.extra_tootle_item_text);
        if (C2797b.d("bo")) {
            adaptiveTextView2.setLineSpacing(1.0f, 1.4f);
        }
        int i15 = c3211aUpdateResource.f27803c;
        if (i15 != -1) {
            adaptiveTextView2.setCustomText(resources3.getText(i15));
        } else {
            adaptiveTextView2.setCustomText(c3211aUpdateResource.f27804f);
        }
        boolean z10 = c3211aUpdateResource.f27806h;
        if (c3211aUpdateResource.f27808j || !z10) {
            commonRecyclerViewHolder.itemView.setAlpha(0.4f);
        } else {
            commonRecyclerViewHolder.itemView.setAlpha(1.0f);
        }
        ImageView imageView2 = (ImageView) commonRecyclerViewHolder.getView(R.id.iv_tag_config);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(adaptiveTextView2.getText());
        e(gVar, sb3, c3211aUpdateResource, resources3, view3);
        imageView2.setVisibility(8);
        if (C0628t2.f402f.d) {
            commonRecyclerViewHolder.itemView.setImportantForAccessibility(1);
            view3.setImportantForAccessibility(2);
            view4.setImportantForAccessibility(2);
            commonRecyclerViewHolder.itemView.setContentDescription(view3.getContentDescription());
        } else {
            view3.setEnabled(z10);
            view4.setEnabled(z10);
        }
        commonRecyclerViewHolder.itemView.setOnClickListener(this.f14683c);
        commonRecyclerViewHolder.itemView.setOnLongClickListener(this.d);
        M.i.i(commonRecyclerViewHolder.itemView);
        ColorCircleBackgroundView colorCircleBackgroundView2 = (ColorCircleBackgroundView) commonRecyclerViewHolder.getView(R.id.extra_tootle_item_image_bg);
        colorCircleBackgroundView2.setVisibility(8);
        boolean z11 = (!c3211aUpdateResource.f27805g || colorCircleBackgroundView2.b || view3.getTag() == null || c3211aUpdateResource.b == 0) ? false : true;
        commonRecyclerViewHolder.itemView.setEnabled(z10);
        e0.q qVarF2 = Z.a.f();
        if (qVarF2.B(qVarF2.f21573r) != 229) {
            commonRecyclerViewHolder.itemView.setRotation(this.f14686h);
        }
        commonRecyclerViewHolder.itemView.setTag(gVar);
        view3.setTag(gVar);
        view4.setTag(gVar);
        colorCircleBackgroundView2.b(c3211aUpdateResource.f27805g);
        if (!c3211aUpdateResource.f27809k) {
            view4.setVisibility(8);
        }
        if (!c3211aUpdateResource.f27805g) {
            if (c3211aUpdateResource.f27806h) {
                Y.d dVar3 = Y.d.f10231c;
                boolean z12 = this.f14689k;
                i11 = R.color.icon_foreground_normal_cv;
                lottieAnimationView2.setColorFilter(dVar3.a(R.color.icon_foreground_normal_cv, z12));
                adaptiveTextView2.setTextColor(Y.d.f10231c.a(R.color.top_menu_item_text_normal_cv, this.f14689k));
            } else {
                lottieAnimationView2.setColorFilter(Y.d.f10231c.a(R.color.top_expend_disable_color, this.f14689k), PorterDuff.Mode.SRC_ATOP);
                adaptiveTextView2.setTextColor(Y.d.f10231c.a(R.color.top_menu_item_text_normal_cv, this.f14689k));
                i11 = R.color.icon_foreground_normal_cv;
            }
            Y.d.f10231c.c(imageView2, R.drawable.vector_drawable_right_angle_timer_burst_cv, i11, true);
        } else if (!z11) {
            lottieAnimationView2.setColorFilter(Y.d.f10231c.a(R.color.icon_foreground_normal_cv, this.f14689k));
            adaptiveTextView2.setTextColor(Y.d.f10231c.a(R.color.top_menu_item_text_normal_cv, this.f14689k));
            Y.d dVar4 = Y.d.f10231c;
            int iX3 = com.android.camera.data.data.o.x();
            dVar4.getClass();
            Y.d.d(imageView2, iX3);
        }
        if (c3211aUpdateResource.b > 0) {
            Log.d("ExtraAdapter", "updateView=" + lottieAnimationView2, new Object[0]);
            C3211a c3211aUpdateResource2 = gVar.f27823h.updateResource(com.android.camera.module.L.f15593a);
            if (c3211aUpdateResource2 == null) {
                return;
            }
            int i16 = c3211aUpdateResource2.b;
            m0 m0Var = (m0) Z.a.i().v(m0.class);
            lottieAnimationView2.addValueCallback(new C3203e("**"), m.p.f23986y, new H1.d(this, 10));
            SparseIntArray sparseIntArray = this.f14691m;
            final int i17 = gVar.f27820c;
            if (sparseIntArray.get(i17) == i16) {
                if (!lottieAnimationView2.isAnimating()) {
                    lottieAnimationView2.setProgress(1.0f);
                }
                Log.i("ExtraAdapter", "anim id same,not be updated,holder=" + lottieAnimationView2, new Object[0]);
                return;
            }
            sparseIntArray.put(i17, i16);
            boolean zI = m0Var.i(i17, i16);
            Log.i("ExtraAdapter", "enableAnim = " + zI + ab.b + gVar, new Object[0]);
            if (zI) {
                lottieAnimationView2.post(new Runnable() { // from class: com.android.camera.fragment.top.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ExtraAdapter extraAdapter = this;
                        extraAdapter.getClass();
                        LottieAnimationView lottieAnimationView3 = lottieAnimationView2;
                        if (lottieAnimationView3.isAnimating()) {
                            lottieAnimationView3.cancelAnimation();
                        }
                        r2.g gVar2 = gVar;
                        if (gVar2.f27823h.updateResource(com.android.camera.module.L.f15593a) == null) {
                            return;
                        }
                        int i18 = extraAdapter.f14691m.get(i17);
                        Log.i("ExtraAdapter", C0644w3.i("set animation is ", i18), new Object[0]);
                        lottieAnimationView3.setAnimation(i18);
                        lottieAnimationView3.addValueCallback(new C3203e("**"), m.p.f23986y, new L2.i(extraAdapter));
                        lottieAnimationView3.setProgress(0.0f);
                        lottieAnimationView3.setVisibility(0);
                        lottieAnimationView3.addAnimatorListener(new C1515b(i18, lottieAnimationView3, extraAdapter, gVar2));
                        lottieAnimationView3.playAnimation();
                    }
                });
                return;
            }
            lottieAnimationView2.setAnimation(sparseIntArray.get(i17));
            lottieAnimationView2.setProgress(1.0f);
            lottieAnimationView2.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        View viewD;
        if (i10 == 1) {
            viewD = C3290b.Z() ? androidx.appcompat.widget.a.d(viewGroup, R.layout.edp, viewGroup, false) : androidx.appcompat.widget.a.d(viewGroup, R.layout.edo, viewGroup, false);
        } else if (i10 == 2) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(MiThemeCompat.getImpl().getOperationNewTopMenu().getMenuItemLayout(), viewGroup, false);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            layoutParams.width = this.f14688j;
            layoutParams.height = this.f14687i;
            viewInflate.setLayoutParams(layoutParams);
            viewD = viewInflate;
        } else {
            viewD = null;
        }
        return new CommonRecyclerViewHolder(viewD);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow((CommonRecyclerViewHolder) viewHolder);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.K();
    }
}
