# unycode-nfc-scanner

Simple NFC Scanner

## Install

```bash
npm install unycode-nfc-scanner
npx cap sync
```

## API

<docgen-index>

* [`echo(...)`](#echo)
* [`isEnabled()`](#isenabled)
* [`startScan()`](#startscan)
* [`stopScan()`](#stopscan)
* [`addListener('tagDetected', ...)`](#addlistenertagdetected-)
* [`removeAllListeners()`](#removealllisteners)
* [`getLaunchIntent()`](#getlaunchintent)
* [`clearLaunchIntent()`](#clearlaunchintent)
* [`writeTag(...)`](#writetag)
* [`cancelWrite()`](#cancelwrite)
* [`isEmulationSupported()`](#isemulationsupported)
* [`startEmulation(...)`](#startemulation)
* [`stopEmulation()`](#stopemulation)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

### echo(...)

```typescript
echo(options: { value: string; }) => Promise<{ value: string; }>
```

| Param         | Type                            |
| ------------- | ------------------------------- |
| **`options`** | <code>{ value: string; }</code> |

**Returns:** <code>Promise&lt;{ value: string; }&gt;</code>

--------------------


### isEnabled()

```typescript
isEnabled() => Promise<{ enabled: boolean; }>
```

Check if NFC is available and enabled

**Returns:** <code>Promise&lt;{ enabled: boolean; }&gt;</code>

--------------------


### startScan()

```typescript
startScan() => Promise<void>
```

Start scanning for NFC tags

--------------------


### stopScan()

```typescript
stopScan() => Promise<void>
```

Stop scanning for NFC tags

--------------------


### addListener('tagDetected', ...)

```typescript
addListener(eventName: 'tagDetected', listenerFunc: (data: NFCTagData) => void) => Promise<PluginListenerHandle>
```

Add listener for NFC tag detection

| Param              | Type                                                                 |
| ------------------ | -------------------------------------------------------------------- |
| **`eventName`**    | <code>'tagDetected'</code>                                           |
| **`listenerFunc`** | <code>(data: <a href="#nfctagdata">NFCTagData</a>) =&gt; void</code> |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

--------------------


### removeAllListeners()

```typescript
removeAllListeners() => Promise<void>
```

Remove listeners for NFC events

--------------------


### getLaunchIntent()

```typescript
getLaunchIntent() => Promise<NFCTagData | null>
```

Checks if the app was launched via NFC and returns the tag data

**Returns:** <code>Promise&lt;<a href="#nfctagdata">NFCTagData</a> | null&gt;</code>

--------------------


### clearLaunchIntent()

```typescript
clearLaunchIntent() => Promise<void>
```

Clears the saved launch intent data

--------------------


### writeTag(...)

```typescript
writeTag(options: { uri: string; payload: string; lock?: boolean; }) => Promise<{ tagId: string; written: boolean; locked: boolean; tagData?: NFCTagData; }>
```

Write NFC tag with URI and JSON payload. Keeps call alive until user taps tag.
The caller passes the uri and payload to write - no hardcoded data.
For NTAG215 (~540 bytes) or NTAG213 (~144 bytes). Optionally lock tag after write.

| Param         | Type                                                           |
| ------------- | -------------------------------------------------------------- |
| **`options`** | <code>{ uri: string; payload: string; lock?: boolean; }</code> |

**Returns:** <code>Promise&lt;{ tagId: string; written: boolean; locked: boolean; tagData?: <a href="#nfctagdata">NFCTagData</a>; }&gt;</code>

--------------------


### cancelWrite()

```typescript
cancelWrite() => Promise<void>
```

Cancel a pending write operation

--------------------


### isEmulationSupported()

```typescript
isEmulationSupported() => Promise<{ supported: boolean; enabled: boolean; }>
```

Whether this device can act as a readable NFC tag (Android host card emulation) and NFC is on.

**Returns:** <code>Promise&lt;{ supported: boolean; enabled: boolean; }&gt;</code>

--------------------


### startEmulation(...)

```typescript
startEmulation(options: { uri: string; payload: string; }) => Promise<void>
```

Act as a read-only NFC tag carrying a URI record and an application/json record,
the same records writeTag writes. Served only while the app is in the foreground.

| Param         | Type                                           |
| ------------- | ---------------------------------------------- |
| **`options`** | <code>{ uri: string; payload: string; }</code> |

--------------------


### stopEmulation()

```typescript
stopEmulation() => Promise<void>
```

Stop acting as an NFC tag.

--------------------


### Interfaces


#### PluginListenerHandle

| Prop         | Type                                      |
| ------------ | ----------------------------------------- |
| **`remove`** | <code>() =&gt; Promise&lt;void&gt;</code> |


#### NFCTagData

| Prop               | Type                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **`id`**           | <code>string</code>                                                                                                                                                                                                                                                                                                                                                                                              |
| **`techTypes`**    | <code>string[]</code>                                                                                                                                                                                                                                                                                                                                                                                            |
| **`type`**         | <code>string</code>                                                                                                                                                                                                                                                                                                                                                                                              |
| **`data`**         | <code>{ tagId: string; discoveryAction: string; manufacturer?: string; type?: string; techDetails?: { mifareClassic?: any; mifareUltralight?: any; isoDep?: any; nfcA?: any; }; ndefMessages?: { records: { tnf: number; type: string; id: string; payload: string; textContent?: string; languageCode?: string; uri?: string; mimeType?: string; mimeContent?: string; jsonContent?: string; }[]; }[]; }</code> |
| **`serialNumber`** | <code>string</code>                                                                                                                                                                                                                                                                                                                                                                                              |


#### Array

| Prop         | Type                | Description                                                                                            |
| ------------ | ------------------- | ------------------------------------------------------------------------------------------------------ |
| **`length`** | <code>number</code> | Gets or sets the length of the array. This is a number one higher than the highest index in the array. |

| Method             | Signature                                                                                                                     | Description                                                                                                                                                                                                                                 |
| ------------------ | ----------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **toString**       | () =&gt; string                                                                                                               | Returns a string representation of an array.                                                                                                                                                                                                |
| **toLocaleString** | () =&gt; string                                                                                                               | Returns a string representation of an array. The elements are converted to string using their toLocalString methods.                                                                                                                        |
| **pop**            | () =&gt; T \| undefined                                                                                                       | Removes the last element from an array and returns it. If the array is empty, undefined is returned and the array is not modified.                                                                                                          |
| **push**           | (...items: T[]) =&gt; number                                                                                                  | Appends new elements to the end of an array, and returns the new length of the array.                                                                                                                                                       |
| **concat**         | (...items: <a href="#concatarray">ConcatArray</a>&lt;T&gt;[]) =&gt; T[]                                                       | Combines two or more arrays. This method returns a new array without modifying any existing arrays.                                                                                                                                         |
| **concat**         | (...items: (T \| <a href="#concatarray">ConcatArray</a>&lt;T&gt;)[]) =&gt; T[]                                                | Combines two or more arrays. This method returns a new array without modifying any existing arrays.                                                                                                                                         |
| **join**           | (separator?: string \| undefined) =&gt; string                                                                                | Adds all the elements of an array into a string, separated by the specified separator string.                                                                                                                                               |
| **reverse**        | () =&gt; T[]                                                                                                                  | Reverses the elements in an array in place. This method mutates the array and returns a reference to the same array.                                                                                                                        |
| **shift**          | () =&gt; T \| undefined                                                                                                       | Removes the first element from an array and returns it. If the array is empty, undefined is returned and the array is not modified.                                                                                                         |
| **slice**          | (start?: number \| undefined, end?: number \| undefined) =&gt; T[]                                                            | Returns a copy of a section of an array. For both start and end, a negative index can be used to indicate an offset from the end of the array. For example, -2 refers to the second to last element of the array.                           |
| **sort**           | (compareFn?: ((a: T, b: T) =&gt; number) \| undefined) =&gt; this                                                             | Sorts an array in place. This method mutates the array and returns a reference to the same array.                                                                                                                                           |
| **splice**         | (start: number, deleteCount?: number \| undefined) =&gt; T[]                                                                  | Removes elements from an array and, if necessary, inserts new elements in their place, returning the deleted elements.                                                                                                                      |
| **splice**         | (start: number, deleteCount: number, ...items: T[]) =&gt; T[]                                                                 | Removes elements from an array and, if necessary, inserts new elements in their place, returning the deleted elements.                                                                                                                      |
| **unshift**        | (...items: T[]) =&gt; number                                                                                                  | Inserts new elements at the start of an array, and returns the new length of the array.                                                                                                                                                     |
| **indexOf**        | (searchElement: T, fromIndex?: number \| undefined) =&gt; number                                                              | Returns the index of the first occurrence of a value in an array, or -1 if it is not present.                                                                                                                                               |
| **lastIndexOf**    | (searchElement: T, fromIndex?: number \| undefined) =&gt; number                                                              | Returns the index of the last occurrence of a specified value in an array, or -1 if it is not present.                                                                                                                                      |
| **every**          | &lt;S extends T&gt;(predicate: (value: T, index: number, array: T[]) =&gt; value is S, thisArg?: any) =&gt; this is S[]       | Determines whether all the members of an array satisfy the specified test.                                                                                                                                                                  |
| **every**          | (predicate: (value: T, index: number, array: T[]) =&gt; unknown, thisArg?: any) =&gt; boolean                                 | Determines whether all the members of an array satisfy the specified test.                                                                                                                                                                  |
| **some**           | (predicate: (value: T, index: number, array: T[]) =&gt; unknown, thisArg?: any) =&gt; boolean                                 | Determines whether the specified callback function returns true for any element of an array.                                                                                                                                                |
| **forEach**        | (callbackfn: (value: T, index: number, array: T[]) =&gt; void, thisArg?: any) =&gt; void                                      | Performs the specified action for each element in an array.                                                                                                                                                                                 |
| **map**            | &lt;U&gt;(callbackfn: (value: T, index: number, array: T[]) =&gt; U, thisArg?: any) =&gt; U[]                                 | Calls a defined callback function on each element of an array, and returns an array that contains the results.                                                                                                                              |
| **filter**         | &lt;S extends T&gt;(predicate: (value: T, index: number, array: T[]) =&gt; value is S, thisArg?: any) =&gt; S[]               | Returns the elements of an array that meet the condition specified in a callback function.                                                                                                                                                  |
| **filter**         | (predicate: (value: T, index: number, array: T[]) =&gt; unknown, thisArg?: any) =&gt; T[]                                     | Returns the elements of an array that meet the condition specified in a callback function.                                                                                                                                                  |
| **reduce**         | (callbackfn: (previousValue: T, currentValue: T, currentIndex: number, array: T[]) =&gt; T) =&gt; T                           | Calls the specified callback function for all the elements in an array. The return value of the callback function is the accumulated result, and is provided as an argument in the next call to the callback function.                      |
| **reduce**         | (callbackfn: (previousValue: T, currentValue: T, currentIndex: number, array: T[]) =&gt; T, initialValue: T) =&gt; T          |                                                                                                                                                                                                                                             |
| **reduce**         | &lt;U&gt;(callbackfn: (previousValue: U, currentValue: T, currentIndex: number, array: T[]) =&gt; U, initialValue: U) =&gt; U | Calls the specified callback function for all the elements in an array. The return value of the callback function is the accumulated result, and is provided as an argument in the next call to the callback function.                      |
| **reduceRight**    | (callbackfn: (previousValue: T, currentValue: T, currentIndex: number, array: T[]) =&gt; T) =&gt; T                           | Calls the specified callback function for all the elements in an array, in descending order. The return value of the callback function is the accumulated result, and is provided as an argument in the next call to the callback function. |
| **reduceRight**    | (callbackfn: (previousValue: T, currentValue: T, currentIndex: number, array: T[]) =&gt; T, initialValue: T) =&gt; T          |                                                                                                                                                                                                                                             |
| **reduceRight**    | &lt;U&gt;(callbackfn: (previousValue: U, currentValue: T, currentIndex: number, array: T[]) =&gt; U, initialValue: U) =&gt; U | Calls the specified callback function for all the elements in an array, in descending order. The return value of the callback function is the accumulated result, and is provided as an argument in the next call to the callback function. |


#### ConcatArray

| Prop         | Type                |
| ------------ | ------------------- |
| **`length`** | <code>number</code> |

| Method    | Signature                                                          |
| --------- | ------------------------------------------------------------------ |
| **join**  | (separator?: string \| undefined) =&gt; string                     |
| **slice** | (start?: number \| undefined, end?: number \| undefined) =&gt; T[] |

</docgen-api>
