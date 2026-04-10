package com.android.camera.module;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceCategory;
import com.android.camera.R;
import com.android.camera.fragment.settings.CameraCapturePreferenceFragment;
import com.android.camera2.compat.theme.custom.mm.top.StrikethroughDrawable;
import g0.C2619b;
import java.util.function.Consumer;
import w2.C3580a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15599a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15600c;

    public /* synthetic */ P(int i10, Object obj, Object obj2) {
        this.f15599a = i10;
        this.b = obj;
        this.f15600c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.f15600c;
        Object obj3 = this.b;
        switch (this.f15599a) {
            case 0:
                ((VideoBase) obj3).lambda$showRecordDialogOnLowBattery$18((String) obj2, (FragmentActivity) obj);
                break;
            case 1:
                ((StrikethroughDrawable) obj).drawStrikethrough((Canvas) obj3, (ColorFilter) obj2);
                break;
            case 2:
                Object objV = ((C2619b) obj3).v((Class) obj);
                if (objV instanceof com.android.camera.data.data.k) {
                    ((com.android.camera.data.data.k) objV).c((com.android.camera.data.data.t) obj2);
                }
                break;
            default:
                C3580a c3580a = (C3580a) obj;
                int i10 = CameraCapturePreferenceFragment.f14562f0;
                CameraCapturePreferenceFragment cameraCapturePreferenceFragment = (CameraCapturePreferenceFragment) obj3;
                cameraCapturePreferenceFragment.getClass();
                cameraCapturePreferenceFragment.jc((PreferenceCategory) obj2, c3580a.f29821a, c3580a.b.booleanValue(), c3580a.f29822c, c3580a.d == R.string.gg2 ? cameraCapturePreferenceFragment.getResources().getString(R.string.gg2, 20) : cameraCapturePreferenceFragment.getResources().getString(c3580a.d));
                break;
        }
    }
}
