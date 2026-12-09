.class public Lb/w/a;
.super Lb/w/o;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lb/w/o;-><init>()V

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Lb/w/o;->J(I)Lb/w/o;

    new-instance v1, Lb/w/c;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Lb/w/c;-><init>(I)V

    invoke-virtual {p0, v1}, Lb/w/o;->H(Lb/w/i;)Lb/w/o;

    new-instance v1, Lb/w/b;

    invoke-direct {v1}, Lb/w/b;-><init>()V

    invoke-virtual {p0, v1}, Lb/w/o;->H(Lb/w/i;)Lb/w/o;

    new-instance v1, Lb/w/c;

    invoke-direct {v1, v0}, Lb/w/c;-><init>(I)V

    invoke-virtual {p0, v1}, Lb/w/o;->H(Lb/w/i;)Lb/w/o;

    return-void
.end method
