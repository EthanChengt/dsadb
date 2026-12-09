.class public final Lb/h/j/m$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb/h/j/m;->v(Landroid/view/View;Lb/h/j/j;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lb/h/j/j;


# direct methods
.method public constructor <init>(Lb/h/j/j;)V
    .locals 0

    iput-object p1, p0, Lb/h/j/m$a;->a:Lb/h/j/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 1

    invoke-static {p2}, Lb/h/j/v;->h(Ljava/lang/Object;)Lb/h/j/v;

    move-result-object p2

    iget-object v0, p0, Lb/h/j/m$a;->a:Lb/h/j/j;

    invoke-interface {v0, p1, p2}, Lb/h/j/j;->a(Landroid/view/View;Lb/h/j/v;)Lb/h/j/v;

    move-result-object p1

    invoke-static {p1}, Lb/h/j/v;->g(Lb/h/j/v;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/WindowInsets;

    return-object p1
.end method
