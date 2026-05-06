/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace5;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ace7;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.module.oldagemgmt.retiredpayadjust.RetiredPayAdjustDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ 
/*     */ public class RetiredPayAdjustBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<RetiredPayAdjustDTO> list;
/*     */   private BenefitBatchAdjustDTO benefitBatchAdjustDTO_a;
/*     */   
/*     */   public BenefitBatchAdjustDTO getBenefitBatchAdjustDTO_a() {
/*  32 */     return this.benefitBatchAdjustDTO_a;
/*     */   }
/*     */   private List<BenefitBatchAdjustItemDTO> items_a; private BenefitBatchAdjustDTO benefitBatchAdjustDTO_b; private List<BenefitBatchAdjustItemDTO> items_b;
/*     */   
/*     */   public void setBenefitBatchAdjustDTO_a(BenefitBatchAdjustDTO benefitBatchAdjustDTO_a) {
/*  37 */     this.benefitBatchAdjustDTO_a = benefitBatchAdjustDTO_a;
/*     */   }
/*     */   
/*     */   public BenefitBatchAdjustDTO getBenefitBatchAdjustDTO_b() {
/*  41 */     return this.benefitBatchAdjustDTO_b;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setBenefitBatchAdjustDTO_b(BenefitBatchAdjustDTO benefitBatchAdjustDTO_b) {
/*  46 */     this.benefitBatchAdjustDTO_b = benefitBatchAdjustDTO_b;
/*     */   }
/*     */   
/*     */   public List<RetiredPayAdjustDTO> getList() {
/*  50 */     return this.list;
/*     */   }
/*     */   
/*     */   public List<BenefitBatchAdjustItemDTO> getItems_a() {
/*  54 */     return this.items_a;
/*     */   }
/*     */   
/*     */   public void setItems_a(List<BenefitBatchAdjustItemDTO> items_a) {
/*  58 */     this.items_a = items_a;
/*     */   }
/*     */   
/*     */   public List<BenefitBatchAdjustItemDTO> getItems_b() {
/*  62 */     return this.items_b;
/*     */   }
/*     */   
/*     */   public void setItems_b(List<BenefitBatchAdjustItemDTO> items_b) {
/*  66 */     this.items_b = items_b;
/*     */   }
/*     */   
/*     */   public void setList(List<RetiredPayAdjustDTO> list) {
/*  70 */     this.list = list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RetiredPayAdjustDTO> checkPersonInfoIsRight(Long aaz001, Long aae041) throws AppException {
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     for (int i = 0; i < this.list.size(); i++) {
/*     */       
/*  79 */       String eac001 = ((RetiredPayAdjustDTO)this.list.get(i)).getEac001();
/*  80 */       List<Ac01> list_ac01 = sess.createQuery("from Ac01 a where a.eac001=:eac001").setString("eac001", eac001).list();
/*  81 */       if (list_ac01.size() == 1) {
/*     */         
/*  83 */         Long aac001 = ((Ac01)list_ac01.get(0)).getAac001();
/*  84 */         List<Ac60> list_ac60 = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='11' and a.aaz001=:aaz001 and a.aae116='0'")
/*  85 */           .setLong("aac001", aac001.longValue()).setLong("aaz001", aaz001.longValue()).list();
/*  86 */         if (list_ac60.isEmpty()) {
/*     */           
/*  88 */           ((RetiredPayAdjustDTO)this.list.get(i)).setErrorMessage("璇ヤ汉鍛樹笉浜彈浜嬩笟鍏昏€佸緟閬囷紒");
/*     */ 
/*     */         
/*     */         }
/*  92 */         else if (((RetiredPayAdjustDTO)this.list.get(i)).getEic093() == null || ((RetiredPayAdjustDTO)this.list.get(i)).getEic093().equals("")) {
/*     */           
/*  94 */           ((RetiredPayAdjustDTO)this.list.get(i)).setErrorMessage("鎻愪緵鐨勪汉鍛橀€€浼戞椂鑱屽姟(宀椾綅绛夌骇)涓嶈兘涓虹┖");
/*     */         }
/*     */         else {
/*     */           
/*  98 */           Aa10 aa10 = loadEic094(((RetiredPayAdjustDTO)this.list.get(i)).getEic093());
/*  99 */           if (aa10 == null) {
/*     */             
/* 101 */             ((RetiredPayAdjustDTO)this.list.get(i)).setErrorMessage("鎻愪緵鐨勪汉鍛橀€€浼戞椂鑱屽姟(宀椾綅绛夌骇)閿欒");
/*     */           }
/*     */           else {
/*     */             
/* 105 */             String eic094 = aa10.getAaa102();
/* 106 */             if (eic094 == null)
/*     */             {
/* 108 */               ((RetiredPayAdjustDTO)this.list.get(i)).setErrorMessage("鎻愪緵鐨勪汉鍛橀€€浼戞椂鑱屽姟(宀椾綅绛夌骇)閿欒");
/*     */             }
/*     */           } 
/*     */         } 
/*     */         
/* 113 */         ((RetiredPayAdjustDTO)this.list.get(i)).setAac001(((Ac01)list_ac01.get(0)).getAac001());
/*     */       }
/* 115 */       else if (list_ac01.size() > 1) {
/*     */         
/* 117 */         ((RetiredPayAdjustDTO)this.list.get(i)).setErrorMessage("璇ヤ汉鍛樹俊鎭瓨鍦ㄥ鏉★紒");
/*     */       }
/*     */       else {
/*     */         
/* 121 */         ((RetiredPayAdjustDTO)this.list.get(i)).setErrorMessage("鏃犺浜哄憳淇℃伅锛佽鏍稿");
/*     */       } 
/* 123 */       List<Ace7> list_ace7 = sess.createQuery("from Ace7 a where a.eac001=:eac001").setString("eac001", eac001).list();
/* 124 */       if (list_ace7.size() > 0) {
/*     */         
/* 126 */         ((RetiredPayAdjustDTO)this.list.get(i)).setErrorMessage("璇ヤ汉鍛樺凡杩涜杩囪皟璧勩€?);
/*     */       }
/*     */       else {
/*     */         
/* 130 */         Integer date = DateUtil.getYM(new Date());
/* 131 */         Long sysdate = Long.valueOf(date.toString());
/* 132 */         int months = DateUtil.monthsBetween_L(sysdate, aae041);
/* 133 */         double eac046 = (((RetiredPayAdjustDTO)this.list.get(i)).getZjltxf().doubleValue() + ((RetiredPayAdjustDTO)this.list.get(i)).getZjzj().doubleValue() + ((RetiredPayAdjustDTO)this.list.get(i)).getZqzj().doubleValue()) * months;
/* 134 */         ((RetiredPayAdjustDTO)this.list.get(i)).setEac046(Double.valueOf(eac046));
/*     */       } 
/*     */     } 
/* 137 */     return this.list;
/*     */   }
/*     */   
/*     */   public Aa10 loadEic094(String eic093) throws AppException {
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     String hql = "from Aa10 a where a.aaa103='" + eic093 + "' and a.aaa100 in ('EIC090','EIC091','EIC092')";
/* 143 */     Aa10 aa10 = (Aa10)sess.createQuery(hql).uniqueResult();
/* 144 */     if (aa10 == null) {
/* 145 */       return null;
/*     */     }
/* 147 */     return aa10;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(List<RetiredPayAdjustDTO> items) throws AppException {
/* 154 */     HBSession sess = HBUtil.getHBSession();
/* 155 */     for (int i = 0; i < items.size(); i++) {
/*     */ 
/*     */       
/* 158 */       Aa10 aa10 = loadEic094(((RetiredPayAdjustDTO)items.get(i)).getEic093());
/* 159 */       String aaa100 = aa10.getAaa100();
/* 160 */       String aaa102 = aa10.getAaa102();
/* 161 */       List<Ic10> list_ic10 = sess.createQuery("from Ic10 a where a.id.aae140='11' and a.id.aac001=:aac001")
/* 162 */         .setLong("aac001", ((RetiredPayAdjustDTO)items.get(i)).getAac001().longValue()).list();
/* 163 */       if (!list_ic10.isEmpty()) {
/*     */         
/* 165 */         if (((Ic10)list_ic10.get(0)).getEic090() != null && !((Ic10)list_ic10.get(0)).getEic090().equals(""))
/*     */         {
/* 167 */           ((Ic10)list_ic10.get(0)).setEic090("");
/*     */         }
/* 169 */         if (((Ic10)list_ic10.get(0)).getEic091() != null && !((Ic10)list_ic10.get(0)).getEic091().equals(""))
/*     */         {
/* 171 */           ((Ic10)list_ic10.get(0)).setEic091("");
/*     */         }
/* 173 */         if (((Ic10)list_ic10.get(0)).getEic092() != null && !((Ic10)list_ic10.get(0)).getEic092().equals(""))
/*     */         {
/* 175 */           ((Ic10)list_ic10.get(0)).setEic092("");
/*     */         }
/* 177 */         if (aaa100.equals("EIC090")) {
/*     */           
/* 179 */           ((Ic10)list_ic10.get(0)).setEic090(aaa102);
/*     */         }
/* 181 */         else if (aaa100.equals("EIC091")) {
/*     */           
/* 183 */           ((Ic10)list_ic10.get(0)).setEic091(aaa102);
/*     */         }
/* 185 */         else if (aaa100.equals("EIC092")) {
/*     */           
/* 187 */           ((Ic10)list_ic10.get(0)).setEic092(aaa102);
/*     */         } 
/* 189 */         sess.update(list_ic10.get(0));
/*     */       } 
/*     */       
/* 192 */       Ace7 ace7 = new Ace7();
/* 193 */       BeanUtil.propertyCopy(items.get(i), ace7);
/* 194 */       sess.save(ace7);
/*     */     } 
/*     */     
/* 197 */     Ace5 ace5_a = new Ace5();
/* 198 */     BeanUtil.propertyCopy(this.benefitBatchAdjustDTO_a, ace5_a);
/* 199 */     sess.save(ace5_a);
/*     */     
/* 201 */     for (BenefitBatchAdjustItemDTO dto : this.items_a) {
/* 202 */       Ace3Id id = new Ace3Id();
/* 203 */       BeanUtil.propertyCopy(dto, id);
/* 204 */       Ace3 ace3 = new Ace3();
/* 205 */       ace3.setId(id);
/* 206 */       ace3.setEae034(dto.getEae034());
/* 207 */       sess.save(ace3);
/*     */     } 
/* 209 */     sess.flush();
/*     */ 
/*     */     
/* 212 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 215 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAY.P_BENEFITBATADJ_sytz(?) }");
/* 216 */       proc.setLong(1, ace5_a.getAaz308().longValue());
/* 217 */       proc.execute();
/* 218 */     } catch (Exception e) {
/* 219 */       throw new AppException("寰呴亣鎵归噺璋冩暣澶辫触", e);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 224 */     Ace5 ace5_b = new Ace5();
/* 225 */     BeanUtil.propertyCopy(this.benefitBatchAdjustDTO_b, ace5_b);
/* 226 */     sess.save(ace5_b);
/*     */     
/* 228 */     for (BenefitBatchAdjustItemDTO dto : this.items_b) {
/* 229 */       Ace3Id id = new Ace3Id();
/* 230 */       BeanUtil.propertyCopy(dto, id);
/* 231 */       Ace3 ace3 = new Ace3();
/* 232 */       ace3.setId(id);
/* 233 */       ace3.setEae034(dto.getEae034());
/* 234 */       sess.save(ace3);
/*     */     } 
/* 236 */     sess.flush();
/*     */     try {
/* 238 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAY.P_BENEFITBATADJ_sytz(?) }");
/* 239 */       proc.setLong(1, ace5_b.getAaz308().longValue());
/* 240 */       proc.execute();
/* 241 */     } catch (Exception e) {
/* 242 */       throw new AppException("寰呴亣鎵归噺璋冩暣澶辫触", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\RetiredPayAdjustBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
