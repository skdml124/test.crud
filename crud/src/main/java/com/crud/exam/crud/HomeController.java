package com.crud.exam.crud;

import ch.qos.logback.core.net.SyslogOutputStream;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.management.modelmbean.ModelMBeanConstructorInfo;
import java.beans.PropertyVetoException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Controller
public class HomeController {
  int num;
  List<Person> personList;
  public HomeController() {
    num = -1;
    personList = new ArrayList<>();
  }
  @GetMapping("/home/main")
  @ResponseBody
  public String showHome() {
    return "어서옵쇼.123";
  }
  @GetMapping("/home/increase")
  @ResponseBody
  public int showIncrease() {
    num++;
    return num;
  }
  @GetMapping("/home/plus")
  @ResponseBody
  public int showPlus(int a,@RequestParam(defaultValue = "0") int b) {
    return a+b;
  }
  @GetMapping("/home/returnBoolean")
  @ResponseBody
  public boolean showBoolean() {
    return true;
  }
  @GetMapping("/home/returnDouble")
  @ResponseBody
  public double showDouble(){
    return Math.PI;
  }
  @GetMapping("/home/returnArray")
  @ResponseBody
  public int[] showreturnArray() {
    int[] arr = new int[]{10, 20 , 30};
    System.out.println(arr);//주소값
    return arr;
  }
  @GetMapping("/home/returList")
  @ResponseBody
  public List<Integer> showreturnList() {
    List<Integer> list = new ArrayList<>(){{
      add(10);
      add(20);
      add(30);
    }};
    return list;
  }
  @GetMapping("/home/returnMap")
  @ResponseBody
  public Map<String, Object> showreturnMap() {
    Map<String, Object> map = new LinkedHashMap<>() {{
      put("id", 1);
      put("subject", "스프링부트는 무엇인가");
      put("content", "스프림부트는 어떻게 사용하나");
      put("articleNo", new ArrayList<>() {{
        add(1);
        add(2);
        add(3);
      }});
    }};
    return map;
  }
  @GetMapping("/home/returnArticle")
  @ResponseBody
  public Article showreturnArticle() {
    Article article = new Article(1,"제목1","내용1", new ArrayList<>(){{
      add(1);
      add(2);
      add(3);
    }});
    return article;
  }
  @GetMapping("/home/returnArticle2")
  @ResponseBody
  public Article2 showreturnArticle2() {
    Article2 article = new Article2(1,"제목1","내용1", new ArrayList<>(){{
      add(1);
      add(2);
      add(3);
    }});
    return article;
  }
  @GetMapping("/home/returnMapList")
  @ResponseBody
  public List<Map<String, Object>> showreturnMapList() {
    Map<String, Object> articleMap1 = new LinkedHashMap<>(){{
      put("id", 1);
      put("subject", "제목1");
      put("content", "내용1");
      put("articleNo", new ArrayList<>() {{
        add(1);
        add(2);
        add(3);
      }});
    }};
    Map<String, Object> articleMap2 = new LinkedHashMap<>(){{
      put("id", 1);
      put("subject", "제목2");
      put("content", "내용2");
      put("articleNo", new ArrayList<>() {{
        add(1);
        add(2);
        add(3);
      }});
    }};
    List<Map<String, Object>> list = new ArrayList<>();
    list.add(articleMap1);
    list.add(articleMap2);
    return list;
  }
  @GetMapping("/home/returnArticleList")
  @ResponseBody
  public List<Article2> showreturnArticleList() {
    Article2 article1 = new Article2(1,"제목1","내용1", new ArrayList<>(){{
      add(1);
      add(2);
      add(3);
    }});
    Article2 article2 = new Article2(2,"제목2","내용2", new ArrayList<>(){{
      add(4);
      add(5);
      add(6);
    }});
    List<Article2> list = new ArrayList<>();
    list.add(article1);
    list.add(article2);
    return list;

  }
  @GetMapping("/home/personTestCase")
  @ResponseBody
  public String personTestCase() {
    personList.add(new Person("홍길동", 11));
    personList.add(new Person("홍길동", 22));
    personList.add(new Person("홍길동", 33));
    return "테스트케이스 추가";
  }
  @GetMapping("/home/addPerson")
  @ResponseBody
  public String addPerson(String name, int age) {
    Person p = new Person(name, age);
    System.out.println(p);
    personList.add(p);
    return "%d번 사람이 추가되었습니다." .formatted(p.getId());
  }
  @GetMapping("/home/showPeople")
  @ResponseBody
  public List<Person> showPeople() {
    return personList;
  }
  @GetMapping("/home/removePerson")
  @ResponseBody
  public String removePerson(int id){
  /*
    Person target = null;
    for(Person p : personList) {
      if(p.getId() == id ) {
        target = p;
        break;
      }
    }
    if (target == null){
      return "%d번 사람은 존재하지 않습니다." .formatted(id);
    }
    personList.remove(target);

      return "%d번 사람이 삭제되었습니다." .formatted(id);

  }
   */
    boolean removed = personList.removeIf(person -> person.getId() == id);

    if(!removed) {
      return "%d번 사람은 존재하지 않습니다." .formatted(id);
    }
    return "%d번 사람이 삭제되었습니다." .formatted(id);
  }
}
class Article {
  private final int id;
  private String subject;
  private String content;
  private List<Integer> articleNo;



  public Article(int id, String subject, String content, List<Integer> articleNo) {
    this.id = id;
    this.subject = subject;
    this.content = content;
    this.articleNo = articleNo;
  }

  public int getId() {
    return id;
  }

  public String getSubject() {
    return subject;
  }

  public String getContent() {
    return content;
  }

  public List<Integer> getArticleNo() {
    return articleNo;
  }

  public void setSubject(String subject) {
    this.subject = subject;
  }

  public void setContent(String content) {
    this.content = content;
  }

  public void setArticleNo(List<Integer> articleNo) {
    this.articleNo = articleNo;
  }

  @Override
  public String toString() {
    return "Article{" +
        "id=" + id +
        ", subject=" + subject +
        ", content=" + content +
        ", articleNo=" + articleNo +
        '}';
  }
}
@Getter
@Setter
@AllArgsConstructor
@ToString
class Article2 {
  private final int id;
  private String subject;
  private String content;
  private List<Integer> articleNo;

}

@AllArgsConstructor
@Getter
@Setter
@ToString
class Person {
  private static int lastId;
  private final int id;
  private String name;
  private int age;

  static {
    lastId = 0;
  }

  public Person(String name, int age) {
    this(++lastId, name, age);
  }
}