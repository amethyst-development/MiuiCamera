package Me;

import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import com.xiaomi.renderengine.log.LogRE;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5536a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5537c;
    public final /* synthetic */ Object d;

    public /* synthetic */ r(Object obj, int i10, Object obj2, boolean z4) {
        this.f5536a = i10;
        this.f5537c = obj;
        this.d = obj2;
        this.b = z4;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.android.camera.fragment.BaseFragment, com.android.camera.litegallery.GalleryContainerManager$a] */
    /* JADX WARN: Type inference failed for: r7v7, types: [com.android.camera.fragment.BaseFragment, com.android.camera.litegallery.GalleryContainerManager$a] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5536a) {
            case 0:
                C0951s c0951s = (C0951s) this.f5537c;
                c0951s.getClass();
                StringBuilder sb2 = new StringBuilder("Add extra renderer ");
                t tVar = (t) this.d;
                sb2.append(tVar);
                LogRE.d("PreviewRenderer", sb2.toString());
                ArrayList arrayList = c0951s.f5553t;
                if (!arrayList.contains(tVar)) {
                    arrayList.add(tVar);
                }
                if (this.b) {
                    tVar.b(c0951s.f5556c);
                }
                break;
            default:
                String str = GalleryContainerManager.f15485s;
                GalleryContainerManager galleryContainerManager = (GalleryContainerManager) this.f5537c;
                com.android.camera.litegallery.a aVar = (com.android.camera.litegallery.a) this.d;
                int iC = galleryContainerManager.c(aVar);
                StringBuilder sbG = Mf.f.g(iC, "onRealJpegLoadSucess positionInList: ", ", listener: ");
                sbG.append(galleryContainerManager.f15492i);
                Log.d(GalleryContainerManager.f15485s, sbG.toString(), new Object[0]);
                if (galleryContainerManager.f15492i != null) {
                    if ((aVar.f15537a & 32) != 32) {
                        galleryContainerManager.f15492i.K9(iC, this.b);
                    } else {
                        int i10 = aVar.f15537a;
                        aVar.f15537a &= -33;
                        String str2 = com.android.camera.litegallery.a.f15536j;
                        StringBuilder sbG2 = Mf.f.g(i10, "setNeedDelayNotifyItemInserted: oldState: ", ", newState: ");
                        sbG2.append(aVar.f15537a);
                        Log.d(str2, sbG2.toString(), new Object[0]);
                        galleryContainerManager.f15492i.U7(iC, true);
                    }
                }
                break;
        }
    }
}
