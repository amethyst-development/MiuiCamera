package com.android.camera.fragment.watermark.wmSettingV2.custom;

import A.C0617r1;
import A.W0;
import A.X0;
import A.Y0;
import A3.C0739x;
import S3.g;
import V3.v1;
import Xb.C1116f;
import Xb.I;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.OnBackPressedCallback;
import bc.d;
import bc.h;
import bc.i;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.camera.mode.doc.ui.privacywatermark.EditHistoryAdapter;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import j6.C2802g;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AppCompatActivity;
import n9.C3012E;
import s0.C3290b;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class WmCustomEditActivity extends AppCompatActivity implements EditHistoryAdapter.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f15159r = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public EditHistoryAdapter f15161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f15162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f15163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f15164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f15165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public b f15166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Disposable f15167m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ActionBar f15168n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ImageView f15169o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f15170p;
    public final LinkedList e = new LinkedList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Gson f15160f = new Gson();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final com.xiaomi.cam.watermark.b f15171q = C3012E.f26691a.a();

    public class a extends OnBackPressedCallback {
        public a() {
            super(true);
        }

        @Override // androidx.view.OnBackPressedCallback
        public final void handleOnBackPressed() {
            WmCustomEditActivity wmCustomEditActivity = WmCustomEditActivity.this;
            wmCustomEditActivity.ri();
            wmCustomEditActivity.f15170p = true;
            wmCustomEditActivity.finish();
        }
    }

    public class b implements TextWatcher {
        public b(WmCustomEditActivity wmCustomEditActivity) {
            new WeakReference(wmCustomEditActivity);
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            boolean zX;
            WmCustomEditActivity context = WmCustomEditActivity.this;
            if (context.f15163i.getText().length() == 0) {
                return;
            }
            if (context.f15162h == null) {
                com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
                String text = charSequence.toString();
                bVarA.getClass();
                l.f(context, "context");
                l.f(text, "text");
                zX = bVarA.l().w(context, text);
            } else {
                com.xiaomi.cam.watermark.b bVarA2 = C3012E.f26691a.a();
                String mixId = context.f15162h;
                String text2 = charSequence.toString();
                bVarA2.getClass();
                l.f(context, "context");
                l.f(mixId, "mixId");
                l.f(text2, "text");
                zX = bVarA2.l().x(context, mixId, text2);
            }
            if (zX) {
                return;
            }
            int length = charSequence.length();
            context.f15163i.setText(charSequence.toString().substring(0, length - Character.charCount(charSequence.toString().codePointBefore(length))));
            EditText editText = context.f15163i;
            editText.setSelection(editText.getText().length());
        }
    }

    public abstract void Ji();

    public abstract String Ki();

    public abstract String Li();

    public abstract String Mi(String str);

    public final void Ni() {
        if (this.e.isEmpty()) {
            this.f15164j.setVisibility(8);
            this.f15165k.setVisibility(8);
            ((LinearLayout) this.f15165k.getParent()).setVisibility(8);
        } else {
            this.f15164j.setVisibility(0);
            this.f15165k.setVisibility(0);
            ((LinearLayout) this.f15165k.getParent()).setVisibility(0);
        }
    }

    public abstract void Oi(String str);

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        int i10 = 1;
        super.onCreate(bundle);
        this.f15162h = getIntent().getStringExtra("mixId");
        ActionBar actionBar = this.b.getActionBar();
        this.f15168n = actionBar;
        if (actionBar == null) {
            Log.w("WmCustomEditActivity", "actionBar is null", new Object[0]);
        } else {
            actionBar.m();
            this.f15168n.o(false);
            this.f15168n.setTitle(R.string.gci);
            ImageView imageView = new ImageView(this);
            this.f15169o = imageView;
            imageView.setImageResource(R.drawable.miuix_appcompat_action_mode_title_button_confirm);
            this.f15169o.setContentDescription(getString(R.string.gu8));
            this.f15168n.l(this.f15169o);
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            C3290b.I(this);
        }
        if (C1116f.n(getIntent()) && !C2802g.e()) {
            setShowWhenLocked(true);
        }
        setContentView(R.layout.e6x);
        this.f15164j = (TextView) findViewById(R.id.history_label);
        this.f15165k = (TextView) findViewById(R.id.button_clear_history);
        this.f15163i = (EditText) findViewById(R.id.edit_view);
        b bVar = new b(this);
        this.f15166l = bVar;
        this.f15163i.addTextChangedListener(bVar);
        this.f15163i.setText(Ki());
        Selection.setSelection(this.f15163i.getText(), this.f15163i.getText().toString().length());
        h hVarA = d.a(this.f15163i);
        ImageView imageView2 = this.f15169o;
        l.f(imageView2, "<this>");
        this.f15167m = Observable.merge(hVarA, new i(imageView2)).throttleFirst(500L, TimeUnit.MILLISECONDS).map(new W0(this, i10)).observeOn(Schedulers.io()).map(new X0(this, 2)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Y0(this, i10));
        Type type = TypeToken.getParameterized(List.class, String.class).getType();
        LinkedList linkedList = this.e;
        linkedList.addAll((Collection) this.f15160f.fromJson(Li(), type));
        this.f15165k.setOnClickListener(new J2.a(this, 0));
        Ni();
        EditHistoryAdapter editHistoryAdapter = new EditHistoryAdapter();
        this.f15161g = editHistoryAdapter;
        editHistoryAdapter.f18501a = this;
        editHistoryAdapter.submitList(linkedList);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.history_list_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(this.f15161g);
        recyclerView.setItemAnimator(null);
        I.f(this.f15163i);
        getOnBackPressedDispatcher().addCallback(this, new a());
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        this.f15163i.removeTextChangedListener(this.f15166l);
        Disposable disposable = this.f15167m;
        if (disposable != null && !disposable.isDisposed()) {
            this.f15167m.dispose();
            this.f15167m = null;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.d()) {
            Q1.a.a(this, true);
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            ri();
            this.f15170p = true;
            finish();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        super.onStart();
        if (this.f15171q.z().equals(C3012E.f26691a.a().z())) {
            return;
        }
        finish();
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (this.f15170p) {
            return;
        }
        ri();
    }

    @Override // androidx.core.app.ComponentActivity
    public final void ri() {
        if (this.f15162h == null) {
            g.a.f8386a.d(v1.class).ifPresent(new C0617r1(19));
        } else {
            g.a.f8386a.d(v1.class).ifPresent(new C0739x(this, 5));
        }
    }

    @Override // android.app.Activity
    public final void setRequestedOrientation(int i10) {
        Q1.a.a(this, i10 == Q1.a.f7969a);
        super.setRequestedOrientation(i10);
    }

    @Override // com.xiaomi.camera.mode.doc.ui.privacywatermark.EditHistoryAdapter.b
    public final void wc(String str) {
        this.f15163i.setText(str);
        this.f15163i.selectAll();
    }
}
