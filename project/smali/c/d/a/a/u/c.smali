.class public Lc/d/a/a/u/c;
.super Lc/d/a/a/u/d;
.source ""


# instance fields
.field public final synthetic a:Landroid/text/TextPaint;

.field public final synthetic b:Lc/d/a/a/u/d;

.field public final synthetic c:Lc/d/a/a/u/b;


# direct methods
.method public constructor <init>(Lc/d/a/a/u/b;Landroid/text/TextPaint;Lc/d/a/a/u/d;)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/u/c;->c:Lc/d/a/a/u/b;

    iput-object p2, p0, Lc/d/a/a/u/c;->a:Landroid/text/TextPaint;

    iput-object p3, p0, Lc/d/a/a/u/c;->b:Lc/d/a/a/u/d;

    invoke-direct {p0}, Lc/d/a/a/u/d;-><init>()V

    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 1

    iget-object v0, p0, Lc/d/a/a/u/c;->b:Lc/d/a/a/u/d;

    invoke-virtual {v0, p1}, Lc/d/a/a/u/d;->a(I)V

    return-void
.end method

.method public b(Landroid/graphics/Typeface;Z)V
    .locals 2

    iget-object v0, p0, Lc/d/a/a/u/c;->c:Lc/d/a/a/u/b;

    iget-object v1, p0, Lc/d/a/a/u/c;->a:Landroid/text/TextPaint;

    invoke-virtual {v0, v1, p1}, Lc/d/a/a/u/b;->d(Landroid/text/TextPaint;Landroid/graphics/Typeface;)V

    iget-object v0, p0, Lc/d/a/a/u/c;->b:Lc/d/a/a/u/d;

    invoke-virtual {v0, p1, p2}, Lc/d/a/a/u/d;->b(Landroid/graphics/Typeface;Z)V

    return-void
.end method
