/*     */ package WEB.com.insigma.siis.local.module.financemgmt.jgdisposablepayment;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.VAa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.sysmanager.business.sysoprightacl.SysOpRightCommonBS;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTOS;
/*     */ import com.insigma.siis.local.business.finance.bs.DisposablePaymentDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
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
/*     */ 
/*     */ public class JgDisposablePaymentVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  48 */     return (new PublicDefrayal()).getDataDictionary("AAA121", aaa102);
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
/*  63 */     PublicDefrayal bs = new PublicDefrayal();
/*  64 */     List<Ad11DTO> list = bs.getFinanceanteDefray(aac001, aaz001, aaa121, aae117, begin_date, end_date);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  69 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DisposablePaymentDetailDTO> getDisposablePaymentDetail(Long ead001) throws AppException {
/*  79 */     return (new PublicDefrayal()).getDisposablePaymentDetail(ead001);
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
/*  91 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/*     */     
/*  93 */     if ((new PublicDefrayal()).getPerBankAccountDTO(aac001, aaa082) != null) {
/*  94 */       BeanUtil.propertyCopy((new PublicDefrayal()).getPerBankAccountDTO(aac001, aaa082), pdto);
/*     */       
/*  96 */       String sql = " from VAa10 where aaa100='AAE008' and aaa102='" + pdto.getAae008() + "'";
/*  97 */       HBSession session = HBUtil.getHBSession();
/*  98 */       Query query = session.createQuery(sql);
/*  99 */       List<VAa10> listAb10 = query.list();
/*     */       
/* 101 */       pdto.setAae008(((VAa10)listAb10.get(0)).getId().getAaa103());
/*     */     } 
/*     */     
/* 104 */     return pdto;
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
/* 116 */     String sql = "select b.aae008,b.aae009,b.aae010  from Ae52 b,Ac20 c where c.aaz001=b.aaz001 and c.aae140='" + aae140 + "' and b.aaa082='" + aaa082 + "' and c.aac001=" + aac001;
/* 117 */     HBSession session = HBUtil.getHBSession();
/* 118 */     SQLQuery sQLQuery = session.createSQLQuery(sql);
/* 119 */     List<Object[]> list = sQLQuery.list();
/*     */ 
/*     */     
/* 122 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 123 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 125 */       pdto.setAae008(String.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 126 */       pdto.setAae009(String.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/* 127 */       pdto.setAae010(String.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/*     */     } 
/*     */     
/* 130 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getAccountDTO(Long aac001) throws AppException {
/* 138 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 139 */     HBSession session = HBUtil.getHBSession();
/* 140 */     String hql = "from Ic03 a where a.aac001=" + aac001;
/* 141 */     Query query = session.createQuery(hql);
/*     */ 
/*     */     
/* 144 */     List<Ic03> list = query.list();
/* 145 */     if (list.size() <= 0) {
/* 146 */       throw new AppException("璇ヤ汉鍛樻病鏈夎浆鍑虹敵璇?);
/*     */     }
/* 148 */     Ic03 ic03 = list.get(0);
/* 149 */     CopyIgnoreProperty.copy(ic03, pdto);
/* 150 */     pdto.setAae008(ic03.getAac080());
/* 151 */     pdto.setAae009(ic03.getEac073());
/* 152 */     pdto.setAae010(ic03.getAac078());
/* 153 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/* 163 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getPayPara(String aaa121) throws AppException {
/* 173 */     return (new PublicDefrayal()).getPayPara(aaa121, ",");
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
/* 186 */     Ad11DTOS ad11dtos = new Ad11DTOS();
/* 187 */     BeanUtil.propertyCopy(dto, ad11dtos);
/* 188 */     ad11dtos.setAae117s(dto.getAae117s());
/*     */ 
/*     */ 
/*     */     
/* 192 */     FinanceTradeInterface fTrade = new FinanceTradeInterface();
/* 193 */     boolean flag = fTrade.isCZ614CTRL(dto.getAaa121());
/* 194 */     flag = true;
/*     */     
/* 196 */     if (dto.getAaa121().equals("A20068") || dto.getAaa121().equals("K10017") || dto.getAaa121().equals("N10081") || dto.getAaa121().equals("N10082") || dto.getAaa121().equals("N10083") || 
/* 197 */       dto.getAaa121().equals("K10081") || dto.getAaa121().equals("K10082") || dto.getAaa121().equals("K10083") || 
/* 198 */       dto.getAaa121().equals("D10100") || dto.getAaa121().equals("D10101") || dto.getAaa121().equals("D10102") || 
/* 199 */       dto.getAaa121().equals("D10103") || dto.getAaa121().equals("D10104") || dto.getAaa121().equals("D10105") || dto.getAaa121().equals("D10106") || 
/* 200 */       dto.getAaa121().equals("A21014")) {
/* 201 */       HBSession sess = HBUtil.getHBSession();
/* 202 */       Ad11 ad11 = (Ad11)sess.load(Ad11.class, Long.valueOf(dto.getEad001s()));
/* 203 */       ad11.setAae117("7");
/* 204 */       sess.update(ad11);
/* 205 */       fTrade.FinanceCZ614Trade(Long.valueOf(dto.getEad001s()));
/*     */     } else {
/*     */       
/* 208 */       if (SysOpRightCommonBS.checkIsHoldTheRight("300003") && flag && dto.getEad040().equals("103")) {
/* 209 */         String eaz052s = fTrade.sendCZ614(ad11dtos);
/* 210 */         dto.setEaz052s(eaz052s);
/*     */       } 
/* 212 */       PublicDefrayal def = new PublicDefrayal();
/* 213 */       def.getClass(); PublicDefrayal.Parameters p = new PublicDefrayal.Parameters(def, dto.getEad014(), dto.getEad131(), dto.getEad040(), dto.getAae008(), 
/* 214 */           dto.getAae009(), dto.getAae010(), dto.getEaz052(), dto.getEaz052s(), dto.getFlag(), dto.getAae013());
/* 215 */       this.sno = def.save(dto.getAaa121_s(), p, dto.getEad001_s());
/* 216 */       def.updatePayNunber(this.sno, dto.getEad050());
/*     */       
/* 218 */       AuditManager.addAudit(this.sno);
/* 219 */       if (dto.getAaa121_s().equals("D10020")) {
/* 220 */         if (dto.getEad040().equals("102")) {
/* 221 */           PrintManager.addBillPrint("YW01010009", "", "sno " + this.sno, true, 1);
/*     */         }
/*     */       }
/* 224 */       else if (dto.getEad040().equals("102")) {
/* 225 */         PrintManager.addBillPrint("YW01010019", "", "sno " + this.sno, false, 1);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 232 */     return this.sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long businessID) throws AppException {
/* 241 */     PublicDefrayal def = new PublicDefrayal();
/* 242 */     def.setSno(businessID);
/* 243 */     def.audit();
/* 244 */     BusinessLogBS.auditBusLog(businessID, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollBack(Long ead001, String aaa121, String aaa121s) throws AppException {
/* 254 */     boolean flag = false;
/*     */ 
/*     */ 
/*     */     
/* 258 */     if (aaa121.equals("D10020") && !aaa121s.equals("K10053")) {
/* 259 */       flag = true;
/*     */     }
/* 261 */     if (flag) {
/* 262 */       throw new AppException("璇ヤ笟鍔′笉鏀寔閫€鍥炲姛鑳?);
/*     */     }
/* 264 */     (new FundReturnBS()).save(ead001);
/* 265 */     PublicDefrayal bs = new PublicDefrayal();
/* 266 */     bs.updateAae117(ead001, "4");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getPayNumber(String aaa121) throws AppException {
/* 276 */     PublicDefrayal bs = new PublicDefrayal();
/* 277 */     return bs.getPayNumber(aaa121);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\jgdisposablepayment\JgDisposablePaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
