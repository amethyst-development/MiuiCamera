package org.apache.poi.poifs.filesystem;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.util.Internal;

/* JADX INFO: loaded from: classes7.dex */
@Internal
public class EntryUtils {
    public static boolean areDirectoriesIdentical(DirectoryEntry directoryEntry, DirectoryEntry directoryEntry2) {
        Entry entry;
        if (!directoryEntry.getName().equals(directoryEntry2.getName()) || directoryEntry.getEntryCount() != directoryEntry2.getEntryCount()) {
            return false;
        }
        HashMap map = new HashMap();
        for (Entry entry2 : directoryEntry) {
            String name = entry2.getName();
            if (entry2.isDirectoryEntry()) {
                map.put(name, -12345);
            } else {
                map.put(name, Integer.valueOf(((DocumentNode) entry2).getSize()));
            }
        }
        for (Entry entry3 : directoryEntry2) {
            String name2 = entry3.getName();
            if (!map.containsKey(name2)) {
                return false;
            }
            if ((entry3.isDirectoryEntry() ? -12345 : ((DocumentNode) entry3).getSize()) != ((Integer) map.get(name2)).intValue()) {
                return false;
            }
            map.remove(name2);
        }
        if (!map.isEmpty()) {
            return false;
        }
        for (Entry entry4 : directoryEntry) {
            try {
                entry = directoryEntry2.getEntry(entry4.getName());
            } catch (FileNotFoundException | IOException unused) {
            }
            if (!(entry4.isDirectoryEntry() ? areDirectoriesIdentical((DirectoryEntry) entry4, (DirectoryEntry) entry) : areDocumentsIdentical((DocumentEntry) entry4, (DocumentEntry) entry))) {
                return false;
            }
        }
        return true;
    }

    public static boolean areDocumentsIdentical(DocumentEntry documentEntry, DocumentEntry documentEntry2) throws Throwable {
        DocumentInputStream documentInputStream;
        int i10;
        boolean z4 = false;
        if (!documentEntry.getName().equals(documentEntry2.getName()) || documentEntry.getSize() != documentEntry2.getSize()) {
            return false;
        }
        DocumentInputStream documentInputStream2 = null;
        try {
            DocumentInputStream documentInputStream3 = new DocumentInputStream(documentEntry);
            try {
                documentInputStream = new DocumentInputStream(documentEntry2);
                do {
                    try {
                        int i11 = documentInputStream3.read();
                        i10 = documentInputStream.read();
                        if (i11 != i10) {
                            break;
                        }
                        if (i11 == -1) {
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        documentInputStream2 = documentInputStream3;
                        if (documentInputStream2 != null) {
                            documentInputStream2.close();
                        }
                        if (documentInputStream != null) {
                            documentInputStream.close();
                        }
                        throw th;
                    }
                } while (i10 != -1);
                z4 = true;
                documentInputStream3.close();
                documentInputStream.close();
                return z4;
            } catch (Throwable th3) {
                th = th3;
                documentInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            documentInputStream = null;
        }
    }

    @Internal
    public static void copyNodeRecursively(Entry entry, DirectoryEntry directoryEntry) throws IOException {
        if (entry.isDirectoryEntry()) {
            DirectoryEntry directoryEntryCreateDirectory = directoryEntry.createDirectory(entry.getName());
            Iterator<Entry> entries = ((DirectoryEntry) entry).getEntries();
            while (entries.hasNext()) {
                copyNodeRecursively(entries.next(), directoryEntryCreateDirectory);
            }
            return;
        }
        DocumentEntry documentEntry = (DocumentEntry) entry;
        DocumentInputStream documentInputStream = new DocumentInputStream(documentEntry);
        directoryEntry.createDocument(documentEntry.getName(), documentInputStream);
        documentInputStream.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void copyNodes(DirectoryEntry directoryEntry, DirectoryEntry directoryEntry2) throws IOException {
        Iterator<Entry> it = directoryEntry.iterator();
        while (it.hasNext()) {
            copyNodeRecursively(it.next(), directoryEntry2);
        }
    }

    public static void copyNodes(FilteringDirectoryNode filteringDirectoryNode, FilteringDirectoryNode filteringDirectoryNode2) throws IOException {
        copyNodes((DirectoryEntry) filteringDirectoryNode, (DirectoryEntry) filteringDirectoryNode2);
    }

    public static void copyNodes(DirectoryEntry directoryEntry, DirectoryEntry directoryEntry2, List<String> list) throws IOException {
        Iterator<Entry> entries = directoryEntry.getEntries();
        while (entries.hasNext()) {
            Entry next = entries.next();
            if (!list.contains(next.getName())) {
                copyNodeRecursively(next, directoryEntry2);
            }
        }
    }

    public static void copyNodes(POIFSFileSystem pOIFSFileSystem, POIFSFileSystem pOIFSFileSystem2) throws IOException {
        copyNodes(pOIFSFileSystem.getRoot(), pOIFSFileSystem2.getRoot());
    }

    public static void copyNodes(POIFSFileSystem pOIFSFileSystem, POIFSFileSystem pOIFSFileSystem2, List<String> list) throws IOException {
        copyNodes(new FilteringDirectoryNode(pOIFSFileSystem.getRoot(), list), new FilteringDirectoryNode(pOIFSFileSystem2.getRoot(), list));
    }
}
