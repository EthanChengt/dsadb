.class public Lc/c/a/a4/d;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:Z

.field public e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/a4/d;->c:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/c/a/a4/d;->d:Z

    iput-object p1, p0, Lc/c/a/a4/d;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/a4/d;->c:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/c/a/a4/d;->d:Z

    iput-object p1, p0, Lc/c/a/a4/d;->b:Ljava/lang/String;

    iput p2, p0, Lc/c/a/a4/d;->a:I

    iput-boolean v0, p0, Lc/c/a/a4/d;->c:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZ)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/a4/d;->c:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/c/a/a4/d;->d:Z

    iput-object p1, p0, Lc/c/a/a4/d;->b:Ljava/lang/String;

    iput p2, p0, Lc/c/a/a4/d;->a:I

    iput-boolean v0, p0, Lc/c/a/a4/d;->c:Z

    iput-boolean p3, p0, Lc/c/a/a4/d;->d:Z

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/a4/d;->c:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lc/c/a/a4/d;->d:Z

    iput-object p1, p0, Lc/c/a/a4/d;->b:Ljava/lang/String;

    iput-object p2, p0, Lc/c/a/a4/d;->e:Ljava/lang/String;

    return-void
.end method
