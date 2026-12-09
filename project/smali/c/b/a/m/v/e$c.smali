.class public final Lc/b/a/m/v/e$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/v/o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/b/a/m/v/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Model:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/b/a/m/v/o<",
        "TModel;",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lc/b/a/m/v/e$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/b/a/m/v/e$a<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/b/a/m/v/e$c$a;

    invoke-direct {v0, p0}, Lc/b/a/m/v/e$c$a;-><init>(Lc/b/a/m/v/e$c;)V

    iput-object v0, p0, Lc/b/a/m/v/e$c;->a:Lc/b/a/m/v/e$a;

    return-void
.end method


# virtual methods
.method public b(Lc/b/a/m/v/r;)Lc/b/a/m/v/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/v/r;",
            ")",
            "Lc/b/a/m/v/n<",
            "TModel;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    new-instance p1, Lc/b/a/m/v/e;

    iget-object v0, p0, Lc/b/a/m/v/e$c;->a:Lc/b/a/m/v/e$a;

    invoke-direct {p1, v0}, Lc/b/a/m/v/e;-><init>(Lc/b/a/m/v/e$a;)V

    return-object p1
.end method
