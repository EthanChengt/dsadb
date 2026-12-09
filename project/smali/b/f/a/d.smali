.class public Lb/f/a/d;
.super Lb/f/a/b;
.source ""


# direct methods
.method public constructor <init>(Lb/f/a/c;)V
    .locals 0

    invoke-direct {p0, p1}, Lb/f/a/b;-><init>(Lb/f/a/c;)V

    return-void
.end method


# virtual methods
.method public a(Lb/f/a/g;)V
    .locals 1

    invoke-super {p0, p1}, Lb/f/a/b;->a(Lb/f/a/g;)V

    iget v0, p1, Lb/f/a/g;->i:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p1, Lb/f/a/g;->i:I

    return-void
.end method
