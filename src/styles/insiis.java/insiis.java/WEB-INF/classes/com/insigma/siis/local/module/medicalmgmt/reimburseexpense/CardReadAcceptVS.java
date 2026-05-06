/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburseexpense;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.common.bs.MedicalSearchBS;
/*     */ import com.insigma.siis.local.business.common.entity.Sb_qzsr_card_mobile;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CardReadAcceptBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.CardReadAcceptDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.reimburseexpense.BankInfoDTO;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CardReadAcceptVS
/*     */   extends VSSupport
/*     */ {
/*     */   public String getTel(String aae135) throws AppException {
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     Query query = sess.createQuery("from Sb_qzsr_card_mobile where clbz='1' and cert_no=:aae135 ");
/*  33 */     query.setString("aae135", aae135);
/*  34 */     List<Sb_qzsr_card_mobile> lists = query.list();
/*  35 */     if (lists.size() > 0) {
/*  36 */       return ((Sb_qzsr_card_mobile)lists.get(0)).getMobile_no();
/*     */     }
/*  38 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac101yb(Long aac001) throws AppException {
/*  46 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  47 */     return bs.getEac101yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae014yb(Long aac001) throws AppException {
/*  53 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  54 */     return bs.getAae014yb(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEac014(Long aac001) throws AppException {
/*  61 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  62 */     return bs.getEac014(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEaz050(Long aac001) throws AppException {
/*  68 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  69 */     return bs.getEaz050(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEaz049(Long aac001) throws AppException {
/*  75 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  76 */     return bs.getEaz049(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getAae010(Long aac001) throws AppException {
/*  82 */     MedicalSearchBS bs = new MedicalSearchBS();
/*  83 */     return bs.getAae010(aac001);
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
/*     */   public CardReadAcceptDTO saveCardInfo(CardReadAcceptDTO craDTO) throws AppException {
/*  95 */     Long aaz002 = Long.valueOf(0L);
/*  96 */     Long aaz308 = Long.valueOf(0L);
/*  97 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  98 */     logDto.setAaa121("K10067");
/*     */     try {
/* 100 */       aaz002 = BusinessLogBS.initializeBusLog("K10067", "2");
/* 101 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "YWSL");
/* 102 */     } catch (Exception e) {
/* 103 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 105 */     craDTO.setAaz002(aaz002);
/* 106 */     craDTO.setAaz308(aaz308);
/*     */     
/* 108 */     CardReadAcceptBS crab = new CardReadAcceptBS();
/* 109 */     CardReadAcceptDTO resultdto = null;
/* 110 */     if (craDTO.getFlag().equals("1")) {
/* 111 */       resultdto = crab.saveCardInfo2(craDTO);
/* 112 */       crab.saveKc55(craDTO);
/* 113 */     } else if (craDTO.getFlag().equals("2")) {
/* 114 */       resultdto = crab.saveCardInfo(craDTO);
/* 115 */       crab.saveKc55(craDTO);
/*     */     } 
/*     */ 
/*     */     
/* 119 */     AuditManager.addAudit(aaz002);
/* 120 */     PrintManager.addBillPrint("JX03010058", "", "AAE610 " + resultdto.getAae610(), true, 1);
/* 121 */     return resultdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CardReadAcceptDTO> queryCardInfo(CardReadAcceptDTO craDTO) throws AppException {
/* 131 */     return (new CardReadAcceptBS()).queryCardInfo(craDTO);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updatetimeCardInfo(CardReadAcceptDTO craDTO) throws AppException {
/* 141 */     Long aaz002 = Long.valueOf(0L);
/* 142 */     Long aaz308 = Long.valueOf(0L);
/* 143 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 144 */     logDto.setAaa121("K10067");
/*     */     try {
/* 146 */       aaz002 = BusinessLogBS.initializeBusLog("K10067", "2");
/* 147 */       aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "YWSL");
/* 148 */     } catch (Exception e) {
/* 149 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/* 151 */     craDTO.setAaz002(aaz002);
/* 152 */     craDTO.setAaz308(aaz308);
/* 153 */     if (craDTO.getFlag() != null && craDTO.getFlag().equals("1")) {
/* 154 */       CardReadAcceptBS cr = new CardReadAcceptBS();
/* 155 */       craDTO = cr.saveCardInfo(craDTO);
/*     */     } 
/* 157 */     if (craDTO.getFlag() != null && craDTO.getFlag().equals("2")) {
/* 158 */       CardReadAcceptBS cr = new CardReadAcceptBS();
/* 159 */       cr.updatetimeCardInfo(craDTO);
/*     */     } 
/* 161 */     if (craDTO.getFlag() != null && craDTO.getFlag().equals("3")) {
/* 162 */       CardReadAcceptBS cr = new CardReadAcceptBS();
/* 163 */       cr.deleteCardInfo(craDTO);
/*     */     } 
/* 165 */     PrintManager.addBillPrint("JX11072202", "", "eke058 " + craDTO.getEke058(), true, 1);
/* 166 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 175 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/*     */     try {
/* 194 */       BusinessLogBS.auditBusLog(aaz002, "1", "2");
/* 195 */     } catch (Exception e) {
/* 196 */       throw new AppException("瀹℃牳鍑洪敊", e);
/*     */     } 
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
/* 208 */     MedicalSearchBS bs = new MedicalSearchBS();
/* 209 */     return bs.getBankInfo(aac001, eaz050);
/*     */   }
/*     */   
/*     */   public void del(Long aae610) throws AppException {
/* 213 */     CardReadAcceptBS bs = new CardReadAcceptBS();
/* 214 */     bs.del(aae610);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburseexpense\CardReadAcceptVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
