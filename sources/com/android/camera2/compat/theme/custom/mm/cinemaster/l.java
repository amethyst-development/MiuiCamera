package com.android.camera2.compat.theme.custom.mm.cinemaster;

import A.W3;
import V3.c1;
import V3.j1;
import android.net.Uri;
import android.view.View;
import androidx.preference.PreferenceCategory;
import b0.C1329w;
import b0.U;
import com.android.camera.R;
import com.android.camera.fragment.settings.capture.SmartGuideFragment;
import com.android.camera.log.LogC;
import com.android.camera2.compat.theme.custom.mm.top.MainTopBar;
import f0.l0;
import java.util.function.Consumer;
import l4.x;
import w2.C3580a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17287a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17288c;

    public /* synthetic */ l(int i10, Object obj, Object obj2) {
        this.f17287a = i10;
        this.b = obj;
        this.f17288c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.f17288c;
        Object obj3 = this.b;
        switch (this.f17287a) {
            case 0:
                ((FragmentCinemasterProcess) obj3).lambda$handleEndpointLost$22((I0.c) obj2, (CinemasterClient) obj);
                break;
            case 1:
                MainTopBar.lambda$onCvClick$18((C1329w) obj3, (String) obj2, (c1) obj);
                break;
            case 2:
                ((MainTopBar) obj3).lambda$updateTimer$64((String) obj2, (l0) obj);
                break;
            case 3:
                W3 w32 = (W3) obj;
                x xVar = (x) obj3;
                if (w32 == null) {
                    xVar.getClass();
                    break;
                } else {
                    LogC.v("SimpleFileSaveRequest", "previewThumbnailHash: " + xVar.f23487y + ", current thumbnail hash: " + w32.hashCode(), new Object[0]);
                    Uri uri = (Uri) obj2;
                    if (xVar.f23487y <= 0 || w32.hashCode() == xVar.f23487y) {
                        w32.q(uri);
                    }
                    if (uri != null && uri.equals(w32.f187a)) {
                        w32.o(xVar.e == null ? -1L : r8.length);
                        break;
                    }
                }
                break;
            case 4:
                j1 j1Var = (j1) obj;
                U u10 = (U) obj3;
                if (u10 != null && u10.f()) {
                    j1Var.xa(u10, (View) obj2, 210);
                    break;
                }
                break;
            default:
                C3580a c3580a = (C3580a) obj;
                int i10 = SmartGuideFragment.f14596b0;
                SmartGuideFragment smartGuideFragment = (SmartGuideFragment) obj3;
                smartGuideFragment.getClass();
                smartGuideFragment.jc((PreferenceCategory) obj2, c3580a.f29821a, c3580a.b.booleanValue(), c3580a.f29822c, c3580a.d == R.string.gg2 ? smartGuideFragment.getResources().getString(R.string.gg2, 20) : smartGuideFragment.getResources().getString(c3580a.d));
                break;
        }
    }
}
