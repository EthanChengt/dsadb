.class public Lc/b/a/m/w/g/g;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/w/g/g$a;,
        Lc/b/a/m/w/g/g$c;,
        Lc/b/a/m/w/g/g$b;
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/l/a;

.field public final b:Landroid/os/Handler;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/b/a/m/w/g/g$b;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Lc/b/a/i;

.field public final e:Lc/b/a/m/u/c0/d;

.field public f:Z

.field public g:Z

.field public h:Lc/b/a/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/h<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public i:Lc/b/a/m/w/g/g$a;

.field public j:Z

.field public k:Lc/b/a/m/w/g/g$a;

.field public l:Landroid/graphics/Bitmap;

.field public m:Lc/b/a/m/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/s<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public n:Lc/b/a/m/w/g/g$a;

.field public o:I

.field public p:I

.field public q:I


# direct methods
.method public constructor <init>(Lc/b/a/b;Lc/b/a/l/a;IILc/b/a/m/s;Landroid/graphics/Bitmap;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/b;",
            "Lc/b/a/l/a;",
            "II",
            "Lc/b/a/m/s<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p1, Lc/b/a/b;->b:Lc/b/a/m/u/c0/d;

    .line 2
    iget-object v1, p1, Lc/b/a/b;->d:Lc/b/a/d;

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    .line 3
    invoke-static {v1}, Lc/b/a/b;->e(Landroid/content/Context;)Lc/b/a/i;

    move-result-object v1

    .line 4
    iget-object p1, p1, Lc/b/a/b;->d:Lc/b/a/d;

    invoke-virtual {p1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object p1

    .line 5
    invoke-static {p1}, Lc/b/a/b;->e(Landroid/content/Context;)Lc/b/a/i;

    move-result-object p1

    .line 6
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-class v2, Landroid/graphics/Bitmap;

    .line 7
    new-instance v3, Lc/b/a/h;

    iget-object v4, p1, Lc/b/a/i;->b:Lc/b/a/b;

    iget-object v5, p1, Lc/b/a/i;->c:Landroid/content/Context;

    invoke-direct {v3, v4, p1, v2, v5}, Lc/b/a/h;-><init>(Lc/b/a/b;Lc/b/a/i;Ljava/lang/Class;Landroid/content/Context;)V

    .line 8
    sget-object p1, Lc/b/a/i;->l:Lc/b/a/q/f;

    invoke-virtual {v3, p1}, Lc/b/a/h;->s(Lc/b/a/q/a;)Lc/b/a/h;

    move-result-object p1

    .line 9
    sget-object v2, Lc/b/a/m/u/k;->a:Lc/b/a/m/u/k;

    invoke-static {v2}, Lc/b/a/q/f;->r(Lc/b/a/m/u/k;)Lc/b/a/q/f;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Lc/b/a/q/a;->q(Z)Lc/b/a/q/a;

    move-result-object v2

    check-cast v2, Lc/b/a/q/f;

    invoke-virtual {v2, v3}, Lc/b/a/q/a;->n(Z)Lc/b/a/q/a;

    move-result-object v2

    check-cast v2, Lc/b/a/q/f;

    invoke-virtual {v2, p3, p4}, Lc/b/a/q/a;->h(II)Lc/b/a/q/a;

    move-result-object p3

    invoke-virtual {p1, p3}, Lc/b/a/h;->s(Lc/b/a/q/a;)Lc/b/a/h;

    move-result-object p1

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lc/b/a/m/w/g/g;->c:Ljava/util/List;

    iput-object v1, p0, Lc/b/a/m/w/g/g;->d:Lc/b/a/i;

    new-instance p3, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p4

    new-instance v1, Lc/b/a/m/w/g/g$c;

    invoke-direct {v1, p0}, Lc/b/a/m/w/g/g$c;-><init>(Lc/b/a/m/w/g/g;)V

    invoke-direct {p3, p4, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    iput-object v0, p0, Lc/b/a/m/w/g/g;->e:Lc/b/a/m/u/c0/d;

    iput-object p3, p0, Lc/b/a/m/w/g/g;->b:Landroid/os/Handler;

    iput-object p1, p0, Lc/b/a/m/w/g/g;->h:Lc/b/a/h;

    iput-object p2, p0, Lc/b/a/m/w/g/g;->a:Lc/b/a/l/a;

    invoke-virtual {p0, p5, p6}, Lc/b/a/m/w/g/g;->c(Lc/b/a/m/s;Landroid/graphics/Bitmap;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    iget-boolean v0, p0, Lc/b/a/m/w/g/g;->f:Z

    if-eqz v0, :cond_2

    iget-boolean v0, p0, Lc/b/a/m/w/g/g;->g:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    iget-object v1, p0, Lc/b/a/m/w/g/g;->n:Lc/b/a/m/w/g/g$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iput-object v2, p0, Lc/b/a/m/w/g/g;->n:Lc/b/a/m/w/g/g$a;

    invoke-virtual {p0, v1}, Lc/b/a/m/w/g/g;->b(Lc/b/a/m/w/g/g$a;)V

    return-void

    :cond_1
    iput-boolean v0, p0, Lc/b/a/m/w/g/g;->g:Z

    iget-object v0, p0, Lc/b/a/m/w/g/g;->a:Lc/b/a/l/a;

    invoke-interface {v0}, Lc/b/a/l/a;->f()I

    move-result v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    int-to-long v0, v0

    add-long/2addr v3, v0

    iget-object v0, p0, Lc/b/a/m/w/g/g;->a:Lc/b/a/l/a;

    invoke-interface {v0}, Lc/b/a/l/a;->d()V

    new-instance v0, Lc/b/a/m/w/g/g$a;

    iget-object v1, p0, Lc/b/a/m/w/g/g;->b:Landroid/os/Handler;

    iget-object v5, p0, Lc/b/a/m/w/g/g;->a:Lc/b/a/l/a;

    invoke-interface {v5}, Lc/b/a/l/a;->a()I

    move-result v5

    invoke-direct {v0, v1, v5, v3, v4}, Lc/b/a/m/w/g/g$a;-><init>(Landroid/os/Handler;IJ)V

    iput-object v0, p0, Lc/b/a/m/w/g/g;->k:Lc/b/a/m/w/g/g$a;

    iget-object v0, p0, Lc/b/a/m/w/g/g;->h:Lc/b/a/h;

    .line 1
    new-instance v1, Lc/b/a/r/d;

    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    invoke-direct {v1, v3}, Lc/b/a/r/d;-><init>(Ljava/lang/Object;)V

    .line 2
    new-instance v3, Lc/b/a/q/f;

    invoke-direct {v3}, Lc/b/a/q/f;-><init>()V

    invoke-virtual {v3, v1}, Lc/b/a/q/a;->m(Lc/b/a/m/m;)Lc/b/a/q/a;

    move-result-object v1

    check-cast v1, Lc/b/a/q/f;

    .line 3
    invoke-virtual {v0, v1}, Lc/b/a/h;->s(Lc/b/a/q/a;)Lc/b/a/h;

    move-result-object v0

    iget-object v1, p0, Lc/b/a/m/w/g/g;->a:Lc/b/a/l/a;

    .line 4
    invoke-virtual {v0, v1}, Lc/b/a/h;->y(Ljava/lang/Object;)Lc/b/a/h;

    move-result-object v0

    .line 5
    iget-object v1, p0, Lc/b/a/m/w/g/g;->k:Lc/b/a/m/w/g/g$a;

    .line 6
    sget-object v3, Lc/b/a/s/e;->a:Ljava/util/concurrent/Executor;

    .line 7
    invoke-virtual {v0, v1, v2, v0, v3}, Lc/b/a/h;->w(Lc/b/a/q/j/h;Lc/b/a/q/e;Lc/b/a/q/a;Ljava/util/concurrent/Executor;)Lc/b/a/q/j/h;

    :cond_2
    :goto_0
    return-void
.end method

.method public b(Lc/b/a/m/w/g/g$a;)V
    .locals 3

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/b/a/m/w/g/g;->g:Z

    iget-boolean v0, p0, Lc/b/a/m/w/g/g;->j:Z

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/b/a/m/w/g/g;->b:Landroid/os/Handler;

    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void

    :cond_0
    iget-boolean v0, p0, Lc/b/a/m/w/g/g;->f:Z

    if-nez v0, :cond_1

    iput-object p1, p0, Lc/b/a/m/w/g/g;->n:Lc/b/a/m/w/g/g$a;

    return-void

    .line 1
    :cond_1
    iget-object v0, p1, Lc/b/a/m/w/g/g$a;->h:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_4

    .line 2
    iget-object v0, p0, Lc/b/a/m/w/g/g;->l:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_2

    iget-object v2, p0, Lc/b/a/m/w/g/g;->e:Lc/b/a/m/u/c0/d;

    invoke-interface {v2, v0}, Lc/b/a/m/u/c0/d;->e(Landroid/graphics/Bitmap;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lc/b/a/m/w/g/g;->l:Landroid/graphics/Bitmap;

    .line 3
    :cond_2
    iget-object v0, p0, Lc/b/a/m/w/g/g;->i:Lc/b/a/m/w/g/g$a;

    iput-object p1, p0, Lc/b/a/m/w/g/g;->i:Lc/b/a/m/w/g/g$a;

    iget-object p1, p0, Lc/b/a/m/w/g/g;->c:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    :goto_0
    add-int/lit8 p1, p1, -0x1

    if-ltz p1, :cond_3

    iget-object v2, p0, Lc/b/a/m/w/g/g;->c:Ljava/util/List;

    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc/b/a/m/w/g/g$b;

    invoke-interface {v2}, Lc/b/a/m/w/g/g$b;->a()V

    goto :goto_0

    :cond_3
    if-eqz v0, :cond_4

    iget-object p1, p0, Lc/b/a/m/w/g/g;->b:Landroid/os/Handler;

    invoke-virtual {p1, v1, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    :cond_4
    invoke-virtual {p0}, Lc/b/a/m/w/g/g;->a()V

    return-void
.end method

.method public c(Lc/b/a/m/s;Landroid/graphics/Bitmap;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/s<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Landroid/graphics/Bitmap;",
            ")V"
        }
    .end annotation

    const-string v0, "Argument must not be null"

    .line 1
    invoke-static {p1, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iput-object p1, p0, Lc/b/a/m/w/g/g;->m:Lc/b/a/m/s;

    .line 3
    invoke-static {p2, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    iput-object p2, p0, Lc/b/a/m/w/g/g;->l:Landroid/graphics/Bitmap;

    iget-object v0, p0, Lc/b/a/m/w/g/g;->h:Lc/b/a/h;

    new-instance v1, Lc/b/a/q/f;

    invoke-direct {v1}, Lc/b/a/q/f;-><init>()V

    const/4 v2, 0x1

    .line 5
    invoke-virtual {v1, p1, v2}, Lc/b/a/q/a;->o(Lc/b/a/m/s;Z)Lc/b/a/q/a;

    move-result-object p1

    .line 6
    invoke-virtual {v0, p1}, Lc/b/a/h;->s(Lc/b/a/q/a;)Lc/b/a/h;

    move-result-object p1

    iput-object p1, p0, Lc/b/a/m/w/g/g;->h:Lc/b/a/h;

    invoke-static {p2}, Lc/b/a/s/j;->d(Landroid/graphics/Bitmap;)I

    move-result p1

    iput p1, p0, Lc/b/a/m/w/g/g;->o:I

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p1

    iput p1, p0, Lc/b/a/m/w/g/g;->p:I

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p1

    iput p1, p0, Lc/b/a/m/w/g/g;->q:I

    return-void
.end method
