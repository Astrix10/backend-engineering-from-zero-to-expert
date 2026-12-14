# Example — Book Copy State

    [*] --> AVAILABLE
    AVAILABLE --> BORROWED: borrow succeeds
    BORROWED --> AVAILABLE: return accepted
    AVAILABLE --> UNDER_MAINTENANCE: maintenance starts
    UNDER_MAINTENANCE --> AVAILABLE: maintenance completes
    BORROWED --> LOST: reported lost
    UNDER_MAINTENANCE --> LOST: reported lost
    LOST --> [*]

Review every transition with the business rules. If a lost copy can be recovered, add an explicit transition rather than reusing an unrelated operation.
