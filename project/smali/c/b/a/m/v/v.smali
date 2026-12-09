.class public Lc/b/a/m/v/v;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/n;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc/b/a/m/v/v$a;,
        Lc/b/a/m/v/v$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Model:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/n<",
        "TModel;TModel;>;"
    }
.end annotation


# static fields
.field public static final a:Lc/b/a/m/v/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/v/v<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/b/a/m/v/v;

    invoke-direct {v0}, Lc/b/a/m/v/v;-><init>()V

    sput-object v0, Lc/b/a/m/v/v;->a:Lc/b/a/m/v/v;

    return-void
.end method

.method public constructor <init>()V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;IILc/b/a/m/o;)Lc/b/a/m/v/n$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;II",
            "Lc/b/a/m/o;",
            ")",
            "Lc/b/a/m/v/n$a<",
            "TModel;>;"
        }
    .end annotation

    new-instance p2, Lc/b/a/m/v/n$a;

    new-instance p3, Lc/b/a/r/d;

    invoke-direct {p3, p1}, Lc/b/a/r/d;-><init>(Ljava/lang/Object;)V

    new-instance p4, Lc/b/a/m/v/v$b;

    invoke-direct {p4, p1}, Lc/b/a/m/v/v$b;-><init>(Ljava/lang/Object;)V

    invoke-direct {p2, p3, p4}, Lc/b/a/m/v/n$a;-><init>(Lc/b/a/m/m;Lc/b/a/m/t/d;)V

    return-object p2
.end method

.method public b(Ljava/lang/Object;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TModel;)Z"
        }
    .end annotation

    const/4 p1, 0x1

    return p1
.end method
