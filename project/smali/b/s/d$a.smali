.class public Lb/s/d$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnMultiChoiceClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/s/d;->O0(Lb/b/c/i$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/s/d;


# direct methods
.method public constructor <init>(Lb/s/d;)V
    .locals 0

    iput-object p1, p0, Lb/s/d$a;->a:Lb/s/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;IZ)V
    .locals 2

    iget-object p1, p0, Lb/s/d$a;->a:Lb/s/d;

    if-eqz p3, :cond_0

    iget-boolean p3, p1, Lb/s/d;->s0:Z

    iget-object v0, p1, Lb/s/d;->r0:Ljava/util/Set;

    iget-object v1, p1, Lb/s/d;->u0:[Ljava/lang/CharSequence;

    aget-object p2, v1, p2

    invoke-interface {p2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result p2

    goto :goto_0

    :cond_0
    iget-boolean p3, p1, Lb/s/d;->s0:Z

    iget-object v0, p1, Lb/s/d;->r0:Ljava/util/Set;

    iget-object v1, p1, Lb/s/d;->u0:[Ljava/lang/CharSequence;

    aget-object p2, v1, p2

    invoke-interface {p2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result p2

    :goto_0
    or-int/2addr p2, p3

    iput-boolean p2, p1, Lb/s/d;->s0:Z

    return-void
.end method
