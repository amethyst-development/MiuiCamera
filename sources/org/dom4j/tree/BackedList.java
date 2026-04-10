package org.dom4j.tree;

import A3.H2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.dom4j.IllegalAddException;
import org.dom4j.Node;

/* JADX INFO: loaded from: classes7.dex */
public class BackedList extends ArrayList {
    private AbstractBranch branch;
    private List branchContent;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BackedList(AbstractBranch abstractBranch, List list) {
        this(abstractBranch, list, list.size());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        this.branch.addNode(asNode(obj));
        return super.add(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        ensureCapacity(collection.size() + size());
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            add(it.next());
            size--;
        }
        return size != 0;
    }

    public void addLocal(Object obj) {
        super.add(obj);
    }

    public Node asNode(Object obj) {
        if (obj instanceof Node) {
            return (Node) obj;
        }
        StringBuffer stringBuffer = new StringBuffer("This list must contain instances of Node. Invalid type: ");
        stringBuffer.append(obj);
        throw new IllegalAddException(stringBuffer.toString());
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        for (Object obj : this) {
            this.branchContent.remove(obj);
            this.branch.childRemoved(asNode(obj));
        }
        super.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        this.branch.removeNode(asNode(obj));
        return super.remove(obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        int iIndexOf = this.branchContent.indexOf(get(i10));
        if (iIndexOf < 0) {
            iIndexOf = i10 == 0 ? 0 : Integer.MAX_VALUE;
        }
        if (iIndexOf < this.branchContent.size()) {
            this.branch.removeNode(asNode(get(i10)));
            this.branch.addNode(iIndexOf, asNode(obj));
        } else {
            this.branch.removeNode(asNode(get(i10)));
            this.branch.addNode(asNode(obj));
        }
        this.branch.childAdded(asNode(obj));
        return super.set(i10, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BackedList(AbstractBranch abstractBranch, List list, int i10) {
        super(i10);
        this.branch = abstractBranch;
        this.branchContent = list;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        int iIndexOf;
        int size = size();
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(H2.h(i10, "Index value: ", " is less than zero"));
        }
        if (i10 > size) {
            StringBuffer stringBuffer = new StringBuffer("Index value: ");
            stringBuffer.append(i10);
            stringBuffer.append(" cannot be greater than the size: ");
            stringBuffer.append(size);
            throw new IndexOutOfBoundsException(stringBuffer.toString());
        }
        if (size == 0) {
            iIndexOf = this.branchContent.size();
        } else if (i10 < size) {
            iIndexOf = this.branchContent.indexOf(get(i10));
        } else {
            iIndexOf = this.branchContent.indexOf(get(size - 1)) + 1;
        }
        this.branch.addNode(iIndexOf, asNode(obj));
        super.add(i10, obj);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        Object objRemove = super.remove(i10);
        if (objRemove != null) {
            this.branch.removeNode(asNode(objRemove));
        }
        return objRemove;
    }

    public BackedList(AbstractBranch abstractBranch, List list, List list2) {
        super(list2);
        this.branch = abstractBranch;
        this.branchContent = list;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        ensureCapacity(collection.size() + size());
        int size = size();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            add(i10, it.next());
            size--;
            i10++;
        }
        return size != 0;
    }
}
