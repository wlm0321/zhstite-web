/*     */ package WEB.com.insigma.siis.local.module.financemgmt.medicalfinancepay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.VAa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.FundReturnBS;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.module.financemgmt.medicalfinancepay.MedicalFinancePayDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedicalFinancePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  40 */     return (new PublicDefrayal()).getDataDictionary("AAA121", aaa102);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/*  50 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getPayPara(String aaa121) throws AppException {
/*  60 */     return (new PublicDefrayal()).getPayPara(aaa121, ",");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollBack(Long ead001, String aaa121, String aaa121s) throws AppException {
/*  71 */     boolean flag = false;
/*     */ 
/*     */ 
/*     */     
/*  75 */     if (aaa121.equals("D10020") && !aaa121s.equals("K10053")) {
/*  76 */       flag = true;
/*     */     }
/*  78 */     if (flag) {
/*  79 */       throw new AppException("璇ヤ笟鍔′笉鏀寔閫€鍥炲姛鑳?);
/*     */     }
/*  81 */     (new FundReturnBS()).save(ead001);
/*  82 */     PublicDefrayal bs = new PublicDefrayal();
/*  83 */     bs.updateAae117(ead001, "4");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getPerBankAccountDTO(Long aac001, String aaa082) throws AppException {
/*  94 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/*     */     
/*  96 */     if ((new PublicDefrayal()).getPerBankAccountDTO(aac001, aaa082) != null) {
/*  97 */       BeanUtil.propertyCopy((new PublicDefrayal()).getPerBankAccountDTO(aac001, aaa082), pdto);
/*     */       
/*  99 */       String sql = " from VAa10 where aaa100='AAE008' and aaa102='" + pdto.getAae008() + "'";
/* 100 */       HBSession session = HBUtil.getHBSession();
/* 101 */       Query query = session.createQuery(sql);
/* 102 */       List<VAa10> listAb10 = query.list();
/*     */       
/* 104 */       pdto.setAae008(((VAa10)listAb10.get(0)).getId().getAaa103());
/*     */     } 
/*     */     
/* 107 */     return pdto;
/*     */   }
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getAccountDTO(Long aac001) throws AppException {
/* 112 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 113 */     HBSession session = HBUtil.getHBSession();
/* 114 */     String hql = "from Ic03 a where a.aac001=" + aac001;
/* 115 */     Query query = session.createQuery(hql);
/*     */ 
/*     */     
/* 118 */     List<Ic03> list = query.list();
/* 119 */     if (list.size() <= 0) {
/* 120 */       throw new AppException("璇ヤ汉鍛樻病鏈夎浆鍑虹敵璇?);
/*     */     }
/* 122 */     Ic03 ic03 = list.get(0);
/* 123 */     CopyIgnoreProperty.copy(ic03, pdto);
/* 124 */     pdto.setAae008(ic03.getAac080());
/* 125 */     pdto.setAae009(ic03.getEac073());
/* 126 */     pdto.setAae010(ic03.getAac078());
/* 127 */     return pdto;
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
/*     */   public List<Ad11DTO> getFinanceanteDefray(Long aac001, Long aaz001, String aaa121, String aae117, String begin_date, String end_date) throws AppException {
/* 142 */     PublicDefrayal bs = new PublicDefrayal();
/* 143 */     List<Ad11DTO> list = bs.getFinanceanteDefray(aac001, aaz001, aaa121, aae117, begin_date, end_date);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 148 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getPayNumber(String aaa121) throws AppException {
/* 158 */     PublicDefrayal bs = new PublicDefrayal();
/* 159 */     return bs.getPayNumber(aaa121);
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
/*     */   public Object save(MedicalFinancePayDTO dto) throws AppException {
/* 171 */     HBSession sess = HBUtil.getHBSession();
/* 172 */     if (dto.getEad040().equals("103")) {
/* 173 */       for (int i = 0; i < dto.getEad001_s().size(); i++) {
/* 174 */         if (dto.getAaa121_s().equals("D10020")) {
/*     */           
/* 176 */           (new FinanceTradeInterface()).FinanceCZ614TradeYB(dto.getEad001_s().get(i), "鍏昏€佹姤閿€", "090001##415010101##1");
/*     */         } else {
/*     */           
/* 179 */           (new FinanceTradeInterface()).FinanceCZ614TradeYB(dto.getEad001_s().get(i), "鍖讳繚鎶ラ攢" + dto.getAac003(), "090002##415030101##1");
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 184 */       PublicDefrayal def = new PublicDefrayal();
/* 185 */       def.getClass(); PublicDefrayal.Parameters p = new PublicDefrayal.Parameters(def, dto.getEad014(), dto.getEad131(), dto.getEad040(), dto.getAae008(), 
/* 186 */           dto.getAae009(), dto.getAae010(), dto.getEaz052(), dto.getEaz052s(), dto.getFlag(), dto.getAae013());
/* 187 */       this.sno = def.save(dto.getAaa121_s(), p, dto.getEad001_s());
/* 188 */       def.updatePayNunber(this.sno, dto.getEad050());
/*     */       
/* 190 */       AuditManager.addAudit(this.sno);
/*     */     } 
/*     */     
/* 193 */     if (dto.getAaa121_s().equals("D10020")) {
/* 194 */       if (dto.getEad040().equals("102")) {
/* 195 */         PrintManager.addBillPrint("YW01010009", "", "sno " + this.sno, true, 1);
/*     */       }
/*     */     }
/* 198 */     else if (dto.getEad040().equals("102")) {
/* 199 */       PrintManager.addBillPrint("YW01010019", "", "sno " + this.sno, false, 1);
/*     */     } 
/*     */     
/* 202 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 211 */     PublicDefrayal def = new PublicDefrayal();
/* 212 */     def.setSno(businessID);
/* 213 */     def.audit();
/* 214 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\medicalfinancepay\MedicalFinancePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
