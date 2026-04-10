package hi;

import java.util.Collection;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.nestedheader.widget.LegacyNestedHeaderLayout;

/* JADX INFO: renamed from: hi.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2723a extends TransitionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f22512a;
    public final /* synthetic */ LegacyNestedHeaderLayout b;

    public C2723a(LegacyNestedHeaderLayout legacyNestedHeaderLayout, String str) {
        this.b = legacyNestedHeaderLayout;
        this.f22512a = str;
    }

    @Override // miuix.animation.listener.TransitionListener
    public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
        String str = this.f22512a;
        UpdateInfo updateInfoFindByName = UpdateInfo.findByName(collection, str);
        if (updateInfoFindByName != null) {
            LegacyNestedHeaderLayout legacyNestedHeaderLayout = this.b;
            if (!legacyNestedHeaderLayout.f25885x0.equals(str) || legacyNestedHeaderLayout.getAcceptedNestedFlingInConsumedProgress()) {
                return;
            }
            legacyNestedHeaderLayout.k(updateInfoFindByName.getIntValue());
        }
    }
}
