package ch.epfl.cs107.icmon.gamelogic.events;

import ch.epfl.cs107.icmon.actor.ICMonPlayer;
import ch.epfl.cs107.icmon.handler.ICMonInteractionVisitor;
import ch.epfl.cs107.play.engine.PauseMenu;
import ch.epfl.cs107.play.engine.Updatable;

import ch.epfl.cs107.icmon.gamelogic.actions.Action;

import java.util.ArrayList;
import java.util.List;

public abstract class ICMonEvent implements Updatable, ICMonInteractionVisitor {
    public boolean started;
    public boolean completed;
    protected boolean suspended;

    protected ICMonPlayer icMonPlayer;

    private final List<Action> startActions = new ArrayList<>();
    private final List<Action> completeActions = new ArrayList<>();
    private final List<Action> suspendActions = new ArrayList<>();
    private final List<Action> resumeActions = new ArrayList<>();
    public void start() {
        if (!started) {
            started = true;
            for (Action action : startActions) {
                action.perform();
            }
        }
    }

    public void complete() {
        if (started && !completed && !suspended) {
            completed = true;
            for (Action action : completeActions) {
                action.perform();
            }
        }
    }
    public PauseMenu getPauseMenu() {
        return null;
    }

    public void suspend() {
        if (started && !completed && !suspended) {
            suspended = true;
            for (Action action : suspendActions) {
                action.perform();
            }
        }
    }


    public void resume() {
        if (started && !completed && suspended) {
            suspended = false;
            for (Action action : resumeActions) {
                action.perform();
            }
        }
    }

    /**
     * Constructor for ICMonEvent
     * @param icMonplayer main player that takes part in all events
     */
    public ICMonEvent(ICMonPlayer icMonplayer) {
        this.started = false;
        this.completed = false;
        this.suspended = false;
        this.icMonPlayer = icMonplayer;
    }

    public void onStart(Action action) {
        startActions.add(action);
    }

    public void onComplete(Action action) {
        completeActions.add(action);
    }

    public void onSuspend(Action action) {
        suspendActions.add(action);
    }

    public void onResume(Action action) {
        resumeActions.add(action);
    }

    @Override
    public abstract void update(float deltaTime);
}
