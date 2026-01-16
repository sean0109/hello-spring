package hello.hello_spring.controller;

import hello.hello_spring.domain.Member;
import hello.hello_spring.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

// @Controller로
// 컨트롤러를 등록해 놓으면, 스프링 컨테이너가 컨트롤러 객체를 생성해서 관리한다.
@Controller
public class MemberController {

   private final MemberService memberService;

/*
    @Autowired private final MemberService memberService;   // 1. 필드주입 방법
*/
    // 2. setter 인젝션 방법 :
/*
    @Autowired
    public void setMemberService(MemberService memberService) {
        this.memberService = memberService;
    }
*/

    // @Autowired를 사용하여 생성자가 호출 될 때, 스프링컨테이너에 스프링 빈에 등록 되어 있는 memberService를 연결해 준다.
    // 3. 생성자 주입 방법 (실무에서 사용)
    //@Autowired
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
        System.out.println("memberService = " + memberService.getClass());
    }

    @GetMapping("/members/new")
    public String createForm(){
        return "members/createMemberForm";
    }

    @PostMapping("/members/new")
    public String create(MemberForm form) {
        Member member = new Member();
        member.setName(form.getName());

        try{
            memberService.join(member);

            // 중복 회원 존재시 다시 목록으로
        }catch(IllegalStateException e){
            System.out.println("e.getMessage() = " + e.getMessage());
            return "redirect:/members";
        }

        return "redirect:/";   // 회원가입이 끝난 후 home 화면으로
    }

    @GetMapping("/members")
    public String list(Model model) {
        List<Member> members = memberService.findMembers();
        model.addAttribute("members", members);

        return "members/memberList";
    }

    // --------------------------------- 아래는 개인 코드 연습용 --------------

    @GetMapping("/members/check")
    @ResponseBody
    public  List<Member> check() {
        List<Member> checkList = memberService.findMembers();
        try{
            Optional test = checkList.stream().findFirst();
            Member test2 = (Member) test.get();
            System.out.println("test2.getName() = " + test2.getName());

        }catch(NoSuchElementException e){
            System.out.println("데이터가 존재하지 않습니다.");
        }
        System.out.println("dd");

        return checkList;
    }
}
