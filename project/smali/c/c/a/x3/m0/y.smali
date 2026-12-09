.class public Lc/c/a/x3/m0/y;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Z

.field public e:Z

.field public f:Landroid/view/View$OnClickListener;

.field public g:Landroid/widget/CompoundButton$OnCheckedChangeListener;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/x3/m0/y;->d:Z

    iput-object p1, p0, Lc/c/a/x3/m0/y;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ILandroid/view/View$OnClickListener;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lc/c/a/x3/m0/y;->d:Z

    iput-object p1, p0, Lc/c/a/x3/m0/y;->b:Ljava/lang/String;

    iput p3, p0, Lc/c/a/x3/m0/y;->a:I

    iput-object p2, p0, Lc/c/a/x3/m0/y;->c:Ljava/lang/String;

    iput-object p4, p0, Lc/c/a/x3/m0/y;->f:Landroid/view/View$OnClickListener;

    return-void
.end method
