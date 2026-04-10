package ce;

import A.W;
import Xb.t;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.faceunity.toolbox.utils.FULogger;
import com.xiaomi.microfilm.vlog.vv.s;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import java.util.concurrent.ExecutorService;
import md.C2975a;
import rd.C3241a;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements Ad.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f11825a;

    public p(q qVar) {
        this.f11825a = qVar;
    }

    @Override // Ad.e
    public final void a(@NonNull String str) {
        b(str, true);
    }

    public final void b(@NonNull String str, boolean z4) {
        if (this.f11825a.f11833k) {
            if (this.f11825a.f11828f.size() != 0) {
                FragmentFu2Emoticon fragmentFu2Emoticon = this.f11825a.f11826a;
                if (fragmentFu2Emoticon.getActivity() == null) {
                    return;
                }
                fragmentFu2Emoticon.getActivity().runOnUiThread(new s(fragmentFu2Emoticon, 4));
                fragmentFu2Emoticon.Gd();
                C3241a.d.clear();
                fragmentFu2Emoticon.f19572s.clear();
                fragmentFu2Emoticon.f19573t.clear();
                fragmentFu2Emoticon.f19570q = false;
                t.b(Tc.t.f8598n);
                return;
            }
            return;
        }
        if (!z4 || TextUtils.isEmpty(str)) {
            StringBuilder sb2 = new StringBuilder("Emoticon: ");
            String[] strArr = C3241a.f27957a;
            q qVar = this.f11825a;
            Log.d("MIMOJI_EmoticonPresenterImpl", W.h(sb2, strArr[((Integer) qVar.f11828f.get(qVar.f11831i)).intValue()], "  save failed"), new Object[0]);
        } else {
            StringBuilder sb3 = new StringBuilder("Emoticon: ");
            String[] strArr2 = C3241a.f27957a;
            q qVar2 = this.f11825a;
            Log.d("MIMOJI_EmoticonPresenterImpl", W.h(sb3, strArr2[((Integer) qVar2.f11828f.get(qVar2.f11831i)).intValue()], " save success"), new Object[0]);
        }
        q qVar3 = this.f11825a;
        int i10 = qVar3.f11831i;
        qVar3.f11831i = i10 + 1;
        if (i10 < qVar3.f11828f.size() - 1) {
            q qVar4 = this.f11825a;
            m mVar = new m(qVar4, ((Integer) qVar4.f11828f.get(qVar4.f11831i)).intValue(), 0, this);
            C2975a c2975a = qVar4.b;
            if (c2975a.f24140c) {
                FULogger.d("OffLineRenderHandler", "queueEvent");
                ((ExecutorService) c2975a.f24139a.getValue()).execute(mVar);
            }
        } else {
            this.f11825a.f11828f.clear();
        }
        q qVar5 = this.f11825a;
        FragmentFu2Emoticon fragmentFu2Emoticon2 = qVar5.f11826a;
        int i11 = qVar5.f11831i;
        if (fragmentFu2Emoticon2.getActivity() == null) {
            return;
        }
        fragmentFu2Emoticon2.getActivity().runOnUiThread(new com.google.android.exoplayer2.util.a(fragmentFu2Emoticon2, i11, 1, str));
    }

    @Override // Ad.e
    @JacocoForceIgnore
    public final void onError(@Nullable String str) {
        b("", false);
    }
}
