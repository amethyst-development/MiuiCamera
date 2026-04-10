package a8;

import We.n;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.ArrayMap;
import android.view.View;
import androidx.annotation.RestrictTo;
import androidx.fragment.app.Fragment;
import com.miui.camerainfra.dynamicstring.core.SupportRequestFragment;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayMap<View, Fragment> f10783a;
    public final ArrayMap<Integer, SupportRequestFragment> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f10784c;

    public static final class a {
    }

    public g() {
        n nVar = Z7.a.f10491a;
        this.f10783a = new ArrayMap<>();
        this.b = new ArrayMap<>();
        this.f10784c = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: a8.f
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message msg) {
                g this$0 = this.f10782a;
                l.f(this$0, "this$0");
                l.f(msg, "msg");
                if (msg.what != 1) {
                    return false;
                }
                H.b(this$0.b).remove(msg.obj);
                return true;
            }
        });
    }

    public static void a(List list, ArrayMap arrayMap) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        l.c(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if ((fragment != null ? fragment.getView() : null) != null) {
                arrayMap.put(fragment.getView(), fragment);
                a(fragment.getChildFragmentManager().getFragments(), arrayMap);
            }
        }
    }
}
