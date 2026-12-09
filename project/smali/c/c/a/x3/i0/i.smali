.class public final synthetic Lc/c/a/x3/i0/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/c/a/a4/c$a;


# instance fields
.field public final synthetic a:Lc/c/a/x3/i0/q;

.field public final synthetic b:Lc/c/a/a4/g;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/i0/q;Lc/c/a/a4/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/i;->a:Lc/c/a/x3/i0/q;

    iput-object p2, p0, Lc/c/a/x3/i0/i;->b:Lc/c/a/a4/g;

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 6

    iget-object v0, p0, Lc/c/a/x3/i0/i;->a:Lc/c/a/x3/i0/q;

    iget-object v1, p0, Lc/c/a/x3/i0/i;->b:Lc/c/a/a4/g;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x3

    if-nez p1, :cond_0

    .line 2
    new-instance v3, Landroid/content/Intent;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v4

    const-class v5, Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-direct {v3, v4, v5}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v4, "picker_mode"

    invoke-virtual {v3, v4, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-virtual {v0, v3, v2}, Landroidx/fragment/app/Fragment;->F0(Landroid/content/Intent;I)V

    :cond_0
    const/4 v3, 0x1

    if-ne p1, v3, :cond_2

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    invoke-static {p1}, Lb/s/m;->J(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Landroid/content/Intent;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v3

    const-class v4, Lcom/didjdk/adbhelper/AppPickerActivity;

    invoke-direct {p1, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1, v2}, Landroidx/fragment/app/Fragment;->F0(Landroid/content/Intent;I)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object p1

    const v2, 0x7f110036

    invoke-virtual {v0, v2}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    .line 3
    :cond_2
    :goto_0
    iget-object p1, v1, Lc/c/a/a4/g;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
