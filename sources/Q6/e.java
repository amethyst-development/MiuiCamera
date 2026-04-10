package Q6;

import O6.E;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.spi.FileSystemProvider;
import java.util.ServiceLoader;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends E<Path> {
    public static final boolean d;

    static {
        File[] fileArrListRoots = File.listRoots();
        int length = fileArrListRoots.length;
        boolean z4 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            String path = fileArrListRoots[i10].getPath();
            if (path.length() >= 2 && Character.isLetter(path.charAt(0)) && path.charAt(1) == ':') {
                z4 = true;
                break;
            }
            i10++;
        }
        d = z4;
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Class<?> cls = this.f6034a;
        if (!abstractC3748i.P(EnumC3751l.VALUE_STRING)) {
            gVar.C(Path.class, abstractC3748i);
            throw null;
        }
        String strC = abstractC3748i.C();
        if (strC.indexOf(58) < 0) {
            return Paths.get(strC, new String[0]);
        }
        if (d && strC.length() >= 2 && Character.isLetter(strC.charAt(0)) && strC.charAt(1) == ':') {
            return Paths.get(strC, new String[0]);
        }
        try {
            URI uri = new URI(strC);
            try {
                return Paths.get(uri);
            } catch (FileSystemNotFoundException e) {
                try {
                    String scheme = uri.getScheme();
                    for (FileSystemProvider fileSystemProvider : ServiceLoader.load(FileSystemProvider.class)) {
                        if (fileSystemProvider.getScheme().equalsIgnoreCase(scheme)) {
                            return fileSystemProvider.getPath(uri);
                        }
                    }
                    throw null;
                } catch (Throwable e2) {
                    e2.addSuppressed(e2);
                    throw null;
                }
            } finally {
                gVar.w(cls, e2);
            }
        } catch (URISyntaxException e22) {
            throw null;
        }
    }
}
