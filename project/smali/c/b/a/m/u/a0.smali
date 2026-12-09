.class public Lc/b/a/m/u/a0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/t/d$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/t/d$a<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lc/b/a/m/v/n$a;

.field public final synthetic c:Lc/b/a/m/u/b0;


# direct methods
.method public constructor <init>(Lc/b/a/m/u/b0;Lc/b/a/m/v/n$a;)V
    .locals 0

    iput-object p1, p0, Lc/b/a/m/u/a0;->c:Lc/b/a/m/u/b0;

    iput-object p2, p0, Lc/b/a/m/u/a0;->b:Lc/b/a/m/v/n$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public d(Ljava/lang/Exception;)V
    .locals 4

    iget-object v0, p0, Lc/b/a/m/u/a0;->c:Lc/b/a/m/u/b0;

    iget-object v1, p0, Lc/b/a/m/u/a0;->b:Lc/b/a/m/v/n$a;

    .line 1
    iget-object v0, v0, Lc/b/a/m/u/b0;->g:Lc/b/a/m/v/n$a;

    if-eqz v0, :cond_0

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lc/b/a/m/u/a0;->c:Lc/b/a/m/u/b0;

    iget-object v1, p0, Lc/b/a/m/u/a0;->b:Lc/b/a/m/v/n$a;

    .line 3
    iget-object v2, v0, Lc/b/a/m/u/b0;->c:Lc/b/a/m/u/g$a;

    iget-object v0, v0, Lc/b/a/m/u/b0;->h:Lc/b/a/m/u/e;

    iget-object v1, v1, Lc/b/a/m/v/n$a;->c:Lc/b/a/m/t/d;

    invoke-interface {v1}, Lc/b/a/m/t/d;->c()Lc/b/a/m/a;

    move-result-object v3

    invoke-interface {v2, v0, p1, v1, v3}, Lc/b/a/m/u/g$a;->d(Lc/b/a/m/m;Ljava/lang/Exception;Lc/b/a/m/t/d;Lc/b/a/m/a;)V

    :cond_1
    return-void
.end method

.method public f(Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, Lc/b/a/m/u/a0;->c:Lc/b/a/m/u/b0;

    iget-object v1, p0, Lc/b/a/m/u/a0;->b:Lc/b/a/m/v/n$a;

    .line 1
    iget-object v0, v0, Lc/b/a/m/u/b0;->g:Lc/b/a/m/v/n$a;

    if-eqz v0, :cond_0

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_2

    .line 2
    iget-object v0, p0, Lc/b/a/m/u/a0;->c:Lc/b/a/m/u/b0;

    iget-object v1, p0, Lc/b/a/m/u/a0;->b:Lc/b/a/m/v/n$a;

    .line 3
    iget-object v2, v0, Lc/b/a/m/u/b0;->b:Lc/b/a/m/u/h;

    .line 4
    iget-object v2, v2, Lc/b/a/m/u/h;->p:Lc/b/a/m/u/k;

    if-eqz p1, :cond_1

    .line 5
    iget-object v3, v1, Lc/b/a/m/v/n$a;->c:Lc/b/a/m/t/d;

    invoke-interface {v3}, Lc/b/a/m/t/d;->c()Lc/b/a/m/a;

    move-result-object v3

    invoke-virtual {v2, v3}, Lc/b/a/m/u/k;->c(Lc/b/a/m/a;)Z

    move-result v2

    if-eqz v2, :cond_1

    iput-object p1, v0, Lc/b/a/m/u/b0;->f:Ljava/lang/Object;

    iget-object p1, v0, Lc/b/a/m/u/b0;->c:Lc/b/a/m/u/g$a;

    invoke-interface {p1}, Lc/b/a/m/u/g$a;->b()V

    goto :goto_1

    :cond_1
    iget-object v2, v0, Lc/b/a/m/u/b0;->c:Lc/b/a/m/u/g$a;

    iget-object v3, v1, Lc/b/a/m/v/n$a;->a:Lc/b/a/m/m;

    iget-object v4, v1, Lc/b/a/m/v/n$a;->c:Lc/b/a/m/t/d;

    invoke-interface {v4}, Lc/b/a/m/t/d;->c()Lc/b/a/m/a;

    move-result-object v5

    iget-object v6, v0, Lc/b/a/m/u/b0;->h:Lc/b/a/m/u/e;

    move-object v0, v2

    move-object v1, v3

    move-object v2, p1

    move-object v3, v4

    move-object v4, v5

    move-object v5, v6

    invoke-interface/range {v0 .. v5}, Lc/b/a/m/u/g$a;->c(Lc/b/a/m/m;Ljava/lang/Object;Lc/b/a/m/t/d;Lc/b/a/m/a;Lc/b/a/m/m;)V

    :cond_2
    :goto_1
    return-void
.end method
