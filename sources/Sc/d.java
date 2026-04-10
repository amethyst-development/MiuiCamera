package Sc;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoIgnore;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.milive.ui.FragmentLiveMasterProcess;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends ClickableSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentLiveMasterProcess f8406a;

    public d(FragmentLiveMasterProcess fragmentLiveMasterProcess) {
        this.f8406a = fragmentLiveMasterProcess;
    }

    @Override // android.text.style.ClickableSpan
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final void onClick(@NonNull View view) {
        Z.a.f().Z(false);
        FragmentLiveMasterProcess fragmentLiveMasterProcess = this.f8406a;
        fragmentLiveMasterProcess.getClass();
        Single.just(0).observeOn(Schedulers.io()).map(new a()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Lc.a(fragmentLiveMasterProcess, 2));
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    @JacocoIgnore(ignore = false, key = "isSupportMakeups2", type = 2)
    public final void updateDrawState(@NonNull TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(false);
    }
}
