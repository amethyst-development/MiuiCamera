package E2;

import A.X;
import aa.C1171b;
import androidx.recyclerview.widget.GridLayoutManager;
import com.android.camera.R;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import com.android.camera.log.Log;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import com.xiaomi.milive.music.FragmentLiveMasterMusicCut;
import com.xiaomi.milive.ui.LiveWorkspaceActivity;
import com.xiaomi.milive.ui.LiveWorkspaceAdapter;
import io.reactivex.functions.Consumer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2112a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f2112a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.milive.music.FragmentLiveMasterMusicCut.wc(com.xiaomi.milive.music.FragmentLiveMasterMusicCut, java.lang.Throwable):void */
    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Object obj2 = this.b;
        switch (this.f2112a) {
            case 0:
                ((FragmentVideoPrompter) obj2).We();
                break;
            case 1:
                Log.w(((FragmentLiveMasterMusicCut) obj2).TAG, X.j((Throwable) obj, new StringBuilder("showCutFrame: error ")), new Object[0]);
                break;
            case 2:
                int i10 = LiveWorkspaceActivity.f19336j;
                LiveWorkspaceActivity liveWorkspaceActivity = (LiveWorkspaceActivity) obj2;
                if (!liveWorkspaceActivity.Ki()) {
                    List<LiveWorkspaceItem> list = liveWorkspaceActivity.f19340i.getList();
                    LiveWorkspaceAdapter liveWorkspaceAdapter = new LiveWorkspaceAdapter();
                    liveWorkspaceAdapter.f19342a = liveWorkspaceActivity;
                    liveWorkspaceAdapter.b = list;
                    liveWorkspaceAdapter.f19346h = liveWorkspaceActivity;
                    liveWorkspaceActivity.f19337f = liveWorkspaceAdapter;
                    GridLayoutManager gridLayoutManager = new GridLayoutManager(liveWorkspaceActivity, 2);
                    gridLayoutManager.setOrientation(1);
                    liveWorkspaceActivity.e.setLayoutManager(gridLayoutManager);
                    liveWorkspaceActivity.getResources().getDimensionPixelSize(R.dimen.dxl);
                    int dimensionPixelSize = liveWorkspaceActivity.getResources().getDimensionPixelSize(R.dimen.dus);
                    int dimensionPixelSize2 = liveWorkspaceActivity.getResources().getDimensionPixelSize(R.dimen.dxn);
                    LiveWorkspaceActivity.a aVar = new LiveWorkspaceActivity.a();
                    aVar.f19341a = dimensionPixelSize;
                    aVar.b = dimensionPixelSize2;
                    liveWorkspaceActivity.e.addItemDecoration(aVar);
                    liveWorkspaceActivity.e.setAdapter(liveWorkspaceActivity.f19337f);
                    break;
                }
                break;
            case 3:
                ((Tb.g) obj2).invoke(obj);
                break;
            default:
                ((C1171b.C0166b) obj2).invoke(obj);
                break;
        }
    }
}
