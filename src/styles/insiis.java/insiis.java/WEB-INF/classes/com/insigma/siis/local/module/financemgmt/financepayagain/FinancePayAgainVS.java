/*     */ package WEB.com.insigma.siis.local.module.financemgmt.financepayagain;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTOS;
/*     */ import com.insigma.siis.local.business.finance.bs.DisposablePaymentDetailDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.FinancePayAgainBS;
/*     */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*     */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.FundReturnBS;
/*     */ import com.insigma.siis.local.module.financemgmt.financepayagain.FinancePayAgainDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.Date;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class FinancePayAgainVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO<String, String>> getDataDictionary(String aaa102) throws AppException {
/*  45 */     return (new PublicDefrayal()).getDataDictionary("AAA121", aaa102);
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
/*  60 */     PublicDefrayal bs = new PublicDefrayal();
/*  61 */     List<Ad11DTO> list = bs.getFinanceanteDefray(aac001, aaz001, aaa121, aae117, begin_date, end_date);
/*     */ 
/*     */     
/*  64 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<DisposablePaymentDetailDTO> getDisposablePaymentDetail(Long ead001) throws AppException {
/*  74 */     return (new PublicDefrayal()).getDisposablePaymentDetail(ead001);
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
/*  85 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/*     */     
/*  87 */     if ((new FinancePayAgainBS()).getPerBankAccountDTO(aac001, aaa082) != null) {
/*  88 */       BeanUtil.propertyCopy((new FinancePayAgainBS()).getPerBankAccountDTO(aac001, aaa082), pdto);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  97 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getCBankAccountDTO(Long aac001, String aaa082, String aae140) throws AppException {
/* 108 */     String sql = "select b.aae008,b.aae009,b.aae010  from Ae52 b,Ac20 c where c.aaz001=b.aaz001 and c.aae140='" + aae140 + "' and b.aaa082='" + aaa082 + "' and c.aac001=" + aac001;
/* 109 */     HBSession session = HBUtil.getHBSession();
/* 110 */     SQLQuery sQLQuery = session.createSQLQuery(sql);
/* 111 */     List<Object[]> list = sQLQuery.list();
/*     */ 
/*     */     
/* 114 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 115 */     for (int i = 0; i < list.size(); i++) {
/*     */       
/* 117 */       pdto.setAae008(String.valueOf(String.valueOf(((Object[])list.get(i))[0])));
/* 118 */       pdto.setAae009(String.valueOf(String.valueOf(((Object[])list.get(i))[1])));
/* 119 */       pdto.setAae010(String.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/*     */     } 
/*     */     
/* 122 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PerBankAccountDTO getAccountDTO(Long aac001) throws AppException {
/* 129 */     PerBankAccountDTO pdto = new PerBankAccountDTO();
/* 130 */     HBSession session = HBUtil.getHBSession();
/* 131 */     String hql = "from Ic03 a where a.aac001=" + aac001;
/* 132 */     Query query = session.createQuery(hql);
/*     */ 
/*     */     
/* 135 */     List<Ic03> list = query.list();
/* 136 */     if (list.size() <= 0) {
/* 137 */       throw new AppException("璇ヤ汉鍛樻病鏈夎浆鍑虹敵璇?);
/*     */     }
/* 139 */     Ic03 ic03 = list.get(0);
/* 140 */     CopyIgnoreProperty.copy(ic03, pdto);
/* 141 */     pdto.setAae008(ic03.getAac080());
/* 142 */     pdto.setAae009(ic03.getEac073());
/* 143 */     pdto.setAae010(ic03.getAac078());
/* 144 */     return pdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getCommunityBulwarkAccount(String aaa121) throws AppException {
/* 154 */     return (new PublicDefrayal()).getCommunityBulwarkAccount(aaa121);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> getPayPara(String aaa121) throws AppException {
/* 164 */     return (new PublicDefrayal()).getPayPara(aaa121, ",");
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
/*     */   public Object save(FinancePayAgainDTO dto) throws AppException {
/* 177 */     Ad11DTOS ad11dtos = new Ad11DTOS();
/* 178 */     BeanUtil.propertyCopy(dto, ad11dtos);
/* 179 */     ad11dtos.setAae117s(dto.getAae117s());
/* 180 */     HBSession sess = HBUtil.getHBSession();
/* 181 */     for (int i = 0; i < dto.getEad001_s().size(); i++) {
/* 182 */       Long ead001 = Long.valueOf(((Long)dto.getEad001_s().get(i)).longValue());
/* 183 */       Ad11 ad11 = (Ad11)sess.load(Ad11.class, ead001);
/* 184 */       ad11.setAae008(ad11dtos.getAae008());
/* 185 */       ad11.setAae009(ad11dtos.getAae009());
/* 186 */       ad11.setAae010(ad11dtos.getAae010());
/* 187 */       if (dto.getAaa121_s().equals("D10028") && ad11.getAaa121().equals("N20007")) {
/* 188 */         ad11.setAae036(new Date());
/*     */       }
/* 190 */       sess.update(ad11);
/*     */     } 
/*     */     
/* 193 */     return Long.valueOf(0L);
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
/* 204 */     boolean flag = false;
/* 205 */     if (aaa121.equals("D10020") && !aaa121s.equals("K10053")) {
/* 206 */       flag = true;
/*     */     }
/* 208 */     if (flag) {
/* 209 */       throw new AppException("璇ヤ笟鍔′笉鏀寔閫€鍥炲姛鑳?);
/*     */     }
/* 211 */     (new FundReturnBS()).save(ead001);
/* 212 */     PublicDefrayal bs = new PublicDefrayal();
/* 213 */     bs.updateAae117(ead001, "4");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getPayNumber(String aaa121) throws AppException {
/* 223 */     PublicDefrayal bs = new PublicDefrayal();
/* 224 */     return bs.getPayNumber(aaa121);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financepayagain\FinancePayAgainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
