.class public final Lc/b/a/m/u/d0/k$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/s/k/a$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/u/d0/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final b:Ljava/security/MessageDigest;

.field public final c:Lc/b/a/s/k/d;


# direct methods
.method public constructor <init>(Ljava/security/MessageDigest;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Lc/b/a/s/k/d$b;

    invoke-direct {v0}, Lc/b/a/s/k/d$b;-><init>()V

    .line 2
    iput-object v0, p0, Lc/b/a/m/u/d0/k$b;->c:Lc/b/a/s/k/d;

    iput-object p1, p0, Lc/b/a/m/u/d0/k$b;->b:Ljava/security/MessageDigest;

    return-void
.end method


# virtual methods
.method public a()Lc/b/a/s/k/d;
    .locals 1

    iget-object v0, p0, Lc/b/a/m/u/d0/k$b;->c:Lc/b/a/s/k/d;

    return-object v0
.end method
