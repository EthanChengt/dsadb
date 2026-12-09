.class public final synthetic Lc/c/a/e0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FastbootActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/e0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 20

    move-object/from16 v1, p0

    iget-object v2, v1, Lc/c/a/e0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    .line 1
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    :try_start_0
    new-instance v0, Ljava/net/ServerSocket;

    const/16 v3, 0x138f

    invoke-direct {v0, v3}, Ljava/net/ServerSocket;-><init>(I)V

    :goto_0
    iget-boolean v3, v2, Lcom/didjdk/adbhelper/FastbootActivity;->d0:Z

    if-eqz v3, :cond_e

    invoke-virtual {v0}, Ljava/net/ServerSocket;->accept()Ljava/net/Socket;

    move-result-object v3

    iget-boolean v4, v2, Lcom/didjdk/adbhelper/FastbootActivity;->d0:Z

    if-nez v4, :cond_0

    goto/16 :goto_8

    :cond_0
    invoke-virtual {v3}, Ljava/net/Socket;->getInputStream()Ljava/io/InputStream;

    move-result-object v4

    iput-object v4, v2, Lcom/didjdk/adbhelper/FastbootActivity;->Z:Ljava/io/InputStream;

    invoke-virtual {v3}, Ljava/net/Socket;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v4

    iput-object v4, v2, Lcom/didjdk/adbhelper/FastbootActivity;->a0:Ljava/io/OutputStream;

    const/4 v4, 0x4

    new-array v5, v4, [B

    iget-object v6, v2, Lcom/didjdk/adbhelper/FastbootActivity;->Z:Ljava/io/InputStream;

    invoke-virtual {v6, v5}, Ljava/io/InputStream;->read([B)I

    move-result v6

    if-ne v6, v4, :cond_1

    iget-object v4, v2, Lcom/didjdk/adbhelper/FastbootActivity;->a0:Ljava/io/OutputStream;

    invoke-virtual {v4, v5}, Ljava/io/OutputStream;->write([B)V

    iget-object v4, v2, Lcom/didjdk/adbhelper/FastbootActivity;->a0:Ljava/io/OutputStream;

    invoke-virtual {v4}, Ljava/io/OutputStream;->flush()V

    :cond_1
    const/16 v4, 0x8

    new-array v4, v4, [B

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x15

    if-ge v5, v6, :cond_2

    const/16 v5, 0x4000

    goto :goto_1

    :cond_2
    const/high16 v5, 0x100000

    :cond_3
    :goto_1
    iget-object v6, v2, Lcom/didjdk/adbhelper/FastbootActivity;->Z:Ljava/io/InputStream;

    invoke-virtual {v6, v4}, Ljava/io/InputStream;->read([B)I

    move-result v6

    const/4 v7, -0x1

    if-le v6, v7, :cond_d

    invoke-static {v4}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v8
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    long-to-int v6, v8

    const-string v9, ""

    const/4 v10, 0x0

    :goto_2
    const/16 v11, 0x40

    if-ge v10, v6, :cond_a

    :try_start_1
    new-array v15, v5, [B

    sub-int v12, v6, v10

    invoke-static {v12, v5}, Ljava/lang/Math;->min(II)I

    move-result v14

    const/4 v12, 0x0

    :goto_3
    if-ge v12, v14, :cond_4

    iget-object v13, v2, Lcom/didjdk/adbhelper/FastbootActivity;->Z:Ljava/io/InputStream;

    sub-int v7, v14, v12

    invoke-virtual {v13, v15, v12, v7}, Ljava/io/InputStream;->read([BII)I

    move-result v7

    add-int/2addr v12, v7

    const/4 v7, -0x1

    goto :goto_3

    :cond_4
    add-int/2addr v10, v14

    iget-object v7, v2, Lcom/didjdk/adbhelper/FastbootActivity;->Y:Lc/c/a/v3;

    if-eqz v7, :cond_7

    const/4 v13, 0x0

    :goto_4
    if-ge v13, v14, :cond_6

    .line 3
    iget-object v12, v7, Lc/c/a/v3;->a:Landroid/hardware/usb/UsbDeviceConnection;

    iget-object v8, v7, Lc/c/a/v3;->b:Landroid/hardware/usb/UsbEndpoint;

    sub-int v16, v14, v13

    const/16 v17, 0x3e8

    move/from16 v18, v13

    move-object v13, v8

    move v8, v14

    move-object v14, v15

    move-object/from16 v19, v15

    move/from16 v15, v18

    invoke-virtual/range {v12 .. v17}, Landroid/hardware/usb/UsbDeviceConnection;->bulkTransfer(Landroid/hardware/usb/UsbEndpoint;[BIII)I

    move-result v12

    add-int v13, v18, v12

    if-gez v12, :cond_5

    goto :goto_5

    :cond_5
    move v14, v8

    move-object/from16 v15, v19

    goto :goto_4

    :cond_6
    move v8, v14

    move-object/from16 v19, v15

    .line 4
    :goto_5
    iget-boolean v7, v2, Lcom/didjdk/adbhelper/FastbootActivity;->M:Z

    if-eqz v7, :cond_8

    iget-object v7, v2, Lcom/didjdk/adbhelper/FastbootActivity;->K:Landroid/widget/ProgressBar;

    if-eqz v7, :cond_8

    mul-int/lit8 v7, v10, 0x64

    div-int/2addr v7, v6

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    div-int/lit16 v13, v10, 0x400

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v13, "KB/"

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    div-int/lit16 v13, v6, 0x400

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v13, "KB ("

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v13, v7, -0x1

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v13, "%)"

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    new-instance v13, Lc/c/a/q0;

    invoke-direct {v13, v2, v7, v12}, Lc/c/a/q0;-><init>(Lcom/didjdk/adbhelper/FastbootActivity;ILjava/lang/String;)V

    invoke-virtual {v2, v13}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    goto :goto_6

    :cond_7
    move v8, v14

    move-object/from16 v19, v15

    :cond_8
    :goto_6
    if-gt v10, v8, :cond_9

    if-gt v6, v11, :cond_9

    new-instance v7, Ljava/lang/String;

    move-object/from16 v9, v19

    const/4 v11, 0x0

    invoke-direct {v7, v9, v11, v8}, Ljava/lang/String;-><init>([BII)V

    move-object v9, v7

    :cond_9
    const/4 v7, -0x1

    goto/16 :goto_2

    :cond_a
    const/4 v6, 0x0

    iput-boolean v6, v2, Lcom/didjdk/adbhelper/FastbootActivity;->M:Z

    const-string v6, "download:.+"

    invoke-virtual {v9, v6}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v6
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz v6, :cond_b

    :try_start_2
    new-instance v6, Lc/c/a/c0;

    invoke-direct {v6, v2}, Lc/c/a/c0;-><init>(Lcom/didjdk/adbhelper/FastbootActivity;)V

    invoke-virtual {v2, v6}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    const/4 v6, 0x1

    iput-boolean v6, v2, Lcom/didjdk/adbhelper/FastbootActivity;->M:Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    :cond_b
    :try_start_3
    iget-object v6, v2, Lcom/didjdk/adbhelper/FastbootActivity;->Y:Lc/c/a/v3;

    if-eqz v6, :cond_c

    new-array v6, v11, [B

    :goto_7
    iget-object v7, v2, Lcom/didjdk/adbhelper/FastbootActivity;->Y:Lc/c/a/v3;

    .line 5
    iget-object v8, v7, Lc/c/a/v3;->a:Landroid/hardware/usb/UsbDeviceConnection;

    iget-object v7, v7, Lc/c/a/v3;->c:Landroid/hardware/usb/UsbEndpoint;

    const/16 v9, 0x3e8

    invoke-virtual {v8, v7, v6, v11, v9}, Landroid/hardware/usb/UsbDeviceConnection;->bulkTransfer(Landroid/hardware/usb/UsbEndpoint;[BII)I

    move-result v7

    const/4 v8, -0x1

    if-le v7, v8, :cond_3

    .line 6
    invoke-virtual {v2, v6, v7}, Lcom/didjdk/adbhelper/FastbootActivity;->E([BI)V

    goto :goto_7

    :cond_c
    const-string v6, "FAILno device"

    invoke-virtual {v6}, Ljava/lang/String;->getBytes()[B

    move-result-object v6

    array-length v7, v6

    invoke-virtual {v2, v6, v7}, Lcom/didjdk/adbhelper/FastbootActivity;->E([BI)V

    goto/16 :goto_1

    :cond_d
    invoke-virtual {v3}, Ljava/net/Socket;->close()V

    goto/16 :goto_0

    :cond_e
    :goto_8
    invoke-virtual {v0}, Ljava/net/ServerSocket;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_9

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    new-instance v3, Lc/c/a/h0;

    invoke-direct {v3, v2, v0}, Lc/c/a/h0;-><init>(Lcom/didjdk/adbhelper/FastbootActivity;Ljava/lang/Exception;)V

    invoke-virtual {v2, v3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :goto_9
    return-void
.end method
