.class public Lc/c/a/a4/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/a4/h;


# direct methods
.method public constructor <init>(Lc/c/a/a4/h;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/a4/i;->b:Lc/c/a/a4/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    iget-object p1, p0, Lc/c/a/a4/i;->b:Lc/c/a/a4/h;

    iget-object p1, p1, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
