/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.businesshandling;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*    */ import com.insigma.siis.local.business.common.entity.Sb_qzsr_card_mobile;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.BusinessHandlingBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedReiRegInfDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReiExpEventBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.businesshandling.BusinessHandlingDTO;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BusinessHandlingVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long save(BusinessHandlingDTO dto) throws Exception {
/*    */     Long aaz002;
/*    */     try {
/* 30 */       aaz002 = BusinessLogBS.initializeBusLog("K10067", "2");
/* 31 */     } catch (Exception e) {
/* 32 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 34 */     dto.setAaz002(aaz002);
/* 35 */     dto.setAaz308(BusinessLogBS.initializeBusEvent(aaz002, "KC01"));
/* 36 */     dto.setAae030(dto.getAae030().replace("-", ""));
/* 37 */     dto.setAae031(dto.getAae031().replace("-", ""));
/* 38 */     dto.setEae007(dto.getEae007().replace("-", ""));
/* 39 */     dto.setEae008(dto.getEae008().replace("-", ""));
/* 40 */     dto.setEae009(dto.getAaz308_bx19002());
/* 41 */     Long ekc001 = (new BusinessHandlingBS()).save(dto);
/* 42 */     System.out.println(ekc001);
/* 43 */     BusinessHandlingBS bs = new BusinessHandlingBS();
/* 44 */     bs.saveKc55(dto);
/*    */     
/* 46 */     AuditManager.addAudit(aaz002);
/*    */     
/* 48 */     if (dto.getEkc001().longValue() == 0L) {
/* 49 */       PrintManager.addBillPrint("JX03010045", "", "ekc001 " + ekc001, true, 1);
/* 50 */       PrintManager.addBillPrint("JX03010046", "", "ekc001 " + ekc001, true, 2);
/*    */     } 
/* 52 */     return ekc001;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public String getTel(String aae135) throws AppException {
/* 63 */     HBSession sess = HBUtil.getHBSession();
/* 64 */     Query query = sess.createQuery("from Sb_qzsr_card_mobile where clbz='1' and cert_no=:aae135 ");
/* 65 */     query.setString("aae135", aae135);
/* 66 */     List<Sb_qzsr_card_mobile> lists = query.list();
/* 67 */     if (lists.size() > 0) {
/* 68 */       return ((Sb_qzsr_card_mobile)lists.get(0)).getMobile_no();
/*    */     }
/* 70 */     return "";
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getEac101yb(Long aac001) throws AppException {
/* 77 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 78 */     return bs.getEac101yb(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getAae014yb(Long aac001) throws AppException {
/* 84 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 85 */     return bs.getAae014yb(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public MedReiRegInfDTO queryQualification(MedReiRegInfDTO mrriDTO) throws AppException {
/* 95 */     return (new ReiExpEventBS()).queryQualification3(mrriDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\businesshandling\BusinessHandlingVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
