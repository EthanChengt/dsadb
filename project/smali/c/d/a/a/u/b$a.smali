.class public Lc/d/a/a/u/b$a;
.super Lb/h/c/b/g$a;
.source ""


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/d/a/a/u/b;->b(Landroid/content/Context;Lc/d/a/a/u/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lc/d/a/a/u/d;

.field public final synthetic b:Lc/d/a/a/u/b;


# direct methods
.method public constructor <init>(Lc/d/a/a/u/b;Lc/d/a/a/u/d;)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/u/b$a;->b:Lc/d/a/a/u/b;

    iput-object p2, p0, Lc/d/a/a/u/b$a;->a:Lc/d/a/a/u/d;

    invoke-direct {p0}, Lb/h/c/b/g$a;-><init>()V

    return-void
.end method


# virtual methods
.method public c(I)V
    .locals 2

    iget-object v0, p0, Lc/d/a/a/u/b$a;->b:Lc/d/a/a/u/b;

    const/4 v1, 0x1

    .line 1
    iput-boolean v1, v0, Lc/d/a/a/u/b;->k:Z

    .line 2
    iget-object v0, p0, Lc/d/a/a/u/b$a;->a:Lc/d/a/a/u/d;

    invoke-virtual {v0, p1}, Lc/d/a/a/u/d;->a(I)V

    return-void
.end method

.method public d(Landroid/graphics/Typeface;)V
    .locals 2

    iget-object v0, p0, Lc/d/a/a/u/b$a;->b:Lc/d/a/a/u/b;

    iget v1, v0, Lc/d/a/a/u/b;->c:I

    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p1

    .line 1
    iput-object p1, v0, Lc/d/a/a/u/b;->l:Landroid/graphics/Typeface;

    .line 2
    iget-object p1, p0, Lc/d/a/a/u/b$a;->b:Lc/d/a/a/u/b;

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p1, Lc/d/a/a/u/b;->k:Z

    .line 4
    iget-object v0, p0, Lc/d/a/a/u/b$a;->a:Lc/d/a/a/u/d;

    .line 5
    iget-object p1, p1, Lc/d/a/a/u/b;->l:Landroid/graphics/Typeface;

    const/4 v1, 0x0

    .line 6
    invoke-virtual {v0, p1, v1}, Lc/d/a/a/u/d;->b(Landroid/graphics/Typeface;Z)V

    return-void
.end method
