package H1;

import A.N;
import I2.InterfaceC0884a;
import N0.c;
import Xe.B;
import Xe.u;
import Xe.z;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.os.Parcelable;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.util.Supplier;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.work.impl.WorkDatabase;
import b0.F;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.TemplatePortraitStarFragment;
import com.android.camera.fragment.settings.ValueListPreferenceFragment;
import com.android.camera.fragment.settings.camcorder.SoundSettingFragment;
import com.android.camera.fragment.top.ExtraAdapter;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmLayoutTypePreference;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.video.C1562d;
import com.android.camera.preferences.ReferenceTypePreference;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.exoplayer2.video.VideoFrameReleaseHelper;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.xiaomi.continuity.netbus.DiscoveryResultData;
import com.xiaomi.milive.ui.FragmentKaleidoscope;
import com.xiaomi.milive.ui.FragmentLiveTemplate;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import com.xiaomi.mimoji.common.module.MimojiModule;
import e0.q;
import f0.l0;
import g3.InterfaceC2629e;
import g6.C2634a;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import j4.C2792a;
import j6.C2802g;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import lc.C2901c;
import miuix.visual.check.VisualCheckBox;
import miuix.visual.check.VisualCheckGroup;
import n9.C3012E;
import p2.c;
import r2.C3211a;
import r2.g;
import rb.b;
import w7.C3593b;
import xc.C3634a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements c.b, VisualCheckGroup.b, BaseImageTextAdapter.a, FlowableOnSubscribe, Supplier, SupportSQLiteOpenHelper.Factory, z.e, VideoFrameReleaseHelper.DisplayHelper.Listener, Continuation, c.a, SingleOnSubscribe, C2901c.b, g.b, InterfaceC2629e, C1562d.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3260a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f3260a = i10;
        this.b = obj;
    }

    @Override // g3.InterfaceC2629e
    public void W3(boolean z4) {
        int i10 = ValueListPreferenceFragment.f14584d0;
        ValueListPreferenceFragment valueListPreferenceFragment = (ValueListPreferenceFragment) this.b;
        if (z4) {
            valueListPreferenceFragment.getClass();
        } else {
            valueListPreferenceFragment.getActivity().finish();
        }
    }

    @Override // p2.c.b
    public void a(View view) {
        h hVar = (h) this.b;
        hVar.getClass();
        ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = 8388691;
        v.c();
        ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
        StrokeAdaptiveTextView strokeAdaptiveTextView = (StrokeAdaptiveTextView) view.findViewById(R.id.tip_text);
        C2634a.i(strokeAdaptiveTextView, null, 700);
        strokeAdaptiveTextView.setEnableStroke(!Y.a.f10219f.b);
        MiThemeCompat.getImpl().getOperationNewTopMenu().updateCustomViewEntranceItemCvlensFour(view, imageView, strokeAdaptiveTextView, hVar.f11609a, true);
        p2.c cVar = (p2.c) view.getTag();
        if (cVar != null) {
            cVar.f27385m = v.D();
            A.e(view);
        }
        M.i.i(view);
    }

    @Override // com.android.camera.module.video.C1562d.a
    public void b() {
        int i10 = SoundSettingFragment.f14588g0;
        if (((SoundSettingFragment) this.b).f14557w == null) {
            return;
        }
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (D.a.b() || C2792a.e()) {
            C2792a.g();
            com.android.camera.data.data.j.B(iB);
        }
    }

    @Override // miuix.visual.check.VisualCheckGroup.b
    public void c(VisualCheckGroup visualCheckGroup, int i10) {
        C3634a c3634a;
        switch (this.f3260a) {
            case 1:
                WmLayoutTypePreference wmLayoutTypePreference = (WmLayoutTypePreference) this.b;
                Set<Map.Entry<Integer, VisualCheckBox>> setEntrySet = wmLayoutTypePreference.f15238c.entrySet();
                kotlin.jvm.internal.l.e(setEntrySet, "<get-entries>(...)");
                Iterator it = u.x0(u.s0(setEntrySet)).iterator();
                while (true) {
                    B b = (B) it;
                    if (!b.f10149a.hasNext()) {
                        break;
                    } else {
                        z zVar = (z) b.next();
                        T t10 = zVar.b;
                        kotlin.jvm.internal.l.e(t10, "component2(...)");
                        Map.Entry entry = (Map.Entry) t10;
                        int id2 = ((VisualCheckBox) entry.getValue()).getId();
                        LinkedHashMap<Integer, VisualCheckBox> linkedHashMap = wmLayoutTypePreference.f15238c;
                        int i11 = zVar.f10171a;
                        if (id2 == i10) {
                            ((VisualCheckBox) entry.getValue()).setChecked(true);
                            Object value = entry.getValue();
                            kotlin.jvm.internal.l.e(value, "<get-value>(...)");
                            wmLayoutTypePreference.h((VisualCheckBox) value, linkedHashMap.size(), i11, true);
                            Object value2 = entry.getValue();
                            kotlin.jvm.internal.l.e(value2, "<get-value>(...)");
                            wmLayoutTypePreference.i((VisualCheckBox) value2, true);
                            wmLayoutTypePreference.f15242i = wmLayoutTypePreference.e.get(i11);
                            if (wmLayoutTypePreference.f15243j == null) {
                                com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                                if (bVarA != null) {
                                    bVarA.O(wmLayoutTypePreference.f15242i);
                                }
                            } else {
                                com.xiaomi.cam.watermark.b bVarA2 = C3012E.f26691a.a();
                                if (bVarA2 != null) {
                                    bVarA2.O(wmLayoutTypePreference.f15242i + "_" + wmLayoutTypePreference.f15243j);
                                }
                            }
                            com.xiaomi.cam.watermark.b bVarA3 = C3012E.f26691a.a();
                            if (bVarA3 != null && (c3634a = bVarA3.l().f28812c) != null) {
                                G4.a.h("layout_" + wmLayoutTypePreference.f15242i, c3634a.a());
                            }
                            Log.d("WmLayoutTypePreference", N.g("checkVerticalGroup->verticalType:", wmLayoutTypePreference.f15242i, ",horizontalType:", wmLayoutTypePreference.f15243j), new Object[0]);
                            InterfaceC0884a interfaceC0884a = wmLayoutTypePreference.f15244k;
                            if (interfaceC0884a != null) {
                                interfaceC0884a.T4(true);
                            }
                        } else {
                            ((VisualCheckBox) entry.getValue()).setChecked(false);
                            Object value3 = entry.getValue();
                            kotlin.jvm.internal.l.e(value3, "<get-value>(...)");
                            wmLayoutTypePreference.h((VisualCheckBox) value3, linkedHashMap.size(), i11, false);
                            Object value4 = entry.getValue();
                            kotlin.jvm.internal.l.e(value4, "<get-value>(...)");
                            wmLayoutTypePreference.i((VisualCheckBox) value4, false);
                        }
                    }
                }
                break;
            default:
                ReferenceTypePreference referenceTypePreference = (ReferenceTypePreference) this.b;
                referenceTypePreference.f15854f.setTextColor(referenceTypePreference.getContext().getColor(R.color.more_mode_type_setting_text_color_normal));
                referenceTypePreference.d.setTextColor(referenceTypePreference.getContext().getColor(R.color.more_mode_type_setting_text_color_normal));
                referenceTypePreference.e.setTextColor(referenceTypePreference.getContext().getColor(R.color.more_mode_type_setting_text_color_normal));
                if (i10 == R.id.preference_reference_nine_grid_check_box) {
                    referenceTypePreference.d.setTextColor(referenceTypePreference.getContext().getColor(R.color.more_mode_type_setting_text_color_checked));
                    o.A0("jiugongge");
                    o.y0(true);
                    LogU.i("ReferenceTypePreference", "click nine_grid");
                } else if (i10 == R.id.preference_reference_golden_section_check_box) {
                    referenceTypePreference.e.setTextColor(referenceTypePreference.getContext().getColor(R.color.more_mode_type_setting_text_color_checked));
                    o.A0("golden_section");
                    o.y0(true);
                    LogU.i("ReferenceTypePreference", "click golden_section");
                } else {
                    referenceTypePreference.f15854f.setTextColor(referenceTypePreference.getContext().getColor(R.color.more_mode_type_setting_text_color_checked));
                    o.A0("off");
                    o.y0(false);
                    LogU.i("ReferenceTypePreference", "click off");
                }
                G4.a.b(o.n(), "reference_line");
                break;
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Factory
    public SupportSQLiteOpenHelper create(SupportSQLiteOpenHelper.Configuration configuration) {
        return WorkDatabase.Companion.create$lambda$0((Context) this.b, configuration);
    }

    @Override // z.e
    public Object d(z.b bVar) {
        ((ExtraAdapter) this.b).getClass();
        return Y.a.e(Y.a.f10219f.f(R.color.white), false);
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public void d1(int i10, boolean z4, View view) {
        switch (this.f3260a) {
            case 3:
                FragmentKaleidoscope.Cf((FragmentKaleidoscope) this.b, i10);
                break;
            case 4:
                ((FragmentLiveTemplate) this.b).Zh(i10);
                break;
            case 5:
                FragmentMimojiBottomList.yh((FragmentMimojiBottomList) this.b, i10);
                break;
            default:
                TemplatePortraitStarFragment templatePortraitStarFragment = (TemplatePortraitStarFragment) this.b;
                templatePortraitStarFragment.f13586x = templatePortraitStarFragment.f13582s.get(i10).f12825c;
                X3.e eVarA = X3.e.a();
                if (eVarA != null) {
                    eVarA.D8();
                }
                break;
        }
    }

    @Override // lc.C2901c.b
    public void e(Parcelable parcelable) {
        ((b.e) this.b).onSuccess((DiscoveryResultData) parcelable);
    }

    @Override // androidx.core.util.Supplier
    public Object get() {
        return Integer.valueOf(((ViewConfiguration) this.b).getScaledMinimumFlingVelocity());
    }

    @Override // N0.c.a
    public boolean n(MotionEvent motionEvent) {
        return MimojiModule.lambda$addViewForGestureRecognize$3((Tc.v) this.b, motionEvent);
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.exoplayer2.video.VideoFrameReleaseHelper.a(com.google.android.exoplayer2.video.VideoFrameReleaseHelper, android.view.Display):void */
    @Override // com.google.android.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper.Listener
    public void onDefaultDisplayChanged(Display display) {
        ((VideoFrameReleaseHelper) this.b).updateDefaultDisplayRefreshRateParams(display);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // io.reactivex.FlowableOnSubscribe
    public void subscribe(FlowableEmitter it) {
        Va.b bVar = (Va.b) this.b;
        kotlin.jvm.internal.l.f(it, "it");
        bVar.f9029j = it.serialize();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return CrashlyticsWorker.lambda$submit$1((Runnable) this.b, task);
    }

    @Override // r2.g.b
    public C3211a updateResource(int i10) {
        switch (this.f3260a) {
            case 16:
                F f10 = (F) this.b;
                boolean zIsSwitchOn = f10.isSwitchOn(i10);
                int selectedTopMenuDrawable = f10.getSelectedTopMenuDrawable(i10);
                int iN = f10.n(i10);
                int iH0 = c4.i.f11670a.h0(f10.getComponentValue(i10));
                C3211a c3211a = new C3211a();
                c3211a.f27802a = selectedTopMenuDrawable;
                c3211a.b = iH0;
                c3211a.f27803c = R.string.fd5;
                c3211a.f27804f = null;
                c3211a.f27805g = zIsSwitchOn;
                c3211a.f27806h = true;
                c3211a.f27807i = null;
                c3211a.d = iN;
                c3211a.e = null;
                c3211a.f27808j = false;
                c3211a.f27809k = true;
                return c3211a;
            default:
                l0 l0Var = (l0) this.b;
                boolean zIsSwitchOn2 = l0Var.isSwitchOn(i10);
                int selectedTopMenuDrawable2 = zIsSwitchOn2 ? l0Var.getSelectedTopMenuDrawable(i10) : c4.i.f11670a.T("-1");
                C3211a c3211a2 = new C3211a();
                c3211a2.f27802a = selectedTopMenuDrawable2;
                c3211a2.b = 0;
                c3211a2.f27803c = R.string.fdj;
                c3211a2.f27804f = null;
                c3211a2.f27805g = zIsSwitchOn2;
                c3211a2.f27806h = true;
                c3211a2.f27807i = null;
                c3211a2.d = -1;
                c3211a2.e = null;
                c3211a2.f27808j = false;
                c3211a2.f27809k = true;
                return c3211a2;
        }
    }

    @Override // io.reactivex.SingleOnSubscribe
    public void subscribe(SingleEmitter emitter) {
        kotlin.jvm.internal.l.f(emitter, "emitter");
        C2802g.f23016a.getClass();
        KeyguardManager keyguardManager = (KeyguardManager) C2802g.d.a(C2802g.b[1]);
        if (keyguardManager != null) {
            keyguardManager.requestDismissKeyguard((Activity) this.b, new C2802g.a(emitter));
        } else {
            emitter.onError(new IllegalStateException("keyguardManager is null!"));
        }
    }
}
