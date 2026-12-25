# Two-PC Lab Pair Guide

This guide explains how two students can demonstrate the networking examples from different computers in the lab.

## Roles

- Server student: runs the server program and keeps it open.
- Client student: runs the client program and connects to the server.
- Both PCs must use the same lab network or Wi-Fi.

## Before the Exam

1. Make sure both students have the `NW` project.
2. Open `NW` in IntelliJ IDEA.
3. Open **View > Tool Windows > Terminal** on both PCs.
4. Make sure the terminal is inside the `NW` folder.
5. If the terminal is in `Lecture-7-NW`, run:

```powershell
cd NW
```

## Compile on Both PCs

Compile the interactive source code:

```powershell
javac -d out/src_in (Get-ChildItem -Recurse src_in -Filter *.java | Select-Object -ExpandProperty FullName)
```

The compilation succeeds if no error messages appear.

## 1. Find the Server IP Address

On the server student's PC, open PowerShell and run:

```powershell
ipconfig
```

Find **IPv4 Address** under the active Wi-Fi or Ethernet adapter. Example:

```text
IPv4 Address. . . . . . : 192.168.1.25
```

Use this address as the client server address.

Do not use `127.0.0.1` for a two-PC test because that address always refers to the PC running the program.

## 2. Check PC-to-PC Connectivity

On the client student's PC, run:

```powershell
ping 192.168.1.25
```

Replace `192.168.1.25` with the server student's actual IP address.

Replies show that the two PCs can communicate. The lab firewall may block ping, so this is helpful for diagnosis but not a Java networking test.

## 3. Allow the Java Server Through Windows Firewall

If the client cannot connect:

1. Open **Windows Security** on the server PC.
2. Open **Firewall & network protection**.
3. Select **Allow an app through firewall**.
4. Allow Java or the terminal for private networks.
5. Keep the server port outside the range used by the operating system.

Both students may need to tell the lab supervisor when the firewall changes are not permitted.

## 4. Simple TCP Demonstration

### Server Student

From the `NW` terminal, run:

```powershell
java -cp out/src_in tcpsimple.Server 44444
```

The server should print:

```text
Server is waiting ...
```

Keep this terminal open.

### Client Student

Replace `192.168.1.25` with the server student's IPv4 address:

```powershell
java -cp out/src_in tcpsimple.Client 192.168.1.25 44444 "Hello from client"
```

The client should receive:

```text
Hello Client : 1
```

The server should print the name and client number:

```text
Hello from client,1
```

This demonstrates:

- TCP connection creation
- A client socket
- A server listening socket
- Object serialization streams
- Request and response messages
- Socket closure

## 5. Object-Based TCP Chat Demonstration

### Server Student

```powershell
java -cp out/src_in tcpobject.Server 33333
```

### Client Student

```powershell
java -cp out/src_in tcpobject.Client 192.168.1.25 33333
```

Both terminals will display:

```text
Enter a message to send:
```

Each student should:

1. Enter a message.
2. Press Enter.
3. Watch it appear on the other PC.

Send a message containing both names, for example:

```text
Server A and Client B connected successfully
```

This demonstrates:

- Persistent TCP communication
- Serializable `Data` objects
- A receiving thread
- A sending thread
- Full-duplex communication between two PCs

Stop both programs with `Ctrl+C` or the terminal red stop square.

## 6. UDP Demonstration

UDP is a useful backup demonstration but does not guarantee delivery.

### Receiver Student

```powershell
java -cp out/src_in udp.DatagramClient
```

Enter:

```text
Enter listening port: 8000
Enter receive buffer size: 1024
```

The receiver first prints:

```text
Waiting for UDP packets on port 8000
```

### Sender Student

Replace `192.168.1.25` with the receiver student's IPv4 address:

```powershell
java -cp out/src_in udp.DatagramServer
```

Enter:

```text
Enter receiver IP address: 192.168.1.25
Enter receiver port: 8000
Enter message: UDP test message
Enter sending interval in milliseconds: 1000
```

The sender prints `Sent packet 1`, `Sent packet 2`, and continues numbering packets. The receiver prints the packet number, sender address, port, and message.

This demonstrates:

- `DatagramSocket`
- `DatagramPacket`
- UTF-8 text encoding
- A configurable sender interval
- Packet sequence numbers
- Connectionless UDP transmission
- Local send success versus actual remote receipt

## 7. Recommended Exam Sequence

Use this order so that failures are easier to diagnose:

1. Both students compile the project.
2. Server student runs `ipconfig` and reports the IPv4 address.
3. Client student runs `ping` against the server IP.
4. Server student starts `tcpsimple.Server 44444`.
5. Client student runs `tcpsimple.Client` with the server IP, port, and message.
6. Show the server result and client result.
7. Optionally run `tcpobject.Server` and `tcpobject.Client` for a two-way chat.
8. Optionally run the UDP sender and receiver.

## 8. Prepare Before Calling the Teacher

Keep this information visible:

```text
Server PC IP: 192.168.1.25
Simple TCP port: 44444
Object TCP port: 33333
UDP port: 8000
Test message: Server and client lab test
```

## 9. Troubleshooting

### `Connection refused`

Check:

- The server process is running.
- The client uses the server PC IPv4 address.
- The client port matches the server port.
- Windows Firewall permits Java.

### `UnknownHostException`

Check:

- The IP address or host name is typed correctly.
- Both PCs are on the same network.

### `Address already in use`

Another process is using the selected port. Stop that process or choose another open port.

### Server or client exits immediately

Check:

- The terminal is inside `NW`.
- The compile command completed successfully.
- Arguments and quotes are typed correctly.
- `out/src_in` contains the compiled package folders.

## 10. IntelliJ Alternative

Instead of entering command-line arguments in the terminal:

1. Open the server or client Java file.
2. Click the green run triangle beside `main()`.
3. Select **Modify Run Configuration**.
4. Enter values in **Program arguments**.
5. Click **Run**.

For a two-PC run, use PowerShell terminals because both PCs need to start their processes independently.
