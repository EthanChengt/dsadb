.class public Lc/c/a/v3;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Landroid/hardware/usb/UsbDeviceConnection;

.field public final b:Landroid/hardware/usb/UsbEndpoint;

.field public final c:Landroid/hardware/usb/UsbEndpoint;

.field public final d:Landroid/hardware/usb/UsbInterface;

.field public e:Ljava/net/ServerSocket;

.field public f:Ljava/io/InputStream;

.field public g:Ljava/io/OutputStream;

.field public h:Lc/c/a/r3;

.field public i:Lcom/didjdk/adbhelper/ConnectActivity;

.field public j:Z

.field public final k:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Landroid/hardware/usb/UsbRequest;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/hardware/usb/UsbDeviceConnection;Landroid/hardware/usb/UsbInterface;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/v3;->j:Z

    new-instance v1, Ljava/util/LinkedList;

    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    iput-object v1, p0, Lc/c/a/v3;->k:Ljava/util/LinkedList;

    iput-object p1, p0, Lc/c/a/v3;->a:Landroid/hardware/usb/UsbDeviceConnection;

    iput-object p2, p0, Lc/c/a/v3;->d:Landroid/hardware/usb/UsbInterface;

    const/4 p1, 0x0

    move-object v0, p1

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p2}, Landroid/hardware/usb/UsbInterface;->getEndpointCount()I

    move-result v2

    if-ge v1, v2, :cond_2

    invoke-virtual {p2, v1}, Landroid/hardware/usb/UsbInterface;->getEndpoint(I)Landroid/hardware/usb/UsbEndpoint;

    move-result-object v2

    invoke-virtual {v2}, Landroid/hardware/usb/UsbEndpoint;->getType()I

    move-result v3

    const/4 v4, 0x2

    if-ne v3, v4, :cond_1

    invoke-virtual {v2}, Landroid/hardware/usb/UsbEndpoint;->getDirection()I

    move-result v3

    if-nez v3, :cond_0

    move-object p1, v2

    goto :goto_1

    :cond_0
    move-object v0, v2

    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    if-eqz p1, :cond_3

    if-eqz v0, :cond_3

    iput-object p1, p0, Lc/c/a/v3;->b:Landroid/hardware/usb/UsbEndpoint;

    iput-object v0, p0, Lc/c/a/v3;->c:Landroid/hardware/usb/UsbEndpoint;

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "not all endpoints found"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    goto :goto_3

    :goto_2
    throw p1

    :goto_3
    goto :goto_2
.end method

.method public constructor <init>(Landroid/hardware/usb/UsbDeviceConnection;Landroid/hardware/usb/UsbInterface;Lcom/didjdk/adbhelper/ConnectActivity;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/v3;->j:Z

    new-instance v1, Ljava/util/LinkedList;

    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    iput-object v1, p0, Lc/c/a/v3;->k:Ljava/util/LinkedList;

    iput-object p1, p0, Lc/c/a/v3;->a:Landroid/hardware/usb/UsbDeviceConnection;

    iput-object p2, p0, Lc/c/a/v3;->d:Landroid/hardware/usb/UsbInterface;

    iput-object p3, p0, Lc/c/a/v3;->i:Lcom/didjdk/adbhelper/ConnectActivity;

    iget-object p1, p3, Lcom/didjdk/adbhelper/ConnectActivity;->I:Lc/c/a/r3;

    iput-object p1, p0, Lc/c/a/v3;->h:Lc/c/a/r3;

    .line 1
    new-instance p1, Ljava/lang/Thread;

    new-instance p3, Lc/c/a/t3;

    invoke-direct {p3, p0}, Lc/c/a/t3;-><init>(Lc/c/a/v3;)V

    invoke-direct {p1, p3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    const/4 p1, 0x0

    move-object p3, p1

    .line 2
    :goto_0
    invoke-virtual {p2}, Landroid/hardware/usb/UsbInterface;->getEndpointCount()I

    move-result v1

    if-ge v0, v1, :cond_2

    invoke-virtual {p2, v0}, Landroid/hardware/usb/UsbInterface;->getEndpoint(I)Landroid/hardware/usb/UsbEndpoint;

    move-result-object v1

    invoke-virtual {v1}, Landroid/hardware/usb/UsbEndpoint;->getType()I

    move-result v2

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1

    invoke-virtual {v1}, Landroid/hardware/usb/UsbEndpoint;->getDirection()I

    move-result v2

    if-nez v2, :cond_0

    move-object p1, v1

    goto :goto_1

    :cond_0
    move-object p3, v1

    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    if-eqz p1, :cond_3

    if-eqz p3, :cond_3

    iput-object p1, p0, Lc/c/a/v3;->b:Landroid/hardware/usb/UsbEndpoint;

    iput-object p3, p0, Lc/c/a/v3;->c:Landroid/hardware/usb/UsbEndpoint;

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    goto :goto_3

    :goto_2
    throw p1

    :goto_3
    goto :goto_2
.end method

.method public static a(Lc/c/a/v3;)V
    .locals 5

    const/16 v0, 0x18

    new-array v1, v0, [B

    .line 1
    invoke-virtual {p0, v1, v0}, Lc/c/a/v3;->e([BI)V

    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    const/16 v1, 0xc

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    const/16 v1, 0x4000

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    new-array v2, v1, [B

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_1

    sub-int v4, v0, v3

    if-ge v4, v1, :cond_0

    invoke-virtual {p0, v2, v4}, Lc/c/a/v3;->e([BI)V

    move v3, v0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v2, v1}, Lc/c/a/v3;->e([BI)V

    add-int/2addr v3, v1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static b(Lc/c/a/v3;)V
    .locals 6

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v0, 0x18

    :try_start_0
    new-array v1, v0, [B

    invoke-virtual {p0, v1, v0}, Lc/c/a/v3;->d([BI)V

    iget-object v2, p0, Lc/c/a/v3;->g:Ljava/io/OutputStream;

    invoke-virtual {v2, v1}, Ljava/io/OutputStream;->write([B)V

    iget-object v2, p0, Lc/c/a/v3;->g:Ljava/io/OutputStream;

    invoke-virtual {v2}, Ljava/io/OutputStream;->flush()V

    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    const/16 v1, 0xc

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v0

    const/16 v1, 0x4000

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    new-array v2, v1, [B

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v0, :cond_1

    sub-int v5, v0, v4

    if-ge v5, v1, :cond_0

    invoke-virtual {p0, v2, v5}, Lc/c/a/v3;->d([BI)V

    iget-object v4, p0, Lc/c/a/v3;->g:Ljava/io/OutputStream;

    invoke-virtual {v4, v2, v3, v5}, Ljava/io/OutputStream;->write([BII)V

    move v4, v0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, v2, v1}, Lc/c/a/v3;->d([BI)V

    iget-object v5, p0, Lc/c/a/v3;->g:Ljava/io/OutputStream;

    invoke-virtual {v5, v2}, Ljava/io/OutputStream;->write([B)V

    add-int/2addr v4, v1

    goto :goto_0

    :cond_1
    iget-object p0, p0, Lc/c/a/v3;->g:Ljava/io/OutputStream;

    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/io/IOException;->printStackTrace()V

    :goto_1
    return-void
.end method


# virtual methods
.method public c()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/c/a/v3;->j:Z

    iget-object v0, p0, Lc/c/a/v3;->a:Landroid/hardware/usb/UsbDeviceConnection;

    iget-object v1, p0, Lc/c/a/v3;->d:Landroid/hardware/usb/UsbInterface;

    invoke-virtual {v0, v1}, Landroid/hardware/usb/UsbDeviceConnection;->releaseInterface(Landroid/hardware/usb/UsbInterface;)Z

    iget-object v0, p0, Lc/c/a/v3;->a:Landroid/hardware/usb/UsbDeviceConnection;

    invoke-virtual {v0}, Landroid/hardware/usb/UsbDeviceConnection;->close()V

    :try_start_0
    iget-object v0, p0, Lc/c/a/v3;->e:Ljava/net/ServerSocket;

    invoke-virtual {v0}, Ljava/net/ServerSocket;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    :goto_0
    return-void
.end method

.method public d([BI)V
    .locals 5

    .line 1
    iget-object v0, p0, Lc/c/a/v3;->k:Ljava/util/LinkedList;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lc/c/a/v3;->k:Ljava/util/LinkedList;

    invoke-virtual {v1}, Ljava/util/LinkedList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Landroid/hardware/usb/UsbRequest;

    invoke-direct {v1}, Landroid/hardware/usb/UsbRequest;-><init>()V

    iget-object v2, p0, Lc/c/a/v3;->a:Landroid/hardware/usb/UsbDeviceConnection;

    iget-object v3, p0, Lc/c/a/v3;->c:Landroid/hardware/usb/UsbEndpoint;

    invoke-virtual {v1, v2, v3}, Landroid/hardware/usb/UsbRequest;->initialize(Landroid/hardware/usb/UsbDeviceConnection;Landroid/hardware/usb/UsbEndpoint;)Z

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lc/c/a/v3;->k:Ljava/util/LinkedList;

    invoke-virtual {v1}, Ljava/util/LinkedList;->removeFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/hardware/usb/UsbRequest;

    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 2
    invoke-static {p2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/hardware/usb/UsbRequest;->setClientData(Ljava/lang/Object;)V

    invoke-virtual {v1, v0, p2}, Landroid/hardware/usb/UsbRequest;->queue(Ljava/nio/ByteBuffer;I)Z

    move-result v1

    if-eqz v1, :cond_5

    :goto_1
    iget-object v1, p0, Lc/c/a/v3;->a:Landroid/hardware/usb/UsbDeviceConnection;

    invoke-virtual {v1}, Landroid/hardware/usb/UsbDeviceConnection;->requestWait()Landroid/hardware/usb/UsbRequest;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroid/hardware/usb/UsbRequest;->getClientData()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/nio/ByteBuffer;

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Landroid/hardware/usb/UsbRequest;->setClientData(Ljava/lang/Object;)V

    invoke-virtual {v1}, Landroid/hardware/usb/UsbRequest;->getEndpoint()Landroid/hardware/usb/UsbEndpoint;

    move-result-object v3

    iget-object v4, p0, Lc/c/a/v3;->b:Landroid/hardware/usb/UsbEndpoint;

    if-ne v3, v4, :cond_1

    goto :goto_1

    :cond_1
    if-ne v0, v2, :cond_3

    .line 3
    iget-object v2, p0, Lc/c/a/v3;->k:Ljava/util/LinkedList;

    monitor-enter v2

    :try_start_1
    iget-object v3, p0, Lc/c/a/v3;->k:Ljava/util/LinkedList;

    invoke-virtual {v3, v1}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 4
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v1

    if-lt v1, p2, :cond_2

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1, p2}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    :cond_2
    return-void

    :catchall_0
    move-exception p1

    .line 5
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    .line 6
    :cond_3
    new-instance p1, Ljava/io/IOException;

    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    throw p1

    :cond_4
    new-instance p1, Ljava/io/IOException;

    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    throw p1

    :cond_5
    new-instance p1, Ljava/io/IOException;

    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    throw p1

    :catchall_1
    move-exception p1

    .line 7
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_3

    :goto_2
    throw p1

    :goto_3
    goto :goto_2
.end method

.method public final e([BI)V
    .locals 7

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v1, p2, :cond_0

    :try_start_0
    iget-object v3, p0, Lc/c/a/v3;->f:Ljava/io/InputStream;

    sub-int v4, p2, v2

    invoke-virtual {v3, p1, v2, v4}, Ljava/io/InputStream;->read([BII)I

    move-result v2

    add-int/2addr v2, v1

    move v1, v2

    goto :goto_0

    .line 1
    :cond_0
    invoke-static {p1}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    new-array v1, p2, [B

    invoke-static {p1, v0, v1, v0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    const/4 v2, 0x0

    :goto_1
    iget-object v3, p0, Lc/c/a/v3;->a:Landroid/hardware/usb/UsbDeviceConnection;

    iget-object v4, p0, Lc/c/a/v3;->b:Landroid/hardware/usb/UsbEndpoint;

    sub-int v5, p2, v2

    const/16 v6, 0x3e8

    invoke-virtual {v3, v4, v1, v5, v6}, Landroid/hardware/usb/UsbDeviceConnection;->bulkTransfer(Landroid/hardware/usb/UsbEndpoint;[BII)I

    move-result v3

    if-ltz v3, :cond_2

    add-int/2addr v2, v3

    if-lt v2, p2, :cond_1

    goto :goto_2

    :cond_1
    sub-int v3, p2, v2

    invoke-static {p1, v2, v1, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    goto :goto_1

    :cond_2
    :goto_2
    if-ltz v3, :cond_3

    goto :goto_3

    :cond_3
    new-instance p1, Ljava/io/IOException;

    invoke-direct {p1}, Ljava/io/IOException;-><init>()V

    throw p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p1

    .line 2
    invoke-virtual {p1}, Ljava/io/IOException;->printStackTrace()V

    :goto_3
    return-void
.end method
