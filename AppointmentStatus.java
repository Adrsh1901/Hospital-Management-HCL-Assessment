sealed interface AppointmentStatus permits Booked, Cancelled { }

record Booked() implements AppointmentStatus { }

record Cancelled() implements AppointmentStatus { }
