.class public Lc/c/a/a4/e$c;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc/c/a/a4/e;->b(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lc/c/a/a4/e;


# direct methods
.method public constructor <init>(Lc/c/a/a4/e;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/a4/e$c;->b:Lc/c/a/a4/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    iget-object p1, p0, Lc/c/a/a4/e$c;->b:Lc/c/a/a4/e;

    .line 1
    iget-object p1, p1, Lc/c/a/a4/e;->b:Lb/b/c/i;

    .line 2
    invoke-virtual {p1}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
