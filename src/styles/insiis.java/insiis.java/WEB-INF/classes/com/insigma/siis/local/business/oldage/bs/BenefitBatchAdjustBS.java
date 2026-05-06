/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace3Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ace5;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchAdjustItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BenefitBatchAdjustBS
/*     */   extends BSSupport implements IEvent {
/*     */   private BenefitBatchAdjustDTO benefitBatchAdjustDTO;
/*  33 */   private List<BenefitBatchAdjustItemDTO> items = new ArrayList<BenefitBatchAdjustItemDTO>();
/*     */   
/*     */   public BenefitBatchAdjustDTO getBenefitBatchAdjustDTO() {
/*  36 */     return this.benefitBatchAdjustDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitBatchAdjustDTO(BenefitBatchAdjustDTO benefitBatchAdjustDTO) {
/*  40 */     this.benefitBatchAdjustDTO = benefitBatchAdjustDTO;
/*     */   }
/*     */   
/*     */   public List<BenefitBatchAdjustItemDTO> getItems() {
/*  44 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitBatchAdjustItemDTO> items) {
/*  48 */     this.items = items;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkAlreadyConfirm(Long aaz001, String eae003, String aaa036) throws AppException {
/*  58 */     HBSession session = HBUtil.getHBSession();
/*  59 */     String hql = "from Ace5 a where a.aaz001=:aaz001 and a.eae003=:eae003 and a.aae002=:aae002 and a.aaa036=:aaa036";
/*  60 */     Query query = session.createQuery(hql);
/*  61 */     query.setLong("aaz001", aaz001.longValue());
/*  62 */     query.setString("eae003", eae003);
/*  63 */     query.setString("aaa036", aaa036);
/*  64 */     query.setLong("aae002", (new SysCal()).getPyym().longValue());
/*  65 */     List<Ace5> list = query.list();
/*     */     
/*  67 */     if (list.size() > 0) {
/*  68 */       throw new AppException("璇ュ崟浣嶅湪鈥? + (new SysCal()).getPyym() + "鈥濆凡缁忓姙鐞嗚繃鏀跨瓥鎬ц皟璧勶紒");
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
/*     */   public List<BenefitItemDTO> loadAllBenefitItem(BenefitItemDTO benefitItemDTO) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  82 */     StringBuffer hql_str = new StringBuffer("from Aa17 a where 1=1");
/*  83 */     if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/*  84 */       hql_str.append(" and a.aaa037=:aaa037");
/*     */     }
/*  86 */     if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/*  87 */       hql_str.append(" and a.aaa036=:aaa036");
/*     */     }
/*  89 */     if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/*  90 */       hql_str.append(" and a.eae003=:eae003");
/*     */     }
/*     */     
/*  93 */     hql_str.append(" order by a.aaa036");
/*     */     
/*  95 */     String hql = hql_str.toString();
/*  96 */     Query query = sess.createQuery(hql);
/*     */     
/*  98 */     if (benefitItemDTO.getAaa037() != null && !benefitItemDTO.getAaa037().equals("")) {
/*  99 */       query.setString("aaa037", benefitItemDTO.getAaa037());
/*     */     }
/* 101 */     if (benefitItemDTO.getAaa036() != null && !benefitItemDTO.getAaa036().equals("")) {
/* 102 */       query.setString("aaa036", benefitItemDTO.getAaa036());
/*     */     }
/* 104 */     if (benefitItemDTO.getEae003() != null && !benefitItemDTO.getEae003().equals("")) {
/* 105 */       query.setString("eae003", benefitItemDTO.getEae003());
/*     */     }
/*     */     
/* 108 */     List<Aa17> list = query.list();
/*     */     
/* 110 */     if (list == null || list.isEmpty()) {
/* 111 */       throw new AppException("娌℃湁浠ｇ爜涓衡€? + benefitItemDTO.getAaa036() + "鈥濈殑寰呴亣椤圭洰锛?);
/*     */     }
/*     */     
/* 114 */     List<BenefitItemDTO> items = new ArrayList<BenefitItemDTO>();
/* 115 */     BenefitItemDTO dto = null;
/* 116 */     for (Aa17 a : list) {
/* 117 */       dto = new BenefitItemDTO();
/* 118 */       BeanUtil.propertyCopy(a, dto);
/* 119 */       items.add(dto);
/*     */     } 
/*     */     
/* 122 */     return items;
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
/*     */   public List<PersonInfoDTO> searchPersonInfo(Long aaz001, String eae003, String aaa036) throws AppException {
/* 134 */     HBSession sess = HBUtil.getHBSession();
/* 135 */     StringBuffer sb = new StringBuffer();
/* 136 */     sb.append("select ac01.eac001,ac01.aac003,ac01.aac004,ac01.aae135,ac01.aac007,ac01.aac001,ac60.eae007,round((nvl(ic10.aae200,0)+nvl(ic10.aae201,0))/12,2) aae200,round(nvl(ac61.aae019,0)/12,2) aae019 from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ic10 ic10,Ac61 ac61 ");
/* 137 */     sb.append("where ac01.aac001=ac60.aac001 and ac60.aac001=ic10.aac001(+) ");
/* 138 */     sb.append("and ac60.aac001 not in (select b.aac001 from (select aaz308,aae002,eae003,aaa036 from ace2 union all select aaz308,aae002,eae003,aaa036 from ace5) a,ace3 b where a.aaz308=b.aaz308 and a.aae002=");
/* 139 */     sb.append((new SysCal()).getPyym());
/* 140 */     sb.append(" and a.eae003='");
/* 141 */     sb.append(eae003);
/* 142 */     sb.append("' and a.aaa036='");
/* 143 */     sb.append(aaa036);
/* 144 */     sb.append("') ");
/* 145 */     sb.append("and ic10.aae140='");
/* 146 */     sb.append(eae003);
/* 147 */     sb.append("' and ac60.eae003='");
/* 148 */     sb.append(eae003);
/* 149 */     sb.append("' and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ac60.aaz001=");
/* 150 */     sb.append(aaz001);
/* 151 */     sb.append(" and ac60.aac001=ac61.aac001(+) and ac61.aaa036(+)='");
/* 152 */     sb.append(aaa036);
/* 153 */     sb.append("' order by ac01.aac003");
/*     */ 
/*     */ 
/*     */     
/* 157 */     List<PersonInfoDTO> items = new ArrayList<PersonInfoDTO>();
/* 158 */     PersonInfoDTO dto = null;
/*     */     
/* 160 */     CommonQueryBS query = new CommonQueryBS();
/* 161 */     query.setConnection(sess.connection());
/* 162 */     query.setQuerySQL(sb.toString());
/* 163 */     Vector<?> vector = query.query();
/* 164 */     Iterator<?> iterator = vector.iterator();
/* 165 */     while (iterator.hasNext()) {
/* 166 */       HashMap tmp = (HashMap)iterator.next();
/* 167 */       dto = new PersonInfoDTO();
/* 168 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 169 */       items.add(dto);
/*     */     } 
/* 171 */     return items;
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
/*     */ 
/*     */   
/*     */   public List<PersonInfoDTO> searchPersonInfoDepend(Long aaz001, String eae003, String aaa036, String eac049, String aae144, String aae019s) throws AppException {
/* 205 */     HBSession sess = HBUtil.getHBSession();
/* 206 */     StringBuffer sb = new StringBuffer();
/* 207 */     sb.append("select ac01.eac001,ac01.aac003,ac01.aac004,ac01.aae135,ac01.aac007,ac01.aac001,ac60.eae007,0 aae200,ac61.aae019 from Ac01 ac01,Ac60 ac60,Ab01 ab01,Ac62 ac62,Ac61 ac61 ");
/* 208 */     sb.append("where ac01.aac001=ac60.aac001 and ac60.aac001=ac62.aac001(+) ");
/* 209 */     sb.append("and ac60.aac001 not in (select b.aac001 from (select aaz308,aae002,eae003,aaa036 from ace2 union all select aaz308,aae002,eae003,aaa036 from ace5) a,ace3 b where a.aaz308=b.aaz308 and a.aae002=");
/* 210 */     sb.append((new SysCal()).getPyym());
/* 211 */     sb.append(" and a.eae003='");
/* 212 */     sb.append(eae003);
/* 213 */     sb.append("' and a.aaa036='");
/* 214 */     sb.append(aaa036);
/* 215 */     sb.append("') ");
/* 216 */     if (eae003.equals("91")) {
/* 217 */       sb.append("and ac62.aae140='10' and ac60.eae003='91");
/* 218 */     } else if (eae003.equals("92")) {
/* 219 */       sb.append("and ac62.aae140='11' and ac60.eae003='92");
/* 220 */     } else if (eae003.equals("93")) {
/* 221 */       sb.append("and ac62.aae140='30' and ac60.eae003='93");
/*     */     } 
/* 223 */     sb.append("' and ac60.aae116='0' and ac60.aaz001=ab01.aaz001 and ac60.aaz001=");
/* 224 */     sb.append(aaz001);
/* 225 */     sb.append(" and ac60.aac001=ac61.aac001(+) and ac61.aaa036(+)='");
/* 226 */     sb.append(aaa036);
/* 227 */     sb.append("'");
/* 228 */     if (eac049 != null && !eac049.equals("")) {
/* 229 */       sb.append(" and ac62.eac049='");
/* 230 */       sb.append(eac049);
/* 231 */       sb.append("'");
/*     */     } 
/* 233 */     if (aae144 != null && !aae144.equals("")) {
/* 234 */       sb.append("' and ac62.aae144='");
/* 235 */       sb.append(aae144);
/* 236 */       sb.append("'");
/*     */     } 
/* 238 */     if (aae019s != null && !aae019s.equals("")) {
/* 239 */       sb.append(" and ac61.aae019=");
/* 240 */       sb.append(aae019s);
/*     */     } 
/* 242 */     sb.append(" order by ac01.aac003");
/*     */ 
/*     */ 
/*     */     
/* 246 */     List<PersonInfoDTO> items = new ArrayList<PersonInfoDTO>();
/* 247 */     PersonInfoDTO dto = null;
/*     */     
/* 249 */     CommonQueryBS query = new CommonQueryBS();
/* 250 */     query.setConnection(sess.connection());
/* 251 */     query.setQuerySQL(sb.toString());
/* 252 */     Vector<?> vector = query.query();
/* 253 */     Iterator<?> iterator = vector.iterator();
/* 254 */     while (iterator.hasNext()) {
/* 255 */       HashMap tmp = (HashMap)iterator.next();
/* 256 */       dto = new PersonInfoDTO();
/* 257 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 258 */       items.add(dto);
/*     */     } 
/* 260 */     return items;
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
/*     */   
/*     */   public Object save() throws AppException {
/* 277 */     HBSession sess = HBUtil.getHBSession();
/* 278 */     Ace5 ace5 = new Ace5();
/* 279 */     BeanUtil.propertyCopy(this.benefitBatchAdjustDTO, ace5);
/* 280 */     sess.save(ace5);
/*     */     
/* 282 */     for (BenefitBatchAdjustItemDTO dto : this.items) {
/* 283 */       Ace3Id id = new Ace3Id();
/* 284 */       BeanUtil.propertyCopy(dto, id);
/* 285 */       Ace3 ace3 = new Ace3();
/* 286 */       ace3.setId(id);
/* 287 */       ace3.setEae034(dto.getEae034());
/* 288 */       sess.save(ace3);
/*     */     } 
/*     */     
/* 291 */     sess.flush();
/*     */ 
/*     */     
/* 294 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 297 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAY.P_BenefitBatAdj(?) }");
/* 298 */       proc.setLong(1, this.benefitBatchAdjustDTO.getAaz308().longValue());
/* 299 */       proc.execute();
/* 300 */     } catch (Exception e) {
/* 301 */       throw new AppException("寰呴亣鎵归噺璋冩暣澶辫触", e);
/*     */     } 
/*     */     
/* 304 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInfoDTO> checkAccountInfoIsRight(List<PersonInfoDTO> items, String eae003, String aaa036, Long aaz001) throws AppException {
/* 313 */     List<PersonInfoDTO> items_back = new ArrayList<PersonInfoDTO>();
/* 314 */     HBSession session = HBUtil.getHBSession();
/* 315 */     for (int j = 0; j < items.size(); j++) {
/* 316 */       PersonInfoDTO dto = items.get(j);
/* 317 */       if (dto.getAae135() != null && !dto.getAae135().equals("") && dto.getAac003() != null && !dto.getAac003().equals("") && dto.getEac001() != null && !dto.getEac001().equals("") && dto.getEae034() != null && (new Double(dto.getEae034())).doubleValue() >= 0.0D) {
/* 318 */         StringBuffer sb = new StringBuffer("from Ac01 a where a.eac001=:eac001 and a.aac003=:aac003 and a.aae135=:aae135");
/* 319 */         String hql = sb.toString();
/* 320 */         Query query = session.createQuery(hql);
/* 321 */         query.setString("eac001", dto.getEac001());
/* 322 */         query.setString("aac003", dto.getAac003());
/* 323 */         query.setString("aae135", dto.getAae135());
/* 324 */         List<Ac01> list_ac01 = query.list();
/* 325 */         if (list_ac01 == null || list_ac01.isEmpty()) {
/* 326 */           dto.setFlag("0");
/* 327 */           dto.setErrorMessage("绯荤粺涓浜哄憳涓嶅瓨鍦?);
/* 328 */           items_back.add(dto);
/*     */         } else {
/* 330 */           List<PersonInfoDTO> list1 = searchPersonInfo(aaz001, eae003, aaa036);
/* 331 */           PersonInfoDTO dto1 = new PersonInfoDTO();
/* 332 */           boolean aa = false;
/* 333 */           Long aac001_1 = ((Ac01)list_ac01.get(0)).getAac001();
/* 334 */           for (int k = 0; k < list1.size(); k++) {
/* 335 */             Long aac001_2 = ((PersonInfoDTO)list1.get(k)).getAac001();
/* 336 */             if (aac001_2.equals(aac001_1)) {
/* 337 */               dto1 = list1.get(k);
/* 338 */               aa = true;
/*     */               break;
/*     */             } 
/*     */           } 
/* 342 */           if (aa) {
/* 343 */             dto.setFlag("1");
/* 344 */             dto.setAac001(dto1.getAac001());
/* 345 */             dto.setAaz001(dto1.getAaz001());
/* 346 */             dto.setEac001(dto1.getEac001());
/* 347 */             dto.setAac003(dto1.getAac003());
/* 348 */             dto.setAac004(dto1.getAac004());
/* 349 */             dto.setAae135(dto1.getAae135());
/* 350 */             dto.setAac007(dto1.getAac007());
/* 351 */             dto.setAae200(dto1.getAae200());
/* 352 */             dto.setAae019(dto1.getAae019());
/* 353 */             dto.setEae007(dto1.getEae007());
/* 354 */             dto.setEae034(dto.getEae034());
/* 355 */             items_back.add(dto);
/*     */           } else {
/* 357 */             dto.setFlag("0");
/* 358 */             dto.setErrorMessage("璇ュ崟浣嶄笅璇ヤ汉鍛樹笉瀛樺湪");
/* 359 */             items_back.add(dto);
/*     */           } 
/*     */         } 
/*     */       } else {
/* 363 */         dto.setEae034(((PersonInfoDTO)items.get(j)).getEae034());
/* 364 */         dto.setFlag("0");
/* 365 */         dto.setErrorMessage("鎻愪緵鐨勪汉鍛樹俊鎭敊璇垨涓嶅畬鏁?);
/* 366 */         items_back.add(dto);
/*     */       } 
/*     */     } 
/* 369 */     return items_back;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\BenefitBatchAdjustBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
