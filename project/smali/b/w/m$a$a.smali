.class public Lb/w/m$a$a;
.super Lb/w/l;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/w/m$a;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/e/a;

.field public final synthetic b:Lb/w/m$a;


# direct methods
.method public constructor <init>(Lb/w/m$a;Lb/e/a;)V
    .locals 0

    iput-object p1, p0, Lb/w/m$a$a;->b:Lb/w/m$a;

    iput-object p2, p0, Lb/w/m$a$a;->a:Lb/e/a;

    invoke-direct {p0}, Lb/w/l;-><init>()V

    return-void
.end method


# virtual methods
.method public e(Lb/w/i;)V
    .locals 2

    iget-object v0, p0, Lb/w/m$a$a;->a:Lb/e/a;

    iget-object v1, p0, Lb/w/m$a$a;->b:Lb/w/m$a;

    iget-object v1, v1, Lb/w/m$a;->c:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Lb/e/h;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    invoke-virtual {p1, p0}, Lb/w/i;->v(Lb/w/i$d;)Lb/w/i;

    return-void
.end method
