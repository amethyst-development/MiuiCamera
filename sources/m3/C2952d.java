package m3;

import androidx.fragment.app.FragmentActivity;
import com.android.camera.litegallery.FragmentGallery2;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: m3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2952d extends kotlin.jvm.internal.k implements InterfaceC2906a<We.s> {
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final We.s invoke() {
        FragmentGallery2 fragmentGallery2 = (FragmentGallery2) this.receiver;
        FragmentActivity activity = fragmentGallery2.getActivity();
        if (activity != null) {
            Xb.u.c(activity.getSupportFragmentManager(), fragmentGallery2.getFragmentTag());
        }
        return We.s.f9920a;
    }
}
