.class public Lb/w/b$g;
.super Landroid/animation/AnimatorListenerAdapter;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/w/b;->k(Landroid/view/ViewGroup;Lb/w/q;Lb/w/q;)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/w/b$i;

.field private mViewBounds:Lb/w/b$i;


# direct methods
.method public constructor <init>(Lb/w/b;Lb/w/b$i;)V
    .locals 0

    iput-object p2, p0, Lb/w/b$g;->a:Lb/w/b$i;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    iput-object p2, p0, Lb/w/b$g;->mViewBounds:Lb/w/b$i;

    return-void
.end method
