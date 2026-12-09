.class public Lb/w/k;
.super Landroid/animation/AnimatorListenerAdapter;
.source ""


# instance fields
.field public final synthetic a:Lb/w/i;


# direct methods
.method public constructor <init>(Lb/w/i;)V
    .locals 0

    iput-object p1, p0, Lb/w/k;->a:Lb/w/i;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    iget-object v0, p0, Lb/w/k;->a:Lb/w/i;

    invoke-virtual {v0}, Lb/w/i;->m()V

    invoke-virtual {p1, p0}, Landroid/animation/Animator;->removeListener(Landroid/animation/Animator$AnimatorListener;)V

    return-void
.end method
