package com.gym.services;

import com.gym.dao.WorkoutClassDAO;
import com.gym.models.WorkoutClass;

import java.util.List;

public class WorkoutClassService {
    private final WorkoutClassDAO dao = new WorkoutClassDAO();

    public WorkoutClass create(String type, String description, int trainerId) {
        return dao.create(new WorkoutClass(null, type, description, trainerId));
    }

    public boolean update(int classId, String type, String description, int trainerId) {
        return dao.update(new WorkoutClass(classId, type, description, trainerId));
    }

    public boolean delete(int classId) { return dao.delete(classId); }

    public List<WorkoutClass> listAll() { return dao.listAll(); }

    public List<WorkoutClass> listByTrainer(int trainerId) { return dao.listByTrainer(trainerId); }
}
