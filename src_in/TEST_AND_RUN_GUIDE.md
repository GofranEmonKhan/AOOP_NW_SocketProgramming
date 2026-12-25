# Interactive Source Testing and Running Guide

This guide explains how to compile and test every class in `src_in` in IntelliJ IDEA or PowerShell.

Use the computer's terminal for the examples that require a server and client to run at the same time.

## 1. Open the Project

1. Open IntelliJ IDEA.
2. Click **Open**.
3. Select:

```text
D:\Users\Abdul Gofran Emon\Downloads\Lecture-7-NW\NW
```

4. Open **View > Tool Windows > Terminal**.

The terminal prompt should end in `\Lecture-7-NW\NW`. If it ends in `\Lecture-7-NW`, enter:

```powershell
cd NW
```

## 2. Compile All Interactive Classes

Enter this command in the terminal:

```powershell
javac -d out/src_in (Get-ChildItem -Recurse src_in -Filter *.java | Select-Object -ExpandProperty FullName)
```

This copies compiled classes into `out/src_in`.

Compilation succeeds when no error text appears.

## 3. Run with the IntelliJ Run Button

For classes that support prompts:

1. Open a Java file under `src_in`.
2. Click the green triangle beside `main()`.
3. Click **Run <ClassName>.main()**.
4. Read the prompt in the IntelliJ run console.
5. Type the required value and press Enter.

For command-line arguments:

1. Open a Java file.
2. Click the green run triangle and select **Modify Run Configuration**.
3. Enter arguments in **Program arguments**.
4. Separate arguments with spaces.
5. Put text containing spaces inside quotation marks.
6. Click **Run**.

## 4. Test Simple TCP

Open two terminal tabs or windows.

### Terminal 1: Server

For a server on the same PC:

```powershell
java -cp out/src_in tcpsimple.Server 44444
```

The expected result is:

```text
Server is waiting ...
```

Keep this terminal running.

### Terminal 2: Client

```powershell
java -cp out/src_in tcpsimple.Client 127.0.0.1 44444 "Hello from the client"
```

The client should print:

```text
Hello Client : 1
```

The server should print:

```text
Hello from the client,1
```

To use prompts instead of arguments:

```powershell
java -cp out/src_in tcpsimple.Client
```

Enter:

- Server address: `127.0.0.1`
- Server port: `44444`
- Message: any text

Stop the server with `Ctrl+C` or the terminal red stop square.

## 5. Test Object-Based TCP Chat

Open two terminal tabs or windows.

### Terminal 1: Server

```powershell
java -cp out/src_in tcpobject.Server 33333
```

### Terminal 2: Client

```powershell
java -cp out/src_in tcpobject.Client 127.0.0.1 33333
```

Each terminal will print:

```text
Enter a message to send:
```

Type a message and press Enter.

The server and client use separate read and write threads:

- One thread reads incoming `Data` objects.
- One thread reads keyboard input and sends `Data` objects.

You can start additional clients in separate terminals:

```powershell
java -cp out/src_in tcpobject.Client 127.0.0.1 33333
```

Stop individual terminals with `Ctrl+C` or the red stop square.

## 6. Test UDP Communication

Open two terminal tabs or windows.

### Terminal 1: UDP Receiver

```powershell
java -cp out/src_in udp.DatagramClient
```

Enter:

```text
Enter listening port: 8000
Enter receive buffer size: 1024
```

The receiver should print:

```text
Waiting for UDP packets on port 8000
```

### Terminal 2: UDP Sender

```powershell
java -cp out/src_in udp.DatagramServer
```

Enter:

```text
Enter receiver IP address: 127.0.0.1
Enter receiver port: 8000
Enter message: UDP test message
Enter sending interval in milliseconds: 1000
```

The sender prints each successful local send:

```text
Sent packet 1
Sent packet 2
```

The receiver prints the sequence number and sender details:

```text
Received packet 1 from 127.0.0.1:50000 -> UDP test message
```

Start the receiver before the sender. Packet sequence numbers help show missing or reordered packets, but UDP does not guarantee delivery.

## 7. Test IPv4 Address Generation

Run with four command-line arguments:

```powershell
java -cp out/src_in others.AddressGenerator 192 168 0 63
```

Or run with prompts:

```powershell
java -cp out/src_in others.AddressGenerator
```

Enter:

```text
192
168
0
63
```

The program displays the generated `InetAddress`.

## 8. Test Host Information

Run with a host name:

```powershell
java -cp out/src_in others.HostInfo google.com
```

Or run with a prompt:

```powershell
java -cp out/src_in others.HostInfo
```

Enter a host name such as `google.com`.

Internet access and DNS availability may affect the result.

## 9. Test DNS Resolution

Run with a host name:

```powershell
java -cp out/src_in others.Resolver example.com
```

Or use prompts:

```powershell
java -cp out/src_in others.Resolver
```

The program prints the resolved `InetAddress`.

## 10. Test the Modern HTTP Client

Run with a URL:

```powershell
java -cp out/src_in others.TestHttpClient https://example.com/
```

Or run with a prompt:

```powershell
java -cp out/src_in others.TestHttpClient
```

Enter:

```text
https://example.com/
```

The program prints:

- Status code
- HTTP method
- Response headers
- Response body

## 11. Test the Traditional HTTP Client

Run with a URL:

```powershell
java -cp out/src_in others.TestHttpURL https://example.com/
```

Or run with a prompt:

```powershell
java -cp out/src_in others.TestHttpURL
```

Enter:

```text
https://example.com/
```

The program downloads the response and prints it line by line.

## 12. Full Individual Test Sequence

Use this order for a complete single-PC test:

1. Compile all classes.
2. Start `tcpsimple.Server`.
3. Start `tcpsimple.Client`.
4. Stop the simple TCP server.
5. Start `tcpobject.Server`.
6. Start one or more `tcpobject.Client` programs.
7. Exchange messages.
8. Start `udp.DatagramClient`.
9. Start `udp.DatagramServer`.
10. Test `AddressGenerator`.
11. Test `HostInfo` and `Resolver`.
12. Test both HTTP classes.

## 13. Troubleshooting

### `Address already in use`

Another program is using the selected port. Stop it or choose a different port.

### `Connection refused`

Check:

- The server is running.
- The address is correct.
- The port matches.
- The server was started before the client.

### `Class not found`

Return to `NW` and compile again:

```powershell
javac -d out/src_in (Get-ChildItem -Recurse src_in -Filter *.java | Select-Object -ExpandProperty FullName)
```

### `UnknownHostException`

Check spelling and Internet/DNS availability.

### HTTP error

Check:

- The URL begins with `http://` or `https://`.
- Internet access is available.
- A firewall or lab proxy is not blocking the request.

### UDP sender or receiver is not visible

Check:

- Both processes use the same port.
- The sender destination address is correct.
- The receiver is started before repeated sender packets are sent.

## 14. What Successful Testing Looks Like

- Simple TCP: client receives `Hello Client : 1`.
- Object TCP: message text appears on the other terminal.
- UDP: receiver prints the sender message.
- Address: four bytes become an IPv4 address.
- DNS: a host name resolves to an address.
- HTTP: status, headers, and body are printed.
