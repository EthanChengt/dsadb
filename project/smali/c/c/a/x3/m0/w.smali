.class public final synthetic Lc/c/a/x3/m0/w;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/m0/z;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/w;->b:Lc/c/a/x3/m0/z;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    iget-object p1, p0, Lc/c/a/x3/m0/w;->b:Lc/c/a/x3/m0/z;

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p1, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "shell settings get global window_animation_scale;"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "shell settings get global transition_animation_scale;"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "shell settings get global animator_duration_scale;echo "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, Lc/c/a/x3/m0/z;->h0:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p1, Lc/c/a/x3/m0/z;->Z:Lc/c/a/r3;

    invoke-virtual {v1, v0}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    new-instance v0, Lc/c/a/a4/k;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/c/a/a4/k;-><init>(Landroid/content/Context;)V

    iput-object v0, p1, Lc/c/a/x3/m0/z;->w0:Lc/c/a/a4/k;

    .line 2
    iget-object p1, v0, Lc/c/a/a4/k;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    return-void
.end method
