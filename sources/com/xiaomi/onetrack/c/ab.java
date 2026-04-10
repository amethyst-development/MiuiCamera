package com.xiaomi.onetrack.c;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
class ab implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f20038a;

    public ab(z zVar) {
        this.f20038a = zVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0076, code lost:
    
        com.xiaomi.onetrack.util.r.a("TransformChannelManager", "OTToPS,need transform data is null");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        ArrayList<y> arrayList;
        int iA;
        int i10 = 0;
        int i11 = 100;
        while (true) {
            try {
                if (com.xiaomi.onetrack.util.r.f20519a) {
                    i11 = 1000;
                }
                if (i10 < i11) {
                    ac acVarB = d.a().b();
                    if (acVarB == null || (arrayList = acVarB.f20039a) == null || arrayList.size() == 0) {
                        break;
                    }
                    this.f20038a.a(acVarB);
                    boolean zA = n.a().a(acVarB);
                    com.xiaomi.onetrack.util.r.a("TransformChannelManager", "addTransformDataToDB success:" + zA);
                    if (zA && (iA = d.a().a(acVarB.f20040c)) == 0) {
                        com.xiaomi.onetrack.util.r.a("TransformChannelManager", "删除数据不成功，deleted：" + iA);
                    }
                    if (acVarB.d) {
                        com.xiaomi.onetrack.util.r.a("TransformChannelManager", "No more records ");
                        return;
                    }
                    i10++;
                } else {
                    return;
                }
            } catch (Exception e) {
                com.xiaomi.onetrack.util.r.a("TransformChannelManager", "pSDBToOTDB e：" + e.getMessage());
                return;
            }
        }
    }
}
