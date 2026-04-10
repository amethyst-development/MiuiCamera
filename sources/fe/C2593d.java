package fe;

import android.graphics.Bitmap;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import ce.l;
import com.android.camera.R;
import com.faceunity.toolbox.media.FUMediaUtils;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget.GridSpaceItemDecoration;
import com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget.HorizontalSpaceItemDecoration;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseListAdapter;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseViewHolder;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.CommonDelegate;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.util.ArrayList;
import kotlin.jvm.internal.A;

/* JADX INFO: renamed from: fe.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2593d extends CommonDelegate<zd.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentFu2Edit f22153a;

    public C2593d(FragmentFu2Edit fragmentFu2Edit) {
        this.f22153a = fragmentFu2Edit;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [int, com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseViewHolder, java.lang.Object, int] */
    @Override // com.xiaomi.mimoji.mimojifu2.ui.adapter.CommonDelegate
    public final void convert(int i10, BaseViewHolder baseViewHolder, zd.f fVar, int i11) {
        zd.f fVar2 = fVar;
        FragmentFu2Edit fragmentFu2Edit = this.f22153a;
        fragmentFu2Edit.getClass();
        RecyclerView recyclerView = (RecyclerView) baseViewHolder.getView(R.id.color_view);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(fragmentFu2Edit.getContext(), 0, false));
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        if (itemAnimator instanceof SimpleItemAnimator) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new HorizontalSpaceItemDecoration(fragmentFu2Edit.getResources().getDimensionPixelOffset(R.dimen.bq4), fragmentFu2Edit.getResources().getDimensionPixelOffset(R.dimen.bq3)));
        }
        l lVar = fragmentFu2Edit.f19526a;
        String str = fVar2.f30771a;
        lVar.getClass();
        Ed.c cVar = lVar.b;
        Bitmap bitmapLoadBitmap = null;
        if (cVar == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        ArrayList<zd.a> arrayListC = cVar.c(str);
        if (arrayListC.isEmpty()) {
            recyclerView.setVisibility(8);
        } else {
            recyclerView.setVisibility(0);
            A a10 = new A();
            a10.f23408a = -1;
            recyclerView.setAdapter(new BaseListAdapter(arrayListC, new C2594e(fragmentFu2Edit, fVar2, a10), R.layout.egy));
        }
        RecyclerView recyclerView2 = (RecyclerView) baseViewHolder.getView(R.id.preview_view);
        recyclerView2.setHasFixedSize(true);
        recyclerView2.setLayoutManager(new GridLayoutManager(fragmentFu2Edit.getContext(), 3));
        RecyclerView.ItemAnimator itemAnimator2 = recyclerView2.getItemAnimator();
        if (itemAnimator2 instanceof SimpleItemAnimator) {
            ((SimpleItemAnimator) itemAnimator2).setSupportsChangeAnimations(false);
        }
        if (recyclerView2.getItemDecorationCount() == 0) {
            recyclerView2.addItemDecoration(new GridSpaceItemDecoration(fragmentFu2Edit.getResources().getDimensionPixelOffset(R.dimen.bq2), fragmentFu2Edit.getResources().getDimensionPixelOffset(R.dimen.bq1), fragmentFu2Edit.f19525Z));
        }
        l lVar2 = fragmentFu2Edit.f19526a;
        lVar2.getClass();
        String str2 = fVar2.f30771a;
        Ed.c cVar2 = lVar2.b;
        if (cVar2 == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        Ed.b bVar = lVar2.f11800c;
        if (bVar == null) {
            kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
            throw null;
        }
        ArrayList<zd.e> arrayListH = cVar2.h(str2, bVar.f2225c);
        zd.g gVar = fVar2.f30772c;
        String str3 = gVar.f30773a;
        if (!FUVerifyUtils.isBlank(str3)) {
            kotlin.jvm.internal.l.c(str3);
            bitmapLoadBitmap = FUMediaUtils.loadBitmap(fragmentFu2Edit.requireContext(), str3);
        }
        fragmentFu2Edit.f19528b0 = bitmapLoadBitmap;
        A a11 = new A();
        a11.f23408a = -1;
        BaseListAdapter<zd.e> baseListAdapter = new BaseListAdapter<>(arrayListH, new C2592c(fragmentFu2Edit, gVar, fVar2, a11), R.layout.egz);
        recyclerView2.setAdapter(baseListAdapter);
        fragmentFu2Edit.f19535g.put(str2, baseListAdapter);
        if (i11 > 0) {
            String str4 = fVar2.b;
            if (FUVerifyUtils.isNotBlank(str4)) {
                baseViewHolder.getView(R.id.tv_type).setVisibility(0);
                ((TextView) baseViewHolder.getView(R.id.tv_type)).setText(str4);
                return;
            }
        }
        baseViewHolder.getView(R.id.tv_type).setVisibility(8);
    }
}
