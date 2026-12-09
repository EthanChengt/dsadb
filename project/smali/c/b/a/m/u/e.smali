.class public final Lc/b/a/m/u/e;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/m;


# instance fields
.field public final b:Lc/b/a/m/m;

.field public final c:Lc/b/a/m/m;


# direct methods
.method public constructor <init>(Lc/b/a/m/m;Lc/b/a/m/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/u/e;->b:Lc/b/a/m/m;

    iput-object p2, p0, Lc/b/a/m/u/e;->c:Lc/b/a/m/m;

    return-void
.end method


# virtual methods
.method public a(Ljava/security/MessageDigest;)V
    .locals 1

    iget-object v0, p0, Lc/b/a/m/u/e;->b:Lc/b/a/m/m;

    invoke-interface {v0, p1}, Lc/b/a/m/m;->a(Ljava/security/MessageDigest;)V

    iget-object v0, p0, Lc/b/a/m/u/e;->c:Lc/b/a/m/m;

    invoke-interface {v0, p1}, Lc/b/a/m/m;->a(Ljava/security/MessageDigest;)V

    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Lc/b/a/m/u/e;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Lc/b/a/m/u/e;

    iget-object v0, p0, Lc/b/a/m/u/e;->b:Lc/b/a/m/m;

    iget-object v2, p1, Lc/b/a/m/u/e;->b:Lc/b/a/m/m;

    invoke-interface {v0, v2}, Lc/b/a/m/m;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/b/a/m/u/e;->c:Lc/b/a/m/m;

    iget-object p1, p1, Lc/b/a/m/u/e;->c:Lc/b/a/m/m;

    invoke-interface {v0, p1}, Lc/b/a/m/m;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lc/b/a/m/u/e;->b:Lc/b/a/m/m;

    invoke-interface {v0}, Lc/b/a/m/m;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lc/b/a/m/u/e;->c:Lc/b/a/m/m;

    invoke-interface {v1}, Lc/b/a/m/m;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    const-string v0, "DataCacheKey{sourceKey="

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lc/b/a/m/u/e;->b:Lc/b/a/m/m;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", signature="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/b/a/m/u/e;->c:Lc/b/a/m/m;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
