.class public final Lb/m/b/a0$a;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/m/b/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:Landroidx/fragment/app/Fragment;

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:Lb/o/d$b;

.field public h:Lb/o/d$b;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ILandroidx/fragment/app/Fragment;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lb/m/b/a0$a;->a:I

    iput-object p2, p0, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    sget-object p1, Lb/o/d$b;->f:Lb/o/d$b;

    iput-object p1, p0, Lb/m/b/a0$a;->g:Lb/o/d$b;

    iput-object p1, p0, Lb/m/b/a0$a;->h:Lb/o/d$b;

    return-void
.end method

.method public constructor <init>(ILandroidx/fragment/app/Fragment;Lb/o/d$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lb/m/b/a0$a;->a:I

    iput-object p2, p0, Lb/m/b/a0$a;->b:Landroidx/fragment/app/Fragment;

    iget-object p1, p2, Landroidx/fragment/app/Fragment;->P:Lb/o/d$b;

    iput-object p1, p0, Lb/m/b/a0$a;->g:Lb/o/d$b;

    iput-object p3, p0, Lb/m/b/a0$a;->h:Lb/o/d$b;

    return-void
.end method
