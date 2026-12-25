# src_in interactive networking examples

These classes provide the same networking topics as `src`, but accept values from command-line arguments or console prompts instead of fixed example values.

## Compile

From the `NW` directory:

```powershell
javac -d out/src_in (Get-ChildItem -Recurse src_in -Filter *.java | Select-Object -ExpandProperty FullName)
```

## Run

Run classes from the `NW` directory. Examples without arguments use prompts.

### Address and DNS

```powershell
java -cp out/src_in others.AddressGenerator
java -cp out/src_in others.HostInfo google.com
java -cp out/src_in others.Resolver example.com
```

### Simple TCP

Start the server first:

```powershell
java -cp out/src_in tcpsimple.Server 44444
```

Then start a client:

```powershell
java -cp out/src_in tcpsimple.Client 127.0.0.1 44444 "Hello from client"
```

### Object-based TCP chat

Start the server:

```powershell
java -cp out/src_in tcpobject.Server 33333
```

Start one or more clients:

```powershell
java -cp out/src_in tcpobject.Client 127.0.0.1 33333
```

Type messages in the client or server console.

### UDP

Start the receiver:

```powershell
java -cp out/src_in udp.DatagramClient
```

Enter the listening port and receive buffer size. The receiver keeps one socket open and prints a waiting message.

Start the sender:

```powershell
java -cp out/src_in udp.DatagramServer
```

Enter the receiver IP address, receiver port, message, and sending interval in milliseconds. The sender reuses one socket and prints a sequence number after each local send. Start the receiver before the sender.



### HTTP

```powershell
java -cp out/src_in others.TestHttpClient https://example.com/
java -cp out/src_in others.TestHttpURL https://example.com/
```
