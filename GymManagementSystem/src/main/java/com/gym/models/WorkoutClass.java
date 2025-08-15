package com.gym.models;

public class WorkoutClass {
    private Integer classId;
    private String type;
    private String description;
    private Integer trainerId;

    public WorkoutClass() {}

    public WorkoutClass(Integer classId, String type, String description, Integer trainerId) {
        this.classId = classId;
        this.type = type;
        this.description = description;
        this.trainerId = trainerId;
    }

    public Integer getClassId() { return classId; }
    public void setClassId(Integer classId) { this.classId = classId; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Integer getTrainerId() { return trainerId; }
    public void setTrainerId(Integer trainerId) { this.trainerId = trainerId; }

    @Override
    public String toString() {
        return "WorkoutClass{id=" + classId + ", type='" + type + "', trainerId=" + trainerId + "}";
    }
}
