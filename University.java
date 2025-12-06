import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class University {
    private ArrayList<Cohort> cohortList;
    private Graph prereqGraph;

    public University() {
        cohortList = new ArrayList<>();
        prereqGraph = new Graph();
    }

    public void clear() {
        for (Cohort cohort : cohortList) {
            cohort.getBtree().clear();
        }
        cohortList.clear();
        prereqGraph = new Graph();
    }

    public void addClass(Cohort cohort) {
        cohortList.add(cohort);
        if (!cohort.getModule().getPrerequisites().isEmpty()) {
            for (Module prereq : cohort.getModule().getPrerequisites()) {
                prereqGraph.insertEdge(cohort.getModule(), prereq);
            }
        } else {
            prereqGraph.insertNode(cohort.getModule());
        }
    }

    public ArrayList<Cohort> getCohort() {
        return cohortList;
    }

    public Graph getGraph() {
        return prereqGraph;
    }

    public void describeModuleList() {
        for (Cohort cohort : cohortList) {
            System.out.println(cohort.toString());
            cohort.describeStudentTree();
        }
    }

    public String walkTree(int cohortIndex, String traversalType) {
        return cohortList.get(cohortIndex).walkTree(traversalType);
    }

    public Student find(int cohortIndex, String studentName) {
        return cohortList.get(cohortIndex).find(studentName);
    }

    public boolean checkForCycles() {
        Map<Module, Boolean> visitedModules = new HashMap<>();
        Map<Module, Boolean> activeModules = new HashMap<>();
        for (Module module : prereqGraph.getVertices()) {
            if (checkForCycles(prereqGraph, module, visitedModules, activeModules)) {
                return true;
            }
        }
        return false;
    }

    protected boolean checkForCycles(Graph graph, Module currentModule,
                                     Map<Module, Boolean> visitedModules,
                                     Map<Module, Boolean> activeModules) {
        Boolean isActive = activeModules.get(currentModule);
        if (isActive != null && isActive) {
            return true;
        }
        Boolean isVisited = visitedModules.get(currentModule);
        if (isVisited != null && isVisited) {
            return false;
        }

        activeModules.put(currentModule, true);

        for (Module prereq : currentModule.getPrerequisites()) {
            if (checkForCycles(graph, prereq, visitedModules, activeModules)) {
                return true;
            }
        }

        activeModules.put(currentModule, false);
        visitedModules.put(currentModule, true);
        return false;
    }

    public Module searchForModule(String moduleName) {
        ArrayList<Cohort> sortedCohorts = this.sortMethod(true, "name");
        return searchForModule(sortedCohorts, moduleName);
    }

    protected Module searchForModule(ArrayList<Cohort> sortedCohorts, String moduleName) {
        int low = 0;
        int high = sortedCohorts.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            String midName = sortedCohorts.get(mid).getModule().getName();
            int cmp = midName.compareTo(moduleName);

            if (cmp == 0) {
                return sortedCohorts.get(mid).getModule();
            } else if (cmp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }

    public ArrayList<Cohort> sortMethod(boolean ascending, String attribute) {
        ArrayList<Cohort> sortedCopy = new ArrayList<>(cohortList);
        return sortMethod(sortedCopy, 3, ascending, attribute);
    }

    protected ArrayList<Cohort> sortMethod(ArrayList<Cohort> list, int blockSize,
                                           boolean ascending, String attribute) {
        int n = list.size();

        for (int i = 1; i < n; i++) {
            Cohort keyCohort = list.get(i);
            int j = i - 1;

            while (j >= 0) {
                Cohort currentCohort = list.get(j);
                int comparison;

                if (attribute.equalsIgnoreCase("name")) {
                    comparison = currentCohort.getModule().getName()
                            .compareTo(keyCohort.getModule().getName());
                } else {
                    comparison = currentCohort.getModule().getCode()
                            - keyCohort.getModule().getCode();
                }

                boolean outOfOrder = ascending ? (comparison > 0) : (comparison < 0);

                if (outOfOrder) {
                    list.set(j + 1, list.get(j));
                    j--;
                } else {
                    break;
                }
            }
            list.set(j + 1, keyCohort);
        }
        return list;
    }
}
