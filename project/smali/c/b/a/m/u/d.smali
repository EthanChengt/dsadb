.class public Lc/b/a/m/u/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/u/g;
.implements Lc/b/a/m/t/d$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/u/g;",
        "Lc/b/a/m/t/d$a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/b/a/m/m;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lc/b/a/m/u/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/u/h<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:Lc/b/a/m/u/g$a;

.field public e:I

.field public f:Lc/b/a/m/m;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lc/b/a/m/v/n<",
            "Ljava/io/File;",
            "*>;>;"
        }
    .end annotation
.end field

.field public h:I

.field public volatile i:Lc/b/a/m/v/n$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/v/n$a<",
            "*>;"
        }
    .end annotation
.end field

.field public j:Ljava/io/File;


# direct methods
.method public constructor <init>(Lc/b/a/m/u/h;Lc/b/a/m/u/g$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/u/h<",
            "*>;",
            "Lc/b/a/m/u/g$a;",
            ")V"
        }
    .end annotation

    invoke-virtual {p1}, Lc/b/a/m/u/h;->a()Ljava/util/List;

    move-result-object v0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v1, -0x1

    iput v1, p0, Lc/b/a/m/u/d;->e:I

    iput-object v0, p0, Lc/b/a/m/u/d;->b:Ljava/util/List;

    iput-object p1, p0, Lc/b/a/m/u/d;->c:Lc/b/a/m/u/h;

    iput-object p2, p0, Lc/b/a/m/u/d;->d:Lc/b/a/m/u/g$a;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Lc/b/a/m/u/h;Lc/b/a/m/u/g$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lc/b/a/m/m;",
            ">;",
            "Lc/b/a/m/u/h<",
            "*>;",
            "Lc/b/a/m/u/g$a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lc/b/a/m/u/d;->e:I

    iput-object p1, p0, Lc/b/a/m/u/d;->b:Ljava/util/List;

    iput-object p2, p0, Lc/b/a/m/u/d;->c:Lc/b/a/m/u/h;

    iput-object p3, p0, Lc/b/a/m/u/d;->d:Lc/b/a/m/u/g$a;

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 8

    :cond_0
    :goto_0
    iget-object v0, p0, Lc/b/a/m/u/d;->g:Ljava/util/List;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_6

    .line 1
    iget v3, p0, Lc/b/a/m/u/d;->h:I

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ge v3, v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-nez v0, :cond_2

    goto :goto_4

    :cond_2
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lc/b/a/m/u/d;->i:Lc/b/a/m/v/n$a;

    const/4 v0, 0x0

    :cond_3
    :goto_2
    if-nez v0, :cond_5

    .line 3
    iget v3, p0, Lc/b/a/m/u/d;->h:I

    iget-object v4, p0, Lc/b/a/m/u/d;->g:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    if-ge v3, v4, :cond_4

    const/4 v3, 0x1

    goto :goto_3

    :cond_4
    const/4 v3, 0x0

    :goto_3
    if-eqz v3, :cond_5

    .line 4
    iget-object v3, p0, Lc/b/a/m/u/d;->g:Ljava/util/List;

    iget v4, p0, Lc/b/a/m/u/d;->h:I

    add-int/lit8 v5, v4, 0x1

    iput v5, p0, Lc/b/a/m/u/d;->h:I

    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc/b/a/m/v/n;

    iget-object v4, p0, Lc/b/a/m/u/d;->j:Ljava/io/File;

    iget-object v5, p0, Lc/b/a/m/u/d;->c:Lc/b/a/m/u/h;

    .line 5
    iget v6, v5, Lc/b/a/m/u/h;->e:I

    .line 6
    iget v7, v5, Lc/b/a/m/u/h;->f:I

    .line 7
    iget-object v5, v5, Lc/b/a/m/u/h;->i:Lc/b/a/m/o;

    .line 8
    invoke-interface {v3, v4, v6, v7, v5}, Lc/b/a/m/v/n;->a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/v/n$a;

    move-result-object v3

    iput-object v3, p0, Lc/b/a/m/u/d;->i:Lc/b/a/m/v/n$a;

    iget-object v3, p0, Lc/b/a/m/u/d;->i:Lc/b/a/m/v/n$a;

    if-eqz v3, :cond_3

    iget-object v3, p0, Lc/b/a/m/u/d;->c:Lc/b/a/m/u/h;

    iget-object v4, p0, Lc/b/a/m/u/d;->i:Lc/b/a/m/v/n$a;

    iget-object v4, v4, Lc/b/a/m/v/n$a;->c:Lc/b/a/m/t/d;

    invoke-interface {v4}, Lc/b/a/m/t/d;->a()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v3, v4}, Lc/b/a/m/u/h;->g(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v0, p0, Lc/b/a/m/u/d;->i:Lc/b/a/m/v/n$a;

    iget-object v0, v0, Lc/b/a/m/v/n$a;->c:Lc/b/a/m/t/d;

    iget-object v3, p0, Lc/b/a/m/u/d;->c:Lc/b/a/m/u/h;

    .line 9
    iget-object v3, v3, Lc/b/a/m/u/h;->o:Lc/b/a/f;

    .line 10
    invoke-interface {v0, v3, p0}, Lc/b/a/m/t/d;->e(Lc/b/a/f;Lc/b/a/m/t/d$a;)V

    const/4 v0, 0x1

    goto :goto_2

    :cond_5
    return v0

    :cond_6
    :goto_4
    iget v0, p0, Lc/b/a/m/u/d;->e:I

    add-int/2addr v0, v2

    iput v0, p0, Lc/b/a/m/u/d;->e:I

    iget-object v2, p0, Lc/b/a/m/u/d;->b:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-lt v0, v2, :cond_7

    return v1

    :cond_7
    iget-object v0, p0, Lc/b/a/m/u/d;->b:Ljava/util/List;

    iget v2, p0, Lc/b/a/m/u/d;->e:I

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/b/a/m/m;

    new-instance v2, Lc/b/a/m/u/e;

    iget-object v3, p0, Lc/b/a/m/u/d;->c:Lc/b/a/m/u/h;

    .line 11
    iget-object v4, v3, Lc/b/a/m/u/h;->n:Lc/b/a/m/m;

    .line 12
    invoke-direct {v2, v0, v4}, Lc/b/a/m/u/e;-><init>(Lc/b/a/m/m;Lc/b/a/m/m;)V

    invoke-virtual {v3}, Lc/b/a/m/u/h;->b()Lc/b/a/m/u/d0/a;

    move-result-object v3

    invoke-interface {v3, v2}, Lc/b/a/m/u/d0/a;->b(Lc/b/a/m/m;)Ljava/io/File;

    move-result-object v2

    iput-object v2, p0, Lc/b/a/m/u/d;->j:Ljava/io/File;

    if-eqz v2, :cond_0

    iput-object v0, p0, Lc/b/a/m/u/d;->f:Lc/b/a/m/m;

    iget-object v0, p0, Lc/b/a/m/u/d;->c:Lc/b/a/m/u/h;

    .line 13
    iget-object v0, v0, Lc/b/a/m/u/h;->c:Lc/b/a/d;

    .line 14
    iget-object v0, v0, Lc/b/a/d;->b:Lc/b/a/g;

    .line 15
    invoke-virtual {v0, v2}, Lc/b/a/g;->f(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 16
    iput-object v0, p0, Lc/b/a/m/u/d;->g:Ljava/util/List;

    iput v1, p0, Lc/b/a/m/u/d;->h:I

    goto/16 :goto_0
.end method

.method public cancel()V
    .locals 1

    iget-object v0, p0, Lc/b/a/m/u/d;->i:Lc/b/a/m/v/n$a;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lc/b/a/m/v/n$a;->c:Lc/b/a/m/t/d;

    invoke-interface {v0}, Lc/b/a/m/t/d;->cancel()V

    :cond_0
    return-void
.end method

.method public d(Ljava/lang/Exception;)V
    .locals 4

    iget-object v0, p0, Lc/b/a/m/u/d;->d:Lc/b/a/m/u/g$a;

    iget-object v1, p0, Lc/b/a/m/u/d;->f:Lc/b/a/m/m;

    iget-object v2, p0, Lc/b/a/m/u/d;->i:Lc/b/a/m/v/n$a;

    iget-object v2, v2, Lc/b/a/m/v/n$a;->c:Lc/b/a/m/t/d;

    sget-object v3, Lc/b/a/m/a;->d:Lc/b/a/m/a;

    invoke-interface {v0, v1, p1, v2, v3}, Lc/b/a/m/u/g$a;->d(Lc/b/a/m/m;Ljava/lang/Exception;Lc/b/a/m/t/d;Lc/b/a/m/a;)V

    return-void
.end method

.method public f(Ljava/lang/Object;)V
    .locals 6

    iget-object v0, p0, Lc/b/a/m/u/d;->d:Lc/b/a/m/u/g$a;

    iget-object v1, p0, Lc/b/a/m/u/d;->f:Lc/b/a/m/m;

    iget-object v2, p0, Lc/b/a/m/u/d;->i:Lc/b/a/m/v/n$a;

    iget-object v3, v2, Lc/b/a/m/v/n$a;->c:Lc/b/a/m/t/d;

    sget-object v4, Lc/b/a/m/a;->d:Lc/b/a/m/a;

    iget-object v5, p0, Lc/b/a/m/u/d;->f:Lc/b/a/m/m;

    move-object v2, p1

    invoke-interface/range {v0 .. v5}, Lc/b/a/m/u/g$a;->c(Lc/b/a/m/m;Ljava/lang/Object;Lc/b/a/m/t/d;Lc/b/a/m/a;Lc/b/a/m/m;)V

    return-void
.end method
