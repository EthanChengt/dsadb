.class public final synthetic Lc/c/a/x3/c0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/h0;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/h0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/c0;->b:Lc/c/a/x3/h0;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 4

    iget-object p1, p0, Lc/c/a/x3/c0;->b:Lc/c/a/x3/h0;

    .line 1
    new-instance v0, Lb/b/c/i$a;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lb/b/c/i$a;-><init>(Landroid/content/Context;)V

    iget-object v1, p1, Lc/c/a/x3/h0;->z0:[Ljava/lang/String;

    iget v2, p1, Lc/c/a/x3/h0;->a0:I

    new-instance v3, Lc/c/a/x3/v;

    invoke-direct {v3, p1}, Lc/c/a/x3/v;-><init>(Lc/c/a/x3/h0;)V

    invoke-virtual {v0, v1, v2, v3}, Lb/b/c/i$a;->e([Ljava/lang/CharSequence;ILandroid/content/DialogInterface$OnClickListener;)Lb/b/c/i$a;

    invoke-virtual {v0}, Lb/b/c/i$a;->a()Lb/b/c/i;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method
