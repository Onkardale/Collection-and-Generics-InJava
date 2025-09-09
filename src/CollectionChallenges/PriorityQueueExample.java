package CollectionChallenges;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueExample {
    public static void main(String[] args) {
        PriorityQueue<Student> queue = new PriorityQueue<>(new Comparator<Student>() {
            @Override
            public int compare(Student student, Student t1) {
                return student.getGrade() - t1.getGrade();
            }
        });

        queue.offer(new Student("Prashant", 'c'));
        queue.offer(new Student("Ram", 'A'));
        queue.offer(new Student("Shyam", 'c'));
        queue.offer(new Student("Mohan", 'B'));
        queue.offer(new Student("Karn", 'B'));

        System.out.printf("Queue is %s%n", queue);
        System.out.printf("Got %s",queue.poll());  // %s value return kart
      //  System.out.println("Add %s",queue.add("changu",'A'));
    }

    private static class Student {
        private final String name;
        private final char grade;

        public char getGrade() {
            return grade;
        }

        public String getName() {
            return name;
        }

        public Student(String name, char grade) {
            this.name = name;
            this.grade = grade;
        }

        @Override
        public String toString() {
            return "Student{" +
                    "name='" + name + '\'' +
                    ", grade=" + grade +
                    '}';
        }
    }
}

