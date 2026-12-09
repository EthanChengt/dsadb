.class public Lb/f/a/g;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb/f/a/g$a;
    }
.end annotation


# static fields
.field public static j:I = 0x1


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:F

.field public e:[F

.field public f:Lb/f/a/g$a;

.field public g:[Lb/f/a/b;

.field public h:I

.field public i:I


# direct methods
.method public constructor <init>(Lb/f/a/g$a;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lb/f/a/g;->a:I

    iput v0, p0, Lb/f/a/g;->b:I

    const/4 v0, 0x0

    iput v0, p0, Lb/f/a/g;->c:I

    const/4 v1, 0x7

    new-array v1, v1, [F

    iput-object v1, p0, Lb/f/a/g;->e:[F

    const/16 v1, 0x8

    new-array v1, v1, [Lb/f/a/b;

    iput-object v1, p0, Lb/f/a/g;->g:[Lb/f/a/b;

    iput v0, p0, Lb/f/a/g;->h:I

    iput v0, p0, Lb/f/a/g;->i:I

    iput-object p1, p0, Lb/f/a/g;->f:Lb/f/a/g$a;

    return-void
.end method


# virtual methods
.method public final a(Lb/f/a/b;)V
    .locals 3

    const/4 v0, 0x0

    :goto_0
    iget v1, p0, Lb/f/a/g;->h:I

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Lb/f/a/g;->g:[Lb/f/a/b;

    aget-object v1, v1, v0

    if-ne v1, p1, :cond_0

    return-void

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lb/f/a/g;->g:[Lb/f/a/b;

    array-length v2, v0

    if-lt v1, v2, :cond_2

    array-length v1, v0

    mul-int/lit8 v1, v1, 0x2

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lb/f/a/b;

    iput-object v0, p0, Lb/f/a/g;->g:[Lb/f/a/b;

    :cond_2
    iget-object v0, p0, Lb/f/a/g;->g:[Lb/f/a/b;

    iget v1, p0, Lb/f/a/g;->h:I

    aput-object p1, v0, v1

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lb/f/a/g;->h:I

    return-void
.end method

.method public final b(Lb/f/a/b;)V
    .locals 5

    iget v0, p0, Lb/f/a/g;->h:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_2

    iget-object v3, p0, Lb/f/a/g;->g:[Lb/f/a/b;

    aget-object v3, v3, v2

    if-ne v3, p1, :cond_1

    :goto_1
    sub-int p1, v0, v2

    add-int/lit8 p1, p1, -0x1

    if-ge v1, p1, :cond_0

    iget-object p1, p0, Lb/f/a/g;->g:[Lb/f/a/b;

    add-int v3, v2, v1

    add-int/lit8 v4, v3, 0x1

    aget-object v4, p1, v4

    aput-object v4, p1, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_0
    iget p1, p0, Lb/f/a/g;->h:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Lb/f/a/g;->h:I

    return-void

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public c()V
    .locals 2

    sget-object v0, Lb/f/a/g$a;->f:Lb/f/a/g$a;

    iput-object v0, p0, Lb/f/a/g;->f:Lb/f/a/g$a;

    const/4 v0, 0x0

    iput v0, p0, Lb/f/a/g;->c:I

    const/4 v1, -0x1

    iput v1, p0, Lb/f/a/g;->a:I

    iput v1, p0, Lb/f/a/g;->b:I

    const/4 v1, 0x0

    iput v1, p0, Lb/f/a/g;->d:F

    iput v0, p0, Lb/f/a/g;->h:I

    iput v0, p0, Lb/f/a/g;->i:I

    return-void
.end method

.method public final d(Lb/f/a/b;)V
    .locals 12

    iget v0, p0, Lb/f/a/g;->h:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_3

    iget-object v3, p0, Lb/f/a/g;->g:[Lb/f/a/b;

    aget-object v4, v3, v2

    iget-object v4, v4, Lb/f/a/b;->c:Lb/f/a/a;

    aget-object v3, v3, v2

    .line 1
    :goto_1
    iget v5, v4, Lb/f/a/a;->h:I

    const/4 v6, 0x0

    :goto_2
    const/4 v7, -0x1

    if-eq v5, v7, :cond_2

    iget v8, v4, Lb/f/a/a;->a:I

    if-ge v6, v8, :cond_2

    iget-object v8, v4, Lb/f/a/a;->e:[I

    aget v8, v8, v5

    iget-object v9, p1, Lb/f/a/b;->a:Lb/f/a/g;

    iget v10, v9, Lb/f/a/g;->a:I

    if-ne v8, v10, :cond_1

    iget-object v6, v4, Lb/f/a/a;->g:[F

    aget v5, v6, v5

    invoke-virtual {v4, v9, v1}, Lb/f/a/a;->i(Lb/f/a/g;Z)F

    iget-object v6, p1, Lb/f/a/b;->c:Lb/f/a/a;

    iget v8, v6, Lb/f/a/a;->h:I

    const/4 v9, 0x0

    :goto_3
    if-eq v8, v7, :cond_0

    iget v10, v6, Lb/f/a/a;->a:I

    if-ge v9, v10, :cond_0

    iget-object v10, v4, Lb/f/a/a;->c:Lb/f/a/c;

    iget-object v10, v10, Lb/f/a/c;->c:[Lb/f/a/g;

    iget-object v11, v6, Lb/f/a/a;->e:[I

    aget v11, v11, v8

    aget-object v10, v10, v11

    iget-object v11, v6, Lb/f/a/a;->g:[F

    aget v11, v11, v8

    mul-float v11, v11, v5

    invoke-virtual {v4, v10, v11, v1}, Lb/f/a/a;->a(Lb/f/a/g;FZ)V

    iget-object v10, v6, Lb/f/a/a;->f:[I

    aget v8, v10, v8

    add-int/lit8 v9, v9, 0x1

    goto :goto_3

    :cond_0
    iget v6, v3, Lb/f/a/b;->b:F

    iget v7, p1, Lb/f/a/b;->b:F

    mul-float v7, v7, v5

    add-float/2addr v7, v6

    iput v7, v3, Lb/f/a/b;->b:F

    goto :goto_1

    :cond_1
    iget-object v7, v4, Lb/f/a/a;->f:[I

    aget v5, v7, v5

    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 2
    :cond_3
    iput v1, p0, Lb/f/a/g;->h:I

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    const-string v0, "null"

    return-object v0
.end method
