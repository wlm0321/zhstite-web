/*    */ package WEB.com.insigma.siis.demo;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.demo.Ac02DTO;
/*    */ import com.insigma.siis.demo.EmployeeDTO;
/*    */ import com.insigma.siis.demo.EmployeeForm;
/*    */ import com.insigma.siis.demo.entity.Employee;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ 
/*    */ public class EmployeeModifyVS extends VSSupport {
/*    */   public EmployeeDTO getEmployeeInfo(String aac001) throws Exception {
/* 18 */     if (aac001 == null) {
/* 19 */       throw new AppException("涓汉缂栫爜涓嶈兘涓虹┖");
/*    */     }
/* 21 */     HBSession hbsess = HBUtil.getHBSession();
/* 22 */     Employee emp = (Employee)hbsess.get(Employee.class, aac001);
/* 23 */     if (emp == null) {
/* 24 */       throw new AppException("涓汉缂栫爜涓嶅瓨鍦?);
/*    */     }
/*    */     
/* 27 */     EmployeeDTO empDTO = new EmployeeDTO();
/* 28 */     empDTO.setAac001(emp.getAac001());
/* 29 */     empDTO.setAac002(emp.getAac002());
/* 30 */     empDTO.setAac003(emp.getAac003());
/* 31 */     empDTO.setAac004(emp.getAac004());
/* 32 */     empDTO.setAac006(emp.getAac006());
/* 33 */     List<Ac02DTO> ac02Set = new ArrayList();
/* 34 */     Ac02DTO ac02DTO = new Ac02DTO();
/* 35 */     ac02DTO.setAae140("01");
/* 36 */     ac02Set.add(ac02DTO);
/* 37 */     ac02DTO = new Ac02DTO();
/* 38 */     ac02DTO.setAae140("04");
/* 39 */     ac02Set.add(ac02DTO);
/* 40 */     empDTO.setAc02Set(ac02Set);
/*    */     
/* 42 */     return empDTO;
/*    */   }
/*    */   
/*    */   public String modify(EmployeeForm empForm) throws Exception {
/* 46 */     HBSession hbsess = HBUtil.getHBSession();
/* 47 */     Date aac006 = DateUtil.parseDate(empForm.getAac006());
/* 48 */     Date sysdate = HBUtil.getSysdate();
/* 49 */     if (aac006.getTime() > sysdate.getTime()) {
/* 50 */       throw new AppException("鍑虹敓鏃ユ湡涓嶈兘鏅氫簬褰撳墠鏃ユ湡");
/*    */     }
/* 52 */     Employee emp = (Employee)hbsess.get(Employee.class, empForm.getAac001());
/* 53 */     emp.setAac002(empForm.getAac002());
/* 54 */     emp.setAac003(empForm.getAac003());
/* 55 */     emp.setAac004(empForm.getAac004());
/* 56 */     emp.setAac006(aac006);
/* 57 */     hbsess.update(emp);
/* 58 */     PrintManager.addBillPrint("1249270000", "", "HDYWLSH 1593528", true, 1);
/* 59 */     return "13343";
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\demo\EmployeeModifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
