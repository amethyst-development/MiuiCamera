package org.apache.xmlbeans.impl.schema;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class SchemaDependencies {
    private Map _dependencies = new HashMap();
    private Map _contributions = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SchemaDependencies() {
    }

    public Set computeTransitiveClosure(List list) {
        ArrayList arrayList = new ArrayList(list);
        HashSet hashSet = new HashSet(list);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Set<String> set = (Set) this._dependencies.get(arrayList.get(i10));
            if (set != null) {
                for (String str : set) {
                    if (!hashSet.contains(str)) {
                        arrayList.add(str);
                        hashSet.add(str);
                    }
                }
            }
        }
        return hashSet;
    }

    public List getFilesTouched(Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.addAll((List) this._contributions.get(it.next()));
        }
        return arrayList;
    }

    public List getNamespacesTouched(Set set) {
        ArrayList arrayList = new ArrayList();
        for (String str : this._contributions.keySet()) {
            List list = (List) this._contributions.get(str);
            for (int i10 = 0; i10 < list.size(); i10++) {
                if (set.contains(list.get(i10))) {
                    arrayList.add(str);
                }
            }
        }
        return arrayList;
    }

    public boolean isFileRepresented(String str) {
        Iterator it = this._contributions.values().iterator();
        while (it.hasNext()) {
            if (((List) it.next()).contains(str)) {
                return true;
            }
        }
        return false;
    }

    public void registerContribution(String str, String str2) {
        List arrayList = (List) this._contributions.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            this._contributions.put(str, arrayList);
        }
        arrayList.add(str2);
    }

    public void registerDependency(String str, String str2) {
        Set hashSet = (Set) this._dependencies.get(str2);
        if (hashSet == null) {
            hashSet = new HashSet();
            this._dependencies.put(str2, hashSet);
        }
        hashSet.add(str);
    }

    public SchemaDependencies(SchemaDependencies schemaDependencies, Set set) {
        for (String str : schemaDependencies._dependencies.keySet()) {
            if (!set.contains(str)) {
                HashSet hashSet = new HashSet();
                this._dependencies.put(str, hashSet);
                for (String str2 : (Set) schemaDependencies._dependencies.get(str)) {
                    if (!set.contains(str2)) {
                        hashSet.add(str2);
                    }
                }
            }
        }
        for (String str3 : schemaDependencies._contributions.keySet()) {
            if (!set.contains(str3)) {
                ArrayList arrayList = new ArrayList();
                this._contributions.put(str3, arrayList);
                Iterator it = ((List) schemaDependencies._contributions.get(str3)).iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            }
        }
    }
}
