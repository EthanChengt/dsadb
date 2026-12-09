.class public final synthetic Lc/c/a/s;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/ConnectActivity;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Landroid/app/ProgressDialog;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/ConnectActivity;Ljava/util/List;Landroid/app/ProgressDialog;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/s;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    iput-object p2, p0, Lc/c/a/s;->c:Ljava/util/List;

    iput-object p3, p0, Lc/c/a/s;->d:Landroid/app/ProgressDialog;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/c/a/s;->b:Lcom/didjdk/adbhelper/ConnectActivity;

    iget-object v1, p0, Lc/c/a/s;->c:Ljava/util/List;

    iget-object v2, p0, Lc/c/a/s;->d:Landroid/app/ProgressDialog;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    if-lez v3, :cond_0

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/String;

    invoke-interface {v1, v3}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/String;

    invoke-virtual {v2}, Landroid/app/ProgressDialog;->dismiss()V

    new-instance v2, Lb/b/c/i$a;

    invoke-direct {v2, v0}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    const v3, 0x7f110075

    invoke-virtual {v0, v3}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v3

    .line 3
    iget-object v4, v2, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v3, v4, Landroidx/appcompat/app/AlertController$b;->d:Ljava/lang/CharSequence;

    .line 4
    new-instance v3, Landroid/widget/ArrayAdapter;

    const v4, 0x1090003

    invoke-direct {v3, v0, v4, v1}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;I[Ljava/lang/Object;)V

    new-instance v4, Lc/c/a/a3;

    invoke-direct {v4, v0, v1}, Lc/c/a/a3;-><init>(Lcom/didjdk/adbhelper/ConnectActivity;[Ljava/lang/String;)V

    .line 5
    iget-object v0, v2, Lb/b/c/i$a;->a:Landroidx/appcompat/app/AlertController$b;

    iput-object v3, v0, Landroidx/appcompat/app/AlertController$b;->m:Landroid/widget/ListAdapter;

    iput-object v4, v0, Landroidx/appcompat/app/AlertController$b;->n:Landroid/content/DialogInterface$OnClickListener;

    .line 6
    invoke-virtual {v2}, Lb/b/c/i$a;->a()Lb/b/c/i;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Dialog;->show()V

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Landroid/app/ProgressDialog;->dismiss()V

    const v1, 0x7f1100b8

    invoke-virtual {v0, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :goto_0
    return-void
.end method
