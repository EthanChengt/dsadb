.class public final Landroidx/media/AudioAttributesImplBaseParcelizer;
.super Ljava/lang/Object;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static read(Lb/y/a;)Lb/r/c;
    .locals 3

    new-instance v0, Lb/r/c;

    invoke-direct {v0}, Lb/r/c;-><init>()V

    iget v1, v0, Lb/r/c;->a:I

    const/4 v2, 0x1

    invoke-virtual {p0, v1, v2}, Lb/y/a;->k(II)I

    move-result v1

    iput v1, v0, Lb/r/c;->a:I

    iget v1, v0, Lb/r/c;->b:I

    const/4 v2, 0x2

    invoke-virtual {p0, v1, v2}, Lb/y/a;->k(II)I

    move-result v1

    iput v1, v0, Lb/r/c;->b:I

    iget v1, v0, Lb/r/c;->c:I

    const/4 v2, 0x3

    invoke-virtual {p0, v1, v2}, Lb/y/a;->k(II)I

    move-result v1

    iput v1, v0, Lb/r/c;->c:I

    iget v1, v0, Lb/r/c;->d:I

    const/4 v2, 0x4

    invoke-virtual {p0, v1, v2}, Lb/y/a;->k(II)I

    move-result p0

    iput p0, v0, Lb/r/c;->d:I

    return-object v0
.end method

.method public static write(Lb/r/c;Lb/y/a;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget v0, p0, Lb/r/c;->a:I

    const/4 v1, 0x1

    .line 3
    invoke-virtual {p1, v1}, Lb/y/a;->p(I)V

    invoke-virtual {p1, v0}, Lb/y/a;->t(I)V

    .line 4
    iget v0, p0, Lb/r/c;->b:I

    const/4 v1, 0x2

    .line 5
    invoke-virtual {p1, v1}, Lb/y/a;->p(I)V

    invoke-virtual {p1, v0}, Lb/y/a;->t(I)V

    .line 6
    iget v0, p0, Lb/r/c;->c:I

    const/4 v1, 0x3

    .line 7
    invoke-virtual {p1, v1}, Lb/y/a;->p(I)V

    invoke-virtual {p1, v0}, Lb/y/a;->t(I)V

    .line 8
    iget p0, p0, Lb/r/c;->d:I

    const/4 v0, 0x4

    .line 9
    invoke-virtual {p1, v0}, Lb/y/a;->p(I)V

    invoke-virtual {p1, p0}, Lb/y/a;->t(I)V

    return-void
.end method
