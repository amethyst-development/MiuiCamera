package com.android.camera.fragment.dialog;

import A3.C0742y;
import S3.f;
import S3.g;
import V3.InterfaceC1065d0;
import V3.Y;
import V3.h1;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import io.reactivex.Completable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ZoomFingerNewbieDialogFragment extends BaseFragment implements Y, View.OnClickListener, h1 {
    @Override // V3.h1
    public final void Ve() {
        onBackEvent(5);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 3537;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eae;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "ZoomFingerNewbieDialogFragment";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        ((TextView) view.findViewById(R.id.finger_zoom_hint_text)).getPaint().setFakeBoldText(true);
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (i10 == 4) {
            return false;
        }
        InterfaceC1065d0.impl().ifPresent(new C0742y(28));
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        onBackEvent(5);
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 8) {
            return;
        }
        onBackEvent(5);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        registerBackStack(this);
        ((g) fVar).a(h1.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
        ((g) fVar).b(h1.class, this);
    }
}
