package K0;

import Ib.g;
import Ib.i;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.android.camera.R;
import com.android.camera.dualvideo.remote.setupwizard.SetupWizardFragment;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.LinkedHashMap;
import tb.C3377a;

/* JADX INFO: loaded from: classes.dex */
public final class a extends J0.c {
    public final View d;
    public final View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f4177f;

    /* JADX INFO: renamed from: K0.a$a, reason: collision with other inner class name */
    public class ViewOnClickListenerC0058a implements View.OnClickListener {
        public ViewOnClickListenerC0058a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a.this.a(-1).performClick();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            i iVar = new i();
            iVar.f3746a = "key_remote_online";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "attr_rol_suw_what");
            iVar.d();
            a aVar = a.this;
            aVar.e.setVisibility(8);
            aVar.d.setVisibility(0);
            aVar.e(R.string.gl0);
            aVar.a(-2).setText(R.string.ffn);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = a.this;
            int visibility = aVar.f4177f.getVisibility();
            SetupWizardFragment setupWizardFragment = aVar.b;
            if (visibility == 0) {
                i iVar = new i();
                iVar.f3746a = "key_remote_online";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("exit", "attr_rol_suw_perm");
                iVar.d();
                setupWizardFragment.f12914a.a();
                return;
            }
            View view2 = aVar.e;
            if (view2.getVisibility() != 0) {
                view2.setVisibility(0);
                aVar.d.setVisibility(8);
                aVar.f4177f.setVisibility(8);
                aVar.e(aVar.f3858a);
                aVar.a(-2).setText(R.string.ffo);
                return;
            }
            i iVar2 = new i();
            iVar2.f3746a = "key_remote_online";
            g gVar2 = new g();
            gVar2.f3742a = new LinkedHashMap();
            gVar2.b = new LinkedHashMap();
            gVar2.e = new LinkedHashMap();
            iVar2.b = gVar2;
            iVar2.c("exit", "attr_rol_suw_home");
            iVar2.d();
            setupWizardFragment.f12914a.a();
        }
    }

    public class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f4181a;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public d(boolean z4) {
            this.f4181a = z4;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean z4 = this.f4181a;
            a aVar = a.this;
            if (z4) {
                i iVar = new i();
                iVar.f3746a = "key_remote_online";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("confirm", "attr_rol_suw_home");
                iVar.d();
                J0.a aVar2 = aVar.b.f12914a;
                Fragment fragmentFindFragmentByTag = aVar2.f3854a.getSupportFragmentManager().findFragmentByTag(J0.a.e);
                if (fragmentFindFragmentByTag == null || !SetupWizardFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
                    return;
                }
                aVar2.b.clear();
                SetupWizardFragment setupWizardFragment = (SetupWizardFragment) fragmentFindFragmentByTag;
                Log.println(3, SetupWizardFragment.f12913g, "showScanView");
                J0.c cVar = setupWizardFragment.f12915c;
                if (cVar != null) {
                    cVar.f(8);
                }
                K0.c cVar2 = setupWizardFragment.e;
                setupWizardFragment.f12915c = cVar2;
                cVar2.f(0);
                setupWizardFragment.f12915c.g();
                setupWizardFragment.f12915c.c();
                return;
            }
            if (aVar.f4177f.getVisibility() == 0) {
                i iVar2 = new i();
                iVar2.f3746a = "key_remote_online";
                g gVar2 = new g();
                gVar2.f3742a = new LinkedHashMap();
                gVar2.b = new LinkedHashMap();
                gVar2.e = new LinkedHashMap();
                iVar2.b = gVar2;
                iVar2.c("confirm", "attr_rol_suw_perm");
                iVar2.d();
                SetupWizardFragment setupWizardFragment2 = aVar.b;
                setupWizardFragment2.f12914a.a();
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", setupWizardFragment2.f12914a.f3854a.getPackageName(), null));
                setupWizardFragment2.f12914a.f3854a.startActivity(intent);
                return;
            }
            i iVar3 = new i();
            iVar3.f3746a = "key_remote_online";
            g gVar3 = new g();
            gVar3.f3742a = new LinkedHashMap();
            gVar3.b = new LinkedHashMap();
            gVar3.e = new LinkedHashMap();
            iVar3.b = gVar3;
            iVar3.c(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, "attr_rol_suw_perm");
            iVar3.d();
            aVar.e.setVisibility(8);
            aVar.d.setVisibility(8);
            aVar.f4177f.setVisibility(0);
            aVar.e(aVar.f3858a);
            aVar.a(-1).setText(R.string.ffr);
        }
    }

    static {
        C3377a.a("SetupWizard::HOME");
    }

    public a(SetupWizardFragment setupWizardFragment, View view) {
        super(setupWizardFragment, view);
        this.e = view.findViewById(R.id.home_main);
        this.d = view.findViewById(R.id.home_what);
        this.f4177f = view.findViewById(R.id.home_perm);
    }

    @Override // J0.c
    public final void b() {
    }

    @Override // J0.c
    public final void c() {
        boolean zC = N3.d.c();
        this.e.setVisibility(0);
        this.d.setVisibility(8);
        this.f4177f.setVisibility(8);
        a(-2).setOnClickListener(new c());
        a(-1).setOnClickListener(new d(zC));
    }

    @Override // J0.c
    public final void g() {
        View view = this.f3859c;
        view.findViewById(R.id.home_logo).setOnClickListener(new ViewOnClickListenerC0058a());
        view.findViewById(R.id.home_desc).setOnClickListener(new b());
    }
}
