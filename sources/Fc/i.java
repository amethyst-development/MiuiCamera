package Fc;

import android.content.DialogInterface;
import com.xiaomi.microfilm.milive.FragmentLiveReview;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentLiveReview f2854a;

    public i(FragmentLiveReview fragmentLiveReview) {
        this.f2854a = fragmentLiveReview;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f2854a.f18766W = null;
    }
}
