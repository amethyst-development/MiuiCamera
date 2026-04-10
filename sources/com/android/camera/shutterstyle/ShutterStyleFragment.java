package com.android.camera.shutterstyle;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.o;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.imagecrop.ImageCropActivity;
import com.android.camera.shutterstyle.CustomShutterAdapter;
import com.android.camera2.compat.theme.MiThemeCompat;
import f3.C2329b;
import i4.b;
import i4.c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public class ShutterStyleFragment extends BaseFragment implements CustomShutterAdapter.a {
    public static final List<b> d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f15883a;
    public ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CustomShutterAdapter f15884c;

    public class a implements C2329b.a {
        public a() {
        }

        @Override // f3.C2329b.a
        public final void a(Uri uri) {
            ShutterStyleFragment shutterStyleFragment = ShutterStyleFragment.this;
            shutterStyleFragment.f15884c.g(uri);
            shutterStyleFragment.wc();
        }
    }

    static {
        Object[] objArr = {new b("custom_shutter_default", R.string.f4f, MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(R.drawable.custom_shutter_default)), new b("custom_shutter_gold", R.string.f4g, R.drawable.custom_shutter_gold), new b("custom_shutter_red", R.string.f4j, R.drawable.custom_shutter_red), new b("custom_shutter_grey", R.string.f4h, R.drawable.custom_shutter_grey), new b("custom_shutter_white", R.string.f4k, R.drawable.custom_shutter_white), new b("custom_shutter_dark", R.string.f4e, R.drawable.custom_shutter_dark)};
        ArrayList arrayList = new ArrayList(6);
        for (int i10 = 0; i10 < 6; i10++) {
            Object obj = objArr[i10];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        d = Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.shutterstyle.CustomShutterAdapter.a
    @SuppressLint({"NotifyDataSetChanged"})
    public final void C9(int i10, b bVar, boolean z4) {
        this.f15884c.f(i10, z4, false);
        String str = bVar.b;
        if (str == null) {
            this.b.setImageResource(bVar.f22582a);
        } else {
            this.b.setImageURI(Uri.parse(str));
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 0;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ed7;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "ShutterStyleFragment";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f15883a = (RecyclerView) view.findViewById(R.id.shutter_button_style_list);
        this.b = (ImageView) view.findViewById(R.id.style_review_shutter_button);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        gridLayoutManager.setOrientation(1);
        int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.bkb);
        int dimensionPixelSize2 = view.getResources().getDimensionPixelSize(R.dimen.bks);
        RecyclerView recyclerView = this.f15883a;
        CustomShutterAdapter.SpacesItemDecoration spacesItemDecoration = new CustomShutterAdapter.SpacesItemDecoration();
        spacesItemDecoration.f15879a = dimensionPixelSize;
        spacesItemDecoration.b = dimensionPixelSize2;
        recyclerView.addItemDecoration(spacesItemDecoration);
        CustomShutterAdapter customShutterAdapter = new CustomShutterAdapter(this);
        this.f15884c = customShutterAdapter;
        customShutterAdapter.f15878i = true;
        this.f15883a.setLayoutManager(gridLayoutManager);
        this.f15883a.setAdapter(this.f15884c);
        this.f15884c.e = this;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 != 110 || intent == null) {
            return;
        }
        C2329b c2329b = C2329b.C0298b.f21989a;
        FragmentActivity activity = getActivity();
        Uri data = intent.getData();
        c2329b.f21988a = new a();
        Intent intent2 = new Intent();
        intent2.putExtra("key_select_img_uri", data.toString());
        intent2.setClass(activity, ImageCropActivity.class);
        activity.startActivity(intent2);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C2329b.C0298b.f21989a.f21988a = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        AlertDialog alertDialog;
        super.onPause();
        CustomShutterAdapter customShutterAdapter = this.f15884c;
        if (customShutterAdapter == null || (alertDialog = customShutterAdapter.f15876g) == null) {
            return;
        }
        alertDialog.dismiss();
        customShutterAdapter.f15876g = null;
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        wc();
    }

    public final void wc() {
        ArrayList<b> arrayListA = c.a();
        for (int i10 = 0; i10 < arrayListA.size(); i10++) {
            b bVar = arrayListA.get(i10);
            if (TextUtils.equals(o.u(), bVar.d)) {
                this.f15884c.f(i10, false, false);
                String str = bVar.b;
                if (str == null) {
                    this.b.setImageResource(bVar.f22582a);
                    return;
                } else {
                    this.b.setImageURI(Uri.parse(str));
                    return;
                }
            }
        }
    }
}
