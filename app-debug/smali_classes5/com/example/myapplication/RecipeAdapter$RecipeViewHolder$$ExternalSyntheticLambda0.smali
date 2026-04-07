.class public final synthetic Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder$$ExternalSyntheticLambda0;
.super Ljava/lang/Object;
.source "D8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic f$0:Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;

.field public final synthetic f$1:Lcom/example/myapplication/data/Recipe;


# direct methods
.method public synthetic constructor <init>(Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;Lcom/example/myapplication/data/Recipe;)V
    .locals 0

    .line 0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder$$ExternalSyntheticLambda0;->f$0:Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;

    iput-object p2, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder$$ExternalSyntheticLambda0;->f$1:Lcom/example/myapplication/data/Recipe;

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 0
    iget-object v0, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder$$ExternalSyntheticLambda0;->f$0:Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;

    iget-object v1, p0, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder$$ExternalSyntheticLambda0;->f$1:Lcom/example/myapplication/data/Recipe;

    invoke-static {v0, v1, p1}, Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;->$r8$lambda$NvdxiO3g0i5O5LqDlyikYxJ7qGU(Lcom/example/myapplication/RecipeAdapter$RecipeViewHolder;Lcom/example/myapplication/data/Recipe;Landroid/view/View;)V

    return-void
.end method
