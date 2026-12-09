.class public Lcom/didjdk/adbhelper/FastbootActivity;
.super Lb/b/c/j;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/didjdk/adbhelper/FastbootActivity$e;,
        Lcom/didjdk/adbhelper/FastbootActivity$d;
    }
.end annotation


# static fields
.field public static final synthetic e0:I


# instance fields
.field public A:Landroid/widget/TextView;

.field public B:Landroid/widget/TextView;

.field public C:Landroid/widget/ImageView;

.field public D:Landroid/widget/ImageView;

.field public E:Landroid/widget/TextView;

.field public F:Landroid/widget/TextView;

.field public G:Landroid/widget/Spinner;

.field public H:Landroid/widget/Button;

.field public I:Landroid/widget/Button;

.field public J:Landroid/widget/TextView;

.field public K:Landroid/widget/ProgressBar;

.field public L:Landroid/widget/TextView;

.field public M:Z

.field public N:Landroid/widget/TextView;

.field public O:Landroid/widget/Button;

.field public P:Landroid/widget/EditText;

.field public Q:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public R:Lc/c/a/r3;

.field public S:Ljava/lang/StringBuilder;

.field public T:Ljava/lang/String;

.field public U:Ljava/lang/String;

.field public V:Landroid/hardware/usb/UsbDevice;

.field public W:Landroid/hardware/usb/UsbManager;

.field public X:Landroid/hardware/usb/UsbDeviceConnection;

.field public Y:Lc/c/a/v3;

.field public Z:Ljava/io/InputStream;

.field public a0:Ljava/io/OutputStream;

.field public final b0:Landroid/content/BroadcastReceiver;

.field public final c0:Landroid/os/Handler;

.field public d0:Z

.field public final q:Ljava/lang/String;

.field public final r:Ljava/lang/String;

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:Z

.field public w:Z

.field public x:Landroid/view/View;

.field public y:Landroid/view/View;

.field public z:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lb/b/c/j;-><init>()V

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/didjdk/adbhelper/FastbootActivity;->q:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/didjdk/adbhelper/FastbootActivity;->r:Ljava/lang/String;

    new-instance v0, Lc/c/a/z3/f;

    invoke-direct {v0}, Lc/c/a/z3/f;-><init>()V

    invoke-virtual {v0}, Lc/c/a/z3/f;->toString()Ljava/lang/String;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/FastbootActivity;->s:Z

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/didjdk/adbhelper/FastbootActivity;->t:Z

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/FastbootActivity;->u:Z

    iput-boolean v1, p0, Lcom/didjdk/adbhelper/FastbootActivity;->v:Z

    iput-boolean v1, p0, Lcom/didjdk/adbhelper/FastbootActivity;->w:Z

    iput-boolean v1, p0, Lcom/didjdk/adbhelper/FastbootActivity;->M:Z

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/didjdk/adbhelper/FastbootActivity;->Q:Ljava/util/ArrayList;

    new-instance v0, Lcom/didjdk/adbhelper/FastbootActivity$d;

    invoke-direct {v0, p0}, Lcom/didjdk/adbhelper/FastbootActivity$d;-><init>(Lcom/didjdk/adbhelper/FastbootActivity;)V

    iput-object v0, p0, Lcom/didjdk/adbhelper/FastbootActivity;->b0:Landroid/content/BroadcastReceiver;

    new-instance v0, Lcom/didjdk/adbhelper/FastbootActivity$e;

    invoke-direct {v0, p0}, Lcom/didjdk/adbhelper/FastbootActivity$e;-><init>(Lcom/didjdk/adbhelper/FastbootActivity;)V

    iput-object v0, p0, Lcom/didjdk/adbhelper/FastbootActivity;->c0:Landroid/os/Handler;

    return-void
.end method

.method public static native x(Lcom/didjdk/adbhelper/FastbootActivity;Landroid/hardware/usb/UsbDevice;Landroid/hardware/usb/UsbInterface;)Z
.end method


# virtual methods
.method public native A()V
.end method

.method public final native B(Landroid/hardware/usb/UsbDevice;)Z
.end method

.method public final native C()V
.end method

.method public native D()V
.end method

.method public final native E([BI)V
.end method

.method public native onActivityResult(IILandroid/content/Intent;)V
.end method

.method public native onCreate(Landroid/os/Bundle;)V
.end method

.method public native onCreateOptionsMenu(Landroid/view/Menu;)Z
.end method

.method public native onDestroy()V
.end method

.method public native onOptionsItemSelected(Landroid/view/MenuItem;)Z
.end method

.method public native onRequestPermissionsResult(I[Ljava/lang/String;[I)V
.end method

.method public native y(Landroid/hardware/usb/UsbDevice;)V
.end method

.method public final native z(Ljava/lang/String;I)Landroid/text/SpannableString;
.end method
