.class public Lb/d/c/a;
.super Lb/d/c/c;
.source ""


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/d/c/c;-><init>()V

    return-void
.end method


# virtual methods
.method public n()V
    .locals 1

    new-instance v0, Lb/d/c/a$a;

    invoke-direct {v0, p0}, Lb/d/c/a$a;-><init>(Lb/d/c/a;)V

    sput-object v0, Lb/d/c/g;->r:Lb/d/c/g$a;

    return-void
.end method
