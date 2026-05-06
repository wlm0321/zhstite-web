/*    */ package WEB.com.insigma.siis.local.module.landtransmgmt.landtransorginfoalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransOrgInfoAlterBS;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransOrgInfoDTO;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LandtransOrgInfoAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<KeyAndValueDTO<Long, String>> getOrg(String eab009) throws AppException {
/* 22 */     List<KeyAndValueDTO<Long, String>> list = (new LandtransOrgInfoAlterBS()).getOrg(eab009);
/* 23 */     if (list.size() <= 0) {
/* 24 */       return null;
/*    */     }
/* 26 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public LandtransOrgInfoDTO getOrgBasic(Long aaz001) throws AppException {
/* 36 */     return (new LandtransOrgInfoAlterBS()).getOrgBasic(aaz001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(LandtransOrgInfoDTO orgInfoDto) throws AppException {
/* 44 */     Long aaz002 = null;
/*    */     try {
/* 46 */       aaz002 = BusinessLogBS.initializeBusLog("A10003", "1");
/* 47 */     } catch (Exception e) {
/* 48 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 50 */     orgInfoDto.setAaz002(aaz002);
/* 51 */     LandtransOrgInfoAlterBS bs = new LandtransOrgInfoAlterBS();
/* 52 */     bs.setOrgDto(orgInfoDto);
/* 53 */     bs.save();
/* 54 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 63 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landtransmgmt\landtransorginfoalter\LandtransOrgInfoAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
