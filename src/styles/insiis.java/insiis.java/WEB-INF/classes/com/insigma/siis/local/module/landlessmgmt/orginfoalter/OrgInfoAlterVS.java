/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.orginfoalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.LandlessOrgQueryBS;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.OrgInfoAlterBS;
/*    */ import com.insigma.siis.local.business.landlessmgmt.bs.OrgInfoDTO;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*    */ 
/*    */ public class OrgInfoAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<KeyAndValueDTO<Long, String>> getOrg(String eab009) throws AppException {
/* 27 */     List<KeyAndValueDTO<Long, String>> list = (new LandlessOrgQueryBS()).getOrg(eab009);
/* 28 */     if (list.size() <= 0) {
/* 29 */       return null;
/*    */     }
/* 31 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public OrgInfoDTO getOrgBasic(Long aaz001) throws AppException {
/* 41 */     return (new LandlessOrgQueryBS()).getOrgBasic(aaz001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(OrgInfoDTO orgInfoDto) throws AppException {
/* 49 */     Long aaz002 = null;
/*    */     try {
/* 51 */       aaz002 = BusinessLogBS.initializeBusLog("A10003", "1");
/* 52 */     } catch (Exception e) {
/* 53 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 55 */     orgInfoDto.setAaz002(aaz002);
/* 56 */     OrgInfoAlterBS bs = new OrgInfoAlterBS();
/* 57 */     bs.setOrgDto(orgInfoDto);
/* 58 */     bs.save();
/* 59 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 68 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\orginfoalter\OrgInfoAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
