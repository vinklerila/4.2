package exceptions;

import enums.DiscussionStatus;

public class InvalidDiscussionStateException extends RuntimeException {
    private final DiscussionStatus status;
    private final String action;

    public InvalidDiscussionStateException(DiscussionStatus status, String action) {
        this.status = status;
        this.action = action;
    }

    @Override
    public String getMessage() {
        return "Нельзя выполнить действие \"" + action + "\" при статусе обсуждения: " + status;
    }

    public DiscussionStatus getStatus() {
        return status;
    }
}
