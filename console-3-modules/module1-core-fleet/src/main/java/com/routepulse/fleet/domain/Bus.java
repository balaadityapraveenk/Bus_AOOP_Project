package com.routepulse.fleet.domain;

import com.routepulse.shared.annotations.BoundedContext;
import com.routepulse.shared.annotations.ContractInvariant;
import com.routepulse.shared.annotations.ThreadSafety;
import com.routepulse.shared.ids.BusId;
import com.routepulse.shared.ids.SeatId;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Physical bus entity owning an immutable layout of uniquely identified seats.
 * Uses a static Builder (M3: Builder for rules, not just parameters) so seat layouts validate
 * uniqueness and capacity before a {@code Bus} ever comes into existence.
 */
@BoundedContext("fleet")
@ContractInvariant({
    "A bus always contains at least 4 seats.",
    "Every seat id within a bus is unique."
})
@ThreadSafety(ThreadSafety.State.IMMUTABLE)
public final class Bus {
    private final BusId id;
    private final String operatorName;
    private final String registrationNumber;
    private final String modelName;
    private final boolean ac;
    private final List<Seat> seats;

    private Bus(Builder builder) {
        this.id = Objects.requireNonNull(builder.id, "BusId must not be null");
        this.operatorName = requireNonBlank(builder.operatorName, "operatorName");
        this.registrationNumber = requireNonBlank(builder.registrationNumber, "registrationNumber");
        this.modelName = requireNonBlank(builder.modelName, "modelName");
        this.ac = builder.ac;

        List<Seat> copy = new ArrayList<>(builder.seats);
        if (copy.size() < 4) {
            throw new IllegalArgumentException("Bus must have at least 4 seats, got " + copy.size());
        }
        Set<SeatId> seen = new HashSet<>();
        for (Seat seat : copy) {
            Objects.requireNonNull(seat, "seat must not be null");
            if (!seen.add(seat.id())) {
                throw new IllegalArgumentException("Duplicate SeatId in bus layout: " + seat.id());
            }
        }
        this.seats = Collections.unmodifiableList(copy);
    }

    private static String requireNonBlank(String value, String field) {
        Objects.requireNonNull(value, field + " must not be null");
        String trimmed = value.trim();
        if (trimmed.isEmpty()) throw new IllegalArgumentException(field + " must not be blank");
        return trimmed;
    }

    public BusId id() { return id; }
    public String operatorName() { return operatorName; }
    public String registrationNumber() { return registrationNumber; }
    public String modelName() { return modelName; }
    public boolean isAc() { return ac; }
    public List<Seat> seats() { return seats; }
    public int capacity() { return seats.size(); }

    public static Builder builder(BusId id) {
        return new Builder(id);
    }

    /** Convenience layout factory for a mixed AC sleeper/seater coach. */
    public static Bus standardSleeperSeater(BusId id, String operator, String reg, String model, boolean ac) {
        Builder b = builder(id)
                .operator(operator)
                .registration(reg)
                .model(model)
                .ac(ac);
        // Lower deck: 6 rows x 3 seats (A window, B aisle, C window)
        for (int row = 1; row <= 6; row++) {
            SeatClass cls = row <= 3 ? new SeatClass.SemiSleeper() : new SeatClass.Seater();
            b.addSeat(new Seat(new SeatId("L" + row + "A"), cls, true, true));
            b.addSeat(new Seat(new SeatId("L" + row + "B"), cls, false, true));
            b.addSeat(new Seat(new SeatId("L" + row + "C"), cls, true, true));
        }
        // Upper deck: 4 rows x 3 sleeper berths
        for (int row = 1; row <= 4; row++) {
            b.addSeat(new Seat(new SeatId("U" + row + "A"), new SeatClass.Sleeper(), true, false));
            b.addSeat(new Seat(new SeatId("U" + row + "B"), new SeatClass.Sleeper(), false, false));
            b.addSeat(new Seat(new SeatId("U" + row + "C"), new SeatClass.Sleeper(), true, false));
        }
        return b.build();
    }

    public static final class Builder {
        private final BusId id;
        private String operatorName;
        private String registrationNumber;
        private String modelName;
        private boolean ac = true;
        private final List<Seat> seats = new ArrayList<>();

        private Builder(BusId id) {
            this.id = Objects.requireNonNull(id, "BusId must not be null");
        }

        public Builder operator(String operatorName) { this.operatorName = operatorName; return this; }
        public Builder registration(String reg) { this.registrationNumber = reg; return this; }
        public Builder model(String model) { this.modelName = model; return this; }
        public Builder ac(boolean ac) { this.ac = ac; return this; }
        public Builder addSeat(Seat seat) { this.seats.add(seat); return this; }
        public Bus build() { return new Bus(this); }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Bus other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
