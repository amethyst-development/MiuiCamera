package miuix.animation.utils;

import miuix.animation.utils.LinkNode;

/* JADX INFO: loaded from: classes6.dex */
public class LinkNode<T extends LinkNode> {
    public T next;

    public void addToTail(T t10) {
        while (this != t10) {
            LinkNode<T> linkNode = this.next;
            if (linkNode == null) {
                this.next = t10;
                return;
            }
            this = linkNode;
        }
    }

    public T destroy() {
        while (remove() != null) {
        }
        return null;
    }

    public T remove() {
        T t10 = this.next;
        this.next = null;
        return t10;
    }

    public int size() {
        int i10 = 0;
        while (true) {
            this = this.next;
            if (this == null) {
                return i10;
            }
            i10++;
        }
    }
}
