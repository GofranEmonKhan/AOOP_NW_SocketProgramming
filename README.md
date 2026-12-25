# Java Network Socket Programming

A practical Java networking project covering TCP sockets, UDP datagrams, IP addresses, DNS lookup, HTTP requests, serialization, and multithreaded communication.

The repository contains two versions:

| Version | Purpose | User input |
|---|---|---|
| [`src/`](src) | Original, compact network examples | Mostly fixed values |
| [`src_in/`](src_in) | Interactive version | Prompts or command-line arguments |

## Project Map

| Package | What it demonstrates |
|---|---|
| `tcpsimple` | Basic TCP request and response |
| `tcpobject` | Sending Java objects with separate read/write threads |
| `udp` | Connectionless UDP datagrams |
| `others` | IP addresses, DNS, and HTTP |
| `util` | Shared socket and object-stream helper |

## Requirements

- Java 11 or newer
- IntelliJ IDEA or PowerShell
- Two computers on the same network for the pair-PC test

Check the installed Java version:

```powershell
java -version
javac -version
```

## Compile

Open a terminal inside the project folder and compile the original examples:

```powershell
javac -d out/src (Get-ChildItem -Recurse src -Filter *.java | Select-Object -ExpandProperty FullName)
```

Compile the interactive examples:

```powershell
javac -d out/src_in (Get-ChildItem -Recurse src_in -Filter *.java | Select-Object -ExpandProperty FullName)
```

No output usually means compilation succeeded.

## Quick Start

### 1. Simple TCP

Start the server:

```powershell
java -cp out/src_in tcpsimple.Server 44444
```

Start the client in another terminal:

```powershell
java -cp out/src_in tcpsimple.Client 127.0.0.1 44444 "Hello from client"
```

Expected success:

- The client receives `Hello Client : 1`.
- The server receives the client message.

### 2. Object-Based TCP Chat

Start the server:

```powershell
java -cp out/src_in tcpobject.Server 33333
```

Start the client:

```powershell
java -cp out/src_in tcpobject.Client 127.0.0.1 33333
```

Type messages in either terminal. Reading and writing happen in separate threads.

### 3. UDP Hybrid Demo

Start the receiver first:

```powershell
java -cp out/src_in udp.DatagramClient
```

Enter a listening port and buffer size, for example:

```text
Listening port: 8000
Receive buffer size: 1024
```

Start the sender:

```powershell
java -cp out/src_in udp.DatagramServer
```

Enter:

```text
Receiver IP address: 127.0.0.1
Receiver port: 8000
Message: UDP test message
Sending interval: 1000
```

The sender prints `Sent packet 1`, `Sent packet 2`, and continues numbering packets. The receiver prints the packet number, sender address, and message.

### 4. Address and DNS

```powershell
java -cp out/src_in others.AddressGenerator 192 168 0 63
java -cp out/src_in others.HostInfo google.com
java -cp out/src_in others.Resolver example.com
```

Run one of these without arguments to enter values from the prompt:

```powershell
java -cp out/src_in others.HostInfo
```

### 5. HTTP

Modern HTTP client:

```powershell
java -cp out/src_in others.TestHttpClient https://example.com/
```

Traditional `HttpURLConnection` client:

```powershell
java -cp out/src_in others.TestHttpURL https://example.com/
```

## Two-PC Lab Test

For a pair exam, use the server student's PC as the server and the client student's PC as the client.

On the server PC:

```powershell
ipconfig
java -cp out/src_in tcpsimple.Server 44444
```

Copy the server PC's IPv4 address, such as `192.168.1.25`, then run this on the client PC:

```powershell
java -cp out/src_in tcpsimple.Client 192.168.1.25 44444 "Lab pair test"
```

Do not use `127.0.0.1` for a two-PC test. That address means the same computer.

For complete pair instructions, see [src_in/PAIR_LAB_GUIDE.md](src_in/PAIR_LAB_GUIDE.md).

## Testing Guide

For prompts, IntelliJ run buttons, terminal commands, troubleshooting, and a complete test sequence, see:

- [Interactive source guide](src_in/README.md)
- [Step-by-step test guide](src_in/TEST_AND_RUN_GUIDE.md)
- [Two-PC pair lab guide](src_in/PAIR_LAB_GUIDE.md)

## Learning Order

A practical order for understanding the project is:

1. `AddressGenerator`
2. `HostInfo` and `Resolver`
3. `tcpsimple/Server` and `tcpsimple/Client`
4. `NetworkUtil`
5. `tcpobject/Data`
6. `tcpobject/ReadThread` and `tcpobject/WriteThread`
7. `tcpobject/Server` and `tcpobject/Client`
8. `DatagramClient` and `DatagramServer`
9. `TestHttpURL`
10. `TestHttpClient`

## Troubleshooting

### Port is already in use

Stop the program using that port or choose another open port.

### Connection refused

Check that:

- The server process is running.
- The address points to the server PC.
- The client port matches the server port.
- Windows Firewall allows Java on private networks.

### Server and client cannot find each other

Run `ipconfig` on the server PC and `ping <server-ip>` on the client PC. Both PCs must use the same network.

### `Class not found`

Return to the project folder and compile again:

```powershell
javac -d out/src_in (Get-ChildItem -Recurse src_in -Filter *.java | Select-Object -ExpandProperty FullName)
```

### UDP packet is not received

UDP does not guarantee delivery. Start the receiver first, use the same port, verify the destination IP, and try a longer sending interval. A sender's `Sent packet` message only confirms a local send operation; it does not confirm remote receipt.

## TCP vs UDP

| TCP | UDP |
|---|---|
| Connection-oriented | Connectionless |
| Reliable delivery | No delivery guarantee |
| Ordered byte stream | Individual datagrams |
| Retransmission handled by TCP | No automatic retransmission |
| Best for chat and file transfer | Best for repeated fast or low-priority updates |

For pair-exam communication, demonstrate TCP as the reliable main result and UDP as the secondary connectionless example.
