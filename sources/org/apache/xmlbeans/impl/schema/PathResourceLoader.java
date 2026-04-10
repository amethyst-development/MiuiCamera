package org.apache.xmlbeans.impl.schema;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import org.apache.xmlbeans.ResourceLoader;

/* JADX INFO: loaded from: classes7.dex */
public class PathResourceLoader implements ResourceLoader {
    private ResourceLoader[] _path;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PathResourceLoader(ResourceLoader[] resourceLoaderArr) throws IOException {
        ResourceLoader[] resourceLoaderArr2 = new ResourceLoader[resourceLoaderArr.length];
        this._path = resourceLoaderArr2;
        System.arraycopy(resourceLoaderArr, 0, resourceLoaderArr2, 0, resourceLoaderArr2.length);
    }

    @Override // org.apache.xmlbeans.ResourceLoader
    public void close() {
        int i10 = 0;
        while (true) {
            ResourceLoader[] resourceLoaderArr = this._path;
            if (i10 >= resourceLoaderArr.length) {
                return;
            }
            try {
                resourceLoaderArr[i10].close();
            } catch (Exception unused) {
            }
            i10++;
        }
    }

    @Override // org.apache.xmlbeans.ResourceLoader
    public InputStream getResourceAsStream(String str) {
        int i10 = 0;
        while (true) {
            ResourceLoader[] resourceLoaderArr = this._path;
            if (i10 >= resourceLoaderArr.length) {
                return null;
            }
            InputStream resourceAsStream = resourceLoaderArr[i10].getResourceAsStream(str);
            if (resourceAsStream != null) {
                return resourceAsStream;
            }
            i10++;
        }
    }

    public PathResourceLoader(File[] fileArr) {
        ArrayList arrayList = new ArrayList();
        for (File file : fileArr) {
            try {
                arrayList.add(new FileResourceLoader(file));
            } catch (IOException unused) {
            }
        }
        this._path = (ResourceLoader[]) arrayList.toArray(new ResourceLoader[arrayList.size()]);
    }
}
