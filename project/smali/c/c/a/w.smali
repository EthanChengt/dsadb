.class public final synthetic Lc/c/a/w;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/w;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    return-void
.end method


# virtual methods
.method public final onCancel(Landroid/content/DialogInterface;)V
    .locals 1

    iget-object p1, p0, Lc/c/a/w;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 1
    iget-object p1, p1, Lcom/didjdk/adbhelper/ConnectActivity;->x:Landroid/os/Handler;

    const/4 v0, 0x3

    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    return-void
.end method
