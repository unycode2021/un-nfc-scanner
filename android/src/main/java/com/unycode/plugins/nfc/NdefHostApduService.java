package com.unycode.plugins.nfc;

import android.nfc.cardemulation.HostApduService;
import android.os.Bundle;

import java.util.Arrays;

/**
 * Read-only NFC Forum Type 4 Tag (mapping v2.0) so other phones read the same NDEF records
 * a physical Domino Tag carries. Answers only while NdefEmulationState has an active message.
 */
public class NdefHostApduService extends HostApduService {

    private static final byte[] NDEF_APP_AID = {
        (byte) 0xD2, 0x76, 0x00, 0x00, (byte) 0x85, 0x01, 0x01
    };
    private static final int CC_FILE_ID = 0xE103;
    private static final int NDEF_FILE_ID = 0xE104;
    private static final int MAX_READ = 0xFF;

    private static final byte[] SW_OK = {(byte) 0x90, 0x00};
    private static final byte[] SW_NOT_FOUND = {0x6A, (byte) 0x82};
    private static final byte[] SW_WRONG_OFFSET = {0x6B, 0x00};
    private static final byte[] SW_INS_NOT_SUPPORTED = {0x6D, 0x00};
    private static final byte[] SW_CONDITIONS_NOT_SATISFIED = {0x69, (byte) 0x85};

    private boolean appSelected;
    private byte[] selectedFile;
    private byte[] sessionNdefFile;

    @Override
    public byte[] processCommandApdu(byte[] apdu, Bundle extras) {
        if (apdu == null || apdu.length < 4) {
            return SW_INS_NOT_SUPPORTED;
        }
        int ins = apdu[1] & 0xFF;
        int p1 = apdu[2] & 0xFF;
        int p2 = apdu[3] & 0xFF;

        if (ins == 0xA4) {
            return handleSelect(apdu, p1);
        }
        if (ins == 0xB0) {
            return handleReadBinary(apdu, p1, p2);
        }
        return SW_INS_NOT_SUPPORTED;
    }

    private byte[] handleSelect(byte[] apdu, int p1) {
        if (apdu.length < 5) return SW_NOT_FOUND;
        int lc = apdu[4] & 0xFF;
        if (apdu.length < 5 + lc) return SW_NOT_FOUND;
        byte[] data = Arrays.copyOfRange(apdu, 5, 5 + lc);

        if (p1 == 0x04) {
            byte[] message = NdefEmulationState.activeMessage();
            if (message == null || !Arrays.equals(data, NDEF_APP_AID)) {
                resetSession();
                return SW_NOT_FOUND;
            }
            appSelected = true;
            selectedFile = null;
            sessionNdefFile = buildNdefFile(message);
            return SW_OK;
        }

        if (p1 == 0x00 && lc == 2 && appSelected) {
            int fileId = ((data[0] & 0xFF) << 8) | (data[1] & 0xFF);
            if (fileId == CC_FILE_ID) {
                selectedFile = buildCapabilityContainer(sessionNdefFile.length);
                return SW_OK;
            }
            if (fileId == NDEF_FILE_ID) {
                selectedFile = sessionNdefFile;
                return SW_OK;
            }
        }
        return SW_NOT_FOUND;
    }

    private byte[] handleReadBinary(byte[] apdu, int p1, int p2) {
        if (!appSelected || selectedFile == null) return SW_CONDITIONS_NOT_SATISFIED;
        if (NdefEmulationState.activeMessage() == null) {
            resetSession();
            return SW_NOT_FOUND;
        }
        int offset = (p1 << 8) | p2;
        if (offset > selectedFile.length) return SW_WRONG_OFFSET;
        int le = apdu.length >= 5 ? apdu[4] & 0xFF : 0;
        if (le == 0) le = 256;
        int len = Math.min(le, selectedFile.length - offset);
        byte[] response = new byte[len + 2];
        System.arraycopy(selectedFile, offset, response, 0, len);
        response[len] = SW_OK[0];
        response[len + 1] = SW_OK[1];
        return response;
    }

    @Override
    public void onDeactivated(int reason) {
        resetSession();
    }

    private void resetSession() {
        appSelected = false;
        selectedFile = null;
        sessionNdefFile = null;
    }

    private static byte[] buildNdefFile(byte[] message) {
        byte[] file = new byte[message.length + 2];
        file[0] = (byte) ((message.length >> 8) & 0xFF);
        file[1] = (byte) (message.length & 0xFF);
        System.arraycopy(message, 0, file, 2, message.length);
        return file;
    }

    private static byte[] buildCapabilityContainer(int ndefFileSize) {
        return new byte[] {
            0x00, 0x0F,
            0x20,
            0x00, (byte) MAX_READ,
            0x00, (byte) MAX_READ,
            0x04, 0x06,
            (byte) (NDEF_FILE_ID >> 8), (byte) (NDEF_FILE_ID & 0xFF),
            (byte) ((ndefFileSize >> 8) & 0xFF), (byte) (ndefFileSize & 0xFF),
            0x00,
            (byte) 0xFF
        };
    }
}
