.class public final Lc/b/a/m/w/g/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/l/a$a;


# instance fields
.field public final a:Lc/b/a/m/u/c0/d;

.field public final b:Lc/b/a/m/u/c0/b;


# direct methods
.method public constructor <init>(Lc/b/a/m/u/c0/d;Lc/b/a/m/u/c0/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/w/g/b;->a:Lc/b/a/m/u/c0/d;

    iput-object p2, p0, Lc/b/a/m/w/g/b;->b:Lc/b/a/m/u/c0/b;

    return-void
.end method


# virtual methods
.method public a(I)[B
    .locals 2

    iget-object v0, p0, Lc/b/a/m/w/g/b;->b:Lc/b/a/m/u/c0/b;

    if-nez v0, :cond_0

    new-array p1, p1, [B

    return-object p1

    :cond_0
    const-class v1, [B

    invoke-interface {v0, p1, v1}, Lc/b/a/m/u/c0/b;->e(ILjava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [B

    return-object p1
.end method
