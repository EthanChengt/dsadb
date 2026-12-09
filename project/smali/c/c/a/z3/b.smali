.class public Lc/c/a/z3/b;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:Ljava/lang/Class;

.field public b:I


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    :try_start_0
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object p1

    iput-object p1, p0, Lc/c/a/z3/b;->a:Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    :goto_0
    new-instance p1, Lc/c/a/z3/f;

    invoke-direct {p1}, Lc/c/a/z3/f;-><init>()V

    invoke-virtual {p1}, Lc/c/a/z3/f;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    add-int/lit8 p1, p1, -0x2

    iput p1, p0, Lc/c/a/z3/b;->b:I

    mul-int p1, p1, p1

    iput p1, p0, Lc/c/a/z3/b;->b:I

    return-void
.end method


# virtual methods
.method public varargs a(Ljava/lang/String;[Ljava/lang/Class;)Lc/c/a/z3/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Class<",
            "*>;)",
            "Lc/c/a/z3/e;"
        }
    .end annotation

    new-instance v0, Lc/c/a/z3/e;

    iget-object v1, p0, Lc/c/a/z3/b;->a:Ljava/lang/Class;

    invoke-direct {v0, v1, p1, p2}, Lc/c/a/z3/e;-><init>(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)V

    return-object v0
.end method
