.class public final synthetic Lc/c/a/x3/m0/q;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/m0/z;

.field public final synthetic c:I

.field public final synthetic d:[Ljava/lang/String;

.field public final synthetic e:[Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/m0/z;I[Ljava/lang/String;[Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/m0/q;->b:Lc/c/a/x3/m0/z;

    iput p2, p0, Lc/c/a/x3/m0/q;->c:I

    iput-object p3, p0, Lc/c/a/x3/m0/q;->d:[Ljava/lang/String;

    iput-object p4, p0, Lc/c/a/x3/m0/q;->e:[Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 6

    iget-object v0, p0, Lc/c/a/x3/m0/q;->b:Lc/c/a/x3/m0/z;

    iget v1, p0, Lc/c/a/x3/m0/q;->c:I

    iget-object v2, p0, Lc/c/a/x3/m0/q;->d:[Ljava/lang/String;

    iget-object v3, p0, Lc/c/a/x3/m0/q;->e:[Ljava/lang/String;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eq p2, v1, :cond_0

    .line 2
    iget-object v1, v0, Lc/c/a/x3/m0/z;->Z:Lc/c/a/r3;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v0, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "shell settings put global cached_apps_freezer "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    aget-object v2, v2, p2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ";echo "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v0, Lc/c/a/x3/m0/z;->n0:Ljava/lang/String;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lc/c/a/r3;->c(Ljava/lang/String;)V

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v0

    aget-object p2, v3, p2

    invoke-static {v0, p2}, Lb/s/m;->H(Landroid/content/Context;Ljava/lang/CharSequence;)V

    :cond_0
    invoke-interface {p1}, Landroid/content/DialogInterface;->dismiss()V

    return-void
.end method
