.class public Lb/m/b/e$a;
.super Lb/m/b/o;
.source ""

# interfaces
.implements Lb/o/u;
.implements Lb/a/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/m/b/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lb/m/b/o<",
        "Lb/m/b/e;",
        ">;",
        "Lb/o/u;",
        "Lb/a/c;"
    }
.end annotation


# instance fields
.field public final synthetic f:Lb/m/b/e;


# direct methods
.method public constructor <init>(Lb/m/b/e;)V
    .locals 0

    iput-object p1, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    invoke-direct {p0, p1}, Lb/m/b/o;-><init>(Lb/m/b/e;)V

    return-void
.end method


# virtual methods
.method public a()Lb/o/d;
    .locals 1

    iget-object v0, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    iget-object v0, v0, Lb/m/b/e;->h:Lb/o/h;

    return-object v0
.end method

.method public b(I)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    invoke-virtual {v0, p1}, Landroid/app/Activity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public c()Landroidx/activity/OnBackPressedDispatcher;
    .locals 1

    iget-object v0, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    .line 1
    iget-object v0, v0, Landroidx/activity/ComponentActivity;->f:Landroidx/activity/OnBackPressedDispatcher;

    return-object v0
.end method

.method public e()Z
    .locals 1

    iget-object v0, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public f(Landroidx/fragment/app/Fragment;)V
    .locals 0

    iget-object p1, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    invoke-virtual {p1}, Lb/m/b/e;->o()V

    return-void
.end method

.method public g()Lb/o/t;
    .locals 1

    iget-object v0, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->g()Lb/o/t;

    move-result-object v0

    return-object v0
.end method

.method public h()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    return-object v0
.end method

.method public i()Landroid/view/LayoutInflater;
    .locals 2

    iget-object v0, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    invoke-virtual {v0}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object v0

    iget-object v1, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    invoke-virtual {v0, v1}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    return-object v0
.end method

.method public j(Landroidx/fragment/app/Fragment;)Z
    .locals 0

    iget-object p1, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public k(Landroidx/fragment/app/Fragment;Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 4

    iget-object v0, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    const/4 v1, 0x1

    .line 1
    iput-boolean v1, v0, Lb/m/b/e;->l:Z

    const/4 v2, -0x1

    const/4 v3, 0x0

    if-ne p3, v2, :cond_0

    .line 2
    :try_start_0
    sget p1, Lb/h/b/a;->b:I

    invoke-virtual {v0, p2, v2, p4}, Lb/m/b/e;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-static {p3}, Lb/m/b/e;->l(I)V

    invoke-virtual {v0, p1}, Lb/m/b/e;->k(Landroidx/fragment/app/Fragment;)I

    move-result p1

    add-int/2addr p1, v1

    shl-int/lit8 p1, p1, 0x10

    const v1, 0xffff

    and-int/2addr p3, v1

    add-int/2addr p1, p3

    .line 4
    sget p3, Lb/h/b/a;->b:I

    invoke-virtual {v0, p2, p1, p4}, Lb/m/b/e;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    :goto_0
    iput-boolean v3, v0, Lb/m/b/e;->l:Z

    return-void

    :catchall_0
    move-exception p1

    iput-boolean v3, v0, Lb/m/b/e;->l:Z

    throw p1
.end method

.method public l()V
    .locals 1

    iget-object v0, p0, Lb/m/b/e$a;->f:Lb/m/b/e;

    invoke-virtual {v0}, Lb/m/b/e;->p()V

    return-void
.end method
