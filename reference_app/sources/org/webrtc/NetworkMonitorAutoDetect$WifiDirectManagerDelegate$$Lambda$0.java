package org.webrtc;

import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pManager;
import org.webrtc.NetworkMonitorAutoDetect;

final /* synthetic */ class NetworkMonitorAutoDetect$WifiDirectManagerDelegate$$Lambda$0 implements WifiP2pManager.GroupInfoListener {
    private final NetworkMonitorAutoDetect.WifiDirectManagerDelegate arg$1;

    NetworkMonitorAutoDetect$WifiDirectManagerDelegate$$Lambda$0(NetworkMonitorAutoDetect.WifiDirectManagerDelegate wifiDirectManagerDelegate) {
        this.arg$1 = wifiDirectManagerDelegate;
    }

    public void onGroupInfoAvailable(WifiP2pGroup wifiP2pGroup) {
        this.arg$1.lambda$new$0$NetworkMonitorAutoDetect$WifiDirectManagerDelegate(wifiP2pGroup);
    }
}
