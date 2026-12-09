.class public final Lc/b/a/m/u/y;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/m;


# static fields
.field public static final j:Lc/b/a/s/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/s/g<",
            "Ljava/lang/Class<",
            "*>;[B>;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Lc/b/a/m/u/c0/b;

.field public final c:Lc/b/a/m/m;

.field public final d:Lc/b/a/m/m;

.field public final e:I

.field public final f:I

.field public final g:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field public final h:Lc/b/a/m/o;

.field public final i:Lc/b/a/m/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/s<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    new-instance v0, Lc/b/a/s/g;

    const-wide/16 v1, 0x32

    invoke-direct {v0, v1, v2}, Lc/b/a/s/g;-><init>(J)V

    sput-object v0, Lc/b/a/m/u/y;->j:Lc/b/a/s/g;

    return-void
.end method

.method public constructor <init>(Lc/b/a/m/u/c0/b;Lc/b/a/m/m;Lc/b/a/m/m;IILc/b/a/m/s;Ljava/lang/Class;Lc/b/a/m/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/u/c0/b;",
            "Lc/b/a/m/m;",
            "Lc/b/a/m/m;",
            "II",
            "Lc/b/a/m/s<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;",
            "Lc/b/a/m/o;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/b/a/m/u/y;->b:Lc/b/a/m/u/c0/b;

    iput-object p2, p0, Lc/b/a/m/u/y;->c:Lc/b/a/m/m;

    iput-object p3, p0, Lc/b/a/m/u/y;->d:Lc/b/a/m/m;

    iput p4, p0, Lc/b/a/m/u/y;->e:I

    iput p5, p0, Lc/b/a/m/u/y;->f:I

    iput-object p6, p0, Lc/b/a/m/u/y;->i:Lc/b/a/m/s;

    iput-object p7, p0, Lc/b/a/m/u/y;->g:Ljava/lang/Class;

    iput-object p8, p0, Lc/b/a/m/u/y;->h:Lc/b/a/m/o;

    return-void
.end method


# virtual methods
.method public a(Ljava/security/MessageDigest;)V
    .locals 4

    iget-object v0, p0, Lc/b/a/m/u/y;->b:Lc/b/a/m/u/c0/b;

    const-class v1, [B

    const/16 v2, 0x8

    invoke-interface {v0, v2, v1}, Lc/b/a/m/u/c0/b;->c(ILjava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v1

    iget v2, p0, Lc/b/a/m/u/y;->e:I

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    iget v2, p0, Lc/b/a/m/u/y;->f:I

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    iget-object v1, p0, Lc/b/a/m/u/y;->d:Lc/b/a/m/m;

    invoke-interface {v1, p1}, Lc/b/a/m/m;->a(Ljava/security/MessageDigest;)V

    iget-object v1, p0, Lc/b/a/m/u/y;->c:Lc/b/a/m/m;

    invoke-interface {v1, p1}, Lc/b/a/m/m;->a(Ljava/security/MessageDigest;)V

    invoke-virtual {p1, v0}, Ljava/security/MessageDigest;->update([B)V

    iget-object v1, p0, Lc/b/a/m/u/y;->i:Lc/b/a/m/s;

    if-eqz v1, :cond_0

    invoke-interface {v1, p1}, Lc/b/a/m/m;->a(Ljava/security/MessageDigest;)V

    :cond_0
    iget-object v1, p0, Lc/b/a/m/u/y;->h:Lc/b/a/m/o;

    invoke-virtual {v1, p1}, Lc/b/a/m/o;->a(Ljava/security/MessageDigest;)V

    .line 1
    sget-object v1, Lc/b/a/m/u/y;->j:Lc/b/a/s/g;

    iget-object v2, p0, Lc/b/a/m/u/y;->g:Ljava/lang/Class;

    invoke-virtual {v1, v2}, Lc/b/a/s/g;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    if-nez v2, :cond_1

    iget-object v2, p0, Lc/b/a/m/u/y;->g:Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lc/b/a/m/m;->a:Ljava/nio/charset/Charset;

    invoke-virtual {v2, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v2

    iget-object v3, p0, Lc/b/a/m/u/y;->g:Ljava/lang/Class;

    invoke-virtual {v1, v3, v2}, Lc/b/a/s/g;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    :cond_1
    invoke-virtual {p1, v2}, Ljava/security/MessageDigest;->update([B)V

    iget-object p1, p0, Lc/b/a/m/u/y;->b:Lc/b/a/m/u/c0/b;

    invoke-interface {p1, v0}, Lc/b/a/m/u/c0/b;->d(Ljava/lang/Object;)V

    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    instance-of v0, p1, Lc/b/a/m/u/y;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Lc/b/a/m/u/y;

    iget v0, p0, Lc/b/a/m/u/y;->f:I

    iget v2, p1, Lc/b/a/m/u/y;->f:I

    if-ne v0, v2, :cond_0

    iget v0, p0, Lc/b/a/m/u/y;->e:I

    iget v2, p1, Lc/b/a/m/u/y;->e:I

    if-ne v0, v2, :cond_0

    iget-object v0, p0, Lc/b/a/m/u/y;->i:Lc/b/a/m/s;

    iget-object v2, p1, Lc/b/a/m/u/y;->i:Lc/b/a/m/s;

    invoke-static {v0, v2}, Lc/b/a/s/j;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/b/a/m/u/y;->g:Ljava/lang/Class;

    iget-object v2, p1, Lc/b/a/m/u/y;->g:Ljava/lang/Class;

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/b/a/m/u/y;->c:Lc/b/a/m/m;

    iget-object v2, p1, Lc/b/a/m/u/y;->c:Lc/b/a/m/m;

    invoke-interface {v0, v2}, Lc/b/a/m/m;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/b/a/m/u/y;->d:Lc/b/a/m/m;

    iget-object v2, p1, Lc/b/a/m/u/y;->d:Lc/b/a/m/m;

    invoke-interface {v0, v2}, Lc/b/a/m/m;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/b/a/m/u/y;->h:Lc/b/a/m/o;

    iget-object p1, p1, Lc/b/a/m/u/y;->h:Lc/b/a/m/o;

    invoke-virtual {v0, p1}, Lc/b/a/m/o;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lc/b/a/m/u/y;->c:Lc/b/a/m/m;

    invoke-interface {v0}, Lc/b/a/m/m;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lc/b/a/m/u/y;->d:Lc/b/a/m/m;

    invoke-interface {v1}, Lc/b/a/m/m;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, Lc/b/a/m/u/y;->e:I

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, Lc/b/a/m/u/y;->f:I

    add-int/2addr v1, v0

    iget-object v0, p0, Lc/b/a/m/u/y;->i:Lc/b/a/m/s;

    if-eqz v0, :cond_0

    mul-int/lit8 v1, v1, 0x1f

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v1, v0

    :cond_0
    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lc/b/a/m/u/y;->g:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lc/b/a/m/u/y;->h:Lc/b/a/m/o;

    invoke-virtual {v1}, Lc/b/a/m/o;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    const-string v0, "ResourceCacheKey{sourceKey="

    invoke-static {v0}, Lc/a/a/a/a;->e(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lc/b/a/m/u/y;->c:Lc/b/a/m/m;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", signature="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/b/a/m/u/y;->d:Lc/b/a/m/m;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", width="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lc/b/a/m/u/y;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", height="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lc/b/a/m/u/y;->f:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", decodedResourceClass="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/b/a/m/u/y;->g:Ljava/lang/Class;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", transformation=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/b/a/m/u/y;->i:Lc/b/a/m/s;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v1, ", options="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc/b/a/m/u/y;->h:Lc/b/a/m/o;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
