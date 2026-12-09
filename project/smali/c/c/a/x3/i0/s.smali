.class public Lc/c/a/x3/i0/s;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/a4/h;

.field public final synthetic c:Lc/c/a/x3/i0/u;

.field public final synthetic d:Lc/c/a/x3/i0/q;


# direct methods
.method public constructor <init>(Lc/c/a/x3/i0/q;Lc/c/a/a4/h;Lc/c/a/x3/i0/u;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/x3/i0/s;->d:Lc/c/a/x3/i0/q;

    iput-object p2, p0, Lc/c/a/x3/i0/s;->b:Lc/c/a/a4/h;

    iput-object p3, p0, Lc/c/a/x3/i0/s;->c:Lc/c/a/x3/i0/u;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 5

    const/16 p1, 0x15

    :try_start_0
    iget-object v0, p0, Lc/c/a/x3/i0/s;->d:Lc/c/a/x3/i0/q;

    invoke-virtual {v0}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v0

    iget-object v0, v0, Lcom/didjdk/adbhelper/MainActivity;->y:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/16 v0, 0x15

    :goto_0
    iget-object v1, p0, Lc/c/a/x3/i0/s;->d:Lc/c/a/x3/i0/q;

    .line 1
    iget-object v1, v1, Lc/c/a/x3/i0/q;->j0:Lc/c/a/r3;

    .line 2
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lc/c/a/x3/i0/s;->d:Lc/c/a/x3/i0/q;

    iget-object v3, v3, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "shell pm uninstall "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lc/c/a/x3/i0/s;->b:Lc/c/a/a4/h;

    iget-object v3, v3, Lc/c/a/a4/h;->d:Landroid/widget/CheckBox;

    invoke-virtual {v3}, Landroid/widget/CheckBox;->isChecked()Z

    move-result v3

    const-string v4, ""

    if-eqz v3, :cond_0

    const-string v3, "-k "

    goto :goto_1

    :cond_0
    move-object v3, v4

    :goto_1
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-ge v0, p1, :cond_1

    goto :goto_2

    :cond_1
    const-string v4, "--user 0 "

    :goto_2
    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lc/c/a/x3/i0/s;->c:Lc/c/a/x3/i0/u;

    iget-object p1, p1, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " 2>&1;echo $?"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lc/c/a/x3/i0/s;->d:Lc/c/a/x3/i0/q;

    .line 3
    iget-object p1, p1, Lc/c/a/x3/i0/q;->q0:Ljava/lang/String;

    .line 4
    invoke-static {v2, p1, v1}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    iget-object p1, p0, Lc/c/a/x3/i0/s;->d:Lc/c/a/x3/i0/q;

    const v0, 0x7f1100e6

    invoke-virtual {p1, v0}, Landroidx/fragment/app/Fragment;->y(I)Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-virtual {p1, v0}, Lc/c/a/x3/i0/q;->M0(Ljava/lang/String;)V

    .line 6
    iget-object p1, p0, Lc/c/a/x3/i0/s;->b:Lc/c/a/a4/h;

    .line 7
    iget-object p1, p1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
