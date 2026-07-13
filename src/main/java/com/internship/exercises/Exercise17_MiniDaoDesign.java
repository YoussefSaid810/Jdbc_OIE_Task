package com.internship.exercises;

import com.internship.dao.InternDao;
import com.internship.dao.ProjectDao;
import com.internship.dao.SubmissionDao;
import com.internship.model.Intern;
import com.internship.model.Project;

import java.time.LocalDate;

public class Exercise17_MiniDaoDesign {

    public static void main(String[] args) {
        InternDao internDao = new InternDao();
        ProjectDao projectDao = new ProjectDao();
        SubmissionDao submissionDao = new SubmissionDao();

        System.out.println("=== All Interns ===");
        for (Intern i : internDao.findAll()) {
            System.out.println(i);
        }

        System.out.println("\n=== Find Intern by ID ===");
        System.out.println(internDao.findById(1));

        System.out.println("\n=== Insert Intern ===");
        internDao.insert("Omar", "omar@example.com", LocalDate.now(), 1, null);

        System.out.println("\n=== Update Mentor ===");
        internDao.updateMentor(3, 1);

        System.out.println("\n=== All Projects ===");
        for (Project p : projectDao.findAll()) {
            System.out.println(p);
        }

        System.out.println("\n=== Insert Submission ===");
        submissionDao.insert(1, 1, 90);

        System.out.println("\n=== All Submissions ===");
        submissionDao.showAll();
    }
}
