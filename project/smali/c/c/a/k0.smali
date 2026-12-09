.class public final synthetic Lc/c/a/k0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/FastbootActivity;

.field public final synthetic c:Lc/c/a/a4/h;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/FastbootActivity;Lc/c/a/a4/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/k0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iput-object p2, p0, Lc/c/a/k0;->c:Lc/c/a/a4/h;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lc/c/a/k0;->b:Lcom/didjdk/adbhelper/FastbootActivity;

    iget-object v0, p0, Lc/c/a/k0;->c:Lc/c/a/a4/h;

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v0, v0, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    .line 3
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/didjdk/adbhelper/UnlockActivity;

    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void
.end method
