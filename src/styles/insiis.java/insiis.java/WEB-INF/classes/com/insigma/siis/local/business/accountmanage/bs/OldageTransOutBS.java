/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAgeTransOutDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldagePayBaseParaDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac27;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.ItemDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic13;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class OldageTransOutBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   private OldAgeTransOutDTO dto;
/*     */   
/*     */   public OldageTransOutBS() {}
/*     */   
/*     */   public OldageTransOutBS(Long aaz002) {
/*  58 */     this.aaz002 = aaz002;
/*     */   }
/*     */   
/*     */   public OldageTransOutBS(Long aaz002, OldAgeTransOutDTO dto) {
/*  62 */     this.aaz002 = aaz002;
/*  63 */     this.dto = dto;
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
/*     */   public KeyAndValueDTO<String, List<KeyAndValueDTO<String, String>>> getCheckPerson(Long aac001) throws AppException {
/*  75 */     KeyAndValueDTO<String, List<KeyAndValueDTO<String, String>>> dto = null;
/*  76 */     List<Long> list_aaz159 = null;
/*  77 */     HBSession session = HBUtil.getHBSession();
/*  78 */     Query query = session.createQuery("from Ac02 where aac001 =:aac001 and aac008 = '4'  and aae140 in ('10','11') ");
/*  79 */     query.setLong("aac001", aac001.longValue());
/*  80 */     List<Ac02> list = query.list();
/*  81 */     if (list == null || list.isEmpty())
/*  82 */       throw new AppException("璇ヤ汉鍛樻病鏈夊彲杞嚭鍏昏€侀櫓绉嶏紝璇锋牳鏌ヨ浜哄憳鐨勫弬淇濅俊鎭紒"); 
/*  83 */     list_aaz159 = new ArrayList<Long>();
/*  84 */     for (int i = 0; i < list.size(); i++) {
/*  85 */       list_aaz159.add(((Ac02)list.get(i)).getAaz159());
/*     */     }
/*  87 */     SQLQuery sqlquery = session.createSQLQuery("Select a.aae140,sbp_public.f_Get_Codeview('AAE140',a.aae140) From ac02 a Where Not exists(Select 1 From ic03 b Where a.aaz159 = b.aaz159 and b.aae160 in ('60','62')) And Not exists(Select 1 From ic05 c Where a.aaz159 = c.aaz159) And a.aaz159 in (:aaz159)");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  92 */     sqlquery.setParameterList("aaz159", list_aaz159);
/*  93 */     Iterator<Object[]> ite = sqlquery.list().iterator();
/*  94 */     if (!ite.hasNext())
/*  95 */       throw new AppException("璇ヤ汉鍛樺凡鍔炵悊杩囧吇鑰佺粓姝竴娆℃€ф敮浠樻垨鍏昏€佸紓鍦拌浆鍑猴紒"); 
/*  96 */     dto = new KeyAndValueDTO();
/*  97 */     Ac01 ac01 = (Ac01)session.get(Ac01.class, aac001);
/*  98 */     if (ac01 == null)
/*  99 */       throw new AppException("鏈壘鍒颁汉鍛樺熀鏈俊鎭紒"); 
/* 100 */     List<KeyAndValueDTO<String, String>> list_aae140 = new ArrayList<KeyAndValueDTO<String, String>>();
/* 101 */     while (ite.hasNext()) {
/* 102 */       KeyAndValueDTO<String, String> dto_aae140 = new KeyAndValueDTO();
/* 103 */       Object[] obj = ite.next();
/* 104 */       dto_aae140.setKey(obj[0].toString());
/* 105 */       dto_aae140.setValue(obj[1].toString());
/* 106 */       list_aae140.add(dto_aae140);
/*     */     } 
/* 108 */     dto.setKey(ac01.getEac165());
/* 109 */     dto.setValue(list_aae140);
/* 110 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private Long getAic001(Long aaz159) throws AppException {
/* 118 */     HBSession session = HBUtil.getHBSession();
/* 119 */     Ac02 ac02 = (Ac02)session.get(Ac02.class, aaz159);
/* 120 */     if (ac02 == null)
/* 121 */       throw new AppException("鎵句笉鍒拌浜哄憳鐨勫弬淇濇。妗?); 
/* 122 */     if (ac02.getAic001() == null)
/* 123 */       ac02.setAic001(Long.valueOf(0L)); 
/* 124 */     return ac02.getAic001();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldAgeTransOutDTO getIncumbencyPersonnelAccount(Long aaz159, Long aac001, String aae140) throws AppException {
/* 135 */     HBSession session = HBUtil.getHBSession();
/* 136 */     OldAgeTransOutDTO dto = new OldAgeTransOutDTO();
/* 137 */     dto.setAaz159(aaz159);
/* 138 */     SQLQuery query = session.createSQLQuery("Select a.aae253+a.aae254+a.aae256+a.aae257 lastyearmoney,  a.aae254+a.aae257  lastyearpersonmoney, a.aae259+a.aae260  lastyearaccrual, a.aae260  lastyearpersonaccrual,  a.aae262+a.aae264+a.eac033+a.eac017+a.eac021+a.eac022  thisyearmoney,  a.aae264+a.eac017+a.eac022  thisyearpersonmoney,  a.eac027+a.eac029+a.eac028+a.eac030 as lateryearmoney,  a.eac028+a.eac030  lateryearpersonmoney, a.aic079+a.eac013+a.eac020 aic079,  a.aic042,a.eac020  From ic02 a Where a.aaz159 = :aaz159 And  a.aae001 = (Select Max(aae001) From ic02 Where aaz159 = :aaz159)");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 147 */     query.setLong("aaz159", aaz159.longValue());
/* 148 */     Object[] obj = (Object[])query.uniqueResult();
/* 149 */     if (obj == null)
/* 150 */       return dto; 
/* 151 */     dto.setLastyearmoney(Double.valueOf(obj[0].toString()));
/* 152 */     dto.setLastyearpersonmoney(Double.valueOf(obj[1].toString()));
/* 153 */     dto.setLastyearaccrual(Double.valueOf(obj[2].toString()));
/* 154 */     dto.setLastyearpersonaccrual(Double.valueOf(obj[3].toString()));
/* 155 */     dto.setThisyearmoney(Double.valueOf(obj[4].toString()));
/* 156 */     dto.setThisyearpersonmoney(Double.valueOf(obj[5].toString()));
/* 157 */     dto.setLateryearmoney(Double.valueOf(obj[6].toString()));
/* 158 */     dto.setLateryearpersonmoney(Double.valueOf(obj[7].toString()));
/* 159 */     dto.setAic079(Long.valueOf(obj[8].toString()));
/* 160 */     dto.setAic042(Long.valueOf(obj[9].toString()));
/* 161 */     dto.setEac020(Long.valueOf(obj[10].toString()));
/* 162 */     dto.setAic001(getAic001(aaz159));
/* 163 */     if ("10".equals(aae140)) {
/* 164 */       query = session.createSQLQuery("select nvl(sum(eac003),0) from ic13 where aac001 = :aac001 and aae001<1996 ");
/* 165 */       query.setLong("aac001", aac001.longValue());
/* 166 */       Object eac003 = query.uniqueResult();
/* 167 */       dto.setAic042(Long.valueOf(dto.getAic042().longValue() + Long.valueOf(eac003.toString()).longValue()));
/*     */     } 
/* 169 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Ac43> beforeAccount(Long aaz159) throws AppException {
/* 180 */     List<Long> list_aaz223 = new ArrayList<Long>();
/* 181 */     List<Ac43> list_ac43 = null;
/* 182 */     HBSession session = HBUtil.getHBSession();
/* 183 */     SQLQuery query = session.createSQLQuery("Select aaz223 From ac43 Where Aaz159 = :aaz159 And aae078 = '0' and eac002 = '0' and aae017 = '0' And aae140 in ('10','11') And  Aae003 >Sbp_Public.f_Add_Month(Sbp_Public.f_Get_Yearmonth(Sysdate, 1),-1 *Sbp_Public.f_Get_Policypara('JFDZZHYS'))");
/*     */ 
/*     */ 
/*     */     
/* 187 */     query.setLong("aaz159", aaz159.longValue());
/* 188 */     Iterator ite = query.list().iterator();
/* 189 */     while (ite.hasNext()) {
/* 190 */       Object aaz223 = ite.next();
/* 191 */       list_aaz223.add(Long.valueOf(aaz223.toString()));
/*     */     } 
/* 193 */     if (list_aaz223 != null && !list_aaz223.isEmpty()) {
/* 194 */       Query query_ac43 = session.createQuery("select a from Ac43 a where a.aaz223 in (:aaz223)");
/* 195 */       query_ac43.setParameterList("aaz223", list_aaz223);
/* 196 */       list_ac43 = query_ac43.list();
/* 197 */       if (list_ac43 != null && !list_ac43.isEmpty()) {
/* 198 */         for (int i = 0; i < list_ac43.size(); i++) {
/* 199 */           ((Ac43)list_ac43.get(i)).setAae078("3");
/* 200 */           session.update(list_ac43.get(i));
/*     */         } 
/*     */       }
/*     */     } 
/* 204 */     session.flush();
/* 205 */     return list_ac43;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getUniformRaise(Long aaz159, String eac040, String eac165) throws AppException {
/* 216 */     Double uniformraise = Double.valueOf(0.0D);
/* 217 */     HBSession session = HBUtil.getHBSession();
/* 218 */     SQLQuery query = null;
/* 219 */     if ("6".equals(eac040) && "0".equals(eac165)) {
/* 220 */       query = session.createSQLQuery("select round(sum(nvl(a.aic080,0)+nvl(a.eac012,0))*0.12,2) from Ic02 a where a.aaz159 = :aaz159");
/* 221 */       query.setLong("aaz159", aaz159.longValue());
/* 222 */       Object obj = query.uniqueResult();
/* 223 */       if (obj != null)
/* 224 */         uniformraise = Double.valueOf(obj.toString()); 
/* 225 */     } else if ("6".equals(eac040) && "1".equals(eac165)) {
/* 226 */       List<Ac43> list_ac43 = beforeAccount(aaz159);
/* 227 */       query = session.createSQLQuery("select nvl(sum(a.aae020-a.aae021+a.aae022-a.aae023),0) from ac43 a where a.aaz159 = :aaz159 and a.eac002 = '0' and a.aae017 = '0'  and a.aae078<>'0'");
/* 228 */       query.setLong("aaz159", aaz159.longValue());
/* 229 */       Object obj = query.uniqueResult();
/* 230 */       if (obj != null)
/* 231 */         uniformraise = Double.valueOf(obj.toString()); 
/* 232 */       if (list_ac43 != null && !list_ac43.isEmpty()) {
/* 233 */         for (int i = 0; i < list_ac43.size(); i++) {
/* 234 */           ((Ac43)list_ac43.get(i)).setAae078("0");
/* 235 */           session.update(list_ac43.get(i));
/*     */         } 
/* 237 */         session.flush();
/*     */       } 
/*     */     } 
/* 240 */     return uniformraise;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldagePayBaseParaDTO> getOldAgePayBaseInfo(Long aac001) throws AppException {
/* 251 */     HBSession session = HBUtil.getHBSession();
/* 252 */     List<OldagePayBaseParaDTO> list = null;
/* 253 */     Query query = session.createQuery("select a from Ic13 a where a.id.aac001 = :aac001");
/* 254 */     query.setLong("aac001", aac001.longValue());
/* 255 */     List<Ic13> list_ic13 = query.list();
/* 256 */     if (list_ic13 == null && list_ic13.isEmpty())
/* 257 */       return null; 
/* 258 */     list = new ArrayList<OldagePayBaseParaDTO>();
/* 259 */     for (int i = 0; i < list_ic13.size(); i++) {
/* 260 */       OldagePayBaseParaDTO dto = new OldagePayBaseParaDTO();
/* 261 */       CopyEventBeanExtends.copy(list_ic13.get(i), dto);
/* 262 */       dto.setAac001(aac001);
/* 263 */       dto.setAae001(((Ic13)list_ic13.get(i)).getId().getAae001());
/* 264 */       list.add(dto);
/*     */     } 
/* 266 */     return list;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/* 271 */     HBSession session = HBUtil.getHBSession();
/* 272 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 273 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 274 */     eventDto.setAaz002(this.aaz002);
/* 275 */     eventDto.setAaz309("Ac27");
/*     */     try {
/* 277 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 278 */     } catch (Exception e) {
/* 279 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */     } 
/* 281 */     Long aae035 = DateUtil.sysDateToNum();
/* 282 */     Ic03 ic03 = new Ic03();
/* 283 */     Ac27 ac27 = new Ac27();
/* 284 */     ac27.setAaz308(aaz308);
/* 285 */     ac27.setAae035(aae035);
/* 286 */     ic03.setAaz308(aaz308);
/* 287 */     CopyEventBeanExtends.copy(this.dto, ac27);
/* 288 */     CopyEventBeanExtends.copy(this.dto, ic03);
/* 289 */     ic03.setAaz259(Long.valueOf(HBUtil.getSequence("SQ_AAZ259")));
/* 290 */     ic03.setAae200(this.dto.getAic001());
/* 291 */     ic03.setAae033(this.dto.getLasttime());
/* 292 */     ic03.setAae035(aae035);
/* 293 */     ic03.setAae201(this.dto.getAic042());
/* 294 */     ic03.setAae256(Double.valueOf(Arith.sub(this.dto.getThisyearmoney().doubleValue(), this.dto.getThisyearpersonmoney().doubleValue())));
/* 295 */     ic03.setAae257(this.dto.getThisyearpersonmoney());
/* 296 */     ic03.setAae153(Double.valueOf(Arith.sub(this.dto.getLastyearmoney().doubleValue(), this.dto.getLastyearpersonmoney().doubleValue())));
/* 297 */     ic03.setAae254(this.dto.getLastyearpersonmoney());
/* 298 */     ic03.setAae259(Double.valueOf(Arith.sub(this.dto.getLastyearaccrual().doubleValue(), this.dto.getLastyearpersonaccrual().doubleValue())));
/* 299 */     ic03.setAae260(this.dto.getLastyearpersonaccrual());
/* 300 */     ic03.setAic099(this.dto.getLateryearpersonmoney());
/* 301 */     ic03.setAic100(Double.valueOf(Arith.sub(this.dto.getLateryearmoney().doubleValue(), this.dto.getLateryearpersonmoney().doubleValue())));
/* 302 */     ic03.setAic102(this.dto.getZyze());
/* 303 */     ic03.setAic334(this.dto.getTcbf());
/* 304 */     ic03.setAaz002(this.aaz002);
/* 305 */     ic03.setAae036(HBUtil.getSysdate());
/* 306 */     ic03.setAae011(aae011);
/* 307 */     ic03.setEad001(Long.valueOf(0L));
/* 308 */     ic03.setAaz001(getAaz001(this.dto.getAaz159(), this.dto.getAac001(), this.dto.getAae140()));
/* 309 */     session.save(ac27);
/* 310 */     session.save(ic03);
/* 311 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   private Long getAaz001(Long aaz159, Long aac001, String aae140) throws AppException {
/* 315 */     HBSession session = HBUtil.getHBSession();
/* 316 */     SQLQuery query = null;
/* 317 */     Object obj = null;
/* 318 */     query = session.createSQLQuery("select a.aaz001 from Ac20 a where a.aaz159 = :aaz159");
/* 319 */     query.setLong("aaz159", aaz159.longValue());
/* 320 */     obj = query.uniqueResult();
/* 321 */     if (obj != null)
/* 322 */       return Long.valueOf(obj.toString()); 
/* 323 */     query = session.createSQLQuery("select a.aaz001 from Ac25 a where a.aaz159 = :aaz159");
/* 324 */     query.setLong("aaz159", aaz159.longValue());
/* 325 */     obj = query.uniqueResult();
/* 326 */     if (obj != null)
/* 327 */       return Long.valueOf(obj.toString()); 
/* 328 */     query = session.createSQLQuery("select aaz001 from Ica5  where aae001 =(select max(a.aae001) from Ica5 a where a.aac001 = :aac001 and a.aae140 = :aae140) and aac001 = :aac001 and aae140 = :aae140");
/*     */ 
/*     */     
/* 331 */     query.setLong("aac001", aac001.longValue());
/* 332 */     query.setString("aae140", aae140);
/* 333 */     obj = query.uniqueResult();
/* 334 */     if (obj != null)
/* 335 */       return Long.valueOf(obj.toString()); 
/* 336 */     return Long.valueOf(0L);
/*     */   }
/*     */   
/*     */   public OldAgeTransOutDTO getTransinformation(String aac078, String aae140) throws AppException {
/* 340 */     OldAgeTransOutDTO outDTO = new OldAgeTransOutDTO();
/* 341 */     HBSession session = HBUtil.getHBSession();
/* 342 */     SQLQuery query = null;
/* 343 */     query = session.createSQLQuery("select aae008 ,aae009 from ad11 where ead001 = (select ead001 from (select ead001 from ad11 where aae010 = :aac078 order by ead001 desc) where rownum =1)");
/*     */     
/* 345 */     query.setString("aac078", aac078);
/* 346 */     Object[] obj = (Object[])query.uniqueResult();
/* 347 */     if (obj == null) {
/* 348 */       return outDTO;
/*     */     }
/* 350 */     if (obj[0] != null) {
/* 351 */       outDTO.setAac080(obj[0].toString());
/*     */     }
/* 353 */     if (obj[1] != null) {
/* 354 */       outDTO.setEac073(obj[1].toString());
/*     */     }
/* 356 */     return outDTO;
/*     */   }
/*     */   
/*     */   public void audit() throws AppException {
/* 360 */     HBSession session = HBUtil.getHBSession();
/* 361 */     Query query = session.createQuery("select a from Ic03 a where a.aaz002=:aaz002");
/* 362 */     query.setLong("aaz002", this.aaz002.longValue());
/* 363 */     Object obj = query.uniqueResult();
/* 364 */     if (obj == null)
/* 365 */       throw new AppException("鏈壘鍒板吇鑰佽浆鍑轰簨浠讹細AAZ002=" + this.aaz002); 
/* 366 */     Ic03 ic03 = (Ic03)obj;
/* 367 */     Ac01 ac01 = (Ac01)session.load(Ac01.class, ic03.getAac001());
/* 368 */     Ab01 ab01 = (Ab01)session.load(Ab01.class, ic03.getAaz001());
/* 369 */     Ae10 ae10 = (Ae10)session.load(Ae10.class, ic03.getAaz001());
/* 370 */     ac01.setEac165(ic03.getEac165());
/* 371 */     session.update(ac01);
/* 372 */     Ae02 ae02 = (Ae02)session.load(Ae02.class, ic03.getAaz002());
/* 373 */     FinancePayDTO ft = new FinancePayDTO();
/* 374 */     ft.setAaa121(ae02.getAaa121());
/* 375 */     ft.setAac001(ic03.getAac001());
/* 376 */     ft.setAae002((new SysCal()).getOpym());
/* 377 */     ft.setAae008(ic03.getAac080());
/* 378 */     ft.setAae009(ic03.getEac073());
/* 379 */     ft.setAae010(ic03.getAac078());
/* 380 */     ft.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 381 */     ft.setAae145("21");
/* 382 */     ft.setAaz001(ic03.getAaz001());
/* 383 */     ft.setAaz002(ic03.getAaz002());
/* 384 */     ft.setEad031(Double.valueOf(ic03.getAic102().doubleValue()));
/* 385 */     List<ItemDTO> fundList = new ArrayList<ItemDTO>();
/* 386 */     ItemDTO fp = new ItemDTO();
/* 387 */     if (ae02.getAaa121().equalsIgnoreCase("A20027") || ae02.getAaa121().equalsIgnoreCase("A20029")) {
/* 388 */       fp.setAaa157("100031");
/*     */     } else {
/* 390 */       fp.setAaa157("110033");
/*     */     } 
/* 392 */     fp.setEad018(Double.valueOf(ic03.getAic102().doubleValue()));
/* 393 */     fundList.add(fp);
/*     */     
/* 395 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 396 */     fpa.setAac003(ac01.getAac003());
/* 397 */     fpa.setAab004(ae10.getAab004());
/* 398 */     fpa.setAaz159(ic03.getAaz159());
/* 399 */     fpa.setAab001(ab01.getAab001());
/* 400 */     fpa.setEac001(ac01.getEac001());
/* 401 */     fpa.setAab019(ab01.getAab019());
/* 402 */     JSONObject jsonin = JSONObject.fromObject(ft);
/* 403 */     StringBuffer sb = new StringBuffer();
/* 404 */     sb.append(jsonin.toString());
/* 405 */     sb.append(";");
/* 406 */     JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 407 */     sb.append(jsonarr.toString());
/* 408 */     sb.append(";");
/* 409 */     jsonin = JSONObject.fromObject(fpa);
/* 410 */     sb.append(jsonin.toString());
/*     */     
/* 412 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 413 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 414 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 415 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/* 417 */     Long ead001 = Long.valueOf(jsonobj.getLong("ead001"));
/* 418 */     ic03.setEad001(ead001);
/* 419 */     session.update(ic03);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\OldageTransOutBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
