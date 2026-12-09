.class public Lb/p/a/b$b;
.super Lb/o/p;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/p/a/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field public static final c:Lb/o/q;


# instance fields
.field public b:Lb/e/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lb/e/i<",
            "Lb/p/a/b$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lb/p/a/b$b$a;

    invoke-direct {v0}, Lb/p/a/b$b$a;-><init>()V

    sput-object v0, Lb/p/a/b$b;->c:Lb/o/q;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lb/o/p;-><init>()V

    new-instance v0, Lb/e/i;

    const/16 v1, 0xa

    .line 1
    invoke-direct {v0, v1}, Lb/e/i;-><init>(I)V

    .line 2
    iput-object v0, p0, Lb/p/a/b$b;->b:Lb/e/i;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 6

    iget-object v0, p0, Lb/p/a/b$b;->b:Lb/e/i;

    invoke-virtual {v0}, Lb/e/i;->i()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-gtz v0, :cond_1

    iget-object v0, p0, Lb/p/a/b$b;->b:Lb/e/i;

    .line 1
    iget v3, v0, Lb/e/i;->e:I

    iget-object v4, v0, Lb/e/i;->d:[Ljava/lang/Object;

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v3, :cond_0

    aput-object v1, v4, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    iput v2, v0, Lb/e/i;->e:I

    iput-boolean v2, v0, Lb/e/i;->b:Z

    return-void

    .line 2
    :cond_1
    iget-object v0, p0, Lb/p/a/b$b;->b:Lb/e/i;

    invoke-virtual {v0, v2}, Lb/e/i;->j(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lb/p/a/b$a;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :goto_1
    throw v1

    :goto_2
    goto :goto_1
.end method
