.class public Lc/d/a/a/q/e$c;
.super Lc/d/a/a/q/e$h;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/a/a/q/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public final synthetic e:Lc/d/a/a/q/e;


# direct methods
.method public constructor <init>(Lc/d/a/a/q/e;)V
    .locals 1

    iput-object p1, p0, Lc/d/a/a/q/e$c;->e:Lc/d/a/a/q/e;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lc/d/a/a/q/e$h;-><init>(Lc/d/a/a/q/e;Lc/d/a/a/q/c;)V

    return-void
.end method


# virtual methods
.method public a()F
    .locals 2

    iget-object v0, p0, Lc/d/a/a/q/e$c;->e:Lc/d/a/a/q/e;

    iget v1, v0, Lc/d/a/a/q/e;->h:F

    iget v0, v0, Lc/d/a/a/q/e;->i:F

    add-float/2addr v1, v0

    return v1
.end method
