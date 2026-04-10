package g0;

import O1.B;
import android.text.TextUtils;
import com.android.camera.data.data.k;
import com.android.camera.data.data.t;
import com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspace;
import com.android.camera2.compat.theme.custom.mm.manually.ManualWorkspaceItem;
import com.android.camera2.compat.theme.custom.mm.manually.PictureStyleWorkspace;
import com.android.camera2.compat.theme.custom.mm.manually.PictureStyleWorkspaceItem;

/* JADX INFO: renamed from: g0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2618a implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22194a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ManualWorkspaceItem f22195c;
    public PictureStyleWorkspaceItem d;
    public B e;

    public final void a(int i10) {
        C2619b c2619bJ = Z.a.j();
        this.f22194a = false;
        this.b = false;
        if (i10 != 167) {
            if (i10 != 225) {
                return;
            }
            String strL = c2619bJ.l("pref_camera_street_workspace_used_key", "");
            if (TextUtils.isEmpty(strL) || strL.equals("Default")) {
                this.f22194a = false;
                return;
            }
            if (this.e == null) {
                B b = new B();
                this.e = b;
                b.setFolderName("Street");
            }
            this.b = this.e.isWorkspaceActive(strL, i10, c2619bJ);
            return;
        }
        String strL2 = c2619bJ.l("pref_camera_manual_workspace_used_key", "");
        if (!TextUtils.isEmpty(strL2) && !strL2.equals("Default")) {
            if (this.f22195c == null) {
                ManualWorkspaceItem manualWorkspaceItem = new ManualWorkspaceItem();
                this.f22195c = manualWorkspaceItem;
                manualWorkspaceItem.setFolderName(ManualWorkspace.PREFIX_FOLDER_NAME);
            }
            this.f22195c.isWorkspaceActive(strL2, i10, c2619bJ);
        }
        String strL3 = c2619bJ.l("pref_camera_style_workspace_used_key", "");
        if (TextUtils.isEmpty(strL3) || strL3.equals("Default")) {
            this.f22194a = false;
            return;
        }
        if (this.d == null) {
            PictureStyleWorkspaceItem pictureStyleWorkspaceItem = new PictureStyleWorkspaceItem();
            this.d = pictureStyleWorkspaceItem;
            pictureStyleWorkspaceItem.setFolderName(PictureStyleWorkspace.PREFIX_FOLDER_NAME);
        }
        this.f22194a = this.d.isWorkspaceActive(strL3, i10, c2619bJ);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        a(tVar.f12821a);
    }
}
