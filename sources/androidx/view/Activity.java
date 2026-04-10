package androidx.view;

import Hg.InterfaceC0883f;
import Hg.g;
import We.s;
import af.InterfaceC1188e;
import android.view.View;
import androidx.annotation.RequiresApi;
import bf.EnumC1371a;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;

/* JADX INFO: renamed from: androidx.activity.PipHintTrackerKt, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0087@¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroid/app/Activity;", "Landroid/view/View;", al.f19795ah, "LWe/s;", "trackPipAnimationHintView", "(Landroid/app/Activity;Landroid/view/View;Laf/e;)Ljava/lang/Object;", "activity_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Activity {
    @RequiresApi(26)
    public static final Object trackPipAnimationHintView(final android.app.Activity activity, View view, InterfaceC1188e<? super s> interfaceC1188e) {
        Object objCollect = g.c(new PipHintTrackerKt$trackPipAnimationHintView$flow$1(view, null)).collect(new InterfaceC0883f() { // from class: androidx.activity.PipHintTrackerKt.trackPipAnimationHintView.2
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // Hg.InterfaceC0883f
            public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC1188e interfaceC1188e2) {
                return emit((android.graphics.Rect) obj, (InterfaceC1188e<? super s>) interfaceC1188e2);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public final Object emit(android.graphics.Rect rect, InterfaceC1188e<? super s> interfaceC1188e2) {
                Api26Impl.INSTANCE.setPipParamsSourceRectHint(activity, rect);
                return s.f9920a;
            }
        }, interfaceC1188e);
        return objCollect == EnumC1371a.f11494a ? objCollect : s.f9920a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final android.graphics.Rect trackPipAnimationHintView$positionInWindow(View view) {
        android.graphics.Rect rect = new android.graphics.Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
