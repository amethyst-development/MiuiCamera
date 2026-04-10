package com.xiaomi.milive.data;

import A.C0555e3;
import A.W;
import A.X;
import A3.H2;
import Bg.l;
import Oc.b;
import Xb.t;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import d0.k;
import hf.C2712j;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class LiveWorkspaceItem {
    private static final String DELETE_MARKED = "d_";
    private static final String LIVE_VIDEO_INFO = "info.json";
    private static final String TAG = "LiveWorkspaceItem";
    private static final String TIME_MARKED = "t";
    private static final String VIDEO_NAME = "video_name";
    private String mFolderPath;
    private boolean mHasOriginalSound;
    private boolean mIsVideoAbandon;
    private String mItemId;
    private long mLastModifiedTime;
    private List<k> mSegmentData;
    private String mTemplateId;
    private String mTimeUpdatePath;
    private VideoSegmentBean mVideoSegment;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private LiveWorkspaceItem() {
        this.mTemplateId = "";
    }

    public static LiveWorkspaceItem createNew(String str) {
        return new LiveWorkspaceItem(str);
    }

    private void deleteNewFiles(File file) {
        String strL;
        ArrayList<File> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        try {
            strL = t.l(file);
        } catch (IOException e) {
            Log.e(TAG, X.h(e, new StringBuilder("deleteNewFiles: ")), new Object[0]);
            strL = null;
        }
        if (C0555e3.a(strL)) {
            for (LiveVideoClip liveVideoClip : ((VideoSegmentBean) C0555e3.b(VideoSegmentBean.class, strL)).getClipList()) {
                arrayList2.add(liveVideoClip.getPath());
                arrayList2.add(liveVideoClip.getThumbPath());
            }
        }
        File[] fileArrListFiles = new File(this.mFolderPath).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (!arrayList2.contains(file2.getPath()) && !file2.getName().contains(LIVE_VIDEO_INFO)) {
                arrayList.add(file2);
            }
        }
        for (File file3 : arrayList) {
            if (file3.exists()) {
                C2712j.I(file3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$removeSelf$1(boolean z4) {
        Log.d(TAG, "removeSelf", new Object[0]);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mFolderPath);
        File file = new File(W.h(sb2, File.separator, LIVE_VIDEO_INFO));
        if (file.exists() && z4) {
            deleteNewFiles(file);
            return;
        }
        File file2 = new File(this.mFolderPath);
        if (file2.exists()) {
            C2712j.I(file2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$restoreFromFolder$0(File file, File file2) {
        return Long.compare(file.lastModified(), file2.lastModified());
    }

    public static LiveWorkspaceItem restoreByParseFolder(String str) {
        LiveWorkspaceItem liveWorkspaceItem = new LiveWorkspaceItem();
        if (liveWorkspaceItem.restoreFromFolder(str)) {
            return liveWorkspaceItem;
        }
        return null;
    }

    private boolean restoreFromFolder(String str) {
        String strL;
        File file = new File(str);
        String name = file.getName();
        try {
            this.mItemId = name;
            String[] strArrSplit = name.split("\\_");
            if (strArrSplit.length == 0) {
                return false;
            }
            this.mTemplateId = strArrSplit[0];
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (file2.getName().startsWith(DELETE_MARKED)) {
                    C2712j.I(file2);
                } else {
                    arrayList.add(file2);
                }
            }
            Collections.sort(arrayList, new a());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            this.mTimeUpdatePath = W.h(sb2, File.separator, TIME_MARKED);
            File file3 = new File(this.mTimeUpdatePath);
            if (file3.exists()) {
                this.mLastModifiedTime = file3.lastModified();
            } else {
                this.mLastModifiedTime = ((File) H2.f(1, arrayList)).lastModified();
            }
            for (File file4 : fileArrListFiles) {
                if (file4.exists() && file4.getName().contains(LIVE_VIDEO_INFO)) {
                    try {
                        strL = t.l(file4);
                    } catch (IOException e) {
                        Log.e(TAG, "restoreFromFolder: read " + file4.getName() + " failed! " + e.getMessage(), new Object[0]);
                        strL = null;
                    }
                    if (C0555e3.a(strL)) {
                        this.mVideoSegment = (VideoSegmentBean) C0555e3.b(VideoSegmentBean.class, strL);
                    }
                }
            }
            this.mFolderPath = str;
            if (this.mVideoSegment != null) {
                return true;
            }
            removeSelf(false);
            return false;
        } catch (Exception e2) {
            Log.w(TAG, e2);
            return false;
        }
    }

    public void deleteLastClip() {
        VideoSegmentBean videoSegmentBean = this.mVideoSegment;
        if (videoSegmentBean == null || videoSegmentBean.getClipList().size() == 0) {
            return;
        }
        this.mVideoSegment.getClipList().remove(r1.size() - 1);
    }

    public int getFileNameFirstStr(File file) {
        try {
            return Integer.parseInt(file.getName().substring(0, 1));
        } catch (Exception unused) {
            return -1;
        }
    }

    public String getFolderPath() {
        return this.mFolderPath;
    }

    public String getItemId() {
        return this.mItemId;
    }

    public long getLastModifiedTime() {
        return this.mLastModifiedTime;
    }

    public String getLastThumbPath() {
        LiveVideoClip liveVideoClip = this.mVideoSegment.getClipList().get(0);
        return liveVideoClip == null ? "" : liveVideoClip.getThumbPath();
    }

    public String getRawInfoPath() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mFolderPath);
        return W.h(sb2, File.separator, "raw_info");
    }

    public List<k> getSegmentData() {
        return this.mSegmentData;
    }

    public String getTemplateId() {
        return this.mTemplateId;
    }

    public long getTotalDuration() {
        VideoSegmentBean videoSegmentBean = this.mVideoSegment;
        long duration = 0;
        if (videoSegmentBean != null && videoSegmentBean.getClipList().size() != 0) {
            Iterator<LiveVideoClip> it = this.mVideoSegment.getClipList().iterator();
            while (it.hasNext()) {
                duration += it.next().getDuration();
            }
        }
        return duration;
    }

    public String getVideoNamePath() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mFolderPath);
        return W.h(sb2, File.separator, VIDEO_NAME);
    }

    public VideoSegmentBean getVideoSegment() {
        return this.mVideoSegment;
    }

    public boolean hasOriginalSound() {
        return this.mHasOriginalSound;
    }

    public boolean isVideoAbandon() {
        return this.mIsVideoAbandon;
    }

    public void removeSelf(boolean z4) {
        l.u(CameraSchedulers.sCameraSetupScheduler, new b(this, z4, 1));
    }

    public void saveWorkspace() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mFolderPath);
        try {
            C0555e3.d(this.mVideoSegment, new File(W.h(sb2, File.separator, LIVE_VIDEO_INFO)));
        } catch (IOException e) {
            Log.e(TAG, X.h(e, new StringBuilder("saveWorkspace: ")), new Object[0]);
        }
    }

    public void setOriginalSound(boolean z4) {
        this.mHasOriginalSound = z4;
    }

    public void setSegmentData(List<k> list) {
        this.mSegmentData = list;
    }

    public void setVideoAbandon(boolean z4) {
        this.mIsVideoAbandon = z4;
    }

    private LiveWorkspaceItem(String str) {
        this.mTemplateId = "";
        this.mItemId = this.mTemplateId + "_" + System.currentTimeMillis();
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        sbG.append(this.mItemId);
        this.mFolderPath = sbG.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.mFolderPath);
        this.mTimeUpdatePath = W.h(sb2, File.separator, TIME_MARKED);
        this.mVideoSegment = new VideoSegmentBean();
    }
}
