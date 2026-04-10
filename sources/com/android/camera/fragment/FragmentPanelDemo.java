package com.android.camera.fragment;

import A.C0600n3;
import A.C0644w3;
import A.W;
import ab.ViewOnClickListenerC1173a;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentPanelDemo extends BasePanelFragment implements S3.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f13407a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DemoAdapter f13408c;
    public C0600n3 d;
    public int e;

    public static class DemoAdapter extends RecyclerView.Adapter<DemoViewHolder> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList f13409a;
        public C0600n3 b;

        public DemoAdapter() {
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int getItemCount() {
            return this.f13409a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
            DemoViewHolder demoViewHolder = (DemoViewHolder) viewHolder;
            a aVar = (a) this.f13409a.get(i10);
            demoViewHolder.getClass();
            int i11 = aVar.f13413c;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i11, i11);
            layoutParams.rightMargin = aVar.d;
            demoViewHolder.itemView.setLayoutParams(layoutParams);
            demoViewHolder.itemView.setRotation(aVar.e);
            demoViewHolder.f13411a.setText(aVar.f13414f);
            demoViewHolder.b.setText(aVar.f13415g);
            demoViewHolder.itemView.setOnClickListener(new ViewOnClickListenerC1173a(1, this.b, aVar));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
            return new DemoViewHolder(androidx.appcompat.widget.a.d(viewGroup, R.layout.ecq, viewGroup, false));
        }
    }

    public static class DemoViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int f13410c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f13411a;
        public final TextView b;

        public DemoViewHolder(@NonNull View view) {
            super(view);
            this.f13411a = (TextView) view.findViewById(R.id.demo_item_title);
            this.b = (TextView) view.findViewById(R.id.demo_item_value);
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13412a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f13413c;
        public int d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f13414f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f13415g;

        public a(String str, String str2, int i10, int i11) {
            this.f13414f = str;
            this.f13415g = str2;
            this.f13412a = i10;
            this.b = i11;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ItemConfig{mTitle='");
            sb2.append(this.f13414f);
            sb2.append("', mValue='");
            return W.h(sb2, this.f13415g, "'}");
        }
    }

    @SuppressLint({"DefaultLocale"})
    public final void Yf(ArrayList arrayList, int i10, int i11) {
        if (arrayList.isEmpty()) {
            return;
        }
        Log.d(this.TAG, C0644w3.i("totalWidth : ", i10), new Object[0]);
        int i12 = ((a) arrayList.get(0)).f13412a;
        int i13 = ((a) arrayList.get(0)).f13412a;
        int i14 = ((a) arrayList.get(0)).b;
        for (int i15 = 1; i15 < arrayList.size(); i15++) {
            int i16 = ((a) arrayList.get(i15)).f13412a;
            if (i16 > i12) {
                i12 = i16;
            }
            i13 += i16;
            i14 += ((a) arrayList.get(i15)).b;
        }
        if (i11 == 0 || i11 == 180) {
            int size = (i10 - i13) / (arrayList.size() - 1);
            Log.d(this.TAG, String.format("max design size : %d, total width : %d, avg margin : %d.", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(size)), new Object[0]);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                int i17 = i12 - aVar.f13412a;
                int i18 = size - i17;
                if (i18 < 0) {
                    Log.w(this.TAG, "total width too short to layout item.", new Object[0]);
                    i18 = 0;
                }
                aVar.f13413c = i12;
                aVar.d = i18;
                aVar.e = i11;
                Log.d(this.TAG, String.format("item padding : %d, margin : %d.", Integer.valueOf(i17), Integer.valueOf(i18)), new Object[0]);
            }
            return;
        }
        int size2 = (i10 - i14) / (arrayList.size() - 1);
        Log.d(this.TAG, String.format("max design size : %d, total width : %d, avg margin : %d.", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(size2)), new Object[0]);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a aVar2 = (a) it2.next();
            int i19 = i12 - aVar2.b;
            int i20 = size2 - i19;
            if (i20 < 0) {
                Log.w(this.TAG, "total width too short to layout item.", new Object[0]);
                i20 = 0;
            }
            aVar2.f13413c = i12;
            aVar2.d = i20;
            aVar2.e = i11;
            Log.d(this.TAG, String.format("item padding : %d, margin : %d.", Integer.valueOf(i19), Integer.valueOf(i20)), new Object[0]);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 178;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ecp;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentPanelDemo";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.e = (C3290b.l() - getResources().getDimensionPixelSize(R.dimen.d7o)) - getResources().getDimensionPixelSize(R.dimen.d7o);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.d7q);
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add(new a("EV", SessionDescription.SUPPORTED_SDP_VERSION, getResources().getDimensionPixelSize(R.dimen.d7l), dimensionPixelSize));
        this.b.add(new a(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "f3.99", getResources().getDimensionPixelSize(R.dimen.d7k), dimensionPixelSize));
        this.b.add(new a(ExifInterface.LATITUDE_SOUTH, "1/8000", getResources().getDimensionPixelSize(R.dimen.d7u), dimensionPixelSize));
        this.b.add(new a(ExifInterface.TAG_RW2_ISO, "12800", getResources().getDimensionPixelSize(R.dimen.d7p), dimensionPixelSize));
        this.b.add(new a("WB", "8000K", getResources().getDimensionPixelSize(R.dimen.d81), dimensionPixelSize));
        this.b.add(new a("F", "MF", getResources().getDimensionPixelSize(R.dimen.d7m), dimensionPixelSize));
        Yf(this.b, this.e, getDegree());
        this.d = new C0600n3(this);
        getContext();
        ArrayList arrayList2 = this.b;
        C0600n3 c0600n3 = this.d;
        DemoAdapter demoAdapter = new DemoAdapter();
        demoAdapter.f13409a = arrayList2;
        demoAdapter.b = c0600n3;
        this.f13408c = demoAdapter;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.panel_demo_list);
        this.f13407a = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.f13407a.setAdapter(this.f13408c);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        unloadFragment();
        return true;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        Yf(this.b, this.e, getDegree());
        DemoAdapter demoAdapter = this.f13408c;
        if (demoAdapter != null) {
            demoAdapter.notifyDataSetChanged();
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(S3.c.class, this);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(S3.c.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        super.updateView4Normal(view, bundle);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 80;
        layoutParams.bottomMargin = C3290b.z();
        ((FrameLayout.LayoutParams) this.f13407a.getLayoutParams()).leftMargin = getResources().getDimensionPixelSize(R.dimen.d7o);
    }
}
