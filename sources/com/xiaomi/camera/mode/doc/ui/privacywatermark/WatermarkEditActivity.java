package com.xiaomi.camera.mode.doc.ui.privacywatermark;

import A.C0574i2;
import A3.C0713o;
import Sa.d;
import Sa.f;
import Sb.c;
import Sb.e;
import Xb.C1116f;
import Xb.I;
import ab.C1175c;
import ab.C1176d;
import ab.C1177e;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bc.h;
import bc.i;
import com.android.camera.ui.privacylogo.PrivacyLogoView;
import com.google.gson.Gson;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.EditHistoryAdapter;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import j6.C2802g;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.x;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public abstract class WatermarkEditActivity extends AppCompatActivity implements EditHistoryAdapter.b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f18505n = 0;
    public final LinkedList e = new LinkedList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Gson f18506f = new Gson();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EditText f18507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f18508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f18509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f18510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public EditHistoryAdapter f18511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f18512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Disposable f18513m;

    public static class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<WatermarkEditActivity> f18514a;

        public a(WatermarkEditActivity watermarkEditActivity) {
            this.f18514a = new WeakReference<>(watermarkEditActivity);
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            Optional.ofNullable(this.f18514a.get()).ifPresent(new C0713o(editable, 9));
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public abstract String Ji();

    public abstract InputFilter Ki();

    public abstract int Li();

    public abstract String Mi();

    public abstract int Ni(String str);

    @StringRes
    public abstract int Oi();

    public void Pi() {
        TextView textView = (TextView) findViewById(d.title_name);
        textView.setText(Oi());
        textView.setSelected(true);
        this.f18508h = (TextView) findViewById(d.count_tip);
        this.f18509i = (TextView) findViewById(d.history_label);
        this.f18510j = (TextView) findViewById(d.button_clear_history);
        ImageButton imageButton = (ImageButton) findViewById(d.button_save);
        ((ImageButton) findViewById(d.button_close)).setOnClickListener(new K2.a(this, 2));
        EditText editText = (EditText) findViewById(d.edit_view);
        this.f18507g = editText;
        editText.setFilters(new InputFilter[]{Ki()});
        a aVar = new a(this);
        this.f18512l = aVar;
        this.f18507g.addTextChangedListener(aVar);
        this.f18507g.setText(Ji());
        Selection.setSelection(this.f18507g.getText(), this.f18507g.getText().toString().length());
        h hVarA = bc.d.a(this.f18507g);
        l.f(imageButton, "<this>");
        this.f18513m = Observable.merge(hVarA, new i(imageButton)).throttleFirst(500L, TimeUnit.MILLISECONDS).map(new C1175c(this, 0)).observeOn(Schedulers.io()).map(new C1176d(this, 0)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new C0574i2(this, 4));
        LinkedList linkedList = this.e;
        linkedList.addAll((Collection) this.f18506f.fromJson(Mi(), new C1177e().getType()));
        this.f18510j.setOnClickListener(new W5.a(this, 1));
        Si();
        EditHistoryAdapter editHistoryAdapter = new EditHistoryAdapter();
        this.f18511k = editHistoryAdapter;
        editHistoryAdapter.f18501a = this;
        editHistoryAdapter.submitList(linkedList);
        RecyclerView recyclerView = (RecyclerView) findViewById(d.history_list_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(this.f18511k);
        recyclerView.setItemAnimator(null);
    }

    public abstract String Qi(String str);

    public abstract void Ri(String str);

    public final void Si() {
        if (this.e.isEmpty()) {
            this.f18509i.setVisibility(8);
            this.f18510j.setVisibility(8);
            ((LinearLayout) this.f18510j.getParent()).setVisibility(8);
        } else {
            this.f18509i.setVisibility(0);
            this.f18510j.setVisibility(0);
            ((LinearLayout) this.f18510j.getParent()).setVisibility(0);
        }
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (C3593b.G()) {
            C3290b.I(this);
        }
        boolean z7 = true;
        if (C1116f.n(getIntent()) && !C2802g.e()) {
            setShowWhenLocked(true);
        }
        if (this instanceof PrivacyWatermarkEditActivity) {
            int i10 = f.activity_watermark_edit;
            if (!C3594c.f29867m) {
                c3593b.w();
                z7 = false;
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
            View viewInflate = layoutInflaterFrom.inflate(Sb.f.layout_base_bottom_privacy_logo, (ViewGroup) null);
            View viewInflate2 = layoutInflaterFrom.inflate(i10, (ViewGroup) null);
            FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(e.page_content);
            PrivacyLogoView privacyLogoView = (PrivacyLogoView) viewInflate.findViewById(e.bottom_privacy_logo);
            viewInflate2.setPadding(0, 0, 0, viewInflate2.getPaddingBottom() + ((int) getResources().getDimension(c.bottom_privacy_logo_total_height)));
            frameLayout.addView(viewInflate2);
            privacyLogoView.setUseGlobalIcon(z7);
            privacyLogoView.setAlwaysUseNightLogo(false);
            setContentView(viewInflate);
        } else {
            setContentView(f.activity_watermark_edit);
        }
        Pi();
        I.f(this.f18507g);
        x.a(this);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f18507g.removeTextChangedListener(this.f18512l);
        Disposable disposable = this.f18513m;
        if (disposable != null && !disposable.isDisposed()) {
            this.f18513m.dispose();
            this.f18513m = null;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            Q1.a.a(this, true);
        }
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i10) {
        Q1.a.a(this, i10 == Q1.a.f7969a);
        super.setRequestedOrientation(i10);
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.EditHistoryAdapter.b
    public final void wc(String str) {
        this.f18507g.setText(str);
        this.f18507g.selectAll();
    }
}
