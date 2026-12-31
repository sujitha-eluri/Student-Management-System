interface Contactable { getContactDetails(): string; }
class Person {
  constructor(public name: string) {}
  introduce(): string { return `Hello, I am ${this.name}`; }
}
class Student extends Person implements Contactable {
  constructor(name: string, public studentId: number, public department: string, public marks: number, private email: string) { super(name); }
  getContactDetails(): string { return this.email; }
  result(): string { return this.marks >= 40 ? 'Pass' : 'Fail'; }
}
const students: Student[] = [
  new Student('Aarav Sharma', 1, 'CSE', 86, 'aarav@example.com'),
  new Student('Meera Reddy', 2, 'IT', 91, 'meera@example.com')
];
for (const student of students) {
  console.log(student.introduce(), student.studentId, student.department, student.marks, student.result(), student.getContactDetails());
}
