.class public Lcom/didjdk/adbhelper/FastbootActivity$b;
.super Ljava/lang/Thread;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/didjdk/adbhelper/FastbootActivity;->y(Landroid/hardware/usb/UsbDevice;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Landroid/hardware/usb/UsbDevice;

.field public final synthetic c:Lcom/didjdk/adbhelper/FastbootActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;Landroid/hardware/usb/UsbDevice;)V
    .locals 0

    iput-object p1, p0, Lcom/didjdk/adbhelper/FastbootActivity$b;->c:Lcom/didjdk/adbhelper/FastbootActivity;

    iput-object p2, p0, Lcom/didjdk/adbhelper/FastbootActivity$b;->b:Landroid/hardware/usb/UsbDevice;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public native run()V
.end method
