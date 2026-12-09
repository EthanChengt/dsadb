.class public final Lb/m/b/v$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/o/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/m/b/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;)Lb/o/p;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lb/o/p;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)TT;"
        }
    .end annotation

    new-instance p1, Lb/m/b/v;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Lb/m/b/v;-><init>(Z)V

    return-object p1
.end method
