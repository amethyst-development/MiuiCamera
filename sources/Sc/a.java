package Sc;

import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.data.LiveWorkspace;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function {
    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        LiveWorkspace liveWorkspace = new LiveWorkspace();
        liveWorkspace.restoreWorkspace(190);
        LiveMasterProcessing liveMasterProcessing = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
        liveMasterProcessing.reset();
        liveMasterProcessing.setCurrentWorkspaceItem(liveWorkspace.getList().get(0));
        return 1;
    }
}
