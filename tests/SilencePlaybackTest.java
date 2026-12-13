package local.xreal.beamaudiokeepalive;

public final class SilencePlaybackTest {
    public static void main(String[] args) {
        assert SilencePlayback.linkPollDelay(4499, 4500, -1, false) == 500;
        assert SilencePlayback.linkPollDelay(4500, 4500, -1, false) == 2000;
        assert SilencePlayback.linkPollDelay(4999, 0, 500, false) == 500;
        assert SilencePlayback.linkPollDelay(5000, 0, 500, false) == 2000;
        assert SilencePlayback.linkPollDelay(9000, 4500, 500, true) == 500;
        assert SilencePlayback.linkPollDelay(9000, 4500, 500, false) == 2000;

        String firstBridge = "/dev/bus/usb/001/002";
        String reconnectedBridge = "/dev/bus/usb/001/003";
        assert SilencePlayback.isDisplayBridge(0x06cb, 0x7100);
        assert !SilencePlayback.isDisplayBridge(0x06cb, 0x7101);
        assert !SilencePlayback.isDisplayBridge(0x3318, 0x0432);
        assert !SilencePlayback.displayPortOutputChanged(1, 1, firstBridge, firstBridge);
        assert !SilencePlayback.displayPortOutputChanged(1, 0, firstBridge, firstBridge);
        assert SilencePlayback.displayPortOutputChanged(1, 2, null, null);
        assert SilencePlayback.displayPortOutputChanged(1, 1, firstBridge, null);
        assert SilencePlayback.displayPortOutputChanged(1, 1, null, reconnectedBridge);
        boolean adapterReconnected = SilencePlayback.displayPortOutputChanged(1, 1, firstBridge, reconnectedBridge);
        assert adapterReconnected;

        long settledSince = SilencePlayback.linkSettleStart(30000, 500, true, adapterReconnected);
        assert settledSince == 30000;
        assert SilencePlayback.linkSettleStart(31000, settledSince, true, false) == settledSince;
        assert SilencePlayback.linkSettleStart(32000, settledSince, false, false) == -1;
        assert SilencePlayback.linkPollDelay(34499, 0, settledSince, false) == 500;
        assert SilencePlayback.linkPollDelay(34500, 0, settledSince, false) == 2000;
    }
}
