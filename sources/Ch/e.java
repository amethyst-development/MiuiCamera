package Ch;

import android.content.Context;
import android.view.LayoutInflater;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class e extends d {
    public final ArrayList d;
    public final HashMap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f1807f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1808g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1809h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f1810i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f1811j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HashMap f1812k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f1813l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1814m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1815n;

    public e(Context context, boolean z4) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = new HashMap();
        this.f1807f = new HashMap();
        this.f1808g = new HashMap();
        this.f1809h = false;
        this.f1810i = new HashMap();
        this.f1814m = true;
        this.f1815n = true;
        this.b = LayoutInflater.from(context);
        this.f1803a = arrayList;
        this.f1811j = z4;
    }

    @Override // Ch.d
    public final h a(int i10) {
        return (h) this.d.get(i10);
    }

    /* JADX DEBUG: Method merged with bridge method: getItem(I)Ljava/lang/Object; */
    @Override // Ch.d, android.widget.Adapter
    /* JADX INFO: renamed from: b */
    public final miuix.appcompat.internal.view.menu.f getItem(int i10) {
        return ((h) this.d.get(i10)).f1818a;
    }

    public final void c(HashMap map) {
        if (map == null) {
            return;
        }
        this.f1812k = map;
        HashMap map2 = this.f1808g;
        map2.clear();
        for (Integer num : map.keySet()) {
            num.getClass();
            map2.put(num, (Boolean) map.get(num));
        }
        this.f1814m = true;
    }

    public final void d(HashMap map) {
        if (map == null) {
            return;
        }
        this.f1813l = map;
        HashMap map2 = this.f1810i;
        map2.clear();
        for (Integer num : map.keySet()) {
            num.getClass();
            map2.put(num, (Boolean[]) map.get(num));
        }
        this.f1815n = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(miuix.appcompat.internal.view.menu.d dVar) {
        HashMap map;
        ArrayList arrayList;
        HashMap map2;
        ArrayList<miuix.appcompat.internal.view.menu.f> arrayListM;
        ArrayList arrayList2;
        HashMap map3;
        HashMap map4;
        ArrayList arrayList3;
        ArrayList<miuix.appcompat.internal.view.menu.f> arrayList4;
        ArrayList arrayList5;
        HashMap map5;
        ArrayList arrayList6;
        miuix.appcompat.internal.view.menu.j jVar;
        boolean z4;
        int i10;
        HashMap map6;
        ArrayList<miuix.appcompat.internal.view.menu.f> arrayList7;
        HashMap map7 = this.f1812k;
        if (map7 != null && this.f1808g != null && !this.f1814m) {
            c(map7);
        }
        HashMap map8 = this.f1813l;
        HashMap map9 = this.f1810i;
        if (map8 != null && map9 != null && !this.f1815n) {
            d(map8);
        }
        if (dVar != null && (map = this.e) != null && (arrayList = this.d) != null && (map2 = this.f1807f) != null) {
            arrayList.clear();
            map.clear();
            map2.clear();
            if (this.f1811j) {
                dVar.j();
                arrayListM = dVar.f25423j;
            } else {
                arrayListM = dVar.m();
            }
            ArrayList arrayList8 = new ArrayList();
            int i11 = -1;
            if (arrayListM != null) {
                ArrayList arrayList9 = new ArrayList();
                int i12 = 0;
                while (i12 < arrayListM.size()) {
                    miuix.appcompat.internal.view.menu.f fVar = arrayListM.get(i12);
                    int i13 = fVar.b;
                    if (!arrayList8.contains(Integer.valueOf(i13))) {
                        arrayList8.add(Integer.valueOf(i13));
                    }
                    ArrayList arrayList10 = (ArrayList) map2.get(Integer.valueOf(i13));
                    if (arrayList10 == null) {
                        arrayList10 = new ArrayList();
                    }
                    boolean zHasSubMenu = fVar.hasSubMenu();
                    i iVar = new i(fVar);
                    iVar.f1819c = zHasSubMenu;
                    arrayList10.add(iVar);
                    map2.put(Integer.valueOf(i13), arrayList10);
                    int i14 = fVar.f25439a;
                    if (!zHasSubMenu || (jVar = fVar.f25451p) == null || i14 == i11) {
                        arrayList4 = arrayListM;
                        arrayList5 = arrayList;
                        map5 = map2;
                        arrayList6 = null;
                    } else {
                        arrayList6 = new ArrayList();
                        ArrayList<miuix.appcompat.internal.view.menu.f> arrayListM2 = jVar.m();
                        if (arrayListM2 != null && arrayListM2.size() != 0) {
                            Boolean[] boolArr = (Boolean[]) map9.get(Integer.valueOf(i14));
                            if (boolArr == null) {
                                boolArr = new Boolean[arrayListM2.size()];
                                arrayList4 = arrayListM;
                            } else {
                                arrayList4 = arrayListM;
                                if (boolArr.length != arrayListM2.size()) {
                                    boolArr = new Boolean[arrayListM2.size()];
                                } else {
                                    z4 = false;
                                    arrayList5 = arrayList;
                                    i10 = 0;
                                    while (i10 < arrayListM2.size()) {
                                        miuix.appcompat.internal.view.menu.f fVar2 = arrayListM2.get(i10);
                                        if (z4) {
                                            boolArr[i10] = Boolean.valueOf(fVar2.isChecked());
                                        }
                                        boolean z7 = z4;
                                        i iVar2 = new i(fVar2);
                                        if (fVar2 == null || !fVar2.isCheckable()) {
                                            map6 = map2;
                                            arrayList7 = arrayListM2;
                                        } else {
                                            arrayList7 = arrayListM2;
                                            map6 = map2;
                                            iVar2.d = Boolean.TRUE.equals(boolArr[i10]) ? f.f1817c : f.b;
                                            boolean zA = iVar2.a();
                                            if (fVar2.isChecked() != zA) {
                                                fVar2.setChecked(zA);
                                            }
                                        }
                                        arrayList6.add(iVar2);
                                        i10++;
                                        z4 = z7;
                                        arrayListM2 = arrayList7;
                                        map2 = map6;
                                    }
                                    map5 = map2;
                                    map9.put(Integer.valueOf(i14), boolArr);
                                }
                            }
                            z4 = true;
                            arrayList5 = arrayList;
                            i10 = 0;
                            while (i10 < arrayListM2.size()) {
                            }
                            map5 = map2;
                            map9.put(Integer.valueOf(i14), boolArr);
                        }
                    }
                    if (zHasSubMenu) {
                        boolean z10 = false;
                        if (arrayList6 != null && !arrayList6.isEmpty()) {
                            Iterator it = arrayList6.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                miuix.appcompat.internal.view.menu.f fVar3 = ((h) it.next()).f1818a;
                                if (fVar3 != null && fVar3.isVisible()) {
                                    z10 = true;
                                    break;
                                }
                            }
                        }
                        if (!z10) {
                            arrayList9.add(fVar);
                        }
                    }
                    if (arrayList6 != null) {
                        i iVar3 = new i(fVar);
                        iVar3.e = true;
                        arrayList6.add(0, iVar3);
                        arrayList6.add(1, new g());
                        k kVar = new k(this.b, arrayList6, map9);
                        kVar.f1804c = this.f1804c;
                        map.put(Integer.valueOf(i14), kVar);
                    }
                    i12++;
                    arrayListM = arrayList4;
                    arrayList = arrayList5;
                    map2 = map5;
                    i11 = -1;
                }
                arrayList2 = arrayList;
                map3 = map2;
                Iterator it2 = arrayList9.iterator();
                while (it2.hasNext()) {
                    ((miuix.appcompat.internal.view.menu.f) it2.next()).setVisible(false);
                }
                arrayList9.clear();
            } else {
                arrayList2 = arrayList;
                map3 = map2;
            }
            int i15 = 0;
            while (i15 < arrayList8.size()) {
                HashMap map10 = map3;
                ArrayList<h> arrayList11 = (ArrayList) map10.get(arrayList8.get(i15));
                ArrayList arrayList12 = new ArrayList();
                if (arrayList11 != null) {
                    for (h hVar : arrayList11) {
                        miuix.appcompat.internal.view.menu.f fVar4 = hVar.f1818a;
                        if (fVar4 != null && fVar4.isVisible()) {
                            arrayList12.add(hVar);
                        }
                    }
                }
                if (arrayList12.isEmpty()) {
                    arrayList3 = arrayList2;
                } else {
                    arrayList3 = arrayList2;
                    arrayList3.addAll(arrayList2.size(), arrayList12);
                    arrayList3.add(new g());
                }
                i15++;
                map3 = map10;
                arrayList2 = arrayList3;
            }
            ArrayList arrayList13 = arrayList2;
            if (!arrayList13.isEmpty()) {
                arrayList13.remove(arrayList13.size() - 1);
            }
            if (arrayList13 != null && !arrayList13.isEmpty()) {
                for (int i16 = 0; i16 < arrayList13.size(); i16++) {
                    h hVar2 = (h) arrayList13.get(i16);
                    i iVar4 = hVar2 instanceof i ? (i) hVar2 : null;
                    miuix.appcompat.internal.view.menu.f fVar5 = iVar4 != null ? iVar4.f1818a : null;
                    HashMap map11 = this.f1808g;
                    if (fVar5 == null || !fVar5.isCheckable()) {
                        int i17 = fVar5 != null ? fVar5.f25439a : i16;
                        if (!this.f1809h) {
                            i17 = i16;
                        }
                        map11.put(Integer.valueOf(i17), Boolean.FALSE);
                    } else {
                        f fVar6 = f.b;
                        f fVar7 = f.f1817c;
                        int i18 = this.f1809h ? fVar5.f25439a : i16;
                        Boolean bool = (Boolean) map11.get(Integer.valueOf(i18));
                        map11.put(Integer.valueOf(i18), Boolean.valueOf(bool != null ? bool.booleanValue() : fVar5.isChecked()));
                        if (Boolean.TRUE.equals(map11.get(Integer.valueOf(i18)))) {
                            fVar6 = fVar7;
                        }
                        iVar4.d = fVar6;
                        boolean zA2 = iVar4.a();
                        if (fVar5.isChecked() != zA2) {
                            fVar5.setChecked(zA2);
                        }
                    }
                }
            }
            ArrayList<h> arrayList14 = this.d;
            if (arrayList14 != null && (map4 = this.e) != null) {
                ArrayList arrayList15 = new ArrayList();
                for (h hVar3 : arrayList14) {
                    miuix.appcompat.internal.view.menu.f fVar8 = hVar3.f1818a;
                    boolean z11 = false;
                    if (hVar3 instanceof i) {
                        boolean z12 = ((i) hVar3).f1819c;
                    }
                    if (fVar8 != null && fVar8.hasSubMenu()) {
                        z11 = true;
                    }
                    if (fVar8 != null && z11 && !map4.containsKey(Integer.valueOf(fVar8.f25439a))) {
                        arrayList15.add(hVar3);
                    }
                }
                Iterator it3 = arrayList15.iterator();
                while (it3.hasNext()) {
                    arrayList14.remove((h) it3.next());
                }
                arrayList15.clear();
            }
        }
        this.f1814m = false;
        this.f1815n = false;
        notifyDataSetChanged();
    }

    @Override // Ch.d, android.widget.Adapter
    public final long getItemId(int i10) {
        return ((h) this.d.get(i10)).b;
    }
}
