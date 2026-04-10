package V1;

import A.C0628t2;
import A.C0635v;
import S3.g;
import V3.Q0;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import b0.C1289b0;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.mlkit.common.MlKitException;
import com.xiaomi.onetrack.util.ab;
import f0.C2311m;
import g0.C2618a;
import io.reactivex.Completable;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f8909a;
    public final LottieAnimationView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8910c = false;
    public int d = 192;
    public int e = 192;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8911f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f8912g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8914i;

    public D(Context context, ViewGroup viewGroup, LottieAnimationView lottieAnimationView) {
        this.f8912g = context;
        this.f8909a = viewGroup;
        this.b = lottieAnimationView;
        this.f8911f = com.android.camera.data.data.o.r(context, R.dimen.dkd, 0.35f);
    }

    public static void e(int i10, View view) {
        if (i10 == 1) {
            ViewCompat.animate(view).rotationBy(-180.0f).setDuration(300L).start();
        } else {
            ViewCompat.animate(view).rotationBy(180.0f).setDuration(300L).start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x041f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(List<Completable> list, boolean z4, int i10, boolean z7, View.OnClickListener onClickListener) {
        boolean z10;
        String string;
        boolean z11;
        View view;
        String string2;
        String string3;
        Object tag = this.f8909a.getTag(R.id.picker_type);
        if (tag != null && ((Integer) tag).intValue() == i10 && !z7) {
            if (!C0628t2.f402f.d && i10 != 204) {
                Log.d("Pickers", "loadByType: type not changed, return", new Object[0]);
                return;
            } else {
                list = null;
                z4 = false;
            }
        }
        this.f8909a.setOnClickListener(onClickListener);
        boolean zH = Y.a.f10219f.h();
        boolean z12 = this.f8909a.getBackground() != null;
        if (i10 != 209) {
            switch (i10) {
                case 192:
                case 193:
                case 194:
                case 195:
                case 197:
                case 200:
                case 202:
                case 203:
                case 204:
                case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                case 206:
                    z10 = false;
                    break;
                case 196:
                case 198:
                case 199:
                case 201:
                default:
                    z10 = true;
                    break;
            }
        }
        this.f8913h = MiThemeCompat.getImpl().getOperationBottom().pickerNeedBackGround(i10, z10);
        if (i10 != 209) {
            if (i10 != 3093) {
                switch (i10) {
                    case 192:
                        this.f8909a.setOnClickListener(null);
                        string = null;
                        z11 = false;
                        break;
                    case 193:
                        if (!C0628t2.f402f.d && this.f8909a.getId() != R.id.work_space_layout) {
                            this.f8909a.setOnClickListener(null);
                        }
                        this.b.clearColorFilter();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(this.b.getContext().getString(R.string.eqe));
                        sb2.append(ab.b);
                        sb2.append(this.b.getContext().getString(Z.a.f().I() ? R.string.g5d : R.string.g5c));
                        string2 = sb2.toString();
                        this.b.setImageDrawable(this.f8912g.getDrawable(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(R.drawable.ic_vector_picker_cv)));
                        if (zH) {
                            this.b.setColorFilter(Y.a.c(Y.d.f10231c.a(R.color.vector_picker_cv, true), true));
                        }
                        string = string2;
                        break;
                    case 194:
                        if (tag != null && ((Integer) tag).intValue() == 195) {
                            list = null;
                            z4 = false;
                        }
                        string3 = this.b.getContext().getString(R.string.eqh);
                        this.b.setScale(0.43f);
                        this.b.setAnimation(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(zH ? R.raw.switch_record_capture_cv_light : R.raw.switch_record_capture_cv));
                        this.b.setProgress(1.0f);
                        z11 = true;
                        string = string3;
                        break;
                    case 195:
                        if (tag != null && ((Integer) tag).intValue() == 194) {
                            list = null;
                            z4 = false;
                        }
                        string3 = this.b.getContext().getString(R.string.eqi);
                        this.b.setScale(0.43f);
                        this.b.setAnimation(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(zH ? R.raw.switch_capture_record_cv_light : R.raw.switch_capture_record_cv));
                        this.b.setProgress(1.0f);
                        z11 = true;
                        string = string3;
                        break;
                    case 196:
                        string = this.b.getContext().getString(R.string.erf);
                        this.b.setScale(this.f8911f);
                        if (this.f8910c) {
                            this.b.setAnimation(R.raw.dual_video_win_switch_b_cv);
                        } else {
                            this.b.setAnimation(R.raw.dual_video_win_switch_a_cv);
                        }
                        this.b.setProgress(1.0f);
                        break;
                    case 197:
                        this.b.clearColorFilter();
                        string2 = this.b.getContext().getString(R.string.fr8);
                        this.b.setImageResource(R.drawable.live_draft_icon);
                        if (zH) {
                            this.b.setColorFilter(Y.d.f10231c.a(R.color.vector_picker_cv, true));
                        }
                        string = string2;
                        break;
                    case 198:
                        this.b.clearColorFilter();
                        string3 = this.b.getContext().getString(R.string.eu5);
                        this.b.setScale(0.43f);
                        this.b.setAnimation(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(zH ? R.raw.recording_snap_light : R.raw.recording_snap));
                        this.b.setProgress(1.0f);
                        z11 = true;
                        string = string3;
                        break;
                    case 199:
                        this.b.clearColorFilter();
                        string2 = this.b.getContext().getString(R.string.esl);
                        this.b.setImageResource(R.drawable.ic_vector_reverse_cv);
                        if (zH) {
                            this.b.setColorFilter(Y.d.f10231c.a(R.color.vector_picker_cv, true));
                        }
                        string = string2;
                        break;
                    case 200:
                        this.b.clearColorFilter();
                        string = this.b.getContext().getString(R.string.eyx);
                        this.b.setImageResource(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(R.drawable.ic_vector_id_card_mode_cv));
                        break;
                    default:
                        switch (i10) {
                            case 202:
                                this.b.clearColorFilter();
                                string = this.b.getContext().getString(R.string.fhj);
                                this.b.setImageResource(R.drawable.ic_video_cast_bottom_mm);
                                f(((Boolean) g.a.f8386a.d(Q0.class).map(new C0635v(9)).orElse(Boolean.FALSE)).booleanValue());
                                break;
                            case 203:
                                this.b.clearColorFilter();
                                this.b.setScale(this.f8911f);
                                string = this.b.getContext().getString(R.string.fl4);
                                this.b.setImageResource(R.drawable.ic_config_flat_selfie_exit);
                                break;
                            case 204:
                                boolean z13 = ((C2311m) Z.a.i().v(C2311m.class)).isSwitchOn(225) || ((C1289b0) Z.a.a().v(C1289b0.class)).isSwitchOn(225);
                                string2 = this.b.getContext().getString(z13 ? R.string.gec : R.string.gee);
                                f(!z13);
                                this.b.setImageResource(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(z13 ? R.drawable.ic_vector_street_af : R.drawable.ic_vector_street_mf));
                                string = string2;
                                break;
                            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                                this.b.clearColorFilter();
                                string = this.b.getContext().getString(R.string.gy_);
                                this.b.setImageResource(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(R.drawable.ic_vector_street_workspace));
                                f(((C2618a) Z.a.j().v(C2618a.class)).b);
                                break;
                            case 206:
                                this.b.clearColorFilter();
                                this.b.setScale(this.f8911f);
                                string2 = this.b.getContext().getString(R.string.fl7);
                                this.b.setImageResource(R.drawable.ic_vector_enter_flat_selfie);
                                if (zH) {
                                    this.b.setColorFilter(Y.a.c(Y.d.f10231c.a(R.color.vector_picker_cv, true), true));
                                }
                                string = string2;
                                break;
                            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                                this.b.clearColorFilter();
                                d(false);
                                string = this.b.getResources().getString(R.string.eu9);
                                break;
                        }
                        break;
                }
                this.d = i10;
                this.f8909a.setTag(R.id.picker_type, Integer.valueOf(i10));
                boolean z14 = tag != null && ((Integer) tag).intValue() == 201;
                boolean z15 = (tag == null || ((Integer) tag).intValue() != i10) ? z4 : false;
                view = this.b;
                if (!this.f8913h) {
                    this.f8909a.setBackground(null);
                }
                if (i10 == 192 || ((tag != null && ((Integer) tag).intValue() == 192) || z12 != this.f8913h)) {
                    view = this.f8909a;
                }
                if (!z11) {
                    float f10 = z14 ? 0.5f : 1.0f;
                    if (list != null) {
                        O.b bVar = new O.b(view);
                        bVar.f5914h = f10;
                        list.add(Completable.create(bVar));
                        return;
                    } else {
                        if (!z15) {
                            O.b.e(view);
                            return;
                        }
                        O.b bVar2 = new O.b(view);
                        bVar2.f5914h = f10;
                        Completable.create(bVar2).subscribe();
                        return;
                    }
                }
                float f11 = z14 ? 0.5f : 0.0f;
                if (view == this.b) {
                    O.a.d(this.f8909a);
                }
                this.b.setContentDescription(string);
                if (list != null) {
                    O.a aVar = new O.a(view);
                    aVar.f5913i = f11;
                    aVar.b = 150;
                    aVar.f5916c = 150;
                    list.add(Completable.create(aVar));
                    return;
                }
                if (!z15) {
                    O.a.d(view);
                    return;
                }
                O.a aVar2 = new O.a(view);
                aVar2.f5913i = f11;
                aVar2.b = 150;
                aVar2.f5916c = 150;
                Completable.create(aVar2).subscribe();
                return;
            }
            this.b.clearColorFilter();
            this.b.setScale(this.f8911f);
            string = this.b.getContext().getString(R.string.fqr);
            this.b.setImageResource(R.drawable.live_record_finish_icon);
            z11 = true;
            this.d = i10;
            this.f8909a.setTag(R.id.picker_type, Integer.valueOf(i10));
            if (tag != null) {
            }
            if (tag == null) {
            }
            view = this.b;
            if (!this.f8913h) {
            }
            if (i10 == 192) {
                view = this.f8909a;
            }
            if (!z11) {
            }
        } else {
            this.b.clearColorFilter();
            this.b.setImageResource(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(R.drawable.ic_vector_street_equip_mode));
        }
        string = null;
        z11 = true;
        this.d = i10;
        this.f8909a.setTag(R.id.picker_type, Integer.valueOf(i10));
        if (tag != null) {
        }
        if (tag == null) {
        }
        view = this.b;
        if (!this.f8913h) {
        }
        if (i10 == 192) {
        }
        if (!z11) {
        }
    }

    public final void b() {
        this.b.playAnimation();
    }

    public final void c(View view) {
        int iM;
        Property property;
        if (this.f8914i) {
            Context context = view.getContext();
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bed);
            if (C3290b.U()) {
                iM = androidx.appcompat.widget.a.c(R.dimen.bef, context, dimensionPixelSize);
                property = View.TRANSLATION_Y;
            } else if (C3290b.P()) {
                iM = context.getResources().getDimensionPixelSize(R.dimen.c1k);
                property = View.TRANSLATION_X;
            } else {
                iM = r5.c.m(context, dimensionPixelSize) - r5.c.n(context, dimensionPixelSize);
                property = View.TRANSLATION_X;
            }
            int i10 = this.d;
            ObjectAnimator duration = ((i10 == 194 || i10 == 193) && this.e != 192) ? ObjectAnimator.ofFloat(view, (Property<View, Float>) property, iM, 0.0f).setDuration(300L) : (i10 == 193 && this.e == 192) ? ObjectAnimator.ofFloat(view, (Property<View, Float>) property, 0.0f, iM).setDuration(300L) : ObjectAnimator.ofFloat(view, (Property<View, Float>) property, -iM, 0.0f).setDuration(300L);
            duration.setInterpolator(new Ui.g());
            duration.start();
        }
    }

    public final void d(boolean z4) {
        LottieAnimationView lottieAnimationView = this.b;
        lottieAnimationView.setScale(0.43f);
        lottieAnimationView.setAnimation(MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(Y.a.f10219f.l() ? z4 ? R.raw.switch_pause_play_cv_light : R.raw.switch_play_pause_cv_light : z4 ? R.raw.switch_pause_play_cv : R.raw.switch_play_pause_cv));
        lottieAnimationView.setProgress(1.0f);
        if (z4) {
            lottieAnimationView.setContentDescription(lottieAnimationView.getResources().getString(R.string.eua));
        } else {
            lottieAnimationView.setContentDescription(lottieAnimationView.getResources().getString(R.string.eu9));
        }
    }

    public final void f(boolean z4) {
        this.b.setColorFilter(Y.a.c(z4 ? com.android.camera.data.data.o.x() : Y.d.f10231c.a(R.color.top_config_color_mm, Y.a.f10219f.h()), true));
    }

    public final void g(View.OnClickListener onClickListener) {
        a(null, false, this.d, false, onClickListener);
        M.i.j(0.98f, this.f8909a);
    }
}
