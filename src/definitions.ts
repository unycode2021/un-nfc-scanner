import { PluginListenerHandle } from "@capacitor/core";

export interface NFCScannerPlugin {
  echo(options: { value: string }): Promise<{ value: string }>;

  /**
   * Check if NFC is available and enabled
   */
  isEnabled(): Promise<{ enabled: boolean }>;
  
  /**
   * Start scanning for NFC tags
   */
  startScan(): Promise<void>;
  
  /**
   * Stop scanning for NFC tags
   */
  stopScan(): Promise<void>;
  
  /**
   * Add listener for NFC tag detection
   */
  addListener(
    eventName: 'tagDetected',
    listenerFunc: (data: NFCTagData) => void
  ): Promise<PluginListenerHandle>;
  
  /**
   * Remove listeners for NFC events
   */
  removeAllListeners(): Promise<void>;

  /**
   * Checks if the app was launched via NFC and returns the tag data
   */
  getLaunchIntent(): Promise<NFCTagData | null>;
  
  /**
   * Clears the saved launch intent data
   */
  clearLaunchIntent(): Promise<void>;

  /**
   * Write NFC tag with URI and JSON payload. Keeps call alive until user taps tag.
   * The caller passes the uri and payload to write - no hardcoded data.
   * For NTAG215 (~540 bytes) or NTAG213 (~144 bytes). Optionally lock tag after write.
   */
  writeTag(options: {
    uri: string;
    payload: string;
    lock?: boolean;
  }): Promise<{ tagId: string; written: boolean; locked: boolean; tagData?: NFCTagData }>;

  /**
   * Cancel a pending write operation
   */
  cancelWrite(): Promise<void>;

  /**
   * Whether this device can act as a readable NFC tag (Android host card emulation) and NFC is on.
   */
  isEmulationSupported(): Promise<{ supported: boolean; enabled: boolean }>;

  /**
   * Act as a read-only NFC tag carrying a URI record and an application/json record,
   * the same records writeTag writes. Served only while the app is in the foreground.
   */
  startEmulation(options: { uri: string; payload: string }): Promise<void>;

  /**
   * Stop acting as an NFC tag.
   */
  stopEmulation(): Promise<void>;
}

export interface NFCTagData {
  id: string;
  techTypes?: string[];
  type?: string;
  data?: {
    tagId: string;
    discoveryAction: string;
    manufacturer?: string;
    type?: string;
    techDetails?: {
      mifareClassic?: any;
      mifareUltralight?: any;
      isoDep?: any;
      nfcA?: any;
      // other tech types
    };
    ndefMessages?: Array<{
      records: Array<{
        tnf: number;
        type: string;
        id: string;
        payload: string;
        textContent?: string;
        languageCode?: string;
        uri?: string;
        mimeType?: string;
        mimeContent?: string;
        jsonContent?: string;
      }>
    }>;
  };
  serialNumber?: string;
}
