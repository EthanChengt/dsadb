.class public Lb/w/i$b;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb/w/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:Landroid/view/View;

.field public b:Ljava/lang/String;

.field public c:Lb/w/q;

.field public d:Lb/w/d0;

.field public e:Lb/w/i;


# direct methods
.method public constructor <init>(Landroid/view/View;Ljava/lang/String;Lb/w/i;Lb/w/d0;Lb/w/q;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/w/i$b;->a:Landroid/view/View;

    iput-object p2, p0, Lb/w/i$b;->b:Ljava/lang/String;

    iput-object p5, p0, Lb/w/i$b;->c:Lb/w/q;

    iput-object p4, p0, Lb/w/i$b;->d:Lb/w/d0;

    iput-object p3, p0, Lb/w/i$b;->e:Lb/w/i;

    return-void
.end method
