package com.android.camera2.compat.theme.custom.mm.cinemaster.view;

import A.N2;
import A.P;
import A.b4;
import Ib.g;
import Ib.i;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.api.am;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import y9.C3706c;

/* JADX INFO: loaded from: classes2.dex */
public class MagicAdapter {
    private static final String TAG = "MagicAdapter";
    private final Map<String, String> mLabelMap;
    private final Map<String, StreamTextureView> mPlayerMap;
    private final PropertyChangeSupport mPropertyChangeSupport;
    private final boolean mRemoteControlAllowed;
    private final RequestHandler mRequestHandler;

    public static final class RequestHandler extends Handler {
        private static final int MAX_RETRY_COUNT = 5;
        private static final int MSG_START_RECORDING = 0;
        private static final int MSG_STOP_RECORDING = 1;
        private static final long REQUEST_DELAY = 1000;
        private final Map<String, StreamTextureView> mPlayerMap;

        public RequestHandler(Map<String, StreamTextureView> map) {
            super(Looper.getMainLooper());
            this.mPlayerMap = map;
        }

        private void handleStartRecordingRequest(String str, int i10) {
            if (i10 >= 5) {
                Log.d(MagicAdapter.TAG, N2.g("failed to start recording: ", str), new Object[0]);
                return;
            }
            StreamTextureView streamTextureView = this.mPlayerMap.get(str);
            if (streamTextureView == null || streamTextureView.isRecoding()) {
                return;
            }
            streamTextureView.notifyEventControlRemote(1);
            Message messageObtainMessage = obtainMessage(0, str);
            messageObtainMessage.arg1 = i10 + 1;
            sendMessageDelayed(messageObtainMessage, 1000L);
        }

        @JacocoForceIgnore
        private void handleStopRecordingRequest(String str, int i10) {
            if (i10 >= 5) {
                Log.d(MagicAdapter.TAG, N2.g("failed to stop recording: ", str), new Object[0]);
                return;
            }
            StreamTextureView streamTextureView = this.mPlayerMap.get(str);
            if (streamTextureView == null || !streamTextureView.isRecoding()) {
                return;
            }
            streamTextureView.notifyEventControlRemote(4);
            Message messageObtainMessage = obtainMessage(1, str);
            messageObtainMessage.arg1 = i10 + 1;
            sendMessageDelayed(messageObtainMessage, 1000L);
        }

        private void showToast(String str) {
            b4.e(Global.getApplication(), str, false);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            int i11 = message.arg1;
            if (i10 == 0) {
                handleStartRecordingRequest((String) message.obj, i11);
            } else {
                if (i10 != 1) {
                    return;
                }
                handleStopRecordingRequest((String) message.obj, i11);
            }
        }

        public boolean hasPendingRequests() {
            return hasMessages(0) || hasMessages(1);
        }

        public void removeAllPendingRequest() {
            removeMessages(0);
            removeMessages(1);
        }
    }

    public MagicAdapter(boolean z4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.mPlayerMap = linkedHashMap;
        this.mLabelMap = new LinkedHashMap();
        this.mRemoteControlAllowed = z4;
        this.mRequestHandler = new RequestHandler(linkedHashMap);
        this.mPropertyChangeSupport = new PropertyChangeSupport(this);
        initDevices();
    }

    @JacocoForceIgnore
    private void startRecordingAll() {
        for (Map.Entry<String, StreamTextureView> entry : this.mPlayerMap.entrySet()) {
            String key = entry.getKey();
            if (!entry.getValue().isRecoding() && !TextUtils.isEmpty(key)) {
                startRecording(key);
            }
        }
    }

    @JacocoForceIgnore
    private void stopRecordingAll() {
        for (Map.Entry<String, StreamTextureView> entry : this.mPlayerMap.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue().isRecoding() && !TextUtils.isEmpty(key)) {
                stopRecording(key);
            }
        }
    }

    private static void trackMiShotStopRecord(int i10) {
        i iVar = new i();
        iVar.f3746a = "M_cinemaster_";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new R4.a(i10));
        iVar.d();
    }

    @JacocoForceIgnore
    public void addPropertyChangeListener(PropertyChangeListener propertyChangeListener) {
        this.mPropertyChangeSupport.addPropertyChangeListener(propertyChangeListener);
    }

    public int findIndexByIp(String str) {
        Iterator<Map.Entry<String, String>> it = this.mLabelMap.entrySet().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            String value = it.next().getValue();
            if (this.mPlayerMap.containsKey(value)) {
                if (str.equals(value)) {
                    break;
                }
                i10++;
            }
        }
        return i10;
    }

    public void forEachStreamTextureView(Consumer<StreamTextureView> consumer) {
        StreamTextureView streamTextureView;
        Iterator<Map.Entry<String, String>> it = this.mLabelMap.entrySet().iterator();
        while (it.hasNext()) {
            String value = it.next().getValue();
            if (this.mPlayerMap.containsKey(value) && (streamTextureView = this.mPlayerMap.get(value)) != null) {
                consumer.accept(streamTextureView);
            }
        }
    }

    public Set<I0.c> getDeviceList() {
        StreamTextureView streamTextureView;
        HashSet hashSet = new HashSet();
        Iterator<Map.Entry<String, String>> it = this.mLabelMap.entrySet().iterator();
        while (it.hasNext()) {
            String value = it.next().getValue();
            if (this.mPlayerMap.containsKey(value) && (streamTextureView = this.mPlayerMap.get(value)) != null) {
                hashSet.add(new I0.c(value, streamTextureView.getLabel()));
            }
        }
        return hashSet;
    }

    @JacocoForceIgnore
    public String getFirstIpOrNull() {
        Iterator<Map.Entry<String, String>> it = this.mLabelMap.entrySet().iterator();
        while (it.hasNext()) {
            String value = it.next().getValue();
            if (this.mPlayerMap.containsKey(value)) {
                return value;
            }
        }
        return null;
    }

    public Map<String, String> getLabelMap() {
        return this.mLabelMap;
    }

    @JacocoForceIgnore
    public String getLastIpOrNull() {
        Iterator<Map.Entry<String, String>> it = this.mLabelMap.entrySet().iterator();
        String str = null;
        while (it.hasNext()) {
            String value = it.next().getValue();
            if (this.mPlayerMap.containsKey(value)) {
                str = value;
            }
        }
        return str;
    }

    public Map<String, StreamTextureView> getPlayerMap() {
        return this.mPlayerMap;
    }

    public boolean hasPendingOperations() {
        return this.mRequestHandler.hasPendingRequests();
    }

    public void initDevices() {
        this.mLabelMap.put(ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "");
        this.mLabelMap.put(am.f19820a, "");
        this.mLabelMap.put("C", "");
        this.mLabelMap.put("D", "");
    }

    @JacocoForceIgnore
    public boolean isRemoteAllInRecordingState() {
        Iterator<Map.Entry<String, StreamTextureView>> it = this.mPlayerMap.entrySet().iterator();
        while (it.hasNext()) {
            StreamTextureView value = it.next().getValue();
            if (!value.isRecoding()) {
                Log.d(TAG, "isRemoteAllInRecordingState: idle = " + value.getIp(), new Object[0]);
                return false;
            }
        }
        return true;
    }

    public boolean isRemoteAllInStandbyState() {
        Iterator<Map.Entry<String, StreamTextureView>> it = this.mPlayerMap.entrySet().iterator();
        while (it.hasNext()) {
            StreamTextureView value = it.next().getValue();
            if (value.isRecoding()) {
                Log.d(TAG, "isRemoteAllInRecordingState: recording = " + value.getIp(), new Object[0]);
                return false;
            }
        }
        return true;
    }

    public boolean isRemoteControlAllowed() {
        return this.mRemoteControlAllowed;
    }

    public boolean isRemoteInRecordingState(String str) {
        StreamTextureView streamTextureView;
        if (TextUtils.isEmpty(str) || (streamTextureView = this.mPlayerMap.get(str)) == null) {
            return false;
        }
        return streamTextureView.isRecoding();
    }

    public void release() {
        this.mRequestHandler.removeAllPendingRequest();
        Iterator<Map.Entry<String, StreamTextureView>> it = this.mPlayerMap.entrySet().iterator();
        while (it.hasNext()) {
            C3706c player = it.next().getValue().getPlayer();
            if (player != null) {
                player.e();
            }
        }
    }

    @JacocoForceIgnore
    public void removePropertyChangeListener(PropertyChangeListener propertyChangeListener) {
        this.mPropertyChangeSupport.removePropertyChangeListener(propertyChangeListener);
    }

    @JacocoForceIgnore
    public void startOrStopRecording(int i10, String str) {
        StreamTextureView streamTextureView;
        Log.d(TAG, P.e(i10, "startOrStopRecording: mode = ", ", ip = ", str), new Object[0]);
        if (hasPendingOperations()) {
            Log.d(TAG, "startOrStopRecording: waiting", new Object[0]);
            return;
        }
        if (i10 == 1) {
            if (!isRemoteAllInStandbyState()) {
                stopRecordingAll();
                trackMiShotStopRecord(getDeviceList().size());
                return;
            }
            startRecordingAll();
            i iVar = new i();
            iVar.f3746a = "key_multi_link_click";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.a(new Nb.b(getDeviceList().size(), 0));
            iVar.d();
            return;
        }
        if (str == null || str.isEmpty() || (streamTextureView = this.mPlayerMap.get(str)) == null) {
            return;
        }
        if (streamTextureView.isRecoding()) {
            stopRecording(str);
            trackMiShotStopRecord(1);
            return;
        }
        startRecording(str);
        i iVar2 = new i();
        iVar2.f3746a = "key_multi_link_click";
        g gVar2 = new g();
        gVar2.f3742a = new LinkedHashMap();
        gVar2.b = new LinkedHashMap();
        gVar2.e = new LinkedHashMap();
        iVar2.b = gVar2;
        iVar2.a(new Nb.b(1, 0));
        iVar2.d();
    }

    public void startRecording(String str) {
        Message messageObtainMessage = this.mRequestHandler.obtainMessage(0, str);
        messageObtainMessage.arg1 = 0;
        this.mRequestHandler.sendMessage(messageObtainMessage);
    }

    @JacocoForceIgnore
    public void stopRecording(String str) {
        Message messageObtainMessage = this.mRequestHandler.obtainMessage(1, str);
        messageObtainMessage.arg1 = 0;
        this.mRequestHandler.sendMessage(messageObtainMessage);
    }
}
