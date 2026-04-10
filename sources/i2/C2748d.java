package i2;

import V3.InterfaceC1065d0;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.fragment.BaseFragmentPagerAdapter;
import java.util.function.Function;

/* JADX INFO: renamed from: i2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2748d implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22571a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.android.camera.features.mode.doc.DocModule.onActivityResult(com.android.camera.module.K, int, int, android.content.Intent):void, com.android.camera.features.mode.idcard.IdCardModule.onActivityResult(com.android.camera.module.K, int, int, android.content.Intent):void, com.android.camera.fragment.manually.FragmentManually.resetManually():void, com.android.camera.fragment.modeselector.menu.FragmentBottomMenu1.onClick(android.view.View):void] */
    public /* synthetic */ C2748d(int i10) {
        this.f22571a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f22571a) {
            case 0:
                return ((RecyclerView) obj).getAdapter();
            case 1:
                return ((BaseFragmentPagerAdapter) obj).f13272a;
            case 2:
                return ((Intent) obj).getData();
            case 3:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                return Boolean.valueOf(interfaceC1065d0.Wb(7, 251) || interfaceC1065d0.Wb(7, 16777201));
            default:
                return Boolean.valueOf(((a4.b) obj).i5());
        }
    }
}
