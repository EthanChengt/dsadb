.class public Lc/b/a/n/s;
.super Landroidx/fragment/app/Fragment;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/n/s$a;
    }
.end annotation


# instance fields
.field public final V:Lc/b/a/n/a;

.field public final W:Lc/b/a/n/q;

.field public final X:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lc/b/a/n/s;",
            ">;"
        }
    .end annotation
.end field

.field public Y:Lc/b/a/n/s;

.field public Z:Lc/b/a/i;

.field public a0:Landroidx/fragment/app/Fragment;


# direct methods
.method public constructor <init>()V
    .locals 2

    new-instance v0, Lc/b/a/n/a;

    invoke-direct {v0}, Lc/b/a/n/a;-><init>()V

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/Fragment;-><init>()V

    new-instance v1, Lc/b/a/n/s$a;

    invoke-direct {v1, p0}, Lc/b/a/n/s$a;-><init>(Lc/b/a/n/s;)V

    iput-object v1, p0, Lc/b/a/n/s;->W:Lc/b/a/n/q;

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    iput-object v1, p0, Lc/b/a/n/s;->X:Ljava/util/Set;

    iput-object v0, p0, Lc/b/a/n/s;->V:Lc/b/a/n/a;

    return-void
.end method


# virtual methods
.method public final G0()Landroidx/fragment/app/Fragment;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/Fragment;->v:Landroidx/fragment/app/Fragment;

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lc/b/a/n/s;->a0:Landroidx/fragment/app/Fragment;

    :goto_0
    return-object v0
.end method

.method public final H0(Landroid/content/Context;Lb/m/b/r;)V
    .locals 1

    invoke-virtual {p0}, Lc/b/a/n/s;->I0()V

    invoke-static {p1}, Lc/b/a/b;->b(Landroid/content/Context;)Lc/b/a/b;

    move-result-object p1

    .line 1
    iget-object p1, p1, Lc/b/a/b;->g:Lc/b/a/n/p;

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, p2, v0}, Lc/b/a/n/p;->e(Lb/m/b/r;Landroidx/fragment/app/Fragment;)Lc/b/a/n/s;

    move-result-object p1

    .line 3
    iput-object p1, p0, Lc/b/a/n/s;->Y:Lc/b/a/n/s;

    invoke-virtual {p0, p1}, Landroidx/fragment/app/Fragment;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lc/b/a/n/s;->Y:Lc/b/a/n/s;

    .line 4
    iget-object p1, p1, Lc/b/a/n/s;->X:Ljava/util/Set;

    invoke-interface {p1, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public I(Landroid/content/Context;)V
    .locals 3

    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->I(Landroid/content/Context;)V

    move-object p1, p0

    .line 1
    :goto_0
    iget-object v0, p1, Landroidx/fragment/app/Fragment;->v:Landroidx/fragment/app/Fragment;

    if-eqz v0, :cond_0

    move-object p1, v0

    goto :goto_0

    .line 2
    :cond_0
    iget-object p1, p1, Landroidx/fragment/app/Fragment;->s:Lb/m/b/r;

    const/4 v0, 0x5

    const-string v1, "SupportRMFragment"

    if-nez p1, :cond_2

    .line 3
    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p1

    if-eqz p1, :cond_1

    const-string p1, "Unable to register fragment with root, ancestor detached"

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    return-void

    :cond_2
    :try_start_0
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->k()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {p0, v2, p1}, Lc/b/a/n/s;->H0(Landroid/content/Context;Lb/m/b/r;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-static {v1, v0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "Unable to register fragment with root"

    invoke-static {v1, v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_3
    :goto_1
    return-void
.end method

.method public final I0()V
    .locals 1

    iget-object v0, p0, Lc/b/a/n/s;->Y:Lc/b/a/n/s;

    if-eqz v0, :cond_0

    .line 1
    iget-object v0, v0, Lc/b/a/n/s;->X:Ljava/util/Set;

    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lc/b/a/n/s;->Y:Lc/b/a/n/s;

    :cond_0
    return-void
.end method

.method public Q()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    .line 2
    iget-object v0, p0, Lc/b/a/n/s;->V:Lc/b/a/n/a;

    invoke-virtual {v0}, Lc/b/a/n/a;->c()V

    invoke-virtual {p0}, Lc/b/a/n/s;->I0()V

    return-void
.end method

.method public S()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lc/b/a/n/s;->a0:Landroidx/fragment/app/Fragment;

    invoke-virtual {p0}, Lc/b/a/n/s;->I0()V

    return-void
.end method

.method public h0()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    .line 2
    iget-object v0, p0, Lc/b/a/n/s;->V:Lc/b/a/n/a;

    invoke-virtual {v0}, Lc/b/a/n/a;->d()V

    return-void
.end method

.method public i0()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Landroidx/fragment/app/Fragment;->E:Z

    .line 2
    iget-object v0, p0, Lc/b/a/n/s;->V:Lc/b/a/n/a;

    invoke-virtual {v0}, Lc/b/a/n/a;->e()V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-super {p0}, Landroidx/fragment/app/Fragment;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "{parent="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lc/b/a/n/s;->G0()Landroidx/fragment/app/Fragment;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
