.class public Lb/h/j/r$a;
.super Landroid/animation/AnimatorListenerAdapter;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/h/j/r;->e(Landroid/view/View;Lb/h/j/s;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/h/j/s;

.field public final synthetic b:Landroid/view/View;


# direct methods
.method public constructor <init>(Lb/h/j/r;Lb/h/j/s;Landroid/view/View;)V
    .locals 0

    iput-object p2, p0, Lb/h/j/r$a;->a:Lb/h/j/s;

    iput-object p3, p0, Lb/h/j/r$a;->b:Landroid/view/View;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lb/h/j/r$a;->a:Lb/h/j/s;

    iget-object v0, p0, Lb/h/j/r$a;->b:Landroid/view/View;

    invoke-interface {p1, v0}, Lb/h/j/s;->c(Landroid/view/View;)V

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lb/h/j/r$a;->a:Lb/h/j/s;

    iget-object v0, p0, Lb/h/j/r$a;->b:Landroid/view/View;

    invoke-interface {p1, v0}, Lb/h/j/s;->a(Landroid/view/View;)V

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lb/h/j/r$a;->a:Lb/h/j/s;

    iget-object v0, p0, Lb/h/j/r$a;->b:Landroid/view/View;

    invoke-interface {p1, v0}, Lb/h/j/s;->b(Landroid/view/View;)V

    return-void
.end method
