package com.android.camera.features.mode.polaroid.ui;

import A.X;
import C4.b;
import F1.A;
import F1.t;
import G1.n;
import I4.a;
import Ib.g;
import Ib.i;
import Y.e;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.widget.TextViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc.C1439d;
import com.android.camera.R;
import com.android.camera.features.mode.polaroid.ImagePrinterManger;
import com.android.camera.features.mode.polaroid.ui.PictureFrameEditAdapter;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentPolaroidFrame extends BaseViewPagerFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List<n> f13181h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f13182a;
    public PictureFrameEditAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f13183c;
    public TextView d;
    public TextView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f13184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public A f13185g;

    static {
        Object[] objArr = {new n(SessionDescription.SUPPORTED_SDP_VERSION, R.drawable.polaroid_frame_default), new n(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, R.drawable.polaroid_frame_edge), new n(ExifInterface.GPS_MEASUREMENT_2D, R.drawable.polaroid_frame_watermark)};
        ArrayList arrayList = new ArrayList(3);
        for (int i10 = 0; i10 < 3; i10++) {
            Object obj = objArr[i10];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        f13181h = Collections.unmodifiableList(arrayList);
    }

    public final void Cf(String str) {
        i iVar = new i();
        iVar.f3746a = "key_common";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.b(new b(3));
        A a10 = this.f13185g;
        iVar.a(new a(str, a10.f2549q.d, a10.f2550r.e, a10.f2551s.f2633f, false));
        iVar.c("attr_frame_edit", "attr_feature_name");
        iVar.d();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Eg(String str) {
        byte b;
        A a10 = this.f13185g;
        a10.getClass();
        l.f(str, "<set-?>");
        t tVar = a10.f2547o;
        tVar.getClass();
        tVar.b = str;
        switch (str.hashCode()) {
            case 48:
                b = !str.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? (byte) -1 : (byte) 3;
                break;
            case 49:
                if (str.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                    b = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals(ExifInterface.GPS_MEASUREMENT_2D)) {
                    b = 1;
                    break;
                }
                break;
        }
        if (b == 0) {
            this.f13183c.setVisibility(0);
            this.d.setVisibility(8);
            this.e.setVisibility(8);
            this.f13184f.setVisibility(0);
            Yf(this.f13185g.f2549q.d);
            ((LinearLayout.LayoutParams) this.f13184f.getLayoutParams()).leftMargin = 0;
        } else if (b != 1) {
            this.f13183c.setVisibility(4);
        } else {
            this.f13183c.setVisibility(0);
            this.d.setVisibility(0);
            this.e.setVisibility(0);
            this.f13184f.setVisibility(0);
            Yf(this.f13185g.f2549q.d);
            ((LinearLayout.LayoutParams) this.f13184f.getLayoutParams()).leftMargin = getResources().getDimensionPixelSize(R.dimen.d8k);
        }
        ImagePrinterManger.f13154a.getClass();
        ImagePrinterManger.h();
        Cf(str);
    }

    public final void Yf(boolean z4) {
        int i10 = z4 ? R.drawable.polaroid_photo_editor_gallery_frame_menu_bgblack_icon : R.drawable.polaroid_photo_editor_gallery_frame_menu_bgwhite_icon;
        int i11 = z4 ? R.string.g4d : R.string.g4c;
        this.f13184f.setCompoundDrawablesWithIntrinsicBounds(AppCompatResources.getDrawable(getContext(), i10), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f13184f.setText(i11);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 0;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1074i
    public final int getHeight() {
        return X.f(R.dimen.d8v);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ecw;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final View getListView() {
        return this.f13182a;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentPaloridFrame";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f13182a = (RecyclerView) view.findViewById(R.id.polaroid_frame_edit_list);
        View viewFindViewById = view.findViewById(R.id.frame_switch_type_label_view);
        this.f13183c = viewFindViewById;
        this.d = (TextView) viewFindViewById.findViewById(R.id.icon_time);
        this.e = (TextView) this.f13183c.findViewById(R.id.icon_loc);
        this.f13184f = (TextView) this.f13183c.findViewById(R.id.icon_bg);
        ColorStateList colorStateListA = e.a(view.getContext().getColor(R.color.white));
        this.d.setTextColor(colorStateListA);
        TextViewCompat.setCompoundDrawableTintList(this.d, colorStateListA);
        this.e.setTextColor(colorStateListA);
        TextViewCompat.setCompoundDrawableTintList(this.e, colorStateListA);
        this.f13184f.setTextColor(colorStateListA);
        TextViewCompat.setCompoundDrawableTintList(this.f13184f, colorStateListA);
        this.d.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.f13184f.setOnClickListener(this);
        M.i.m(this.d, this.e, this.f13184f);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.d8l);
        RecyclerView recyclerView = this.f13182a;
        PictureFrameEditAdapter.ItemPaddingDecoration itemPaddingDecoration = new PictureFrameEditAdapter.ItemPaddingDecoration();
        itemPaddingDecoration.f13203a = dimensionPixelSize;
        recyclerView.addItemDecoration(itemPaddingDecoration);
        getContext();
        PictureFrameEditAdapter pictureFrameEditAdapter = new PictureFrameEditAdapter();
        pictureFrameEditAdapter.f13201a = f13181h;
        this.b = pictureFrameEditAdapter;
        this.f13182a.setLayoutManager(linearLayoutManager);
        this.f13182a.setAdapter(this.b);
        this.b.f13202c = this;
        this.f13185g = (A) Z.a.d().a(A.class);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int id2 = view.getId();
        A a10 = this.f13185g;
        String str = a10.f2547o.b;
        if (id2 == R.id.icon_time) {
            boolean z4 = !a10.f2550r.e;
            this.d.setSelected(z4);
            this.f13185g.f2550r.e = z4;
            ImagePrinterManger.f13154a.getClass();
            ImagePrinterManger.h();
            C1439d.f().v();
            Cf(str);
            return;
        }
        if (id2 == R.id.icon_loc) {
            boolean z7 = !a10.f2551s.f2633f;
            this.e.setSelected(z7);
            this.f13185g.f2551s.f2633f = z7;
            ImagePrinterManger.f13154a.getClass();
            ImagePrinterManger.h();
            C1439d.f().v();
            Cf(str);
            return;
        }
        if (id2 == R.id.icon_bg) {
            boolean z10 = !a10.f2549q.d;
            Yf(z10);
            this.f13185g.f2549q.d = z10;
            ImagePrinterManger.f13154a.getClass();
            ImagePrinterManger.h();
            C1439d.f().v();
            Cf(str);
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        PictureFrameEditAdapter pictureFrameEditAdapter = this.b;
        if (pictureFrameEditAdapter != null) {
            int i10 = 0;
            while (true) {
                List<n> list = pictureFrameEditAdapter.f13201a;
                if (i10 >= list.size()) {
                    i10 = 0;
                    break;
                }
                if (TextUtils.equals(((A) Z.a.d().a(A.class)).f2547o.b, list.get(i10).b)) {
                    break;
                } else {
                    i10++;
                }
            }
            this.b.e(i10, false);
            Eg(f13181h.get(i10).b);
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment
    public final void toRightOrLeftSlideView(boolean z4) {
        super.toRightOrLeftSlideView(z4);
        if (isAdded()) {
            this.f13182a.startAnimation(AnimationUtils.loadAnimation(getContext(), z4 ? R.anim.bn : R.anim.bo));
        }
    }
}
