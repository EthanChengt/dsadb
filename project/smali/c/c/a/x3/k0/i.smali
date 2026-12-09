.class public final synthetic Lc/c/a/x3/k0/i;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/c/a/x3/k0/t;


# direct methods
.method public synthetic constructor <init>(Lc/c/a/x3/k0/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/x3/k0/i;->b:Lc/c/a/x3/k0/t;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lc/c/a/x3/k0/i;->b:Lc/c/a/x3/k0/t;

    const-string v0, "/sdcard"

    .line 1
    iput-object v0, p1, Lc/c/a/x3/k0/t;->d0:Ljava/lang/String;

    invoke-virtual {p1}, Lc/c/a/x3/k0/t;->N0()V

    return-void
.end method
