.class public Lc/b/a/q/k/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/q/k/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/q/k/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/q/k/b<",
        "TR;>;"
    }
.end annotation


# static fields
.field public static final a:Lc/b/a/q/k/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/q/k/a<",
            "*>;"
        }
    .end annotation
.end field

.field public static final b:Lc/b/a/q/k/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/q/k/c<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/b/a/q/k/a;

    invoke-direct {v0}, Lc/b/a/q/k/a;-><init>()V

    sput-object v0, Lc/b/a/q/k/a;->a:Lc/b/a/q/k/a;

    new-instance v0, Lc/b/a/q/k/a$a;

    invoke-direct {v0}, Lc/b/a/q/k/a$a;-><init>()V

    sput-object v0, Lc/b/a/q/k/a;->b:Lc/b/a/q/k/c;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
