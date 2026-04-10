package K0;

import A.C0644w3;
import I0.d;
import Ib.g;
import Ib.i;
import V3.Q0;
import android.content.DialogInterface;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import com.android.camera.R;
import com.android.camera.dualvideo.remote.setupwizard.SetupWizardFragment;
import java.util.HashSet;
import java.util.LinkedHashMap;
import miuix.appcompat.app.AlertDialog;
import tb.C3377a;

/* JADX INFO: loaded from: classes.dex */
public final class c extends J0.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f4199j = C3377a.a("SetupWizard::SCAN");
    public final HashSet d;
    public AlertDialog e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f4200f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f4201g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RotateAnimation f4202h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4203i;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: K0.c$a$a, reason: collision with other inner class name */
        public class DialogInterfaceOnClickListenerC0062a implements DialogInterface.OnClickListener {
            public DialogInterfaceOnClickListenerC0062a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                i iVar = new i();
                iVar.f3746a = "key_remote_online";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("cancel", "attr_rol_suw_scan");
                iVar.d();
                String str = d.f3639m;
                d dVar = (d) Q0.a();
                if (dVar != null) {
                    dVar.Z();
                }
                c.this.b.f12914a.a();
            }
        }

        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                c cVar = c.this;
                cVar.f4203i = false;
                cVar.h();
            }
        }

        /* JADX INFO: renamed from: K0.c$a$c, reason: collision with other inner class name */
        public class DialogInterfaceOnShowListenerC0063c implements DialogInterface.OnShowListener {
            public DialogInterfaceOnShowListenerC0063c() {
            }

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                c.this.f4203i = true;
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c cVar = c.this;
            AlertDialog.a aVar = new AlertDialog.a(cVar.b.f12914a.f3854a);
            aVar.n(R.string.gks);
            aVar.s(R.string.ffo, new b());
            aVar.B(R.string.ffq, new DialogInterfaceOnClickListenerC0062a());
            AlertDialog alertDialogA = aVar.a();
            cVar.e = alertDialogA;
            alertDialogA.setOnShowListener(new DialogInterfaceOnShowListenerC0063c());
            cVar.e.setCancelable(false);
            cVar.e.setCanceledOnTouchOutside(false);
            cVar.e.show();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c cVar = c.this;
            cVar.e(R.string.gkz);
            cVar.f4201g.setVisibility(8);
            cVar.a(-1).setVisibility(8);
            String str = d.f3639m;
            d dVar = (d) Q0.a();
            cVar.f4200f.startAnimation(cVar.f4202h);
            if (dVar != null) {
                dVar.Z();
                dVar.S();
            }
            cVar.b.f12914a.d(1);
        }
    }

    public c(SetupWizardFragment setupWizardFragment, View view) {
        super(setupWizardFragment, view);
        this.d = new HashSet();
        this.f4203i = false;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.f4202h = rotateAnimation;
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setRepeatMode(1);
        this.f4200f = view.findViewById(R.id.rotate);
        this.f4201g = view.findViewById(R.id.alter_icon);
    }

    @Override // J0.c
    public final void b() {
        AlertDialog alertDialog = this.e;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.e.dismiss();
        }
        this.b.f12914a.e(1);
    }

    @Override // J0.c
    public final void c() {
        e(R.string.gkz);
        a(-2).setText(R.string.ffo);
        a(-1).setText(R.string.ffu);
        this.f4203i = false;
        a(-2).setOnClickListener(new a());
        a(-1).setOnClickListener(new b());
        this.f4201g.setVisibility(8);
        a(-1).setVisibility(8);
        this.f4200f.startAnimation(this.f4202h);
        String str = d.f3639m;
        d dVar = (d) Q0.a();
        if (dVar != null) {
            dVar.Z();
            dVar.S();
        }
        this.b.f12914a.d(1);
    }

    @Override // J0.c
    public final void d(@NonNull int i10) {
        if (i10 == 1) {
            Log.println(3, f4199j, "onTimeReached: cancel discovery");
            e(R.string.gl1);
            a(-1).setVisibility(0);
            this.f4200f.clearAnimation();
            this.f4201g.setVisibility(0);
        }
    }

    @Override // J0.c
    public final void g() {
    }

    public final void h() {
        String str = d.f3639m;
        d dVar = (d) Q0.a();
        if (this.f4203i || dVar == null) {
            return;
        }
        HashSet hashSet = this.d;
        hashSet.clear();
        dVar.B(hashSet);
        int size = hashSet.size();
        if (size != 0) {
            Log.println(3, f4199j, C0644w3.i("showNextScreenIfReady: available count: ", size));
            SetupWizardFragment setupWizardFragment = this.b;
            setupWizardFragment.f12914a.e(1);
            setupWizardFragment.f12914a.b.clear();
            setupWizardFragment.f12914a.b.addAll(hashSet);
            J0.a aVar = setupWizardFragment.f12914a;
            Fragment fragmentFindFragmentByTag = aVar.f3854a.getSupportFragmentManager().findFragmentByTag(J0.a.e);
            if (fragmentFindFragmentByTag == null || !SetupWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
                return;
            }
            aVar.d = -1;
            SetupWizardFragment setupWizardFragment2 = (SetupWizardFragment) fragmentFindFragmentByTag;
            Log.println(3, SetupWizardFragment.f12913g, "showListView");
            J0.c cVar = setupWizardFragment2.f12915c;
            if (cVar != null) {
                cVar.f(8);
            }
            K0.b bVar = setupWizardFragment2.f12916f;
            setupWizardFragment2.f12915c = bVar;
            bVar.f(0);
            setupWizardFragment2.f12915c.g();
            setupWizardFragment2.f12915c.c();
        }
    }

    @Override // J0.c, I0.a
    public final void onAvailabilityStateChanged(@NonNull I0.c cVar) {
        h();
    }
}
