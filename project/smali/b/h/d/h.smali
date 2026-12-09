.class public Lb/h/d/h;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/h/d/j$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lb/h/d/j$a<",
        "Lb/h/g/e$c;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Lb/h/d/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Lb/h/g/e$c;

    .line 1
    iget p1, p1, Lb/h/g/e$c;->c:I

    return p1
.end method

.method public b(Ljava/lang/Object;)Z
    .locals 0

    check-cast p1, Lb/h/g/e$c;

    .line 1
    iget-boolean p1, p1, Lb/h/g/e$c;->d:Z

    return p1
.end method
