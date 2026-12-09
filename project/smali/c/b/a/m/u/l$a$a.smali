.class public Lc/b/a/m/u/l$a$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/s/k/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/u/l$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/s/k/a$b<",
        "Lc/b/a/m/u/i<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/b/a/m/u/l$a;


# direct methods
.method public constructor <init>(Lc/b/a/m/u/l$a;)V
    .locals 0

    iput-object p1, p0, Lc/b/a/m/u/l$a$a;->a:Lc/b/a/m/u/l$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, Lc/b/a/m/u/i;

    iget-object v1, p0, Lc/b/a/m/u/l$a$a;->a:Lc/b/a/m/u/l$a;

    iget-object v2, v1, Lc/b/a/m/u/l$a;->a:Lc/b/a/m/u/i$d;

    iget-object v1, v1, Lc/b/a/m/u/l$a;->b:Lb/h/i/c;

    invoke-direct {v0, v2, v1}, Lc/b/a/m/u/i;-><init>(Lc/b/a/m/u/i$d;Lb/h/i/c;)V

    return-object v0
.end method
