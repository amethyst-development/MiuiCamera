package A3;

import We.s;
import com.android.camera.fragment.settings.camcorder.SoundSettingFragment;
import com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import com.xiaomi.microfilm.ui.FragmentMicroFilm;
import com.xiaomi.milive.music.FragmentMusicRecommend;
import com.xiaomi.milive.ui.FragmentLiveTemplate;
import ge.C2646a;
import ge.C2648c;
import io.reactivex.functions.Consumer;
import j6.C2802g;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import lf.InterfaceC2906a;
import o5.C3093i;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n2 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f777a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n2(Object obj, int i10) {
        this.f777a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        LinkedList<C2646a> linkedList;
        N3.a aVarRf;
        Object obj2 = this.b;
        switch (this.f777a) {
            case 0:
                ((r2) obj2).S((String) obj);
                break;
            case 1:
                FragmentMicroFilm fragmentMicroFilm = (FragmentMicroFilm) obj2;
                fragmentMicroFilm.d = (Nc.p) obj;
                fragmentMicroFilm.yh();
                break;
            case 2:
                int i10 = SignatureByHandActivity.f15266p;
                ((N2.e) obj2).invoke(obj);
                break;
            case 3:
                FragmentMusicRecommend fragmentMusicRecommend = (FragmentMusicRecommend) obj2;
                fragmentMusicRecommend.f19237m = (Pc.d) obj;
                fragmentMusicRecommend.Eg();
                break;
            case 4:
                FragmentLiveTemplate fragmentLiveTemplate = (FragmentLiveTemplate) obj2;
                fragmentLiveTemplate.f19323j = (Pc.a) obj;
                fragmentLiveTemplate.zh();
                break;
            case 5:
                Tc.u uVar = (Tc.u) obj;
                Tc.l lVar = (Tc.l) obj2;
                lVar.getClass();
                String str = uVar.e;
                d0.j jVarG = Z.a.g();
                jVarG.B(jVarG.l("material_version", "").equals(str));
                jVarG.f();
                jVarG.q("material_version", str);
                jVarG.b();
                lVar.d = uVar;
                lVar.d(uVar);
                break;
            case 6:
                ((BaseWorkspaceFragment) obj2).lambda$gotoFileExplorer$5((Boolean) obj);
                break;
            case 7:
                C2648c c2648c = (C2648c) obj2;
                c2648c.b.clear();
                C3093i c3093i = c2648c.f22285g;
                if (c3093i != null && (linkedList = c2648c.d) != null) {
                    long j10 = linkedList.getLast().b - linkedList.getFirst().b;
                    final long size = j10 > 5000 ? (((long) linkedList.size()) * 1000) / j10 : -1L;
                    linkedList.clear();
                    LogK.i(c2648c.f22282a, "attr_preview_fps = " + size);
                    if (size >= 0) {
                        final int i11 = c3093i.b;
                        D4.i.a(new InterfaceC2906a() { // from class: D4.h
                            @Override // lf.InterfaceC2906a
                            public final Object invoke() {
                                Ib.i iVar = new Ib.i();
                                iVar.f3746a = "key_camera_performance";
                                Ib.g gVar = new Ib.g();
                                gVar.f3742a = new LinkedHashMap();
                                gVar.b = new LinkedHashMap();
                                gVar.e = new LinkedHashMap();
                                iVar.b = gVar;
                                iVar.c(Long.valueOf(size), "attr_preview_fps");
                                iVar.c(Integer.valueOf(i11), "attr_module_name");
                                iVar.a(new a("preview_fps", null));
                                iVar.d();
                                return s.f9920a;
                            }
                        });
                    }
                    break;
                }
                break;
            case 8:
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) obj;
                m3.n nVar = (m3.n) obj2;
                int iC = GalleryContainerManager.d().c(aVar);
                StringBuilder sbG = Mf.f.g(iC, "initSecondLoader load sucess positionInList: ", ", pendingItems size: ");
                sbG.append(nVar.f24041f.size());
                Log.d(m3.n.f24038g, sbG.toString(), new Object[0]);
                GalleryContainerManager galleryContainerManagerD = GalleryContainerManager.d();
                galleryContainerManagerD.getClass();
                galleryContainerManagerD.m(new Me.r(galleryContainerManagerD, 1, aVar, false));
                nVar.b(iC);
                break;
            default:
                int i12 = SoundSettingFragment.f14588g0;
                SoundSettingFragment soundSettingFragment = (SoundSettingFragment) obj2;
                soundSettingFragment.getClass();
                if ((((Boolean) obj).booleanValue() || !C2802g.d()) && (aVarRf = soundSettingFragment.rf()) != null) {
                    N3.d.l(aVarRf.G6(soundSettingFragment), soundSettingFragment);
                }
                break;
        }
    }
}
