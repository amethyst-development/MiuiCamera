package Uc;

import android.view.View;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements BaseImageTextAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentMimojiBottomList f8790a;

    public e(FragmentMimojiBottomList fragmentMimojiBottomList) {
        this.f8790a = fragmentMimojiBottomList;
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public final void d1(int i10, boolean z4, View view) {
        FragmentMimojiBottomList fragmentMimojiBottomList = this.f8790a;
        FragmentMimojiBottomList.ri(fragmentMimojiBottomList, fragmentMimojiBottomList.f19385i.getItemAt(i10), i10, view);
    }
}
