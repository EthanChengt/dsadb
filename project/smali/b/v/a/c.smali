.class public Lb/v/a/c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/animation/Animator$AnimatorListener;


# instance fields
.field public final synthetic a:Lb/v/a/d$a;

.field public final synthetic b:Lb/v/a/d;


# direct methods
.method public constructor <init>(Lb/v/a/d;Lb/v/a/d$a;)V
    .locals 0

    iput-object p1, p0, Lb/v/a/c;->b:Lb/v/a/d;

    iput-object p2, p0, Lb/v/a/c;->a:Lb/v/a/d$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationCancel(Landroid/animation/Animator;)V
    .locals 0

    return-void
.end method

.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    return-void
.end method

.method public onAnimationRepeat(Landroid/animation/Animator;)V
    .locals 4

    iget-object v0, p0, Lb/v/a/c;->b:Lb/v/a/d;

    iget-object v1, p0, Lb/v/a/c;->a:Lb/v/a/d$a;

    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v3, 0x1

    invoke-virtual {v0, v2, v1, v3}, Lb/v/a/d;->a(FLb/v/a/d$a;Z)V

    iget-object v0, p0, Lb/v/a/c;->a:Lb/v/a/d$a;

    .line 1
    iget v1, v0, Lb/v/a/d$a;->e:F

    iput v1, v0, Lb/v/a/d$a;->k:F

    iget v1, v0, Lb/v/a/d$a;->f:F

    iput v1, v0, Lb/v/a/d$a;->l:F

    iget v1, v0, Lb/v/a/d$a;->g:F

    iput v1, v0, Lb/v/a/d$a;->m:F

    .line 2
    iget v1, v0, Lb/v/a/d$a;->j:I

    add-int/2addr v1, v3

    iget-object v3, v0, Lb/v/a/d$a;->i:[I

    array-length v3, v3

    rem-int/2addr v1, v3

    .line 3
    invoke-virtual {v0, v1}, Lb/v/a/d$a;->a(I)V

    .line 4
    iget-object v0, p0, Lb/v/a/c;->b:Lb/v/a/d;

    iget-boolean v1, v0, Lb/v/a/d;->g:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lb/v/a/d;->g:Z

    invoke-virtual {p1}, Landroid/animation/Animator;->cancel()V

    const-wide/16 v2, 0x534

    invoke-virtual {p1, v2, v3}, Landroid/animation/Animator;->setDuration(J)Landroid/animation/Animator;

    invoke-virtual {p1}, Landroid/animation/Animator;->start()V

    iget-object p1, p0, Lb/v/a/c;->a:Lb/v/a/d$a;

    invoke-virtual {p1, v1}, Lb/v/a/d$a;->b(Z)V

    goto :goto_0

    :cond_0
    iget p1, v0, Lb/v/a/d;->f:F

    add-float/2addr p1, v2

    iput p1, v0, Lb/v/a/d;->f:F

    :goto_0
    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    iget-object p1, p0, Lb/v/a/c;->b:Lb/v/a/d;

    const/4 v0, 0x0

    iput v0, p1, Lb/v/a/d;->f:F

    return-void
.end method
