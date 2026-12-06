package com.map.demo;

import java.util.List;
import java.util.Map;

public class Main {

    void main(){
        //get data from repository(store)
        CourseRepo courseRepository = new CourseRepo();
        List<Course> cList = courseRepository.getAllCourses();
        List<Instructor> iList =  courseRepository.getAllInstructors();

        CourseDao dao = new CourseDaoImpl();
        Map<Long, List<Course>> map =  dao.prepareMap(iList,cList);

        // Map iteration
        for(Long key : map.keySet()){
            System.out.print(key);
            System.out.print("-->");
            System.out.println(map.get(key));
            System.out.println("-------------------------");
        }
    }
}
