/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.commercialinsuranceaccept;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*     */ import com.insigma.siis.local.business.common.entity.Sb_qzsr_card_mobile;
/*     */ import com.insigma.siis.local.business.medicalmgmt.commercialinsurance.bs.ComInsAcceptBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.MedReiRegInfDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReiExpEventBS;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsuranceaccept.BankInfoDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.commercialinsuranceaccept.ComInsAcceptDTO;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ComInsAcceptVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<ComInsAcceptDTO> queryAcceptInfo(ComInsAcceptDTO craDTO) throws AppException {
/*  29 */     return (new ComInsAcceptBS()).queryAcceptInfo(craDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTel(String aae135) throws AppException {
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     Query query = sess.createQuery("from Sb_qzsr_card_mobile where clbz='1' and cert_no=:aae135 ");
/*  39 */     query.setString("aae135", aae135);
/*  40 */     List<Sb_qzsr_card_mobile> lists = query.list();
/*  41 */     if (lists.size() > 0) {
/*  42 */       return ((Sb_qzsr_card_mobile)lists.get(0)).getMobile_no();
/*     */     }
/*  44 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac101yb(Long aac001) throws AppException {
/*  51 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  52 */     return bs.getEac101yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae014yb(Long aac001) throws AppException {
/*  58 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  59 */     return bs.getAae014yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BankInfoDTO getBankInfo(Long aac001, String eaz050) throws AppException {
/*  70 */     ComInsAcceptBS bs = new ComInsAcceptBS();
/*  71 */     return bs.getBankInfo(aac001, eaz050);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedReiRegInfDTO queryQualification(MedReiRegInfDTO mrriDTO) throws AppException {
/*  80 */     return (new ReiExpEventBS()).queryQualification(mrriDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(ComInsAcceptDTO dto) throws Exception {
/*     */     Long aaz002;
/*     */     try {
/*  91 */       aaz002 = BusinessLogBS.initializeBusLog("K10201", "2");
/*  92 */     } catch (Exception e) {
/*  93 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  95 */     dto.setAaz002(aaz002);
/*  96 */     dto.setAaz308(BusinessLogBS.initializeBusEvent(aaz002, "KD13"));
/*  97 */     dto.setAac003(dto.getAac003s());
/*  98 */     dto.setAae135(dto.getAae135s());
/*  99 */     Long ekc001 = (new ComInsAcceptBS()).save(dto);
/* 100 */     ComInsAcceptBS bs = new ComInsAcceptBS();
/* 101 */     bs.saveKc55(dto);
/* 102 */     PrintManager.addBillPrint("JX03010069", "", " EKC001 " + ekc001, true, 1);
/* 103 */     AuditManager.addAudit(aaz002);
/*     */     
/* 105 */     return ekc001;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void repeat(ComInsAcceptDTO comInsAcceptDTO) throws AppException {
/* 115 */     ComInsAcceptBS bs = new ComInsAcceptBS();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void repeatUpdate(ComInsAcceptDTO comInsAcceptDTO) throws AppException {
/* 124 */     ComInsAcceptBS bs = new ComInsAcceptBS();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\commercialinsuranceaccept\ComInsAcceptVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
