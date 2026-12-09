.class public Lc/c/a/x3/m0/e0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lb/b/c/i;


# direct methods
.method public constructor <init>(Lc/c/a/x3/m0/z;Lb/b/c/i;)V
    .locals 0

    iput-object p2, p0, Lc/c/a/x3/m0/e0;->b:Lb/b/c/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    iget-object p1, p0, Lc/c/a/x3/m0/e0;->b:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
