.class public abstract Lb/b/h/i/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/b/h/i/m;


# instance fields
.field public b:Landroid/content/Context;

.field public c:Landroid/content/Context;

.field public d:Lb/b/h/i/g;

.field public e:Landroid/view/LayoutInflater;

.field public f:Lb/b/h/i/m$a;

.field public g:I

.field public h:I

.field public i:Lb/b/h/i/n;

.field public j:I


# direct methods
.method public constructor <init>(Landroid/content/Context;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/b/h/i/b;->b:Landroid/content/Context;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    iput-object p1, p0, Lb/b/h/i/b;->e:Landroid/view/LayoutInflater;

    iput p2, p0, Lb/b/h/i/b;->g:I

    iput p3, p0, Lb/b/h/i/b;->h:I

    return-void
.end method


# virtual methods
.method public c()I
    .locals 1

    iget v0, p0, Lb/b/h/i/b;->j:I

    return v0
.end method

.method public i(Lb/b/h/i/g;Lb/b/h/i/i;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public j(Lb/b/h/i/g;Lb/b/h/i/i;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public l(Lb/b/h/i/m$a;)V
    .locals 0

    iput-object p1, p0, Lb/b/h/i/b;->f:Lb/b/h/i/m$a;

    return-void
.end method
