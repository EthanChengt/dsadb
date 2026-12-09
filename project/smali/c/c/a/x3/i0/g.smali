.class public final synthetic Lc/c/a/x3/i0/g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/i0/q;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/i0/q;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/g;->b:Lc/c/a/x3/i0/q;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lc/c/a/x3/i0/g;->b:Lc/c/a/x3/i0/q;

    .line 1
    new-instance v0, Lc/c/a/a4/g;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/g;-><init>(Landroid/content/Context;)V

    const v1, 0x7f11007d

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/g;->f(Ljava/lang/String;)V

    const v1, 0x7f11003b

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/g;->b(Ljava/lang/String;)V

    const v1, 0x7f11003c

    invoke-virtual {p1, v1}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/c/a/a4/g;->b(Ljava/lang/String;)V

    new-instance v1, Lc/c/a/x3/i0/i;

    invoke-direct {v1, p1, v0}, Lc/c/a/x3/i0/i;-><init>(Lc/c/a/x3/i0/q;Lc/c/a/a4/g;)V

    invoke-virtual {v0, v1}, Lc/c/a/a4/g;->e(Lc/c/a/a4/c$a;)V

    invoke-virtual {v0}, Lc/c/a/a4/g;->g()V

    return-void
.end method
