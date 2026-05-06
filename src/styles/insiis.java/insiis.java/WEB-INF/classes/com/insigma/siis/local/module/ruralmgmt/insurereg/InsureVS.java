/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.insurereg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.InsureBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn0;
/*    */ import com.insigma.siis.local.module.ruralmgmt.insurereg.InsureDTO;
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
/*    */ public class InsureVS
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
/*    */   public Long save(InsureDTO vsdto) throws AppException {
/* 64 */     Long aaz002 = null;
/* 65 */     if (vsdto.getAaz002() == null) {
/* 66 */       BusinessLogDTO logDto = new BusinessLogDTO();
/* 67 */       logDto.setAaa121("A54976");
/*    */       try {
/* 69 */         aaz002 = BusinessLogBS.initializeBusLog("A54976", "1");
/* 70 */       } catch (Exception e) {
/* 71 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */       } 
/* 73 */       vsdto.setAaz002(aaz002);
/*    */     } 
/* 75 */     aaz002 = vsdto.getAaz002();
/*    */     
/* 77 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC20");
/*    */     
/* 79 */     vsdto.setAaz308(aaz308);
/* 80 */     InsureBS bs = new InsureBS();
/* 81 */     bs.setSavedto(vsdto);
/* 82 */     bs.save();
/* 83 */     Acn0 acn0 = new Acn0();
/* 84 */     acn0.setAac001(vsdto.getAac001());
/* 85 */     acn0.setAae058(Double.valueOf(0.0D));
/* 86 */     acn0.setEae046(new Date());
/* 87 */     acn0.setErz001(vsdto.getErz001());
/* 88 */     acn0.setErz002(vsdto.getErz002());
/* 89 */     acn0.setErz003(vsdto.getErz003());
/* 90 */     HBUtil.getHBSession().saveOrUpdate(acn0);
/* 91 */     AuditManager.addAudit(aaz002);
/* 92 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\insurereg\InsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
