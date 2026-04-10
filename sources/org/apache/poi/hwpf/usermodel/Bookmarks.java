package org.apache.poi.hwpf.usermodel;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public interface Bookmarks {
    Bookmark getBookmark(int i10) throws IndexOutOfBoundsException;

    int getBookmarksCount();

    Map<Integer, List<Bookmark>> getBookmarksStartedBetween(int i10, int i11);

    void remove(int i10);
}
