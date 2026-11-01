package com.unycode.plugins.nfc;

/**
 * Shared between the plugin (UI thread) and NdefHostApduService (binder/main thread).
 * The service serves the NDEF file only while JS has requested sharing and the activity is resumed.
 */
final class NdefEmulationState {

    private static volatile byte[] ndefMessage;
    private static volatile boolean requested;
    private static volatile boolean resumed;

    private NdefEmulationState() {}

    static synchronized void start(byte[] message) {
        ndefMessage = message;
        requested = true;
        resumed = true;
    }

    static synchronized void stop() {
        requested = false;
        ndefMessage = null;
    }

    static void setResumed(boolean value) {
        resumed = value;
    }

    static boolean isRequested() {
        return requested;
    }

    /** NDEF message bytes to serve, or null when the phone must stay invisible to readers. */
    static byte[] activeMessage() {
        byte[] message = ndefMessage;
        return requested && resumed ? message : null;
    }
}
