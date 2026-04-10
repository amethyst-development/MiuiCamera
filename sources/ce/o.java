package ce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.faceunity.toolbox.utils.FULogger;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import java.util.concurrent.ExecutorService;
import md.C2975a;
import rd.C3241a;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements Ad.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f11824a;

    public o(q qVar) {
        this.f11824a = qVar;
    }

    @Override // Ad.e
    public final void a(@NonNull String str) {
        b(str, true);
    }

    public final void b(@NonNull final String str, boolean z4) {
        if (this.f11824a.f11833k) {
            return;
        }
        if (z4) {
            q qVar = this.f11824a;
            final FragmentFu2Emoticon fragmentFu2Emoticon = qVar.f11826a;
            final int i10 = qVar.f11830h;
            if (fragmentFu2Emoticon.getActivity() != null) {
                fragmentFu2Emoticon.getActivity().runOnUiThread(new Runnable() { // from class: fe.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentFu2Emoticon.Ac(fragmentFu2Emoticon, i10, str);
                    }
                });
            }
        }
        q qVar2 = this.f11824a;
        int i11 = qVar2.f11830h;
        String[] strArr = C3241a.f27957a;
        if (i11 < 11) {
            int i12 = i11 + 1;
            qVar2.f11830h = i12;
            androidx.profileinstaller.c cVar = new androidx.profileinstaller.c(qVar2, i12, 1, this);
            C2975a c2975a = qVar2.b;
            if (c2975a.f24140c) {
                FULogger.d("OffLineRenderHandler", "queueEvent");
                ((ExecutorService) c2975a.f24139a.getValue()).execute(cVar);
            }
        }
    }

    @Override // Ad.e
    @JacocoForceIgnore
    public final void onError(@Nullable String str) {
        b("", false);
    }
}
