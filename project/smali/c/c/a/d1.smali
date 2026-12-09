.class public final synthetic Lc/c/a/d1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/MainActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/didjdk/adbhelper/MainActivity;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/c/a/d1;->b:Lcom/didjdk/adbhelper/MainActivity;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    iget-object p1, p0, Lc/c/a/d1;->b:Lcom/didjdk/adbhelper/MainActivity;

    .line 1
    iget-object p1, p1, Landroidx/activity/ComponentActivity;->f:Landroidx/activity/OnBackPressedDispatcher;

    invoke-virtual {p1}, Landroidx/activity/OnBackPressedDispatcher;->a()V

    return-void
.end method
