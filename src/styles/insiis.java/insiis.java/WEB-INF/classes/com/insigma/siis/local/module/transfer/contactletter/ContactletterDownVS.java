/*     */ package WEB.com.insigma.siis.local.module.transfer.contactletter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.transfer.bs.ContactLetterDownBS;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.business.transfer.util.JieBaoWen;
/*     */ import com.insigma.siis.local.business.transfer.util.TaskTimeoutDemo;
/*     */ import com.insigma.siis.local.module.transfer.contactletter.ContactletterDownForm;
/*     */ import com.insigma.siis.local.module.transfer.contactletter.IC89DTO;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ContactletterDownVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<IC89DTO> selectIC89(String str1) throws Exception {
/*  25 */     String[] str2 = str1.split(";;");
/*  26 */     String str3 = str2[0];
/*  27 */     String baowen = "selectFile;,110;#" + str3 + "2;#";
/*  28 */     if (str2.length > 1)
/*  29 */     { String str = str2[1];
/*  30 */       if (str != null && !str.equals(""))
/*     */       {
/*  32 */         str = str.substring(0, str.length() - 1); } 
/*  33 */       if (str == null || str.equals(""))
/*  34 */       { baowen = String.valueOf(baowen) + " "; }
/*  35 */       else { baowen = String.valueOf(baowen) + str; }  }
/*  36 */     else { baowen = String.valueOf(baowen) + " "; }
/*  37 */      return jiaoyi(baowen);
/*     */   }
/*     */   public List<IC89DTO> jiaoyi(String baowen) throws Exception {
/*  40 */     TaskTimeoutDemo ttod = new TaskTimeoutDemo();
/*  41 */     String str = ttod.jiaoyi(300, baowen);
/*  42 */     JieBaoWen<IC89DTO, Object> jbw = new JieBaoWen();
/*  43 */     List<IC89DTO> li = jbw.JieOne(str, IC89DTO.class);
/*  44 */     return li;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String save(ContactletterDownForm form) throws AppException {
/*  93 */     Long aaz002 = BusinessLogBS.initializeBusLog("A78797", "1");
/*  94 */     form.setAaz002(aaz002);
/*  95 */     AuditManager.addAudit(aaz002);
/*  96 */     return (new ContactLetterDownBS()).save(form);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 101 */     (new ContactLetterDownBS()).audit(aaz002);
/* 102 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */   
/*     */   public String revoke(String str) throws AppException {
/* 106 */     return DateFactory.revoke(str);
/*     */   }
/*     */   public String refuse(String str) throws AppException {
/* 109 */     return DateFactory.refuse(str);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\contactletter\ContactletterDownVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
