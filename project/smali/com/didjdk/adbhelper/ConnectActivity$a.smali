.class public Lcom/didjdk/adbhelper/ConnectActivity$a;
.super Ljava/lang/Thread;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/didjdk/adbhelper/ConnectActivity;->y(Landroid/hardware/usb/UsbDevice;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Landroid/hardware/usb/UsbDevice;

.field public final synthetic c:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;Landroid/hardware/usb/UsbDevice;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/ConnectActivity$a;->c:Lcom/didjdk/adbhelper/ConnectActivity;

    iput-object p2, p0, Lcom/didjdk/adbhelper/ConnectActivity$a;->b:Landroid/hardware/usb/UsbDevice;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public native run()V
.end method
