package com.mycompany.irr00_group_project.util;

import javafx.animation.*;
import javafx.application.Platform;
import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.util.Duration;

/**
 * Utility class providing animation effects for JavaFX components.
 * Includes sliding, fading, expanding, and collapsing transitions.
 */
public final class SlideFX {

    /**
     * Slides in a pane from the left over a given duration.
     * @param pane the pane to animate
     * @param millis the duration in milliseconds
     */
    public static void slideIn(Pane pane, double millis) {
        prepareAndRun(pane, true, millis);
    }

    /**
     * Slides out a pane to the left over a given duration.
     * @param pane the pane to animate
     * @param millis the duration in milliseconds
     */
    public static void slideOut(Pane pane, double millis) {
        prepareAndRun(pane, false, millis);
    }

    /**
     * Prepares and runs a sliding animation.
     * @param pane the pane to animate
     * @param in true to slide in, false to slide out
     * @param millis the duration in milliseconds
     */
    private static void prepareAndRun(Pane pane, boolean in, double millis) {

        // Wait until after layout pass so size is valid
        Platform.runLater(() -> {
            pane.setManaged(false);          // no layout jumps
            pane.applyCss();
            pane.layout();  // force size calculation

            Bounds b = pane.getBoundsInParent();
            double width = b.getWidth();
            double from  =  in ? -width : 0;
            double to    =  in ? 0       : -width;

            TranslateTransition tt = new TranslateTransition(
                    Duration.millis(millis), pane);

            tt.setFromX(from);
            tt.setToX(to);
            tt.setInterpolator(javafx.animation.Interpolator.EASE_BOTH);
            tt.setOnFinished(e -> {
                if (!in) {
                    pane.setManaged(true);
                }
            });
            tt.playFromStart();
        });
    }

    /**
     * Fades out the current pane.
     * Then it replaces its content with the specified node, then fades it in.
     * @param newContent the new node to display
     * @param pane the container pane to apply the transition to
     */
    public void switchWorkspace(Node newContent, AnchorPane pane) {
        FadeTransition ft = new FadeTransition(Duration.millis(200), pane);
        ft.setFromValue(1);
        ft.setToValue(0);
        ft.setOnFinished(e -> {
            pane.getChildren().setAll(newContent);
            FadeTransition fadeIn = new FadeTransition(Duration.millis(200), newContent);
            fadeIn.setFromValue(0);
            fadeIn.setToValue(1);
            fadeIn.play();
        });
        ft.play();
    }

    /**
     * Toggles collapse or expand animation for a card component.
     * @param card the BorderPane representing the card
     */
    public static void toggleCollapse(BorderPane card) {
        Pane center = (Pane) card.lookup("#choreContent");
        Pane footer = (Pane) card.lookup("#choreFooter"); // Your center content

        if (center == null || footer == null) {
            return;
        }

        boolean isCollapsed = center.getUserData() != null && (boolean) center.getUserData();

        if (isCollapsed) {
            animateExpand(card, 210, center, footer);
        } else {
            animateCollapse(card, center, footer);
        }

        center.setUserData(!isCollapsed);
    }

    /**
     * Expands the given panes and resizes the card accordingly.
     * @param card the card to expand
     * @param height the height to expand to
     * @param collapsible the panes to show
     */
    public static void animateExpand(BorderPane card,  double height, Pane... collapsible) {

        for (Pane pane : collapsible) {
            pane.setVisible(true);
            pane.setManaged(true);
        }

        double expandedHeight = card.lookup("#choreHeader").getBoundsInParent().getHeight()
                + height;

        Timeline timeline = new Timeline();
        KeyValue kv =
                new KeyValue(card.prefHeightProperty(), expandedHeight, Interpolator.EASE_BOTH);
        KeyFrame kf = new KeyFrame(Duration.millis(250), kv);
        timeline.getKeyFrames().add(kf);
        timeline.play();
    }

    /**
     * Collapses the given panes and resizes the card to header height.
     * @param card the card to collapse
     * @param collapsible the panes to hide
     */
    public static void animateCollapse(BorderPane card, Pane... collapsible) {
        double currentHeight = card.getHeight();
        double targetHeight =
                card.lookup("#choreHeader").getBoundsInParent().getHeight(); // Top insert only

        Timeline timeline = new Timeline();
        KeyValue kv = new KeyValue(card.prefHeightProperty(), targetHeight, Interpolator.EASE_BOTH);
        KeyFrame kf = new KeyFrame(Duration.millis(250), kv);
        timeline.getKeyFrames().add(kf);
        timeline.play();

        for (Pane pane : collapsible) {
            pane.setVisible(false);
            pane.setManaged(false);
        }
    }

    /**
     * Private constructor to prevent instantiation.
     */
    private SlideFX() {}
}