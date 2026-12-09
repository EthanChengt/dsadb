.class public Lc/d/a/a/m/p;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/d/a/a/m/o;


# direct methods
.method public constructor <init>(Lc/d/a/a/m/o;)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/m/p;->b:Lc/d/a/a/m/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lc/d/a/a/m/p;->b:Lc/d/a/a/m/o;

    .line 1
    iget-object p1, p1, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 2
    invoke-virtual {p1}, Lcom/google/android/material/internal/CheckableImageButton;->toggle()V

    iget-object p1, p0, Lc/d/a/a/m/p;->b:Lc/d/a/a/m/o;

    .line 3
    iget-object v0, p1, Lc/d/a/a/m/o;->w0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 4
    invoke-virtual {p1, v0}, Lc/d/a/a/m/o;->N0(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 5
    iget-object p1, p0, Lc/d/a/a/m/p;->b:Lc/d/a/a/m/o;

    .line 6
    invoke-virtual {p1}, Lc/d/a/a/m/o;->L0()V

    return-void
.end method
