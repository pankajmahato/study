package com.shivam151990.lld.train_booking_v1;

import lombok.Getter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Getter
public class TrainSchedule {

    private Train train;
    private List<Station> stationSeq;
    private List<Station> stationRevSeq;
    private LocalDate departure;

    public TrainSchedule(Train train, List<Station> stationSeq, LocalDate departure) {
        this.train = train;
        this.stationSeq = stationSeq;
        this.departure = departure;
        stationRevSeq = new ArrayList<>(stationSeq);
        Collections.reverse(stationRevSeq);
    }

}
