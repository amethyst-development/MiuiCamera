package org.dom4j.tree;

import java.util.Iterator;
import org.dom4j.Element;

/* JADX INFO: loaded from: classes7.dex */
public class ElementIterator extends FilterIterator {
    public ElementIterator(Iterator it) {
        super(it);
    }

    @Override // org.dom4j.tree.FilterIterator
    public boolean matches(Object obj) {
        return obj instanceof Element;
    }
}
