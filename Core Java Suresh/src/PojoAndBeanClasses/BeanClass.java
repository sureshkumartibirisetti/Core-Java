package PojoAndBeanClasses;

import java.io.Serializable;
/*
Bean Class:-
     Java Bean Class is an Extended version of a POJO class>
     It is also referred as a serializable PoJo class.
     # Rules:-
          * it implements serializable interface
          * it contains no args constructor
          * It contains all properties are private
          * It contains getters and setter make publiuc to access that properties
Pojo vs Bean in where to uses:-
         pojo :-
              * pojo can use normally in different purpose
              * bean class can use there is two layes in applications
                   1. Application Layer
                   2. Database Layer
                 * Implement serializable can works that interface
                     An Application layer data consists object type data that serialization can convert
                     into object to byte stream then store in database layer
                 * Implement serializable can works that interface
                     An Database layer data consists stream type data that De-serialization can convert
                     into byte stream to object
 */
public class BeanClass implements Serializable {
    private int id;
    private String name;
    private String mobile;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
