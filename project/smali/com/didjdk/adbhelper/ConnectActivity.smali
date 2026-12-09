.class public Lcom/didjdk/adbhelper/ConnectActivity;
.super Lc/c/a/y2;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/didjdk/adbhelper/ConnectActivity$d;,
        Lcom/didjdk/adbhelper/ConnectActivity$c;,
        Lcom/didjdk/adbhelper/ConnectActivity$b;
    }
.end annotation


# static fields
.field public static final U:Ljava/lang/String;

.field public static final V:Ljava/lang/String;

.field public static final W:Ljava/lang/String;

.field public static final X:Ljava/lang/String;

.field public static final Y:Ljava/lang/String;


# instance fields
.field public A:Z

.field public B:Landroid/app/ProgressDialog;

.field public final C:Ljava/lang/StringBuilder;

.field public final D:Ljava/lang/StringBuilder;

.field public final E:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lc/c/a/w3/a;",
            ">;"
        }
    .end annotation
.end field

.field public F:Ljava/lang/String;

.field public G:Ljava/lang/String;

.field public H:Lc/c/a/w3/a;

.field public I:Lc/c/a/r3;

.field public J:Lc/c/a/r3;

.field public K:Z

.field public L:Landroid/widget/TextView;

.field public M:Lcom/didjdk/adbhelper/ConnectActivity$b;

.field public N:Lcom/didjdk/adbhelper/ConnectActivity$c;

.field public O:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public P:Lc/c/a/v3;

.field public Q:Landroid/hardware/usb/UsbDevice;

.field public R:Landroid/hardware/usb/UsbManager;

.field public S:Landroid/content/IntentFilter;

.field public final T:Landroid/content/BroadcastReceiver;

.field public q:Landroid/content/SharedPreferences;

.field public r:Ljava/lang/String;

.field public s:Ljava/lang/String;

.field public t:Lc/c/a/z3/a;

.field public u:Z

.field public v:I

.field public w:Ljava/lang/String;

.field public x:Landroid/os/Handler;

.field public y:I

.field public z:Landroid/widget/AutoCompleteTextView;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/didjdk/adbhelper/ConnectActivity;->U:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/didjdk/adbhelper/ConnectActivity;->V:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/didjdk/adbhelper/ConnectActivity;->W:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/didjdk/adbhelper/ConnectActivity;->X:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/didjdk/adbhelper/ConnectActivity;->Y:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lc/c/a/y2;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/ConnectActivity;->u:Z

    const/16 v1, 0x13ad

    iput v1, p0, Lcom/didjdk/adbhelper/ConnectActivity;->v:I

    iput v0, p0, Lcom/didjdk/adbhelper/ConnectActivity;->y:I

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/ConnectActivity;->A:Z

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v1, p0, Lcom/didjdk/adbhelper/ConnectActivity;->C:Ljava/lang/StringBuilder;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v1, p0, Lcom/didjdk/adbhelper/ConnectActivity;->D:Ljava/lang/StringBuilder;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lcom/didjdk/adbhelper/ConnectActivity;->E:Ljava/util/ArrayList;

    const-string v1, "null"

    iput-object v1, p0, Lcom/didjdk/adbhelper/ConnectActivity;->F:Ljava/lang/String;

    iput-boolean v0, p0, Lcom/didjdk/adbhelper/ConnectActivity;->K:Z

    new-instance v0, Lcom/didjdk/adbhelper/ConnectActivity$d;

    invoke-direct {v0, p0}, Lcom/didjdk/adbhelper/ConnectActivity$d;-><init>(Lcom/didjdk/adbhelper/ConnectActivity;)V

    iput-object v0, p0, Lcom/didjdk/adbhelper/ConnectActivity;->T:Landroid/content/BroadcastReceiver;

    return-void
.end method

.method public static native x(Lcom/didjdk/adbhelper/ConnectActivity;Landroid/hardware/usb/UsbDevice;Landroid/hardware/usb/UsbInterface;)Z
.end method


# virtual methods
.method public final native A(Landroid/hardware/usb/UsbDevice;)Z
.end method

.method public final native B()V
.end method

.method public final native C(Ljava/lang/String;)V
.end method

.method public native onActivityResult(IILandroid/content/Intent;)V
.end method

.method public native onBackPressed()V
.end method

.method public native onCreate(Landroid/os/Bundle;)V
.end method

.method public native onCreateOptionsMenu(Landroid/view/Menu;)Z
.end method

.method public native onDestroy()V
.end method

.method public native onOptionsItemSelected(Landroid/view/MenuItem;)Z
.end method

.method public native onResume()V
.end method

.method public native onStop()V
.end method

.method public final native y(Landroid/hardware/usb/UsbDevice;)V
.end method

.method public final native z()V
.end method
