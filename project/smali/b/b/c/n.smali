.class public Lb/b/c/n;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/h/j/j;


# instance fields
.field public final synthetic a:Lb/b/c/m;


# direct methods
.method public constructor <init>(Lb/b/c/m;)V
    .locals 0

    iput-object p1, p0, Lb/b/c/n;->a:Lb/b/c/m;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lb/h/j/v;)Lb/h/j/v;
    .locals 4

    invoke-virtual {p2}, Lb/h/j/v;->d()I

    move-result v0

    iget-object v1, p0, Lb/b/c/n;->a:Lb/b/c/m;

    invoke-virtual {v1, v0}, Lb/b/c/m;->W(I)I

    move-result v1

    if-eq v0, v1, :cond_0

    invoke-virtual {p2}, Lb/h/j/v;->b()I

    move-result v0

    invoke-virtual {p2}, Lb/h/j/v;->c()I

    move-result v2

    invoke-virtual {p2}, Lb/h/j/v;->a()I

    move-result v3

    invoke-virtual {p2, v0, v1, v2, v3}, Lb/h/j/v;->f(IIII)Lb/h/j/v;

    move-result-object p2

    :cond_0
    invoke-static {p1, p2}, Lb/h/j/m;->p(Landroid/view/View;Lb/h/j/v;)Lb/h/j/v;

    move-result-object p1

    return-object p1
.end method
