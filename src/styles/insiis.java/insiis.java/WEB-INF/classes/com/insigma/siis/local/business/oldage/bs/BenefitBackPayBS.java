/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd8;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic06;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.module.oldagemgmt.benefitbackpay.BenefitBackPayFormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenefitBackPayBS
/*     */   extends BSSupport implements IEvent {
/*     */   private BenefitOtherOncePaySaveDTO saveDTO;
/*     */   private BenefitOtherOncePayItemDTO item;
/*     */   
/*     */   public BenefitOtherOncePaySaveDTO getSaveDTO() {
/*  38 */     return this.saveDTO;
/*     */   }
/*     */   
/*     */   public void setSaveDTO(BenefitOtherOncePaySaveDTO saveDTO) {
/*  42 */     this.saveDTO = saveDTO;
/*     */   }
/*     */   
/*     */   public BenefitOtherOncePayItemDTO getItem() {
/*  46 */     return this.item;
/*     */   }
/*     */   
/*     */   public void setItem(BenefitOtherOncePayItemDTO item) {
/*  50 */     this.item = item;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOtherOncePayDTO loadBasicMessage(Long aac001, String param1) throws AppException {
/*  56 */     BenefitOtherOncePayDTO dto = new BenefitOtherOncePayDTO();
/*  57 */     HBSession session = HBUtil.getHBSession();
/*     */     
/*  59 */     StringBuffer hql1 = new StringBuffer();
/*  60 */     hql1.append("from Ac60 a where a.id.aac001=");
/*  61 */     hql1.append(aac001);
/*  62 */     if (param1.equals("RTTRMT_CALC_GOV")) {
/*  63 */       hql1.append("  and a.id.eae003='11'");
/*     */     } else {
/*  65 */       hql1.append(" and a.id.eae003 in ('10','13','11','16')");
/*     */     } 
/*  67 */     hql1.append("  order by a.id.eae003");
/*  68 */     Query query1 = session.createQuery(hql1.toString());
/*     */ 
/*     */     
/*  71 */     List<Ac60> list_ac60 = query1.list();
/*     */     
/*  73 */     if (list_ac60.isEmpty()) {
/*  74 */       throw new AppException("璇ヤ汉鍛樺湪瀹氭湡寰呴亣鍙戞斁妗ｆ鏈壘鍒帮紒");
/*     */     }
/*     */     
/*  77 */     Ac60 ac60 = list_ac60.get(0);
/*     */     
/*  79 */     dto.setEae003(((Ac60)list_ac60.get(0)).getId().getEae003());
/*     */     
/*  81 */     String hql = "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140=:aae140";
/*  82 */     Query query = session.createQuery(hql);
/*  83 */     query.setLong("aac001", aac001.longValue());
/*  84 */     query.setString("aae140", dto.getEae003());
/*  85 */     Ic10 ic10 = (Ic10)query.uniqueResult();
/*     */     
/*  87 */     if (ic10 == null) {
/*  88 */       throw new AppException("璇ヤ汉鍛樺湪绂婚€€浼戜汉鍛樺熀纭€妗ｆ鏈壘鍒帮紒");
/*     */     }
/*     */     
/*  91 */     dto.setAaz001(ac60.getAaz001());
/*  92 */     dto.setAaz159(ac60.getAaz159());
/*     */     
/*  94 */     Ab01 ab01 = (Ab01)session.load(Ab01.class, dto.getAaz001());
/*  95 */     dto.setAab001(ab01.getAab001());
/*     */     
/*  97 */     return dto;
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
/*     */   public List<BenefitBackPayFormDTO> getItemsDetails(Long aac001) throws AppException {
/* 109 */     HBSession session = HBUtil.getHBSession();
/* 110 */     CommonQueryBS query = new CommonQueryBS();
/* 111 */     query.setConnection(session.connection());
/* 112 */     query.setQuerySQL("select a.aaa036,b.aaa037 ,a.aae019,a.aae041,a.aae042 from ac61 a,aa17 b where aac001=" + aac001 + " and a.aaa036=b.Aaa036 ");
/* 113 */     Vector<?> vector = query.query();
/* 114 */     Iterator<?> iterator = vector.iterator();
/* 115 */     List<BenefitBackPayFormDTO> list = null;
/* 116 */     if (iterator.hasNext()) {
/*     */       
/* 118 */       list = new LinkedList<BenefitBackPayFormDTO>();
/* 119 */       while (iterator.hasNext()) {
/*     */         
/* 121 */         BenefitBackPayFormDTO benefitBackPayFormDTO = new BenefitBackPayFormDTO();
/* 122 */         HashMap tmp = (HashMap)iterator.next();
/* 123 */         if (tmp.get("aaa036") != null)
/* 124 */           benefitBackPayFormDTO.setAaa036(tmp.get("aaa036").toString()); 
/* 125 */         if (tmp.get("aaa037") != null)
/* 126 */           benefitBackPayFormDTO.setAaa037(tmp.get("aaa037").toString()); 
/* 127 */         if (tmp.get("aae019") != null)
/* 128 */           benefitBackPayFormDTO.setAae019(Double.valueOf(tmp.get("aae019").toString())); 
/* 129 */         if (tmp.get("aae041") != null)
/* 130 */           benefitBackPayFormDTO.setAae041(Long.valueOf(tmp.get("aae041").toString())); 
/* 131 */         if (tmp.get("aae042") != null)
/* 132 */           benefitBackPayFormDTO.setAae042(Long.valueOf(tmp.get("aae042").toString())); 
/* 133 */         list.add(benefitBackPayFormDTO);
/*     */       } 
/*     */     } 
/* 136 */     BenefitBackPayFormDTO dto = new BenefitBackPayFormDTO();
/* 137 */     dto.setAaa036("101930");
/* 138 */     dto.setAaa037("閫€浼戜抚钁垂");
/* 139 */     dto.setAae019(Double.valueOf(0.0D));
/* 140 */     dto.setAae041(Long.valueOf(DateUtil.getYM(HBUtil.getSysdate()).intValue()));
/* 141 */     dto.setAae042(Long.valueOf(DateUtil.getYM(HBUtil.getSysdate()).intValue()));
/* 142 */     list.add(dto);
/* 143 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 157 */     HBSession sess = HBUtil.getHBSession();
/* 158 */     Ic06 ic06 = new Ic06();
/* 159 */     CopyIgnoreProperty.copy(this.saveDTO, ic06);
/* 160 */     sess.save(ic06);
/*     */     
/* 162 */     Ac72 ac72 = new Ac72();
/* 163 */     BeanUtil.propertyCopy(this.item, ac72);
/* 164 */     sess.save(ac72);
/*     */     
/* 166 */     sess.flush();
/* 167 */     return null;
/*     */   }
/*     */   
/*     */   public void sendFinance(Long aaz308) throws AppException {
/* 171 */     HBSession sess = HBUtil.getHBSession();
/* 172 */     sess.flush();
/* 173 */     Query query = sess.createQuery("select b from Ac82 a,Acd8 b where a.eaz070=b.eaz070 and a.aaz308=:aaz308").setLong("aaz308", aaz308.longValue());
/* 174 */     if (query.list().size() >= 1) {
/* 175 */       Acd8 acd8 = query.list().get(0);
/* 176 */       if (acd8.getEac046().doubleValue() < 0.0D) {
/* 177 */         FinanceTradeInterface trade = new FinanceTradeInterface();
/* 178 */         List<FinanceTradeInterfaceDTO> list = new ArrayList<FinanceTradeInterfaceDTO>();
/* 179 */         FinanceTradeInterfaceDTO dto = new FinanceTradeInterfaceDTO();
/* 180 */         dto.setEad001(acd8.getEad001());
/* 181 */         dto.setFlag("1");
/* 182 */         list.add(dto);
/* 183 */         trade.FinanceCZ615Trade(acd8.getAac001(), Long.valueOf(0L), list, "");
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitBackPayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
