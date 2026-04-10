package K0;

import A.C0644w3;
import Ib.g;
import Ib.i;
import V3.Q0;
import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.dualvideo.remote.setupwizard.SetupWizardFragment;
import com.android.camera.dualvideo.remote.setupwizard.SetupWizardListAdapter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.ui.layout.CenterAlignedLayoutManager;
import java.util.HashSet;
import java.util.LinkedHashMap;
import miuix.appcompat.app.AlertDialog;
import tb.C3377a;

/* JADX INFO: loaded from: classes.dex */
public final class b extends J0.c implements View.OnClickListener {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f4182l = C3377a.a("SetupWizard::LIST");
    public final HashSet d;
    public AlertDialog e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SetupWizardListAdapter f4183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RecyclerView f4184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CenterAlignedLayoutManager f4185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DefaultItemAnimator f4186i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SetupWizardListAdapter.ItemDecoration f4187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4188k;

    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: K0.b$a$a, reason: collision with other inner class name */
        public class DialogInterfaceOnClickListenerC0059a implements DialogInterface.OnClickListener {
            public DialogInterfaceOnClickListenerC0059a() {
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
                iVar.c("exit", "attr_rol_suw_conn");
                iVar.d();
                String str = I0.d.f3639m;
                I0.d dVar = (I0.d) Q0.a();
                if (dVar != null) {
                    dVar.Z();
                }
                b.this.b.f12914a.a();
            }
        }

        /* JADX INFO: renamed from: K0.b$a$b, reason: collision with other inner class name */
        public class DialogInterfaceOnClickListenerC0060b implements DialogInterface.OnClickListener {
            public DialogInterfaceOnClickListenerC0060b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                a aVar = a.this;
                b bVar = b.this;
                bVar.f4188k = false;
                J0.a aVar2 = bVar.b.f12914a;
                I0.c cVarB = aVar2.b(aVar2.d);
                if (cVarB != null) {
                    String str = I0.d.f3639m;
                    I0.d dVar = (I0.d) Q0.a();
                    if (dVar != null) {
                        dVar.G(cVarB, false);
                    }
                    b.this.onConnectivityStateChanged(cVarB);
                }
            }
        }

        public class c implements DialogInterface.OnShowListener {
            public c() {
            }

            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                a aVar = a.this;
                b.this.f4188k = true;
                String str = I0.d.f3639m;
                I0.d dVar = (I0.d) Q0.a();
                J0.a aVar2 = b.this.b.f12914a;
                I0.c cVarB = aVar2.b(aVar2.d);
                if (dVar == null || cVarB == null) {
                    return;
                }
                dVar.G(cVarB, true);
            }
        }

        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            b bVar = b.this;
            AlertDialog.a aVar = new AlertDialog.a(bVar.b.f12914a.f3854a);
            aVar.o(bVar.b.f12914a.f3854a.getString(R.string.gks));
            aVar.s(R.string.ffo, new DialogInterfaceOnClickListenerC0060b());
            aVar.B(R.string.ffs, new DialogInterfaceOnClickListenerC0059a());
            AlertDialog alertDialogA = aVar.a();
            bVar.e = alertDialogA;
            alertDialogA.setOnShowListener(new c());
            bVar.e.setCancelable(false);
            bVar.e.setCanceledOnTouchOutside(false);
            bVar.e.show();
        }
    }

    /* JADX INFO: renamed from: K0.b$b, reason: collision with other inner class name */
    public class DialogInterfaceOnClickListenerC0061b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SetupWizardListAdapter.RemoteDeviceItemViewHolder f4193a;
        public final /* synthetic */ I0.c b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public DialogInterfaceOnClickListenerC0061b(SetupWizardListAdapter.RemoteDeviceItemViewHolder remoteDeviceItemViewHolder, I0.c cVar) {
            this.f4193a = remoteDeviceItemViewHolder;
            this.b = cVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            String str = I0.d.f3639m;
            I0.d dVar = (I0.d) Q0.a();
            if (dVar != null) {
                i iVar = new i();
                iVar.f3746a = "key_remote_online";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("cancel", "attr_rol_suw_conn");
                iVar.d();
                b bVar = b.this;
                bVar.e(R.string.gkq);
                SetupWizardFragment setupWizardFragment = bVar.b;
                setupWizardFragment.f12914a.e(2);
                setupWizardFragment.f12914a.e(3);
                setupWizardFragment.f12914a.d = -1;
                dVar.n(this.f4193a.f12922a);
                this.b.f3638i = 0;
            }
        }
    }

    public class c implements DialogInterface.OnClickListener {
        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
        }
    }

    public class d implements DialogInterface.OnShowListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I0.d f4195a;
        public final /* synthetic */ I0.c b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public d(I0.d dVar, I0.c cVar) {
            this.f4195a = dVar;
            this.b = cVar;
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            b.this.f4188k = true;
            this.f4195a.G(this.b, true);
        }
    }

    public class e implements DialogInterface.OnDismissListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I0.d f4197a;
        public final /* synthetic */ I0.c b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public e(I0.d dVar, I0.c cVar) {
            this.f4197a = dVar;
            this.b = cVar;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            b bVar = b.this;
            bVar.f4188k = false;
            I0.d dVar = this.f4197a;
            I0.c cVar = this.b;
            dVar.G(cVar, false);
            bVar.onConnectivityStateChanged(cVar);
        }
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    public b(SetupWizardFragment setupWizardFragment, View view) {
        super(setupWizardFragment, view);
        this.d = new HashSet();
        this.f4188k = false;
        this.f4184g = (RecyclerView) view.findViewById(R.id.remote_device_list);
        this.f4185h = new CenterAlignedLayoutManager();
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        this.f4186i = defaultItemAnimator;
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        ActivityBase activityBase = setupWizardFragment.f12914a.f3854a;
        this.f4187j = new SetupWizardListAdapter.ItemDecoration(activityBase);
        Drawable drawable = activityBase.getDrawable(R.drawable.ic_remote_device_mi_phone);
        this.f4183f = new SetupWizardListAdapter(setupWizardFragment.f12914a, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), this);
    }

    @Override // J0.c
    public final void b() {
        AlertDialog alertDialog = this.e;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.e.dismiss();
        }
        String str = I0.d.f3639m;
        I0.d dVar = (I0.d) Q0.a();
        if (dVar != null) {
            dVar.G(null, false);
        }
        SetupWizardFragment setupWizardFragment = this.b;
        setupWizardFragment.f12914a.e(2);
        setupWizardFragment.f12914a.e(3);
    }

    @Override // J0.c
    public final void c() {
        String str = I0.d.f3639m;
        I0.d dVar = (I0.d) Q0.a();
        if (dVar != null) {
            dVar.G(null, false);
        }
        e(R.string.gkq);
        a(-2).setText(R.string.ffo);
        this.f4188k = false;
        a(-2).setOnClickListener(new a());
    }

    @Override // J0.c
    public final void d(@NonNull int i10) {
        SetupWizardFragment setupWizardFragment = this.b;
        J0.a aVar = setupWizardFragment.f12914a;
        I0.c cVarB = aVar.b(aVar.d);
        int iA = t.i.a(i10);
        String str = f4182l;
        if (iA == 1) {
            Log.println(3, str, "onTimeReached: cancel connection");
            e(R.string.gkq);
            if (cVarB != null) {
                cVarB.f3638i = 5;
                onConnectivityStateChanged(cVarB);
                return;
            }
            return;
        }
        if (iA != 2) {
            return;
        }
        Log.println(3, str, "onTimeReached: reset device state");
        e(R.string.gkq);
        if (cVarB != null) {
            cVarB.f3638i = 0;
        }
        setupWizardFragment.f12914a.d = -1;
        h();
        this.f4183f.notifyDataSetChanged();
    }

    @Override // J0.c
    public final void g() {
        CenterAlignedLayoutManager centerAlignedLayoutManager = this.f4185h;
        RecyclerView recyclerView = this.f4184g;
        recyclerView.setLayoutManager(centerAlignedLayoutManager);
        recyclerView.setItemAnimator(this.f4186i);
        recyclerView.addItemDecoration(this.f4187j);
        recyclerView.setAdapter(this.f4183f);
    }

    public final void h() {
        String str = I0.d.f3639m;
        I0.d dVar = (I0.d) Q0.a();
        HashSet hashSet = this.d;
        hashSet.clear();
        int iB = dVar != null ? dVar.B(hashSet) : 0;
        if (iB != 0) {
            SetupWizardFragment setupWizardFragment = this.b;
            J0.a aVar = setupWizardFragment.f12914a;
            if (aVar.b(aVar.d) == null) {
                Log.println(3, f4182l, C0644w3.i("updateDataSet: full update, available count: ", iB));
                setupWizardFragment.f12914a.b.clear();
                setupWizardFragment.f12914a.b.addAll(hashSet);
            }
        }
    }

    @Override // J0.c, I0.a
    public final void onAvailabilityStateChanged(@NonNull I0.c cVar) {
        h();
        this.f4183f.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10;
        String str = I0.d.f3639m;
        I0.d dVar = (I0.d) Q0.a();
        String str2 = f4182l;
        if (dVar == null) {
            Log.println(3, str2, "onClick: controller is null");
            return;
        }
        SetupWizardListAdapter.RemoteDeviceItemViewHolder remoteDeviceItemViewHolder = (SetupWizardListAdapter.RemoteDeviceItemViewHolder) this.f4184g.getChildViewHolder(view);
        if (remoteDeviceItemViewHolder == null || (i10 = remoteDeviceItemViewHolder.f12922a) == -1) {
            Log.println(3, str2, "onClick: illegal view holder");
            return;
        }
        SetupWizardFragment setupWizardFragment = this.b;
        J0.a aVar = setupWizardFragment.f12914a;
        int i11 = aVar.d;
        if (i11 == -1) {
            Log.println(3, str2, "onClick: unselected state");
            e(R.string.gl2);
            setupWizardFragment.f12914a.e(2);
            setupWizardFragment.f12914a.e(3);
            i iVar = new i();
            iVar.f3746a = "key_remote_online";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(TtmlNode.START, "attr_rol_suw_conn");
            iVar.d();
            setupWizardFragment.f12914a.d = remoteDeviceItemViewHolder.f12922a;
            dVar.S();
            dVar.m(remoteDeviceItemViewHolder.f12922a);
            setupWizardFragment.f12914a.d(2);
            return;
        }
        if (i10 != i11) {
            Log.println(3, str2, "onClick: not clickable: holder = " + remoteDeviceItemViewHolder.f12922a + ", selected = " + setupWizardFragment.f12914a.d);
            return;
        }
        I0.c cVarB = aVar.b(i11);
        if (cVarB == null) {
            Log.println(3, str2, "onClick: can't find selected device");
            return;
        }
        Log.println(3, str2, "onClick: current selected device " + cVarB);
        int i12 = cVarB.f3638i;
        if (i12 != 1) {
            if (i12 == 3 || i12 == 4 || i12 == 5) {
                e(R.string.gl2);
                setupWizardFragment.f12914a.e(2);
                setupWizardFragment.f12914a.e(3);
                setupWizardFragment.f12914a.d = remoteDeviceItemViewHolder.f12922a;
                dVar.S();
                dVar.m(remoteDeviceItemViewHolder.f12922a);
                setupWizardFragment.f12914a.d(2);
                return;
            }
            return;
        }
        AlertDialog.a aVar2 = new AlertDialog.a(setupWizardFragment.f12914a.f3854a);
        aVar2.o(setupWizardFragment.f12914a.f3854a.getString(R.string.gkr, new Object[]{cVarB.d}));
        aVar2.s(R.string.ffo, new c());
        aVar2.B(R.string.ffs, new DialogInterfaceOnClickListenerC0061b(remoteDeviceItemViewHolder, cVarB));
        AlertDialog alertDialogA = aVar2.a();
        this.e = alertDialogA;
        alertDialogA.setOnShowListener(new d(dVar, cVarB));
        this.e.setOnDismissListener(new e(dVar, cVarB));
        this.e.setCancelable(false);
        this.e.setCanceledOnTouchOutside(false);
        this.e.show();
    }

    @Override // J0.c, I0.b
    public final void onConnectivityStateChanged(@NonNull I0.c cVar) {
        String str = "onConnectivityStateChanged: " + cVar.f3638i;
        String str2 = f4182l;
        Log.println(3, str2, str);
        if (this.f4188k) {
            Log.println(3, str2, "onConnectivityStateChanged: suspended");
        }
        int i10 = cVar.f3638i;
        if (i10 == 5) {
            i iVar = new i();
            iVar.f3746a = "key_remote_online";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c("timed_out", "attr_rol_suw_conn");
            iVar.d();
        } else if (i10 == 3) {
            i iVar2 = new i();
            iVar2.f3746a = "key_remote_online";
            g gVar2 = new g();
            gVar2.f3742a = new LinkedHashMap();
            gVar2.b = new LinkedHashMap();
            gVar2.e = new LinkedHashMap();
            iVar2.b = gVar2;
            iVar2.c("failed", "attr_rol_suw_conn");
            iVar2.d();
        }
        int i11 = cVar.f3638i;
        SetupWizardListAdapter setupWizardListAdapter = this.f4183f;
        SetupWizardFragment setupWizardFragment = this.b;
        switch (i11) {
            case 0:
            case 1:
            case 6:
                setupWizardListAdapter.notifyDataSetChanged();
                break;
            case 2:
                setupWizardFragment.f12914a.e(2);
                setupWizardFragment.f12914a.e(3);
                setupWizardFragment.f12914a.a();
                break;
            case 3:
            case 4:
            case 5:
            case 7:
                setupWizardListAdapter.notifyDataSetChanged();
                setupWizardFragment.f12914a.e(2);
                setupWizardFragment.f12914a.d(3);
                break;
        }
    }
}
