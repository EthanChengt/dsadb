.class public Lc/b/a/m/w/h/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/b/a/m/w/h/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/b/a/m/w/h/e<",
        "Landroid/graphics/Bitmap;",
        "Landroid/graphics/drawable/BitmapDrawable;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Landroid/content/res/Resources;


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    iput-object p1, p0, Lc/b/a/m/w/h/b;->a:Landroid/content/res/Resources;

    return-void
.end method


# virtual methods
.method public a(Lc/b/a/m/u/w;Lc/b/a/m/o;)Lc/b/a/m/u/w;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/b/a/m/u/w<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "Lc/b/a/m/o;",
            ")",
            "Lc/b/a/m/u/w<",
            "Landroid/graphics/drawable/BitmapDrawable;",
            ">;"
        }
    .end annotation

    iget-object p2, p0, Lc/b/a/m/w/h/b;->a:Landroid/content/res/Resources;

    invoke-static {p2, p1}, Lc/b/a/m/w/c/u;->f(Landroid/content/res/Resources;Lc/b/a/m/u/w;)Lc/b/a/m/u/w;

    move-result-object p1

    return-object p1
.end method
