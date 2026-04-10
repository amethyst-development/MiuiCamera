package com.android.camera.fragment.videoprompter;

import A.N2;
import E2.p;
import E2.q;
import Xb.C1116f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.android.camera.R;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompterEdit;
import com.android.camera.log.Log;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.x;
import r5.c;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class VideoPrompterEditActivity extends AppCompatActivity {
    public FragmentVideoPrompterEdit e;

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        final FragmentVideoPrompterEdit fragmentVideoPrompterEdit;
        final Context context;
        super.onActivityResult(i10, i11, intent);
        if (i10 != 35894 || intent == null || this.e == null) {
            return;
        }
        final Uri data = intent.getData();
        Log.d("VideoPrompterEditActivity", N2.d(data, "onActivityResult: uri"), new Object[0]);
        if (data == null || (context = (fragmentVideoPrompterEdit = this.e).getContext()) == null) {
            return;
        }
        fragmentVideoPrompterEdit.f15046m.add(Observable.fromCallable(new Callable() { // from class: E2.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return FragmentVideoPrompterEdit.wc(fragmentVideoPrompterEdit, data, context);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new p(Xb.p.a(context, 0, true, context.getResources().getString(R.string.fsm)), 0)).subscribe(new q(fragmentVideoPrompterEdit, 0)));
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public final void onBackPressed() {
        FragmentVideoPrompterEdit fragmentVideoPrompterEdit = this.e;
        if (fragmentVideoPrompterEdit != null) {
            fragmentVideoPrompterEdit.ie();
        }
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            C3290b.I(this);
        }
        if (c.f(this)) {
            if (C1116f.n(getIntent())) {
                setShowWhenLocked(true);
            }
            setContentView(R.layout.e6u);
            this.e = (FragmentVideoPrompterEdit) Fragment.instantiate(this, FragmentVideoPrompterEdit.class.getName());
            getSupportFragmentManager().beginTransaction().replace(R.id.mode_edit_root, this.e).commit();
            x.a(this);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        Z.a.f().V();
    }
}
