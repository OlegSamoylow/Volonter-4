package com.volunteer;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface VolunteerShiftRepository extends MongoRepository<VolunteerShift, String> {
}
