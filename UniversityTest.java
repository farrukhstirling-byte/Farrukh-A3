import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

public class UniversityTest {
    private University uniInstance = new University();

    @BeforeEach
    public void setupData() {
        uniInstance.clear();

        Professor[] professorArray = new Professor[]{
                new Professor("Alek Sib", 159, "aleksib@stir.ac.uk", "CSM", 1.0),
                new Professor("Jill Lai", 369, "jl@stir.ac.uk", "CSM", 0.5),
                new Professor("Kevin Jack", 789, "kj@stir.ac.uk", "CSM", 1.0),
                new Professor("Guy F", 654, "gf@stir.ac.uk", "BES/CSM", 0.75),
                new Professor("Loius V", 643, "lv@stir.ac.uk", "CSM", 0.25),
                new Professor("Lett A", 580, "la@stir.ac.uk", "CSM", 0.5),
                new Professor("Stephanie A", 999, "sa@stir.ac.uk", "BES/CSM", 1.0)
        };

        Student[] studentArray = new Student[]{
                new Student("John J", 147, "jj@stir.ac.uk"),
                new Student("Kate K", 565, "kk@stir.ac.uk"),
                new Student("Loius L", 6542, "ll@stir.ac.uk"),
                new Student("Zhang Z", 805, "zz@stir.ac.uk"),
                new Student("Xing L", 100, "xl@stir.ac.uk"),
                new Student("Alma A", 753, "aa@stir.ac.uk"),
                new Student("Borba B", 888, "bb@stir.ac.uk"),
                new Student("Zeus L", 1, "zl@stir.ac.uk"),
                new Student("Laura Q", 75, "lq@stir.ac.uk"),
                new Student("Pierre A", 130, "pa@stir.ac.uk"),
                new Student("Jess Z", 10, "jz@stir.ac.uk"),
                new Student("Hugh J", 101, "hj@stir.ac.uk"),
                new Student("Paul P", 654, "pp@stir.ac.uk")
        };

        Module moduleAlg1 = new Module(147, "Algorithms 1");
        Module moduleAlg2 = new Module(199, "Algorithms 2");
        moduleAlg2.addPrerequisites(moduleAlg1);
        Module moduleAlg3 = new Module(201, "Algorithms 3");
        moduleAlg3.addPrerequisites(moduleAlg1);
        Module moduleDS = new Module(250, "Data Structure");
        moduleDS.addPrerequisites(moduleAlg1);
        moduleDS.addPrerequisites(moduleAlg2);
        moduleDS.addPrerequisites(moduleAlg3);

        Module moduleIntroDS = new Module(101, "Intro to Data Science", new ArrayList<>(Arrays.asList(moduleAlg1)));
        Module moduleML = new Module(301, "Machine Learning");
        Module moduleDL = new Module(401, "Deep Learning");

        moduleDS.addPrerequisites(moduleDL);
        moduleIntroDS.addPrerequisites(moduleAlg1);
        moduleIntroDS.addPrerequisites(moduleDS);
        moduleML.addPrerequisites(moduleAlg2);
        moduleML.addPrerequisites(moduleAlg3);
        moduleML.addPrerequisites(moduleIntroDS);
        moduleDL.addPrerequisites(moduleAlg1);
        moduleDL.addPrerequisites(moduleML);

        Module moduleNLP = new Module(450, "Natural Language Processing");
        moduleNLP.addPrerequisites(moduleML);
        moduleNLP.addPrerequisites(moduleDL);
        moduleNLP.addPrerequisites(moduleIntroDS);

        Module moduleCN = new Module(475, "Computer Networks", new ArrayList<>(Arrays.asList(moduleAlg1)));
        Module moduleGraphics = new Module(501, "Computer Graphics", new ArrayList<>(Arrays.asList(moduleAlg2)));

        Cohort cohortDL = new Cohort(moduleDL, new BinaryTree(new Student[]{studentArray[0], studentArray[1], studentArray[2], studentArray[5]}), professorArray[0]);
        uniInstance.addClass(cohortDL);

        Cohort cohortML = new Cohort(moduleML, new BinaryTree(new Student[]{studentArray[3], studentArray[4], studentArray[6]}), professorArray[1]);
        uniInstance.addClass(cohortML);

        Cohort cohortAlg3 = new Cohort(moduleAlg3, new BinaryTree(new Student[]{studentArray[6], studentArray[10], studentArray[11], studentArray[10]}), professorArray[2]);
        uniInstance.addClass(cohortAlg3);

        Cohort cohortIntroDS = new Cohort(moduleIntroDS, new BinaryTree(new Student[]{studentArray[5], studentArray[4], studentArray[0], studentArray[11], studentArray[10]}), professorArray[3]);
        uniInstance.addClass(cohortIntroDS);

        Cohort cohortDS = new Cohort(moduleDS, new BinaryTree(new Student[]{studentArray[0], studentArray[1], studentArray[6], studentArray[7], studentArray[8]}), professorArray[4]);
        uniInstance.addClass(cohortDS);

        Cohort cohortAlg2 = new Cohort(moduleAlg2, new BinaryTree(new Student[]{studentArray[2], studentArray[5], studentArray[6], studentArray[9]}), professorArray[5]);
        uniInstance.addClass(cohortAlg2);

        Cohort cohortAlg1 = new Cohort(moduleAlg1, new BinaryTree(new Student[]{studentArray[7], studentArray[8], studentArray[9], studentArray[10], studentArray[11]}), professorArray[6]);
        uniInstance.addClass(cohortAlg1);
    }

    @Test
    public void checkModuleEnrolment() {
        setupData();
        assertEquals(4, uniInstance.getCohort().get(0).getBtree().size(), "Cohort 0 should have 4 students");
        assertEquals(4, uniInstance.getCohort().get(2).getBtree().size(), "Cohort 2 should have 4 students");
        assertEquals(5, uniInstance.getCohort().get(6).getBtree().size(), "Cohort 6 should have 5 students");
    }
}
