package org.apache.poi.sl.usermodel;

/* JADX INFO: loaded from: classes7.dex */
public interface Slide extends Sheet {
    boolean getFollowMasterBackground();

    boolean getFollowMasterColourScheme();

    boolean getFollowMasterObjects();

    Notes getNotes();

    void setFollowMasterBackground(boolean z4);

    void setFollowMasterColourScheme(boolean z4);

    void setFollowMasterObjects(boolean z4);

    void setNotes(Notes notes);
}
