.class public Lc/c/a/x3/i0/r;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/i0/u;

.field public final synthetic c:Lc/c/a/x3/i0/q;


# direct methods
.method public constructor <init>(Lc/c/a/x3/i0/q;Lc/c/a/x3/i0/u;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/i0/r;->c:Lc/c/a/x3/i0/q;

    iput-object p2, p0, Lc/c/a/x3/i0/r;->b:Lc/c/a/x3/i0/u;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lc/c/a/x3/i0/r;->c:Lc/c/a/x3/i0/q;

    .line 1
    iget-object p1, p1, Lc/c/a/x3/i0/q;->j0:Lc/c/a/r3;

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lc/c/a/x3/i0/r;->c:Lc/c/a/x3/i0/q;

    iget-object v1, v1, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "shell pm "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/c/a/x3/i0/r;->b:Lc/c/a/x3/i0/u;

    iget-boolean v1, v1, Lc/c/a/x3/i0/u;->f:Z

    if-eqz v1, :cond_0

    const-string v1, "disable-user "

    goto :goto_0

    :cond_0
    const-string v1, "enable "

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/c/a/x3/i0/r;->b:Lc/c/a/x3/i0/u;

    iget-object v1, v1, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " 2>&1;echo $?"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/c/a/x3/i0/r;->b:Lc/c/a/x3/i0/u;

    iget-boolean v1, v1, Lc/c/a/x3/i0/u;->f:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Lc/c/a/x3/i0/r;->c:Lc/c/a/x3/i0/q;

    .line 3
    iget-object v1, v1, Lc/c/a/x3/i0/q;->n0:Ljava/lang/String;

    goto :goto_1

    .line 4
    :cond_1
    iget-object v1, p0, Lc/c/a/x3/i0/r;->c:Lc/c/a/x3/i0/q;

    .line 5
    iget-object v1, v1, Lc/c/a/x3/i0/q;->o0:Ljava/lang/String;

    .line 6
    :goto_1
    invoke-static {v0, v1, p1}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    iget-object p1, p0, Lc/c/a/x3/i0/r;->c:Lc/c/a/x3/i0/q;

    iget-object p1, p1, Lc/c/a/x3/i0/q;->e0:Lc/c/a/a4/h;

    .line 7
    iget-object p1, p1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    .line 8
    iget-object p1, p0, Lc/c/a/x3/i0/r;->c:Lc/c/a/x3/i0/q;

    const v0, 0x7f1100e6

    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v0

    .line 9
    invoke-virtual {p1, v0}, Lc/c/a/x3/i0/q;->M0(Ljava/lang/String;)V

    return-void
.end method
