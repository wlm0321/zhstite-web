/*    */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.returnpremium;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.ReturnPremiumBS;
/*    */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.ReturnPremiumBackDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*    */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*    */ import com.insigma.siis.local.module.cooperativemedicalcare.returnpremium.ReturnPremiumDTO;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReturnPremiumVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ReturnPremiumBackDTO> getAcn2AndAc43ByAcc001(Long aac001) throws AppException {
/* 27 */     return (new ReturnPremiumBS()).getAcn2AndAc43ByAcc001(aac001);
/*    */   }
/*    */   public String getDY(Long aac001) {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     List<Kc51> kc51 = sess.createQuery("from Kc51 where aae100='1' and aae140='25' and aac001=" + aac001 + " and aae030>" + 
/* 32 */         DateFactory.DateTranLong8(new Date()) + " and aae030<aae031").list();
/* 33 */     if (kc51.size() > 0) {
/* 34 */       return (String)((Kc51)kc51.get(0)).getAae030();
/*    */     }
/* 36 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public Long save(ReturnPremiumDTO dto) throws AppException {
/* 41 */     Long aaz002 = null;
/*    */     try {
/* 43 */       aaz002 = BusinessLogBS.initializeBusLog("N20007", "1");
/* 44 */     } catch (Exception e) {
/* 45 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/*    */     
/* 48 */     Long aaz308 = null;
/*    */     try {
/* 50 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC13");
/* 51 */     } catch (Exception e) {
/* 52 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 54 */     dto.setAaz308(aaz308);
/*    */     
/* 56 */     ReturnPremiumBS bs = new ReturnPremiumBS();
/*    */     
/* 58 */     bs.save(dto);
/* 59 */     AuditManager.addAudit(aaz002);
/*    */     
/* 61 */     PrintManager.addBillPrint("JX11071914", "", "aaz002 " + aaz002, true, 1);
/* 62 */     PrintManager.addBillPrint("JX11071916", "", "aaz002 " + aaz002, true, 2);
/* 63 */     PrintManager.addBillPrint("JX11071917", "", "aaz002 " + aaz002, true, 3);
/* 64 */     PrintManager.addBillPrint("JX11071918", "", "aaz002 " + aaz002, true, 4);
/* 65 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 74 */     ReturnPremiumBS bs = new ReturnPremiumBS();
/* 75 */     bs.audit(aaz002);
/* 76 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public BankAccountDTO getBankAcc(String aae135) {
/* 87 */     return BankAccountPublic.getReciAcc(aae135);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\returnpremium\ReturnPremiumVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
