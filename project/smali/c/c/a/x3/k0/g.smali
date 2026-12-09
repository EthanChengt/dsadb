.class public final synthetic Lc/c/a/x3/k0/g;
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

    iput-object p1, p0, Lc/c/a/x3/k0/g;->b:Lc/c/a/x3/k0/t;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    iget-object p1, p0, Lc/c/a/x3/k0/g;->b:Lc/c/a/x3/k0/t;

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
    invoke-virtual {p1}, Lc/c/a/x3/k0/t;->J0()V

    iput v1, p1, Lc/c/a/x3/k0/t;->E0:I

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    const v1, 0x7f110101

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lc/c/a/x3/k0/t;->O0(Z)V

    :goto_1
    return-void
.end method
