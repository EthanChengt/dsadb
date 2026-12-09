.class public final synthetic Lc/c/a/y;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final synthetic a:Lcom/didjdk/adbhelper/ConnectActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/y;->a:Lcom/didjdk/adbhelper/ConnectActivity;

    return-void
.end method


# virtual methods
.method public final handleMessage(Landroid/os/Message;)Z
    .locals 3

    iget-object v0, p0, Lc/c/a/y;->a:Lcom/didjdk/adbhelper/ConnectActivity;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget p1, p1, Landroid/os/Message;->what:I

    iput p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->y:I

    const/4 v1, 0x1

    if-eqz p1, :cond_1

    if-eq p1, v1, :cond_0

    const/4 v1, 0x2

    if-eq p1, v1, :cond_0

    const/4 v1, 0x3

    if-eq p1, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/didjdk/adbhelper/ConnectActivity;->z()V

    goto :goto_0

    .line 3
    :cond_1
    invoke-virtual {v0}, Lcom/didjdk/adbhelper/ConnectActivity;->z()V

    new-instance p1, Landroid/app/ProgressDialog;

    invoke-direct {p1, v0}, Landroid/app/ProgressDialog;-><init>(Landroid/content/Context;)V

    iput-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->B:Landroid/app/ProgressDialog;

    const v2, 0x7f110047

    invoke-virtual {v0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/app/ProgressDialog;->setTitle(Ljava/lang/CharSequence;)V

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->B:Landroid/app/ProgressDialog;

    const v2, 0x7f110045

    invoke-virtual {v0, v2}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/app/ProgressDialog;->setMessage(Ljava/lang/CharSequence;)V

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->B:Landroid/app/ProgressDialog;

    invoke-virtual {p1, v1}, Landroid/app/ProgressDialog;->setCancelable(Z)V

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->B:Landroid/app/ProgressDialog;

    new-instance v1, Lc/c/a/w;

    invoke-direct {v1, v0}, Lc/c/a/w;-><init>(Lcom/didjdk/adbhelper/ConnectActivity;)V

    invoke-virtual {p1, v1}, Landroid/app/ProgressDialog;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)V

    iget-object p1, v0, Lcom/didjdk/adbhelper/ConnectActivity;->B:Landroid/app/ProgressDialog;

    invoke-virtual {p1}, Landroid/app/ProgressDialog;->show()V

    :goto_0
    const/4 p1, 0x0

    return p1
.end method
