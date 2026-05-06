/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.insurereg2;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.InsureBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn0;
/*    */ import com.insigma.siis.local.module.ruralmgmt.insurereg2.InsureDTO2;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InsureVS2
/*    */   extends VSSupport
/*    */ {
/*    */   public Acn0 getErz001(Long aac001) {
/* 41 */     return (new InsureBS()).getErz001(aac001);
/*    */   }
/*    */   public Long searchperson(Long aac001) throws AppException {
/* 44 */     InsureBS bs = new InsureBS();
/* 45 */     bs.searchperson(aac001);
/* 46 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Ab01 sycheckaaz001(Long aaz001) throws AppException {
/* 55 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 56 */     return bs.checkaaz001(aaz001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(InsureDTO2 vsdto) throws AppException {
/* 66 */     Long aaz002 = null;
/*    */     try {
/* 68 */       aaz002 = BusinessLogBS.initializeBusLog("A54975", "1");
/* 69 */     } catch (Exception e) {
/* 70 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 79 */     Acn0 acn0 = new Acn0();
/* 80 */     acn0.setAac001(vsdto.getAac001());
/* 81 */     acn0.setAae058(Double.valueOf(0.0D));
/* 82 */     acn0.setEae046(new Date());
/* 83 */     acn0.setErz001(vsdto.getErz001());
/* 84 */     acn0.setErz002(vsdto.getErz002());
/* 85 */     acn0.setErz003(vsdto.getErz003());
/* 86 */     acn0.setAae013(vsdto.getAae013());
/* 87 */     HBUtil.getHBSession().saveOrUpdate(acn0);
/* 88 */     AuditManager.addAudit(aaz002);
/* 89 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\insurereg2\InsureVS2.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
