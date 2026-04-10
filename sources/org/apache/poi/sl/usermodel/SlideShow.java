package org.apache.poi.sl.usermodel;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface SlideShow {
    MasterSheet createMasterSheet() throws IOException;

    Slide createSlide() throws IOException;

    MasterSheet[] getMasterSheet();

    Resources getResources();

    Slide[] getSlides();
}
