package E2;

import android.view.View;
import androidx.annotation.NonNull;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentVideoPrompter f2113a;

    public h(FragmentVideoPrompter fragmentVideoPrompter) {
        this.f2113a = fragmentVideoPrompter;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NonNull View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(this.f2113a.f15007h);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NonNull View view) {
        view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f2113a.f15007h);
    }
}
