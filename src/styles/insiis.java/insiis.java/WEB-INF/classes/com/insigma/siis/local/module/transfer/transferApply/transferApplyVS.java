/*    */ package WEB.com.insigma.siis.local.module.transfer.transferApply;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.transfer.bs.transferApplyBS;
/*    */ import com.insigma.siis.local.business.transfer.util.JieBaoWen;
/*    */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*    */ import com.insigma.siis.local.module.transfer.transferApply.IC87DTO;
/*    */ import com.insigma.siis.local.module.transfer.transferApply.transferApplyForm;
/*    */ import java.util.List;
/*    */ 
/*    */ public class transferApplyVS extends VSSupport {
/*    */   public List<IC87DTO> selectIC87(String str1) throws Exception {
/* 15 */     String[] str2 = str1.split(";;");
/* 16 */     String str3 = str2[0];
/* 17 */     String baowen = "selectFile2;,110;#" + str3 + "2;#";
/* 18 */     if (str2.length > 1)
/* 19 */     { String str = str2[1];
/* 20 */       if (str != null && !str.equals(""))
/*    */       {
/* 22 */         str = str.substring(0, str.length() - 1); } 
/* 23 */       if (str == null || str.equals(""))
/* 24 */       { baowen = String.valueOf(baowen) + " "; }
/* 25 */       else { baowen = String.valueOf(baowen) + str; }  }
/* 26 */     else { baowen = String.valueOf(baowen) + " "; }
/* 27 */      return jiaoyi(baowen);
/*    */   }
/*    */   public List<IC87DTO> jiaoyi(String baowen) throws Exception {
/* 30 */     TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/* 31 */     String str = ttod.jiaoyi(300, baowen);
/* 32 */     JieBaoWen<IC87DTO, Object> jbw = new JieBaoWen();
/* 33 */     List<IC87DTO> li = jbw.JieTwo(str, IC87DTO.class);
/* 34 */     return li;
/*    */   }
/*    */   
/*    */   public String save(transferApplyForm form) throws AppException {
/* 38 */     Long aaz002 = BusinessLogBS.initializeBusLog("A78798", "1");
/* 39 */     form.setAaz002(aaz002);
/* 40 */     AuditManager.addAudit(aaz002);
/* 41 */     return (new transferApplyBS()).save(form);
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 45 */     (new transferApplyBS()).audit(aaz002);
/* 46 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\transferApply\transferApplyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
