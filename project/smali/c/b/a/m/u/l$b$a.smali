.class public Lc/b/a/m/u/l$b$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/s/k/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/u/l$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/s/k/a$b<",
        "Lc/b/a/m/u/m<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/b/a/m/u/l$b;


# direct methods
.method public constructor <init>(Lc/b/a/m/u/l$b;)V
    .locals 0

    iput-object p1, p0, Lc/b/a/m/u/l$b$a;->a:Lc/b/a/m/u/l$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 9

    .line 1
    new-instance v8, Lc/b/a/m/u/m;

    iget-object v0, p0, Lc/b/a/m/u/l$b$a;->a:Lc/b/a/m/u/l$b;

    iget-object v1, v0, Lc/b/a/m/u/l$b;->a:Lc/b/a/m/u/e0/a;

    iget-object v2, v0, Lc/b/a/m/u/l$b;->b:Lc/b/a/m/u/e0/a;

    iget-object v3, v0, Lc/b/a/m/u/l$b;->c:Lc/b/a/m/u/e0/a;

    iget-object v4, v0, Lc/b/a/m/u/l$b;->d:Lc/b/a/m/u/e0/a;

    iget-object v5, v0, Lc/b/a/m/u/l$b;->e:Lc/b/a/m/u/n;

    iget-object v6, v0, Lc/b/a/m/u/l$b;->f:Lc/b/a/m/u/q$a;

    iget-object v7, v0, Lc/b/a/m/u/l$b;->g:Lb/h/i/c;

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, Lc/b/a/m/u/m;-><init>(Lc/b/a/m/u/e0/a;Lc/b/a/m/u/e0/a;Lc/b/a/m/u/e0/a;Lc/b/a/m/u/e0/a;Lc/b/a/m/u/n;Lc/b/a/m/u/q$a;Lb/h/i/c;)V

    return-object v8
.end method
