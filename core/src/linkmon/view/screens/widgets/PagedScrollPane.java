package com.linkmon.view.screens.widgets;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Cell;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Array;

/* JADX INFO: loaded from: classes.dex */
public class PagedScrollPane extends ScrollPane {
    private Table content;
    private ScrollRunnable onScroll;
    private float pageSpace;
    private boolean wasPanDragFling;

    public interface ScrollRunnable {
        void run(Actor actor);
    }

    public PagedScrollPane(float pageSpace) {
        super(null);
        this.wasPanDragFling = false;
        setup(pageSpace);
    }

    public PagedScrollPane(Skin skin, float pageSpace) {
        super((Actor) null, skin);
        this.wasPanDragFling = false;
        setup(pageSpace);
    }

    public PagedScrollPane(Skin skin, String styleName, float pageSpace) {
        super(null, skin, styleName);
        this.wasPanDragFling = false;
        setup(pageSpace);
    }

    public PagedScrollPane(Actor widget, ScrollPane.ScrollPaneStyle style, float pageSpace) {
        super((Actor) null, style);
        this.wasPanDragFling = false;
        setup(pageSpace);
    }

    public void setOnScroll(ScrollRunnable onScroll) {
        this.onScroll = onScroll;
    }

    private void setup(float pageSpace) {
        this.pageSpace = pageSpace;
        this.onScroll = null;
        this.content = new Table();
        this.content.defaults().space(pageSpace);
        super.setWidget(this.content);
    }

    public void addPages(Actor... pages) {
        for (Actor page : pages) {
            this.content.add(page).expandY().fillY();
        }
    }

    public Cell addPage(Actor page) {
        return this.content.add(page).expandY().fillY();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.ScrollPane, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void act(float delta) {
        super.act(delta);
        if (this.wasPanDragFling && !isPanning() && !isDragging() && !isFlinging()) {
            this.wasPanDragFling = false;
            scrollToPage();
        } else if (isPanning() || isDragging() || isFlinging()) {
            this.wasPanDragFling = true;
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.ScrollPane
    public void setWidget(Actor widget) {
    }

    public void setPageSpacing(float pageSpacing) {
        if (this.content != null) {
            this.content.defaults().space(pageSpacing);
            for (Cell cell : this.content.getCells()) {
                cell.space(pageSpacing);
            }
            this.content.invalidate();
        }
    }

    private void scrollToPage() {
        float width = getWidth();
        float scrollX = getScrollX() + (getWidth() / 2.0f);
        Array<Actor> pages = this.content.getChildren();
        if (pages.size > 0) {
            for (Actor a : pages) {
                float pageX = a.getX();
                float pageWidth = a.getWidth();
                if (scrollX >= pageX - pageWidth && scrollX < pageX + pageWidth) {
                    setScrollX(pageX - ((width - pageWidth) / 2.0f));
                    if (this.onScroll != null) {
                        this.onScroll.run(a);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public void scrollTo(Actor listenerActor) {
        float pageX = listenerActor.getX();
        float pageWidth = listenerActor.getWidth();
        float width = getWidth();
        setScrollX(pageX - ((width - pageWidth) / 2.0f));
    }

    public void addEmptyPage(float offset) {
        this.content.add().minWidth(offset);
    }
}
