package ce;

import We.s;
import androidx.annotation.NonNull;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUBundleData;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import jd.EnumC2816a;
import md.C2975a;
import wd.C3600a;

/* JADX INFO: loaded from: classes6.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentFu2Emoticon f11826a;
    public final C2975a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ad.c f11827c;
    public Scene d;
    public final C3600a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f11828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f11829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Avatar f11832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f11833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11834l;

    public q(FragmentFu2Emoticon fragmentFu2Emoticon) {
        HashMap map;
        C3600a c3600a = new C3600a();
        this.e = c3600a;
        this.f11828f = new ArrayList();
        this.f11830h = 0;
        this.f11831i = 0;
        this.f11833k = false;
        this.f11826a = fragmentFu2Emoticon;
        Avatar avatar = Gd.d.f3091h.d;
        this.f11832j = avatar;
        Kd.a aVarD = c3600a.f29915a.d(avatar);
        if (aVarD == null) {
            Cc.b.b(4, "SceneAvatarData", "getSceneStateBean mAnimationParseBean isEmpty");
            map = null;
        } else {
            map = aVarD.f4365a;
        }
        this.f11829g = map;
        this.f11827c = new Ad.c();
        if (C2975a.d == null) {
            synchronized (C2975a.class) {
                try {
                    if (C2975a.d == null) {
                        C2975a.d = new C2975a();
                    }
                    s sVar = s.f9920a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C2975a c2975a = C2975a.d;
        kotlin.jvm.internal.l.c(c2975a);
        this.b = c2975a;
        c2975a.b = new n(this);
    }

    public static Avatar a(@NonNull Avatar avatar) {
        Avatar avatarClone = avatar.clone();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (EnumC2816a enumC2816a : EnumC2816a.values()) {
            hashSet.add(enumC2816a.name());
        }
        for (FUBundleData fUBundleData : avatarClone.getComponents()) {
            if (!hashSet.contains(fUBundleData.getName())) {
                arrayList.add(fUBundleData);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            avatarClone.removeComponent((FUBundleData) it.next());
        }
        arrayList.clear();
        hashSet.clear();
        avatarClone.blendShape.setEnableExpressionBlend(false);
        return avatarClone;
    }
}
