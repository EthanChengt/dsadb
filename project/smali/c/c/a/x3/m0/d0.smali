.class public Lc/c/a/x3/m0/d0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Landroid/widget/EditText;

.field public final synthetic c:Landroid/widget/EditText;

.field public final synthetic d:Landroid/widget/EditText;

.field public final synthetic e:Lb/b/c/i;

.field public final synthetic f:Lc/c/a/x3/m0/z;


# direct methods
.method public constructor <init>(Lc/c/a/x3/m0/z;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Lb/b/c/i;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/m0/d0;->f:Lc/c/a/x3/m0/z;

    iput-object p2, p0, Lc/c/a/x3/m0/d0;->b:Landroid/widget/EditText;

    iput-object p3, p0, Lc/c/a/x3/m0/d0;->c:Landroid/widget/EditText;

    iput-object p4, p0, Lc/c/a/x3/m0/d0;->d:Landroid/widget/EditText;

    iput-object p5, p0, Lc/c/a/x3/m0/d0;->e:Lb/b/c/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p0, Lc/c/a/x3/m0/d0;->f:Lc/c/a/x3/m0/z;

    iget-object v0, v0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "shell settings put global window_animation_scale "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lc/c/a/x3/m0/d0;->b:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ";"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/c/a/x3/m0/d0;->f:Lc/c/a/x3/m0/z;

    iget-object v1, v1, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "shell settings put global transition_animation_scale "

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/c/a/x3/m0/d0;->c:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lc/c/a/x3/m0/d0;->f:Lc/c/a/x3/m0/z;

    iget-object v0, v0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "shell settings put global animator_duration_scale "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lc/c/a/x3/m0/d0;->d:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ";echo "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lc/c/a/x3/m0/d0;->f:Lc/c/a/x3/m0/z;

    .line 1
    iget-object v0, v0, Lc/c/a/x3/m0/z;->i0:Ljava/lang/String;

    .line 2
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lc/c/a/x3/m0/d0;->f:Lc/c/a/x3/m0/z;

    .line 3
    iget-object v0, v0, Lc/c/a/x3/m0/z;->Z:Lc/c/a/r3;

    .line 4
    invoke-virtual {v0, p1}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    iget-object p1, p0, Lc/c/a/x3/m0/d0;->e:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
