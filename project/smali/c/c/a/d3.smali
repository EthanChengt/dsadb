.class public Lc/c/a/d3;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroid/hardware/usb/UsbDeviceConnection;

.field public final synthetic c:Landroid/hardware/usb/UsbInterface;

.field public final synthetic d:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;Landroid/hardware/usb/UsbDeviceConnection;Landroid/hardware/usb/UsbInterface;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/d3;->d:Lcom/didjdk/adbhelper/ConnectActivity;

    iput-object p2, p0, Lc/c/a/d3;->b:Landroid/hardware/usb/UsbDeviceConnection;

    iput-object p3, p0, Lc/c/a/d3;->c:Landroid/hardware/usb/UsbInterface;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    :goto_0
    iget-object v0, p0, Lc/c/a/d3;->d:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 1
    iget-boolean v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->K:Z

    if-nez v1, :cond_0

    const-wide/16 v0, 0x64

    .line 2
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/InterruptedException;->printStackTrace()V

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, v0, Lcom/didjdk/adbhelper/ConnectActivity;->x:Landroid/os/Handler;

    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    iget-object v0, p0, Lc/c/a/d3;->d:Lcom/didjdk/adbhelper/ConnectActivity;

    new-instance v1, Lc/c/a/v3;

    iget-object v2, p0, Lc/c/a/d3;->b:Landroid/hardware/usb/UsbDeviceConnection;

    iget-object v3, p0, Lc/c/a/d3;->c:Landroid/hardware/usb/UsbInterface;

    invoke-direct {v1, v2, v3, v0}, Lc/c/a/v3;-><init>(Landroid/hardware/usb/UsbDeviceConnection;Landroid/hardware/usb/UsbInterface;Lcom/didjdk/adbhelper/ConnectActivity;)V

    iput-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->P:Lc/c/a/v3;

    iget-object v0, p0, Lc/c/a/d3;->d:Lcom/didjdk/adbhelper/ConnectActivity;

    iget-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->r:Ljava/lang/String;

    .line 5
    iput-object v1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->F:Ljava/lang/String;

    return-void
.end method
