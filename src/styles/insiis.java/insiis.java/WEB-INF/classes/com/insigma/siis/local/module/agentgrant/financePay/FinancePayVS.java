/*     */ package WEB.com.insigma.siis.local.module.agentgrant.financePay;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.VAa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTOS;
/*     */ import com.insigma.siis.local.business.finance.bs.DisposablePaymentDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.FundReturnBS;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.module.financemgmt.disposablepayment.DisposablePaymentDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class FinancePayVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  44 */     return (new PublicDefrayal()).getDataDictionary("AAA121", aaa102);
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
/*  59 */     PublicDefrayal bs = new PublicDefrayal();
/*  60 */     List<Ad11DTO> list = bs.getFinanceanteDefray(aac001, aaz001, aaa121, aae117, begin_date, end_date);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  65 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DisposablePaymentDetailDTO> getDisposablePaymentDetail(Long ead001) throws AppException {
/*  75 */     return (new PublicDefrayal()).getDisposablePaymentDetail(ead001);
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
/*     */   public PerBankAccountDTO getPerBankAccountDTO(Long aac001, String aaa082) throws AppException {
/*  87 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/*     */     
/*  89 */     if ((new PublicDefrayal()).getPerBankAccountDTO(aac001, aaa082) != null) {
/*  90 */       BeanUtil.propertyCopy((new PublicDefrayal()).getPerBankAccountDTO(aac001, aaa082), pdto);
/*     */       
/*  92 */       String sql = " from VAa10 where aaa100='AAE008' and aaa102='" + pdto.getAae008() + "'";
/*  93 */       HBSession session = HBUtil.getHBSession();
/*  94 */       Query query = session.createQuery(sql);
/*  95 */       List<VAa10> listAb10 = query.list();
/*     */       
/*  97 */       pdto.setAae008(((VAa10)listAb10.get(0)).getId().getAaa103());
/*     */     } 
/*     */     
/* 100 */     return pdto;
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
/*     */   public PerBankAccountDTO getCBankAccountDTO(Long aac001, String aaa082, String aae140) throws AppException {
/* 112 */     String sql = "select b.aae008,b.aae009,b.aae010  from Ae52 b,Ac20 c where c.aaz001=b.aaz001 and c.aae140='" + aae140 + "' and b.aaa082='" + aaa082 + "' and c.aac001=" + aac001;
/* 113 */     HBSession session = HBUtil.getHBSession();
/* 114 */     SQLQuery sQLQuery = session.createSQLQuery(sql);
/* 115 */     List<Object[]> list = sQLQuery.list();
/*     */ 
/*     */     
/* 118 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 119 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 121 */       pdto.setAae008(String.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 122 */       pdto.setAae009(String.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/* 123 */       pdto.setAae010(String.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/*     */     } 
/*     */     
/* 126 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getAccountDTO(Long aac001) throws AppException {
/* 134 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 135 */     HBSession session = HBUtil.getHBSession();
/* 136 */     String hql = "from Ic03 a where a.aac001=" + aac001;
/* 137 */     Query query = session.createQuery(hql);
/*     */ 
/*     */     
/* 140 */     List<Ic03> list = query.list();
/* 141 */     if (list.size() <= 0) {
/* 142 */       throw new AppException("璇ヤ汉鍛樻病鏈夎浆鍑虹敵璇?);
/*     */     }
/* 144 */     Ic03 ic03 = list.get(0);
/* 145 */     CopyIgnoreProperty.copy(ic03, pdto);
/* 146 */     pdto.setAae008(ic03.getAac080());
/* 147 */     pdto.setAae009(ic03.getEac073());
/* 148 */     pdto.setAae010(ic03.getAac078());
/* 149 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/* 159 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getPayPara(String aaa121) throws AppException {
/* 169 */     return (new PublicDefrayal()).getPayPara(aaa121, ",");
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
/*     */   public Object save(DisposablePaymentDTO dto) throws AppException {
/* 182 */     Ad11DTOS ad11dtos = new Ad11DTOS();
/* 183 */     BeanUtil.propertyCopy(dto, ad11dtos);
/* 184 */     ad11dtos.setAae117s(dto.getAae117s());
/*     */ 
/*     */ 
/*     */     
/* 188 */     FinanceTradeInterface fTrade = new FinanceTradeInterface();
/*     */ 
/*     */ 
/*     */     
/* 192 */     PublicDefrayal def = new PublicDefrayal();
/* 193 */     def.getClass(); PublicDefrayal.Parameters p = new PublicDefrayal.Parameters(def, dto.getEad014(), dto.getEad131(), dto.getEad040(), dto.getAae008(), 
/* 194 */         dto.getAae009(), dto.getAae010(), dto.getEaz052(), dto.getEaz052s(), dto.getFlag(), dto.getAae013());
/* 195 */     this.sno = def.save(dto.getAaa121_s(), p, dto.getEad001_s());
/* 196 */     def.updatePayNunber(this.sno, dto.getEad050());
/*     */     
/* 198 */     AuditManager.addAudit(this.sno);
/*     */     
/* 200 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 209 */     PublicDefrayal def = new PublicDefrayal();
/* 210 */     def.setSno(businessID);
/* 211 */     def.audit();
/* 212 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollBack(Long ead001, String aaa121, String aaa121s) throws AppException {
/* 222 */     boolean flag = false;
/*     */ 
/*     */ 
/*     */     
/* 226 */     if (aaa121.equals("D10020") && !aaa121s.equals("K10053")) {
/* 227 */       flag = true;
/*     */     }
/* 229 */     if (flag) {
/* 230 */       throw new AppException("璇ヤ笟鍔′笉鏀寔閫€鍥炲姛鑳?);
/*     */     }
/* 232 */     (new FundReturnBS()).save(ead001);
/* 233 */     PublicDefrayal bs = new PublicDefrayal();
/* 234 */     bs.updateAae117(ead001, "4");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getPayNumber(String aaa121) throws AppException {
/* 244 */     PublicDefrayal bs = new PublicDefrayal();
/* 245 */     return bs.getPayNumber(aaa121);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\agentgrant\financePay\FinancePayVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
