.class public Lc/c/a/w2;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lcom/didjdk/adbhelper/AppPickerActivity;


# direct methods
.method public constructor <init>(Lcom/didjdk/adbhelper/AppPickerActivity;)V
    .locals 0

    iput-object p1, p0, Lc/c/a/w2;->b:Lcom/didjdk/adbhelper/AppPickerActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    iget-object v0, p0, Lc/c/a/w2;->b:Lcom/didjdk/adbhelper/AppPickerActivity;

    invoke-virtual {v0}, Landroid/app/Activity;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getInstalledPackages(I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/content/pm/PackageInfo;

    iget-object v3, p0, Lc/c/a/w2;->b:Lcom/didjdk/adbhelper/AppPickerActivity;

    .line 1
    sget v4, Lcom/didjdk/adbhelper/AppPickerActivity;->u:I

    .line 2
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, v2, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget v3, v3, Landroid/content/pm/ApplicationInfo;->flags:I

    and-int/lit8 v4, v3, 0x1

    const/4 v5, 0x1

    if-ne v4, v5, :cond_1

    const/4 v4, 0x1

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    :goto_1
    and-int/lit16 v3, v3, 0x80

    if-ne v3, v5, :cond_2

    const/4 v3, 0x1

    goto :goto_2

    :cond_2
    const/4 v3, 0x0

    :goto_2
    if-nez v4, :cond_4

    if-eqz v3, :cond_3

    goto :goto_3

    :cond_3
    const/4 v5, 0x0

    :cond_4
    :goto_3
    if-nez v5, :cond_0

    .line 3
    iget-object v3, p0, Lc/c/a/w2;->b:Lcom/didjdk/adbhelper/AppPickerActivity;

    .line 4
    iget-object v3, v3, Lcom/didjdk/adbhelper/AppPickerActivity;->s:Ljava/util/List;

    .line 5
    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    sget-object v0, Ljava/util/Locale;->CHINA:Ljava/util/Locale;

    invoke-static {v0}, Ljava/text/Collator;->getInstance(Ljava/util/Locale;)Ljava/text/Collator;

    move-result-object v0

    iget-object v1, p0, Lc/c/a/w2;->b:Lcom/didjdk/adbhelper/AppPickerActivity;

    .line 6
    iget-object v1, v1, Lcom/didjdk/adbhelper/AppPickerActivity;->s:Ljava/util/List;

    .line 7
    new-instance v2, Lc/c/a/w2$a;

    invoke-direct {v2, p0, v0}, Lc/c/a/w2$a;-><init>(Lc/c/a/w2;Ljava/text/Collator;)V

    invoke-static {v1, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    iget-object v0, p0, Lc/c/a/w2;->b:Lcom/didjdk/adbhelper/AppPickerActivity;

    new-instance v1, Lc/c/a/w2$b;

    invoke-direct {v1, p0}, Lc/c/a/w2$b;-><init>(Lc/c/a/w2;)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
