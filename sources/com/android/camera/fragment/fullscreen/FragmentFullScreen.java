package com.android.camera.fragment.fullscreen;

import O.a;
import O.b;
import O1.w;
import S3.f;
import S3.g;
import V3.V;
import V3.Y;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import io.reactivex.Completable;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFullScreen extends BaseFragment implements V, Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f14274a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14275c;

    @Override // V3.V
    public final void Y7(int i10) {
        View view = this.f14274a;
        if (view == null) {
            Log.w(this.TAG, "setScreenLightColor: get NP", new Object[0]);
        } else {
            view.setBackgroundColor(i10);
        }
    }

    @Override // V3.V
    public final void a9() {
        View view = this.b;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        Log.d(this.TAG, "hideScreenLight", new Object[0]);
        this.b.setVisibility(8);
        this.f14274a.setOnClickListener(null);
        b bVar = new b(this.f14274a);
        bVar.f5916c = 200;
        Completable.create(bVar).subscribe(new C3.Y(this, 1));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4086;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eav;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentFullScreen";
    }

    @Override // V3.V
    public final boolean hg() {
        if (this.b.getVisibility() == 0) {
            return false;
        }
        if (!isResumed()) {
            Log.w(this.TAG, "showScreenLight, fragment is not resumed", new Object[0]);
            return false;
        }
        Log.d(this.TAG, "showScreenLight", new Object[0]);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.H();
        this.f14274a.setOnClickListener(new w(0));
        this.b.setVisibility(0);
        a aVar = new a(this.f14274a);
        aVar.f5916c = 100;
        Completable.create(aVar).subscribe();
        return true;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14274a = view.findViewById(R.id.screen_light_root_view);
        this.b = view.findViewById(R.id.screen_light_indicator);
        provideAnimateElement(this.mCurrentMode, null, 2);
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        a9();
        if (this.f14275c) {
            this.f14275c = false;
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.H();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((g) fVar).a(V.class, this);
        registerBackStack(this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(V.class, this);
        unRegisterBackStack(this);
    }
}
