.class public Lc/d/a/a/s/a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/b/h/i/g$a;


# instance fields
.field public final synthetic b:Lcom/google/android/material/navigation/NavigationView;


# direct methods
.method public constructor <init>(Lcom/google/android/material/navigation/NavigationView;)V
    .locals 0

    iput-object p1, p0, Lc/d/a/a/s/a;->b:Lcom/google/android/material/navigation/NavigationView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lb/b/h/i/g;Landroid/view/MenuItem;)Z
    .locals 3

    iget-object p1, p0, Lc/d/a/a/s/a;->b:Lcom/google/android/material/navigation/NavigationView;

    iget-object p1, p1, Lcom/google/android/material/navigation/NavigationView;->i:Lcom/google/android/material/navigation/NavigationView$a;

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    check-cast p1, Lc/c/a/g1;

    .line 1
    iget-object p1, p1, Lc/c/a/g1;->a:Lcom/didjdk/adbhelper/MainActivity;

    .line 2
    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-interface {p2}, Landroid/view/MenuItem;->getItemId()I

    move-result p2

    packed-switch p2, :pswitch_data_0

    :pswitch_0
    goto :goto_1

    :pswitch_1
    const/4 p2, 0x1

    goto :goto_0

    :pswitch_2
    new-instance p2, Landroid/content/Intent;

    const-class v1, Lcom/didjdk/adbhelper/SettingsActivity;

    invoke-direct {p2, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p1, p2}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :pswitch_3
    const/4 p2, 0x2

    goto :goto_0

    :pswitch_4
    const/4 p2, 0x5

    goto :goto_0

    :pswitch_5
    const/4 p2, 0x3

    goto :goto_0

    :pswitch_6
    new-instance p2, Lc/c/a/a4/h;

    invoke-direct {p2, p1}, Lc/c/a/a4/h;-><init>(Landroid/content/Context;)V

    const v1, 0x7f110123

    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lc/c/a/a4/h;->e(Ljava/lang/String;)V

    const v1, 0x7f110035

    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lc/c/a/a4/h;->b(Ljava/lang/String;)V

    const v1, 0x7f1100bf

    invoke-virtual {p1, v1}, Landroid/app/Activity;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Lc/c/a/a4/h;->c(Ljava/lang/String;)V

    iget-object v1, p2, Lc/c/a/a4/h;->e:Landroid/widget/Button;

    new-instance v2, Lc/c/a/n3;

    invoke-direct {v2, p1}, Lc/c/a/n3;-><init>(Lcom/didjdk/adbhelper/MainActivity;)V

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 4
    iget-object p1, p2, Lc/c/a/a4/h;->a:Lb/b/c/i;

    invoke-virtual {p1}, Landroid/app/Dialog;->show()V

    goto :goto_1

    .line 5
    :pswitch_7
    invoke-virtual {p1, v0}, Lcom/didjdk/adbhelper/MainActivity;->z(I)V

    goto :goto_1

    :pswitch_8
    const/4 p2, 0x6

    goto :goto_0

    :pswitch_9
    const/4 p2, 0x4

    :goto_0
    invoke-virtual {p1, p2}, Lcom/didjdk/adbhelper/MainActivity;->z(I)V

    :cond_0
    :goto_1
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x7f090196
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public b(Lb/b/h/i/g;)V
    .locals 0

    return-void
.end method
