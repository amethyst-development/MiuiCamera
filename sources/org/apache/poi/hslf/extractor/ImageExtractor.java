package org.apache.poi.hslf.extractor;

import K2.j;
import com.faceunity.toolbox.media.FUMediaConstants;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.usermodel.PictureData;
import org.apache.poi.hslf.usermodel.SlideShow;

/* JADX INFO: loaded from: classes7.dex */
public final class ImageExtractor {
    public static void main(String[] strArr) throws IOException {
        String str;
        if (strArr.length < 1) {
            PrintStream printStream = System.err;
            printStream.println("Usage:");
            printStream.println("\tImageExtractor <file>");
            return;
        }
        PictureData[] pictureData = new SlideShow(new HSLFSlideShow(strArr[0])).getPictureData();
        for (int i10 = 0; i10 < pictureData.length; i10++) {
            PictureData pictureData2 = pictureData[i10];
            byte[] data = pictureData2.getData();
            switch (pictureData2.getType()) {
                case 2:
                    str = ".emf";
                    FileOutputStream fileOutputStream = new FileOutputStream(j.g(i10, "pict_", str));
                    fileOutputStream.write(data);
                    fileOutputStream.close();
                    break;
                case 3:
                    str = ".wmf";
                    FileOutputStream fileOutputStream2 = new FileOutputStream(j.g(i10, "pict_", str));
                    fileOutputStream2.write(data);
                    fileOutputStream2.close();
                    break;
                case 4:
                    str = ".pict";
                    FileOutputStream fileOutputStream22 = new FileOutputStream(j.g(i10, "pict_", str));
                    fileOutputStream22.write(data);
                    fileOutputStream22.close();
                    break;
                case 5:
                    str = FUMediaConstants.IMAGE_FORMAT_JPG;
                    FileOutputStream fileOutputStream222 = new FileOutputStream(j.g(i10, "pict_", str));
                    fileOutputStream222.write(data);
                    fileOutputStream222.close();
                    break;
                case 6:
                    str = FUMediaConstants.IMAGE_FORMAT_PNG;
                    FileOutputStream fileOutputStream2222 = new FileOutputStream(j.g(i10, "pict_", str));
                    fileOutputStream2222.write(data);
                    fileOutputStream2222.close();
                    break;
                case 7:
                    str = ".dib";
                    FileOutputStream fileOutputStream22222 = new FileOutputStream(j.g(i10, "pict_", str));
                    fileOutputStream22222.write(data);
                    fileOutputStream22222.close();
                    break;
            }
        }
    }
}
