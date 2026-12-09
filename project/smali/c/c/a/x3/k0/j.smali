.class public final synthetic Lc/c/a/x3/k0/j;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/k0/t;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/k0/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/k0/j;->b:Lc/c/a/x3/k0/t;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Lc/c/a/x3/k0/j;->b:Lc/c/a/x3/k0/t;

    .line 1
    iget v0, p1, Lc/c/a/x3/k0/t;->A0:I

    const/4 v1, 0x1

    if-ge v0, v1, :cond_0

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const v1, 0x7f1100bb

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 v2, 0x5

    if-le v0, v2, :cond_1

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    invoke-static {v0}, Lb/s/m;->J(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const-string p1, "\u672a\u89e3\u9501\u9ad8\u7ea7\u529f\u80fd\u6700\u591a\u9009\u62e95\u9879"

    :goto_0
    invoke-static {v0, p1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    new-instance v0, Landroid/content/Intent;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v2

    const-class v3, Lcom/didjdk/adbhelper/FilePickerActivity;

    invoke-direct {v0, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "picker_mode"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/4 v1, 0x2

    invoke-virtual {p1, v0, v1}, Landroidx/fragment/app/Fragment;->F0(Landroid/content/Intent;I)V

    :goto_1
    return-void
.end method
