/*    */ package WEB.com.insigma.siis.local.module.task.ginsengprotectregistration;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.entity.ZwD28;
/*    */ import com.insigma.siis.local.module.task.ginsengprotectregistration.GinsengProtectRegistrationBS;
/*    */ import com.insigma.siis.local.module.task.ginsengprotectregistration.GinsengProtectRegistrationForm;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class GinsengProtectRegistrationVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ZwD28> projidQuery(String projid) throws AppException {
/* 22 */     return (new GinsengProtectRegistrationBS()).projidQuery(projid);
/*    */   }
/*    */ 
/*    */   
/*    */   public void staffRegister(ZwD28 zwd28) throws AppException {
/* 27 */     GinsengProtectRegistrationBS gprBS = new GinsengProtectRegistrationBS();
/* 28 */     if ("10".equals(zwd28.getBjjg())) {
/* 29 */       gprBS.staffRegister(zwd28);
/*    */     }
/*    */     
/* 32 */     gprBS.save8008(zwd28);
/*    */   }
/*    */ 
/*    */   
/*    */   public void staffRegisterBatch(GinsengProtectRegistrationForm form) throws AppException {
/* 37 */     GinsengProtectRegistrationBS gprBS = new GinsengProtectRegistrationBS();
/* 38 */     ZwD28 zwd28 = new ZwD28();
/* 39 */     if ("10".equals(form.getBjjg())) {
/* 40 */       gprBS.staffRegisterBatch(form);
/*    */     }
/* 42 */     zwd28.setBjjg(form.getBjjg());
/* 43 */     zwd28.setProjid(form.getProjid());
/* 44 */     gprBS.save8008(zwd28);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<ZwD28> queryNotChina(String projid) throws AppException {
/* 50 */     return (new GinsengProtectRegistrationBS()).queryNotChina(projid);
/*    */   }
/*    */ 
/*    */   
/*    */   public void staffRegisterNotChina(ZwD28 zwd28) throws AppException {
/* 55 */     GinsengProtectRegistrationBS gprBS = new GinsengProtectRegistrationBS();
/* 56 */     if ("10".equals(zwd28.getBjjg())) {
/* 57 */       gprBS.staffRegisterNotChina(zwd28);
/*    */     }
/* 59 */     gprBS.save8008(zwd28);
/*    */   }
/*    */ 
/*    */   
/*    */   public void staffStopProtect(ZwD28 zwd28) throws AppException {
/* 64 */     GinsengProtectRegistrationBS gprBS = new GinsengProtectRegistrationBS();
/* 65 */     if ("10".equals(zwd28.getBjjg())) {
/* 66 */       gprBS.staffStopProtect(zwd28);
/*    */     }
/* 68 */     gprBS.save8008(zwd28);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void staffStopProtectBatch(GinsengProtectRegistrationForm form) throws AppException {
/* 74 */     GinsengProtectRegistrationBS gprBS = new GinsengProtectRegistrationBS();
/* 75 */     if ("10".equals(form.getBjjg())) {
/* 76 */       gprBS.staffStopProtectBatch(form);
/*    */     }
/* 78 */     ZwD28 zwd28 = new ZwD28();
/* 79 */     zwd28.setProjid(form.getProjid());
/* 80 */     zwd28.setBjjg(form.getBjjg());
/*    */     
/* 82 */     gprBS.save8008(zwd28);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<ZwD28> queryFlexible(String type) throws AppException {
/* 88 */     return (new GinsengProtectRegistrationBS()).queryFlexible(type);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\task\ginsengprotectregistration\GinsengProtectRegistrationVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
