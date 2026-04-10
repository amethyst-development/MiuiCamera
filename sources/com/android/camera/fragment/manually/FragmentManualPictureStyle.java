package com.android.camera.fragment.manually;

import A.C0628t2;
import A.b4;
import A3.C0690h1;
import A3.H2;
import M.i;
import Mf.f;
import S3.g;
import V3.B;
import V3.InterfaceC1065d0;
import V3.InterfaceC1098u0;
import V3.Y;
import V3.c1;
import V3.e1;
import X3.d;
import Xb.I;
import Z.a;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1330w0;
import b0.K0;
import b0.L0;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.log.LogU;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.PictureStyleView;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import dc.RunnableC2236a;
import e0.q;
import f0.Z;
import java.util.List;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentManualPictureStyle extends BaseFragment implements d, Y, View.OnClickListener, PictureStyleView.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f14303a;
    public RecyclerView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z f14304c;
    public PictureStyleAdapter d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PictureStyleView f14305f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f14306g;
    public int e = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f14307h = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;

    public static class ItemPadding extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f14308a;
        public boolean b;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int childPosition = recyclerView.getChildPosition(view);
            boolean z4 = this.b;
            int i10 = this.f14308a;
            if (z4) {
                rect.set(i10, i10, childPosition == 0 ? i10 : 0, i10);
            } else {
                rect.set(childPosition == 0 ? i10 : 0, i10, i10, i10);
            }
        }
    }

    public static class PictureStyleViewHolder extends RecyclerView.ViewHolder {
    }

    public final void Ac(int i10) {
        if (this.f14306g.getItems() == null || this.f14306g.getItems().size() == 0) {
            return;
        }
        this.f14306g.setComponentValue(160, this.f14306g.getItems().get(i10).f12804p);
        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
        if (interfaceC1098u0A != null) {
            interfaceC1098u0A.I7();
        }
        c1 c1VarA = c1.a();
        String str = this.f14307h;
        str.getClass();
        int i11 = !str.equals(ExifInterface.GPS_MEASUREMENT_2D) ? !str.equals(ExifInterface.GPS_MEASUREMENT_3D) ? 11 : 12 : 10;
        if (c1VarA != null) {
            c1VarA.alertUpdateValue(i11, 0, this.f14306g.getItems().get(i10).f12802n);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 16777214;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ebo;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentManualPictureStyle";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f14303a = view;
        PictureStyleView pictureStyleView = (PictureStyleView) view.findViewById(R.id.manual_picture_style_adjust);
        this.f14305f = pictureStyleView;
        pictureStyleView.setPictureStyleListener(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.picture_style__list);
        this.b = recyclerView;
        int i10 = 0;
        recyclerView.setFocusable(false);
        this.f14304c = (Z) a.i().v(Z.class);
        getContext();
        int i11 = this.mCurrentMode;
        Z z4 = this.f14304c;
        PictureStyleAdapter pictureStyleAdapter = new PictureStyleAdapter();
        pictureStyleAdapter.b = i11;
        pictureStyleAdapter.f14310c = this;
        pictureStyleAdapter.f14309a = z4;
        pictureStyleAdapter.d = z4.getItems().size();
        this.d = pictureStyleAdapter;
        pictureStyleAdapter.e = getDegree();
        this.b.setLayoutManager(new LinearLayoutManagerWrapper(getContext(), 0, false, "picturestyle_list"));
        this.b.setAdapter(this.d);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.b.setItemAnimator(defaultItemAnimator);
        Context context = getContext();
        ItemPadding itemPadding = new ItemPadding();
        itemPadding.b = false;
        itemPadding.f14308a = context.getResources().getDimensionPixelSize(R.dimen.bco);
        itemPadding.b = I.b(context);
        this.b.addItemDecoration(itemPadding);
        View view2 = this.f14303a;
        if (view2 != null) {
            r5.c.a(!j.P() ? C3290b.i() : C3290b.i() - getResources().getDimensionPixelSize(R.dimen.cck), view2);
        }
        String componentValue = this.f14304c.getComponentValue(this.mCurrentMode);
        List<com.android.camera.data.data.d> items = this.f14304c.getItems();
        while (true) {
            if (i10 >= items.size()) {
                break;
            }
            if (items.get(i10).f12804p.equals(componentValue)) {
                this.e = i10;
                break;
            }
            i10++;
        }
        wc();
        B bA = B.a();
        if (bA != null) {
            bA.a6();
            bA.Ah(true);
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (isEnableClick() && !Z3.a.b()) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            String str = this.TAG;
            StringBuilder sbG = f.g(iIntValue, "onItemSelected: index = ", ", fromClick = true, mCurrentMode = ");
            sbG.append(this.mCurrentMode);
            sbG.append(", DataRepository.dataItemGlobal().getCurrentMode() = ");
            q qVarF = a.f();
            sbG.append(qVarF.B(qVarF.f21573r));
            LogU.i(str, sbG.toString());
            PictureStyleAdapter pictureStyleAdapter = this.d;
            if (pictureStyleAdapter == null) {
                return;
            }
            pictureStyleAdapter.e = getDegree();
            if (iIntValue != 0) {
                if (iIntValue == this.e) {
                    return;
                }
                this.f14304c.setComponentValue(this.mCurrentMode, this.f14304c.getItems().get(iIntValue).f12804p);
                this.e = iIntValue;
                this.d.notifyDataSetChanged();
                wc();
                return;
            }
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bca);
            if (!C3294f.v()) {
                dimensionPixelSize -= C3294f.i();
            }
            b4.b(getActivity(), dimensionPixelSize - (getResources().getDimensionPixelSize(R.dimen.bc_) / 2), getResources().getString(R.string.gl6));
            ((K0) a.a().v(K0.class)).reset(160);
            ((L0) a.a().v(L0.class)).reset(160);
            ((C1330w0) a.a().v(C1330w0.class)).reset(160);
            this.f14304c.reset(160);
            wc();
            String componentValue = this.f14304c.getComponentValue(this.mCurrentMode);
            List<com.android.camera.data.data.d> items = this.f14304c.getItems();
            int i10 = 0;
            while (true) {
                if (i10 >= items.size()) {
                    break;
                }
                if (items.get(i10).f12804p.equals(componentValue)) {
                    this.e = i10;
                    break;
                }
                i10++;
            }
            this.d.notifyDataSetChanged();
            InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
            if (interfaceC1098u0A != null) {
                interfaceC1098u0A.I7();
            }
            e1 e1VarA = e1.a();
            if (e1VarA != null) {
                e1VarA.updateConfigItem(180);
            }
            G4.a.c(167, "reset_picturestyle_click", "none");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        InterfaceC1065d0.impl().ifPresent(new C0690h1(this, 29));
    }

    @Override // com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (view != null) {
            i.c(view, C3290b.U() ? 0 : 3, 60, 0);
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        if (this.b != null) {
            for (int i11 = 0; i11 < this.b.getChildCount(); i11++) {
                list.add(this.b.getChildAt(i11).findViewById(R.id.container_wrapper));
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
        ((g) fVar).a(d.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
        ((g) fVar).b(d.class, this);
    }

    public final void wc() {
        String componentValue = this.f14304c.getComponentValue(this.mCurrentMode);
        componentValue.getClass();
        switch (componentValue) {
            case "1":
                this.f14306g = (c) a.a().v(K0.class);
                break;
            case "2":
                this.f14306g = (c) a.a().v(C1330w0.class);
                break;
            case "3":
                this.f14306g = (c) a.a().v(L0.class);
                break;
        }
        this.f14307h = componentValue;
        this.f14305f.setData(this.f14306g);
    }

    public static class PictureStyleAdapter extends RecyclerView.Adapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Z f14309a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public FragmentManualPictureStyle f14310c;
        public int d;
        public int e;

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.d;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
            if (C3290b.f()) {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.k0();
            }
            if (j.P()) {
                viewHolder.itemView.setBackgroundResource(R.drawable.makeup_item_bg_square);
            } else {
                viewHolder.itemView.setBackgroundResource(R.drawable.makeup_item_bg);
            }
            ViewCompat.setRotation(viewHolder.itemView.findViewById(R.id.container_wrapper), this.e);
            ColorImageView colorImageView = (ColorImageView) viewHolder.itemView.findViewById(R.id.makeup_item_icon);
            Z z7 = this.f14309a;
            String componentValue = z7.getComponentValue(this.b);
            com.android.camera.data.data.d dVar = z7.getItems().get(i10);
            TextView textView = (TextView) viewHolder.itemView.findViewById(R.id.makeup_item_name);
            int i11 = dVar.f12799k;
            if (i11 != -1) {
                textView.setText(i11);
            } else {
                textView.setText("");
            }
            colorImageView.setImageResource(dVar.f12793c);
            View view = viewHolder.itemView;
            int i12 = dVar.f12799k;
            boolean zEquals = componentValue.equals(dVar.f12804p);
            if (view != null) {
                String string = view.getContext().getString(R.string.fow);
                if (i12 > 0) {
                    string = view.getContext().getString(i12);
                }
                if (zEquals) {
                    StringBuilder sbI = H2.i(string, ", ");
                    sbI.append(view.getContext().getString(R.string.eu1));
                    view.setContentDescription(sbI.toString());
                    if (C0628t2.f402f.d) {
                        view.postDelayed(new RunnableC2236a(view, 2), 100L);
                    }
                } else {
                    view.setContentDescription(string);
                }
            }
            if (componentValue.equals(dVar.f12804p)) {
                colorImageView.setColor(o.x());
                textView.setTextColor(o.x());
            } else {
                colorImageView.setColor(-1);
                textView.setTextColor(textView.getContext().getColor(R.color.beautycamera_beauty_advanced_item_text_normal));
            }
            viewHolder.itemView.setOnClickListener(this.f14310c);
            i.e(viewHolder.itemView);
            viewHolder.itemView.setTag(Integer.valueOf(i10));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
            return new PictureStyleViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.ege, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
            onBindViewHolder(viewHolder, i10);
        }
    }
}
