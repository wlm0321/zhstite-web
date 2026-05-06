/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace5;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace6;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace6Id;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenefitGovBatchAdjustBS extends BSSupport implements IEvent {
/*     */   private BenefitBatchAdjustDTO benefitBatchAdjustDTO;
/*  33 */   private List<BenefitBatchAdjustItemDTO> items = new ArrayList<BenefitBatchAdjustItemDTO>();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInfoDTO> checkPersonInfoIsRight(Long aaz001, String aae041, List<PersonInfoDTO> items) throws AppException {
/*  41 */     List<PersonInfoDTO> items_back = new ArrayList<PersonInfoDTO>();
/*  42 */     HBSession session = HBUtil.getHBSession();
/*  43 */     for (int j = 0; j < items.size(); j++) {
/*  44 */       PersonInfoDTO dto = items.get(j);
/*  45 */       if (dto.getAae135() != null && !dto.getAae135().equals("") && dto.getAac003() != null && !dto.getAac003().equals("") && dto.getEac001() != null && !dto.getEac001().equals("")) {
/*  46 */         String hql_ac01 = "from Ac01 a where a.eac001=:eac001 and a.aac003=:aac003 and a.aae135=:aae135";
/*  47 */         Query query_ac01 = session.createQuery(hql_ac01);
/*  48 */         query_ac01.setString("eac001", dto.getEac001());
/*  49 */         query_ac01.setString("aac003", dto.getAac003());
/*  50 */         query_ac01.setString("aae135", dto.getAae135());
/*  51 */         List<Ac01> list_ac01 = query_ac01.list();
/*  52 */         if (list_ac01.isEmpty()) {
/*  53 */           dto.setFlag("0");
/*  54 */           dto.setErrorMessage("璇ヤ汉鍛樺熀纭€淇℃伅涓嶅瓨鍦?);
/*  55 */           items_back.add(dto);
/*  56 */         } else if (list_ac01.size() > 1) {
/*  57 */           dto.setFlag("0");
/*  58 */           dto.setErrorMessage("璇ヤ汉鍛樺熀纭€淇℃伅瀛樺湪澶氭潯");
/*  59 */           items_back.add(dto);
/*     */         } else {
/*  61 */           Long aac001 = ((Ac01)list_ac01.get(0)).getAac001();
/*  62 */           String hql_ac60 = "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='11' and a.aaz001=:aaz001 and a.aae116='0'";
/*  63 */           Query query_ac60 = session.createQuery(hql_ac60);
/*  64 */           query_ac60.setLong("aac001", aac001.longValue());
/*  65 */           query_ac60.setLong("aaz001", aaz001.longValue());
/*  66 */           List<Ac60> list_ac60 = query_ac60.list();
/*  67 */           if (list_ac60.isEmpty()) {
/*  68 */             dto.setFlag("0");
/*  69 */             dto.setErrorMessage("璇ヤ汉鍛樹笉浜彈浜嬩笟鍏昏€佸緟閬?);
/*  70 */             items_back.add(dto);
/*     */           } else {
/*     */             
/*  73 */             Aa10 aa10 = loadEic094(dto.getEic093());
/*  74 */             if (aa10 == null) {
/*  75 */               dto.setFlag("0");
/*  76 */               dto.setErrorMessage("鎻愪緵鐨勪汉鍛橀€€浼戞椂鑱屽姟(宀椾綅绛夌骇)閿欒");
/*  77 */               items_back.add(dto);
/*     */             } else {
/*  79 */               String eic094 = aa10.getAaa102();
/*  80 */               if (eic094 == null) {
/*  81 */                 dto.setFlag("0");
/*  82 */                 dto.setErrorMessage("鎻愪緵鐨勪汉鍛橀€€浼戞椂鑱屽姟(宀椾綅绛夌骇)閿欒");
/*  83 */                 items_back.add(dto);
/*     */               } else {
/*  85 */                 dto.setEic094(eic094);
/*  86 */                 dto.setEic102(aa10.getAaa100());
/*  87 */                 if (dto.getEic095().doubleValue() == 0.0D) {
/*  88 */                   dto.setFlag("0");
/*  89 */                   dto.setErrorMessage("鎻愪緵鐨勪汉鍛樻湀搴﹁ˉ璐存爣鍑嗕负闆?);
/*  90 */                   items_back.add(dto);
/*     */                 } else {
/*  92 */                   double eic098 = retrieveBenefit(aac001, null);
/*  93 */                   if (eic098 == 0.0D) {
/*  94 */                     dto.setFlag("0");
/*  95 */                     dto.setErrorMessage("璇ヤ汉鍛樺師绀句繚鏈堥€€浼戣垂涓洪浂");
/*  96 */                     items_back.add(dto);
/*     */                   } else {
/*  98 */                     dto.setEic098(Double.valueOf(eic098));
/*  99 */                     double eic096 = retrieveBenefit(aac001, "119062");
/* 100 */                     double eic097 = retrieveBenefit(aac001, "119061");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/* 106 */                     dto.setEic096(Double.valueOf(eic096));
/* 107 */                     dto.setEic097(Double.valueOf(eic097));
/*     */                     
/* 109 */                     String hql_ace6 = "from Ace6 a where a.id.aac001=:aac001";
/* 110 */                     Query query_ace6 = session.createQuery(hql_ace6);
/* 111 */                     query_ace6.setLong("aac001", aac001.longValue());
/* 112 */                     Ace6 ace6 = (Ace6)query_ace6.uniqueResult();
/* 113 */                     if (ace6 != null) {
/* 114 */                       dto.setFlag("0");
/* 115 */                       dto.setErrorMessage("璇ヤ汉鍛樺凡璋冭繃鏈堝害琛ヨ创");
/* 116 */                       items_back.add(dto);
/*     */                     } else {
/* 118 */                       dto.setEae034s(Double.valueOf(Arith.sub(Arith.sub(dto.getEic095().doubleValue(), eic096), eic097)));
/* 119 */                       dto.setEic099(Double.valueOf(Arith.add(eic098, dto.getEae034s().doubleValue())));
/* 120 */                       int num = 0;
/* 121 */                       if (aae041 != null && !aae041.equals("")) {
/* 122 */                         if (((Ac60)list_ac60.get(0)).getEae007().longValue() >= Integer.parseInt(aae041)) {
/* 123 */                           num = DateUtil.monthsBetween(((Ac60)list_ac60.get(0)).getEae007().intValue(), (new SysCal()).getPjym().intValue()) + 1;
/*     */                         } else {
/* 125 */                           num = DateUtil.monthsBetween(Integer.parseInt(aae041), (new SysCal()).getPjym().intValue()) + 1;
/*     */                         } 
/*     */                       }
/*     */ 
/*     */                       
/* 130 */                       dto.setEic101(Double.valueOf(Arith.mul(dto.getEae034s().doubleValue(), num)));
/*     */                       
/* 132 */                       dto.setEac046(Double.valueOf(Arith.add(dto.getEic100().doubleValue(), dto.getEic101().doubleValue())));
/* 133 */                       dto.setAac001(aac001);
/* 134 */                       dto.setAaz001(aaz001);
/* 135 */                       dto.setFlag("1");
/* 136 */                       items_back.add(dto);
/*     */                     } 
/*     */                   } 
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } else {
/*     */         
/* 146 */         dto.setEae034(((PersonInfoDTO)items.get(j)).getEae034());
/* 147 */         dto.setFlag("0");
/* 148 */         dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭敊璇垨涓嶅畬鏁?);
/* 149 */         items_back.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 153 */     return items_back;
/*     */   }
/*     */   
/*     */   public Aa10 loadEic094(String eic093) throws AppException {
/* 157 */     HBSession sess = HBUtil.getHBSession();
/* 158 */     String hql = "from Aa10 a where a.aaa103='" + eic093 + "' and a.aaa100 in ('EIC090','EIC091','EIC092')";
/* 159 */     Aa10 aa10 = (Aa10)sess.createQuery(hql).uniqueResult();
/* 160 */     if (aa10 == null) {
/* 161 */       return null;
/*     */     }
/* 163 */     return aa10;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public double retrieveBenefit(Long aac001, String aaa036) throws AppException {
/* 171 */     HBSession sess = HBUtil.getHBSession();
/* 172 */     String hql = "";
/* 173 */     if (aaa036 == null) {
/* 174 */       hql = "from Ac61 a where a.aac001=" + aac001 + " and a.aaa036 like '11%' and (a.aae042 is null or a.aae042>=" + (new SysCal()).getPyym() + ")";
/*     */     } else {
/* 176 */       hql = "from Ac61 a where a.aac001=" + aac001 + " and a.aaa036='" + aaa036 + "' and (a.aae042 is null or a.aae042>=" + (new SysCal()).getPyym() + ")";
/*     */     } 
/* 178 */     List<Ac61> ac61List = sess.createQuery(hql).list();
/* 179 */     double aae019 = 0.0D;
/* 180 */     for (Ac61 ac61 : ac61List) {
/* 181 */       aae019 = Arith.add(aae019, ac61.getAae019().doubleValue());
/*     */     }
/* 183 */     return aae019;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 199 */     HBSession sess = HBUtil.getHBSession();
/* 200 */     Ace5 ace5 = new Ace5();
/* 201 */     BeanUtil.propertyCopy(this.benefitBatchAdjustDTO, ace5);
/* 202 */     sess.save(ace5);
/*     */     
/* 204 */     for (BenefitBatchAdjustItemDTO dto : this.items) {
/* 205 */       Ace3Id id = new Ace3Id();
/* 206 */       BeanUtil.propertyCopy(dto, id);
/* 207 */       Ace3 ace3 = new Ace3();
/* 208 */       ace3.setId(id);
/* 209 */       ace3.setEae034(dto.getEae034());
/* 210 */       sess.save(ace3);
/*     */       
/* 212 */       Ace6Id id6 = new Ace6Id();
/* 213 */       BeanUtil.propertyCopy(dto, id6);
/* 214 */       Ace6 ace6 = new Ace6();
/* 215 */       ace6.setId(id6);
/* 216 */       BeanUtil.propertyCopy(dto, ace6);
/* 217 */       sess.save(ace6);
/*     */       
/* 219 */       Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140='11'");
/* 220 */       ic10Query.setLong("aac001", dto.getAac001().longValue());
/* 221 */       Ic10 ic10 = (Ic10)ic10Query.uniqueResult();
/* 222 */       if (dto.getEic102().equals("EIC090")) {
/* 223 */         ic10.setEic090(dto.getEic094());
/* 224 */       } else if (dto.getEic102().equals("EIC091")) {
/* 225 */         ic10.setEic091(dto.getEic094());
/* 226 */       } else if (dto.getEic102().equals("EIC092")) {
/* 227 */         ic10.setEic092(dto.getEic094());
/*     */       } 
/*     */       
/* 230 */       sess.update(ic10);
/* 231 */       sess.flush();
/*     */     } 
/*     */     
/* 234 */     sess.flush();
/*     */ 
/*     */     
/* 237 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 240 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAY.P_BenefitBatAdj_ydbt(?) }");
/* 241 */       proc.setLong(1, this.benefitBatchAdjustDTO.getAaz308().longValue());
/* 242 */       proc.execute();
/* 243 */     } catch (Exception e) {
/* 244 */       throw new AppException("寰呴亣鎵归噺璋冩暣澶辫触", e);
/*     */     } 
/*     */     
/* 247 */     return null;
/*     */   }
/*     */   
/*     */   public BenefitBatchAdjustDTO getBenefitBatchAdjustDTO() {
/* 251 */     return this.benefitBatchAdjustDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitBatchAdjustDTO(BenefitBatchAdjustDTO benefitBatchAdjustDTO) {
/* 255 */     this.benefitBatchAdjustDTO = benefitBatchAdjustDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitBatchAdjustItemDTO> getItems() {
/* 259 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitBatchAdjustItemDTO> items) {
/* 263 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitGovBatchAdjustBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
