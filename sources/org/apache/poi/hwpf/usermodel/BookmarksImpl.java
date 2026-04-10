package org.apache.poi.hwpf.usermodel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.apache.poi.hwpf.model.BookmarksTables;
import org.apache.poi.hwpf.model.GenericPropertyNode;
import org.apache.poi.hwpf.model.PropertyNode;

/* JADX INFO: loaded from: classes7.dex */
public class BookmarksImpl implements Bookmarks {
    private final BookmarksTables bookmarksTables;
    private Map<Integer, List<GenericPropertyNode>> sortedDescriptors = null;
    private int[] sortedStartPositions = null;

    public final class BookmarkImpl implements Bookmark {
        private final GenericPropertyNode first;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || BookmarkImpl.class != obj.getClass()) {
                return false;
            }
            BookmarkImpl bookmarkImpl = (BookmarkImpl) obj;
            GenericPropertyNode genericPropertyNode = this.first;
            if (genericPropertyNode == null) {
                if (bookmarkImpl.first != null) {
                    return false;
                }
            } else if (!genericPropertyNode.equals(bookmarkImpl.first)) {
                return false;
            }
            return true;
        }

        @Override // org.apache.poi.hwpf.usermodel.Bookmark
        public int getEnd() {
            try {
                return BookmarksImpl.this.bookmarksTables.getDescriptorLim(BookmarksImpl.this.bookmarksTables.getDescriptorFirstIndex(this.first)).getStart();
            } catch (IndexOutOfBoundsException unused) {
                return this.first.getEnd();
            }
        }

        @Override // org.apache.poi.hwpf.usermodel.Bookmark
        public String getName() {
            try {
                return BookmarksImpl.this.bookmarksTables.getName(BookmarksImpl.this.bookmarksTables.getDescriptorFirstIndex(this.first));
            } catch (ArrayIndexOutOfBoundsException unused) {
                return "";
            }
        }

        @Override // org.apache.poi.hwpf.usermodel.Bookmark
        public int getStart() {
            return this.first.getStart();
        }

        public int hashCode() {
            GenericPropertyNode genericPropertyNode = this.first;
            return (genericPropertyNode == null ? 0 : genericPropertyNode.hashCode()) + 31;
        }

        @Override // org.apache.poi.hwpf.usermodel.Bookmark
        public void setName(String str) {
            BookmarksImpl.this.bookmarksTables.setName(BookmarksImpl.this.bookmarksTables.getDescriptorFirstIndex(this.first), str);
        }

        public String toString() {
            return "Bookmark [" + getStart() + "; " + getEnd() + "): name: " + getName();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private BookmarkImpl(GenericPropertyNode genericPropertyNode) {
            this.first = genericPropertyNode;
        }
    }

    public BookmarksImpl(BookmarksTables bookmarksTables) {
        this.bookmarksTables = bookmarksTables;
        reset();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Bookmark getBookmark(GenericPropertyNode genericPropertyNode) {
        return new BookmarkImpl(genericPropertyNode);
    }

    private void reset() {
        this.sortedDescriptors = null;
        this.sortedStartPositions = null;
    }

    private void updateSortedDescriptors() {
        if (this.sortedDescriptors != null) {
            return;
        }
        HashMap map = new HashMap();
        int i10 = 0;
        for (int i11 = 0; i11 < this.bookmarksTables.getDescriptorsFirstCount(); i11++) {
            GenericPropertyNode descriptorFirst = this.bookmarksTables.getDescriptorFirst(i11);
            Integer numValueOf = Integer.valueOf(descriptorFirst.getStart());
            List linkedList = (List) map.get(numValueOf);
            if (linkedList == null) {
                linkedList = new LinkedList();
                map.put(numValueOf, linkedList);
            }
            linkedList.add(descriptorFirst);
        }
        int[] iArr = new int[map.size()];
        for (Map.Entry entry : map.entrySet()) {
            int i12 = i10 + 1;
            iArr[i10] = ((Integer) entry.getKey()).intValue();
            ArrayList arrayList = new ArrayList((Collection) entry.getValue());
            Collections.sort(arrayList, PropertyNode.EndComparator.instance);
            entry.setValue(arrayList);
            i10 = i12;
        }
        Arrays.sort(iArr);
        this.sortedDescriptors = map;
        this.sortedStartPositions = iArr;
    }

    public void afterDelete(int i10, int i11) {
        this.bookmarksTables.afterDelete(i10, i11);
        reset();
    }

    public void afterInsert(int i10, int i11) {
        this.bookmarksTables.afterInsert(i10, i11);
        reset();
    }

    public List<Bookmark> getBookmarksAt(int i10) {
        updateSortedDescriptors();
        List<GenericPropertyNode> list = this.sortedDescriptors.get(Integer.valueOf(i10));
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<GenericPropertyNode> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(getBookmark(it.next()));
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Override // org.apache.poi.hwpf.usermodel.Bookmarks
    public int getBookmarksCount() {
        return this.bookmarksTables.getDescriptorsFirstCount();
    }

    @Override // org.apache.poi.hwpf.usermodel.Bookmarks
    public Map<Integer, List<Bookmark>> getBookmarksStartedBetween(int i10, int i11) {
        updateSortedDescriptors();
        int iBinarySearch = Arrays.binarySearch(this.sortedStartPositions, i10);
        if (iBinarySearch < 0) {
            iBinarySearch = -(iBinarySearch + 1);
        }
        int iBinarySearch2 = Arrays.binarySearch(this.sortedStartPositions, i11);
        if (iBinarySearch2 < 0) {
            iBinarySearch2 = -(iBinarySearch2 + 1);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        while (iBinarySearch < iBinarySearch2) {
            int i12 = this.sortedStartPositions[iBinarySearch];
            if (i12 >= i10) {
                if (i12 >= i11) {
                    break;
                }
                List<Bookmark> bookmarksAt = getBookmarksAt(i12);
                if (bookmarksAt != null) {
                    linkedHashMap.put(Integer.valueOf(i12), bookmarksAt);
                }
            }
            iBinarySearch++;
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    @Override // org.apache.poi.hwpf.usermodel.Bookmarks
    public void remove(int i10) {
        this.bookmarksTables.remove(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.hwpf.usermodel.Bookmarks
    public Bookmark getBookmark(int i10) {
        return getBookmark(this.bookmarksTables.getDescriptorFirst(i10));
    }
}
