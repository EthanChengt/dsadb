.class public Lc/c/a/x3/i0/p;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Lc/c/a/x3/i0/q;

.field public final j:Ljava/lang/String;

.field public k:Lc/c/a/r3;

.field public l:Lc/c/a/r3;

.field public m:Ljava/lang/StringBuilder;

.field public n:Ljava/lang/StringBuilder;

.field public o:Z

.field public p:I

.field public q:I

.field public r:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public s:Z


# direct methods
.method public constructor <init>(Lc/c/a/x3/i0/q;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/p;->a:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/p;->b:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/p;->c:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/p;->d:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/p;->e:Ljava/lang/String;

    invoke-static {}, Lc/a/a/a/a;->j()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/p;->f:Ljava/lang/String;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/x3/i0/p;->o:Z

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lc/c/a/x3/i0/p;->r:Ljava/util/Map;

    iput-boolean v0, p0, Lc/c/a/x3/i0/p;->s:Z

    iput-object p1, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v0, p1, Lc/c/a/x3/g0;->W:Ljava/lang/String;

    iput-object v0, p0, Lc/c/a/x3/i0/p;->j:Ljava/lang/String;

    const-string v0, "shell CLASSPATH="

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p1}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v1

    iget-object v1, v1, Lcom/didjdk/adbhelper/MainActivity;->t:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "/adbhelper_server.apk app_process ./ com.didjdk.adbhelper.Server "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v1

    iget-object v1, v1, Lcom/didjdk/adbhelper/MainActivity;->t:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lc/c/a/x3/i0/p;->g:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v1

    invoke-virtual {v1}, Landroid/app/Activity;->getFilesDir()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "/icons/"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object p1

    iget-object p1, p1, Lcom/didjdk/adbhelper/MainActivity;->w:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/x3/i0/p;->h:Ljava/lang/String;

    new-instance p1, Ljava/io/File;

    iget-object v0, p0, Lc/c/a/x3/i0/p;->h:Ljava/lang/String;

    invoke-direct {p1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Ljava/io/File;->mkdir()Z

    .line 1
    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/p;->m:Ljava/lang/StringBuilder;

    new-instance p1, Lc/c/a/r3;

    iget-object v0, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    invoke-direct {p1, v0}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lc/c/a/x3/i0/p;->k:Lc/c/a/r3;

    new-instance v0, Landroid/os/Handler;

    new-instance v1, Lc/c/a/x3/i0/e;

    invoke-direct {v1, p0}, Lc/c/a/x3/i0/e;-><init>(Lc/c/a/x3/i0/p;)V

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    iput-object v0, p1, Lc/c/a/r3;->j:Landroid/os/Handler;

    .line 2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/i0/p;->n:Ljava/lang/StringBuilder;

    new-instance p1, Lc/c/a/r3;

    iget-object v0, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->h()Lb/m/b/e;

    move-result-object v0

    invoke-direct {p1, v0}, Lc/c/a/r3;-><init>(Landroid/content/Context;)V

    iput-object p1, p0, Lc/c/a/x3/i0/p;->l:Lc/c/a/r3;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lc/c/a/r3;->h:Z

    new-instance v0, Landroid/os/Handler;

    new-instance v1, Lc/c/a/x3/i0/c;

    invoke-direct {v1, p0}, Lc/c/a/x3/i0/c;-><init>(Lc/c/a/x3/i0/p;)V

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Handler$Callback;)V

    iput-object v0, p1, Lc/c/a/r3;->j:Landroid/os/Handler;

    new-instance p1, Ljava/lang/Thread;

    new-instance v0, Lc/c/a/x3/i0/d;

    invoke-direct {v0, p0}, Lc/c/a/x3/i0/d;-><init>(Lc/c/a/x3/i0/p;)V

    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void
.end method


# virtual methods
.method public final a([Ljava/lang/String;ZZ)V
    .locals 6

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    array-length v2, p1

    add-int/lit8 v2, v2, -0x1

    if-ge v1, v2, :cond_1

    aget-object v2, p1, v1

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    const-string v3, "package:.+=.+"

    invoke-virtual {v2, v3}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    aget-object v2, p1, v1

    new-instance v3, Lc/c/a/x3/i0/u;

    invoke-direct {v3}, Lc/c/a/x3/i0/u;-><init>()V

    iput-boolean v0, v3, Lc/c/a/x3/i0/u;->e:Z

    const-string v4, "="

    invoke-virtual {v2, v4}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v5

    add-int/lit8 v5, v5, 0x1

    invoke-virtual {v2, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v3, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    iput-object v5, v3, Lc/c/a/x3/i0/u;->d:Ljava/lang/String;

    const/16 v5, 0x8

    invoke-virtual {v2, v4}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v4

    invoke-virtual {v2, v5, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v3, Lc/c/a/x3/i0/u;->a:Ljava/lang/String;

    iput-boolean p2, v3, Lc/c/a/x3/i0/u;->f:Z

    iput-boolean p3, v3, Lc/c/a/x3/i0/u;->g:Z

    iget-object v2, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v2, v2, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-boolean v2, p0, Lc/c/a/x3/i0/p;->s:Z

    if-nez v2, :cond_0

    iget-object v2, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v2, v2, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public b(Ljava/lang/StringBuilder;)V
    .locals 5

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lc/c/a/x3/i0/p;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x1

    const-string v2, "\n"

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, v1, v1}, Lc/c/a/x3/i0/p;->a([Ljava/lang/String;ZZ)V

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    invoke-virtual {p1, v3, v0}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v4, p0, Lc/c/a/x3/i0/p;->d:Ljava/lang/String;

    invoke-virtual {v0, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, v1, v3}, Lc/c/a/x3/i0/p;->a([Ljava/lang/String;ZZ)V

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    invoke-virtual {p1, v3, v0}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_1
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v4, p0, Lc/c/a/x3/i0/p;->e:Ljava/lang/String;

    invoke-virtual {v0, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, v3, v1}, Lc/c/a/x3/i0/p;->a([Ljava/lang/String;ZZ)V

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    invoke-virtual {p1, v3, v0}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    :cond_2
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lc/c/a/x3/i0/p;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, v3, v3}, Lc/c/a/x3/i0/p;->a([Ljava/lang/String;ZZ)V

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    invoke-virtual {p1, v3, v0}, Ljava/lang/StringBuilder;->delete(II)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object p1, p1, Lc/c/a/x3/i0/q;->g0:Landroid/widget/ProgressBar;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setVisibility(I)V

    invoke-virtual {p0}, Lc/c/a/x3/i0/p;->d()V

    :cond_3
    return-void
.end method

.method public native c(Lc/c/a/r3;)V
.end method

.method public final d()V
    .locals 6

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/c/a/x3/i0/p;->s:Z

    iget-object v0, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v0, v0, Lc/c/a/x3/i0/q;->f0:Landroid/widget/ProgressBar;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/widget/ProgressBar;->setVisibility(I)V

    iget-object v0, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object v0, v0, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc/c/a/x3/i0/u;

    iget-object v2, p0, Lc/c/a/x3/i0/p;->r:Ljava/util/Map;

    iget-object v3, v1, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-boolean v5, v1, Lc/c/a/x3/i0/u;->g:Z

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v5, " "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v1, Lc/c/a/x3/i0/u;->d:Ljava/lang/String;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v2, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lc/c/a/x3/i0/q;->J0(Z)V

    return-void
.end method

.method public final e(Lorg/json/JSONObject;)V
    .locals 3

    const-string v0, "package"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lc/c/a/x3/i0/u;

    invoke-direct {v0, p1}, Lc/c/a/x3/i0/u;-><init>(Lorg/json/JSONObject;)V

    .line 1
    iget-boolean p1, v0, Lc/c/a/x3/i0/u;->e:Z

    if-eqz p1, :cond_1

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lc/c/a/x3/i0/p;->h:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "/"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, v0, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    const-string v2, ".png"

    invoke-static {p1, v1, v2}, Lc/a/a/a/a;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lc/c/a/x3/i0/u;->o:Ljava/lang/String;

    new-instance p1, Ljava/io/File;

    iget-object v1, v0, Lc/c/a/x3/i0/u;->o:Ljava/lang/String;

    invoke-direct {p1, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    iput-object p1, v0, Lc/c/a/x3/i0/u;->p:Ljava/io/File;

    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lc/c/a/x3/i0/p;->k:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lc/c/a/x3/i0/p;->j:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "pull "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    invoke-virtual {v2}, Lc/c/a/x3/g0;->G0()Lcom/didjdk/adbhelper/MainActivity;

    move-result-object v2

    iget-object v2, v2, Lcom/didjdk/adbhelper/MainActivity;->t:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/icons/"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, v0, Lc/c/a/x3/i0/u;->c:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".png "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lc/c/a/x3/i0/p;->h:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ";echo "

    goto :goto_1

    :cond_0
    iget-object p1, p0, Lc/c/a/x3/i0/p;->k:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lc/c/a/x3/i0/p;->k:Lc/c/a/r3;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    :goto_0
    const-string v2, "echo "

    :goto_1
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lc/c/a/x3/i0/p;->b:Ljava/lang/String;

    invoke-static {v1, v2, p1}, Lc/a/a/a/a;->g(Ljava/lang/StringBuilder;Ljava/lang/String;Lc/c/a/r3;)V

    iget-object p1, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object p1, p1, Lc/c/a/x3/i0/q;->Y:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-boolean p1, p0, Lc/c/a/x3/i0/p;->s:Z

    if-nez p1, :cond_2

    iget-object p1, p0, Lc/c/a/x3/i0/p;->i:Lc/c/a/x3/i0/q;

    iget-object p1, p1, Lc/c/a/x3/i0/q;->X:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    return-void
.end method
