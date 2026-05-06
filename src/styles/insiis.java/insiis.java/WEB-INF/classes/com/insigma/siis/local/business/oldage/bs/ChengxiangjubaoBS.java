/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icnd;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn8;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn8Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn9;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn9Id;
/*     */ import com.insigma.siis.local.module.oldagemgmt.chengxiangjubao.Icn8DTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.chengxiangjubao.chengxiangjubaoDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChengxiangjubaoBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Aa02> getAa02(String aaa042) throws AppException {
/*  53 */     StringBuffer sql = new StringBuffer();
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     sql.append("select a.* from Aa02 a where eaa022 in('1201','1701','1702') and  eaa021 like '%" + 
/*  56 */         aaa042 + "%' order by a.eaa022");
/*  57 */     CommonQueryBS query = new CommonQueryBS();
/*  58 */     query.setConnection(sess.connection());
/*  59 */     query.setQuerySQL(sql.toString());
/*  60 */     Vector<?> vector = query.query();
/*  61 */     Iterator<?> iterator = vector.iterator();
/*  62 */     List<Aa02> list = new ArrayList<Aa02>();
/*  63 */     if (iterator.hasNext()) {
/*  64 */       while (iterator.hasNext()) {
/*  65 */         HashMap tmp = (HashMap)iterator.next();
/*  66 */         Aa02 dto = new Aa02();
/*  67 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  68 */         list.add(dto);
/*     */       } 
/*     */     } else {
/*  71 */       throw new AppException("涓嶅瓨鍦ㄨ骞寸殑杩涘叆骞村害棰濆害");
/*     */     } 
/*  73 */     return list;
/*     */   }
/*     */   
/*     */   public int icn8info(Long aac001, String enc001) throws AppException {
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     Query query_icn8 = sess.createQuery("from Icn8 where aac001 =:aac001 and enc001 =:enc001");
/*  79 */     query_icn8.setLong("aac001", aac001.longValue());
/*  80 */     query_icn8.setString("enc001", enc001);
/*  81 */     List<Icn8> list_icn8 = query_icn8.list();
/*  82 */     if (list_icn8 == null || list_icn8.isEmpty()) {
/*  83 */       return 1;
/*     */     }
/*  85 */     return 2;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Icn8DTO> geticn8(Long aac001) throws AppException {
/*  91 */     HBSession sess = HBUtil.getHBSession();
/*  92 */     List<Icn8DTO> icn8lst = new ArrayList<Icn8DTO>();
/*  93 */     Query query_icn8 = sess.createQuery(" from Icn8 where aac001 =:aac001 ");
/*  94 */     query_icn8.setLong("aac001", aac001.longValue());
/*  95 */     List<Icn8> list_icn8 = query_icn8.list();
/*  96 */     for (int i = 0; i < list_icn8.size(); i++) {
/*  97 */       Icn8DTO dto = new Icn8DTO();
/*  98 */       Icn8 icn8 = list_icn8.get(i);
/*  99 */       CopyEventBeanExtends.copy(icn8, dto);
/* 100 */       dto.setEnc001(icn8.getId().getEnc001());
/* 101 */       dto.setAae007(icn8.getId().getAae007());
/* 102 */       dto.setAae008(icn8.getId().getAae008());
/* 103 */       dto.setAac001(icn8.getId().getAac001());
/* 104 */       icn8lst.add(dto);
/*     */     } 
/* 106 */     return icn8lst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac02> getAc02(Long aac001) throws AppException {
/* 112 */     StringBuffer sql = new StringBuffer();
/* 113 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 115 */     sql.append("select *銆€from ac02 where aac008='1' and aae140 in('12','17') and aac001 ='" + aac001 + "'");
/* 116 */     CommonQueryBS query = new CommonQueryBS();
/* 117 */     query.setConnection(sess.connection());
/* 118 */     query.setQuerySQL(sql.toString());
/* 119 */     Vector<?> vector = query.query();
/* 120 */     Iterator<?> iterator = vector.iterator();
/* 121 */     List<Ac02> list = new ArrayList<Ac02>();
/* 122 */     if (iterator.hasNext()) {
/* 123 */       while (iterator.hasNext()) {
/* 124 */         HashMap tmp = (HashMap)iterator.next();
/* 125 */         Ac02 dto = new Ac02();
/* 126 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 127 */         list.add(dto);
/*     */       } 
/*     */     } else {
/* 130 */       throw new AppException("鏈壘鍒拌浜哄憳鐨勫煄涔″眳淇濆弬淇濅俊鎭?);
/*     */     } 
/*     */     
/* 133 */     Query query_ac02 = sess.createQuery("from Ac02 where aae140='10' and aac008 ='1' and aac001 = :aac001 ");
/* 134 */     query_ac02.setLong("aac001", aac001.longValue());
/* 135 */     List<Ac02> list_ac02 = query_ac02.list();
/* 136 */     if (list_ac02 != null && !list_ac02.isEmpty()) {
/* 137 */       throw new AppException("璇ヤ汉鍛樺弬鍔犱紒涓氬吇鑰?涓嶈兘鍙傚姞222鍙锋枃浠?);
/*     */     }
/* 139 */     Query query_ac60 = sess.createQuery("from Ac60 where eae003 ='10'   and aac001 = :aac001 ");
/* 140 */     query_ac60.setLong("aac001", aac001.longValue());
/* 141 */     List<Ac60> list_ac60 = query_ac60.list();
/* 142 */     if (list_ac60 != null && !list_ac60.isEmpty()) {
/* 143 */       throw new AppException("璇ヤ汉鍛橀鍙栦紒涓氬吇鑰侀噾,涓嶈兘鍙傚姞222鍙锋枃浠?);
/*     */     }
/*     */     
/* 146 */     return list;
/*     */   }
/*     */   
/*     */   public Long getEac003(Long aac001, String aae140) throws AppException {
/* 150 */     HBSession sess = HBUtil.getHBSession();
/* 151 */     Query query_ac43 = sess.createQuery("from Ac43 ac43 where ac43.aac001 =:aac001 and ac43.aae140 =:aae140");
/* 152 */     query_ac43.setLong("aac001", aac001.longValue());
/* 153 */     query_ac43.setString("aae140", aae140);
/* 154 */     List<Ac43> list_ac43 = query_ac43.list();
/* 155 */     Long eac003 = Long.valueOf(0L);
/* 156 */     for (int i = 0; i < list_ac43.size(); i++) {
/* 157 */       eac003 = Long.valueOf(eac003.longValue() + ((Ac43)list_ac43.get(i)).getEac003().longValue());
/*     */     }
/* 159 */     return Long.valueOf(eac003.longValue() / 12L);
/*     */   }
/*     */   
/*     */   public void update(chengxiangjubaoDTO cxjbdto) throws AppException {
/* 163 */     HBSession sess = HBUtil.getHBSession();
/* 164 */     Long aae002 = (new SysCal()).getOpym();
/* 165 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 166 */     Date date = new Date();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 171 */     Query query_icn8 = sess.createQuery("from Icn8 where aac001 =:aac001 and enc001 =:enc001 and aae007=:aae007 and aae008=:aae008");
/* 172 */     query_icn8.setLong("aac001", cxjbdto.getAac001().longValue());
/* 173 */     query_icn8.setString("enc001", cxjbdto.getEnc001old());
/* 174 */     query_icn8.setString("aae007", cxjbdto.getAaa040begold());
/* 175 */     query_icn8.setString("aae008", cxjbdto.getAaa040endold());
/*     */     
/* 177 */     Icn8 icn8 = (Icn8)query_icn8.uniqueResult();
/*     */     
/* 179 */     sess.delete(icn8);
/* 180 */     Icn8Id icn8idlst = new Icn8Id();
/*     */ 
/*     */     
/* 183 */     icn8idlst.setAae007(Long.valueOf(cxjbdto.getAaa040beg()));
/* 184 */     icn8idlst.setAae008(Long.valueOf(cxjbdto.getAaa040end()));
/* 185 */     icn8idlst.setAac001(cxjbdto.getAac001());
/* 186 */     icn8idlst.setEnc001(cxjbdto.getEnc001old());
/* 187 */     icn8.setAae009(Long.valueOf(cxjbdto.getJfys()));
/* 188 */     icn8.setAae011(name);
/* 189 */     icn8.setAae020(Double.valueOf(Double.valueOf(cxjbdto.getGrzh()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 190 */     icn8.setAae021(Double.valueOf(Double.valueOf(cxjbdto.getZfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 191 */     icn8.setAae022(Double.valueOf(Double.valueOf(cxjbdto.getJfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 192 */     icn8.setAae036(date);
/* 193 */     icn8.setId(icn8idlst);
/* 194 */     sess.save(icn8);
/*     */ 
/*     */     
/* 197 */     Query icn9_aaz002 = sess.createQuery(" from Icn9 where aac001=:aac001 and enc001=:enc001 and aae007=:aae007 and aae008 =:aae008 order by aae036 desc ");
/* 198 */     icn9_aaz002.setLong("aac001", cxjbdto.getAac001().longValue());
/* 199 */     icn9_aaz002.setString("enc001", cxjbdto.getEnc001old());
/* 200 */     icn9_aaz002.setString("aae007", cxjbdto.getAaa040begold());
/* 201 */     icn9_aaz002.setString("aae008", cxjbdto.getAaa040endold());
/* 202 */     List<Icn9> icn9lst = icn9_aaz002.list();
/* 203 */     Long aaz002 = ((Icn9)icn9lst.get(0)).getId().getAaz002();
/*     */     
/* 205 */     Query aa50_aaz308 = sess.createQuery("from Aa50 where aaz309='Ac43' and aaz002 =:aaz002");
/* 206 */     aa50_aaz308.setLong("aaz002", aaz002.longValue());
/* 207 */     List<Aa50> aa50lst = aa50_aaz308.list();
/* 208 */     Long aaz308_aa50 = ((Aa50)aa50lst.get(0)).getAaz308();
/* 209 */     BusinessEventDTO eventDto1 = new BusinessEventDTO();
/* 210 */     eventDto1.setAaz002(cxjbdto.getAaz002());
/* 211 */     eventDto1.setAaz309("Ac43");
/* 212 */     Long aaz308_ac43 = null;
/*     */     try {
/* 214 */       aaz308_ac43 = BusinessLogBS.initializeBusEvent(eventDto1);
/* 215 */     } catch (Exception e) {
/* 216 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 219 */     Query query_ac43 = sess.createQuery("from Ac43 where aac001 =:aac001 and aaz308 = :aaz308 and aae140 in ('12','17') and aaa121='T20024'");
/* 220 */     query_ac43.setLong("aaz308", aaz308_aa50.longValue());
/* 221 */     query_ac43.setLong("aac001", cxjbdto.getAac001().longValue());
/* 222 */     List<Ac43> ac43lst = query_ac43.list();
/*     */ 
/*     */     
/* 225 */     if (ac43lst.size() > 0) {
/* 226 */       for (int i = 0; i < ac43lst.size(); i++) {
/* 227 */         Ac43 ac43data = ac43lst.get(i);
/* 228 */         ac43data.setAaz308(aaz308_ac43);
/* 229 */         ac43data.setAae002(aae002);
/* 230 */         ac43data.setAae003(aae002);
/* 231 */         ac43data.setEac003(Long.valueOf(Long.valueOf(cxjbdto.getJfnx()).longValue() * 12L));
/* 232 */         ac43data.setAae079(DateUtil.stringToDate(DateUtil.sysDateToNum().toString().substring(0, 8), "yyyyMMdd"));
/* 233 */         if (ac43data.getAae140().equals("12")) {
/* 234 */           ac43data.setAae022(Double.valueOf(Double.valueOf(cxjbdto.getGrzh()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 235 */           ac43data.setAae023(Double.valueOf(Double.valueOf(cxjbdto.getGrzh()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 236 */           ac43data.setAae058(Double.valueOf(Double.valueOf(cxjbdto.getGrzh()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/*     */         } else {
/* 238 */           ac43data.setAae020(Double.valueOf(Double.valueOf(cxjbdto.getZfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 239 */           ac43data.setAae021(Double.valueOf(Double.valueOf(cxjbdto.getJfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 240 */           ac43data.setAae023(Double.valueOf(Double.valueOf(cxjbdto.getJfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 241 */           ac43data.setAae058(Double.valueOf(Double.valueOf(cxjbdto.getZfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/*     */         } 
/* 243 */         sess.update(ac43data);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 252 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 253 */     eventDto.setAaz002(cxjbdto.getAaz002());
/* 254 */     eventDto.setAaz309("Icn9");
/* 255 */     Long aaz308_icn9 = null;
/*     */     try {
/* 257 */       aaz308_icn9 = BusinessLogBS.initializeBusEvent(eventDto);
/* 258 */     } catch (Exception e) {
/* 259 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 261 */     Icn9 icn9 = new Icn9();
/* 262 */     Icn9Id icn9id = new Icn9Id();
/* 263 */     icn9id.setAac001(cxjbdto.getAac001());
/* 264 */     icn9id.setAae007(cxjbdto.getAaa040beg());
/* 265 */     icn9id.setAae008(cxjbdto.getAaa040end());
/* 266 */     icn9id.setAae011(name);
/* 267 */     icn9id.setAae036(date);
/* 268 */     icn9id.setAaz002(cxjbdto.getAaz002());
/* 269 */     icn9id.setAaz308(aaz308_icn9);
/* 270 */     icn9id.setEnc001(cxjbdto.getEnc001());
/* 271 */     icn9id.setAae009(Long.valueOf(cxjbdto.getJfys()));
/* 272 */     icn9.setId(icn9id);
/* 273 */     sess.save(icn9);
/* 274 */     Icnd icnd = new Icnd();
/* 275 */     CopyIgnoreProperty.copy(cxjbdto, icnd);
/* 276 */     icnd.setAaz308(aaz308_icn9);
/* 277 */     icnd.setAaa121("T20024");
/* 278 */     icnd.save();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(chengxiangjubaoDTO cxjbdto) throws AppException {
/* 284 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 286 */     Query query_ac02 = sess.createQuery("from Ac02 where aac001 =:aac001 and aac008 ='1' and aae140 in ('12','17')");
/* 287 */     query_ac02.setLong("aac001", cxjbdto.getAac001().longValue());
/* 288 */     List<Ac02> ac02Lst = query_ac02.list();
/* 289 */     Query query_ac20 = sess.createQuery("from Ac20 where aac001 =:aac001  and aae140 in ('12','17')");
/* 290 */     query_ac20.setLong("aac001", cxjbdto.getAac001().longValue());
/* 291 */     List<Ac20> ac20Lst = query_ac20.list();
/*     */     
/* 293 */     Long aae002 = (new SysCal()).getOpym();
/* 294 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 295 */     Date date = new Date();
/*     */     
/* 297 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 298 */     eventDto.setAaz002(cxjbdto.getAaz002());
/* 299 */     eventDto.setAaz309("Ac43");
/* 300 */     Long aaz308_ac43 = null;
/*     */     try {
/* 302 */       aaz308_ac43 = BusinessLogBS.initializeBusEvent(eventDto);
/* 303 */     } catch (Exception e) {
/* 304 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 307 */     Icnd icnd = new Icnd();
/* 308 */     CopyIgnoreProperty.copy(cxjbdto, icnd);
/* 309 */     icnd.setAaz308(aaz308_ac43);
/* 310 */     icnd.setAaa121("T20024");
/* 311 */     icnd.save();
/*     */     
/* 313 */     for (int i = 0; i < 2; i++) {
/* 314 */       Ac43 ac43 = new Ac43();
/* 315 */       ac43.setAaz223(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ223"))));
/* 316 */       ac43.setAaa121("T20024");
/* 317 */       ac43.setEaz058(Long.valueOf(0L));
/* 318 */       ac43.setEaz035(Long.valueOf(0L));
/* 319 */       ac43.setAaa027("330400");
/* 320 */       ac43.setAae002(aae002);
/* 321 */       ac43.setAae003(aae002);
/* 322 */       ac43.setAaa115("1");
/* 323 */       ac43.setAac001(cxjbdto.getAac001());
/* 324 */       ac43.setAaz001(((Ac20)ac20Lst.get(0)).getAaz001());
/* 325 */       ac43.setEac002("0");
/* 326 */       ac43.setEac003(Long.valueOf(Long.valueOf(cxjbdto.getJfnx()).longValue() * 12L));
/* 327 */       if (i == 0) {
/* 328 */         ac43.setAab033("1");
/* 329 */         ac43.setAaz157(((Ac20)ac20Lst.get(0)).getAaz157());
/* 330 */         ac43.setAaz159(((Ac20)ac20Lst.get(0)).getAaz159());
/* 331 */         ac43.setAae140("12");
/* 332 */         ac43.setAae020(Double.valueOf(0.0D));
/* 333 */         ac43.setAae021(Double.valueOf(0.0D));
/* 334 */         ac43.setAae022(Double.valueOf(Double.valueOf(cxjbdto.getGrzh()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 335 */         ac43.setAae023(Double.valueOf(Double.valueOf(cxjbdto.getGrzh()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 336 */         ac43.setAae058(Double.valueOf(Double.valueOf(cxjbdto.getGrzh()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 337 */         ac43.setAaz289(Long.valueOf(1201L));
/*     */       } else {
/* 339 */         ac43.setAab033("7");
/* 340 */         ac43.setAaz157(((Ac20)ac20Lst.get(1)).getAaz157());
/* 341 */         ac43.setAaz159(((Ac20)ac20Lst.get(1)).getAaz159());
/* 342 */         ac43.setAae140("17");
/* 343 */         ac43.setAae020(Double.valueOf(Double.valueOf(cxjbdto.getZfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 344 */         ac43.setAae021(Double.valueOf(Double.valueOf(cxjbdto.getJfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 345 */         ac43.setAae022(Double.valueOf(0.0D));
/* 346 */         ac43.setAae023(Double.valueOf(Double.valueOf(cxjbdto.getJfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 347 */         ac43.setAae058(Double.valueOf(Double.valueOf(cxjbdto.getZfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 348 */         ac43.setAaz289(Long.valueOf(1701L));
/*     */       } 
/* 350 */       ac43.setAic020(Double.valueOf(0.0D));
/* 351 */       ac43.setAae024(Double.valueOf(0.0D));
/* 352 */       ac43.setAae025(Double.valueOf(0.0D));
/* 353 */       ac43.setAae026(Double.valueOf(0.0D));
/* 354 */       ac43.setAae027(Double.valueOf(0.0D));
/* 355 */       ac43.setAae028(Double.valueOf(0.0D));
/* 356 */       ac43.setAae029(Double.valueOf(0.0D));
/* 357 */       ac43.setEac066("70");
/* 358 */       ac43.setAac013(((Ac20)ac20Lst.get(0)).getAac013());
/* 359 */       ac43.setAae017("0");
/* 360 */       ac43.setEzd001("00");
/* 361 */       ac43.setAaz308(aaz308_ac43);
/* 362 */       ac43.setAae078("1");
/* 363 */       ac43.setAae079(DateUtil.stringToDate(DateUtil.sysDateToNum().toString().substring(0, 8), "yyyyMMdd"));
/* 364 */       sess.save(ac43);
/*     */     } 
/*     */     
/* 367 */     Icn8 icn8 = new Icn8();
/* 368 */     Icn8Id icn8id = new Icn8Id();
/* 369 */     icn8id.setAac001(cxjbdto.getAac001());
/* 370 */     icn8id.setAae007(Long.valueOf(cxjbdto.getAaa040beg()));
/* 371 */     icn8id.setAae008(Long.valueOf(cxjbdto.getAaa040end()));
/* 372 */     icn8.setAae009(Long.valueOf(cxjbdto.getJfys()));
/* 373 */     icn8.setAae011(name);
/* 374 */     icn8.setAae020(Double.valueOf(Double.valueOf(cxjbdto.getGrzh()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 375 */     icn8.setAae021(Double.valueOf(Double.valueOf(cxjbdto.getZfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 376 */     icn8.setAae022(Double.valueOf(Double.valueOf(cxjbdto.getJfbt()).doubleValue() * Double.valueOf(cxjbdto.getJfnx()).doubleValue()));
/* 377 */     icn8id.setEnc001(cxjbdto.getEnc001());
/* 378 */     icn8.setAae036(date);
/* 379 */     icn8.setId(icn8id);
/* 380 */     sess.save(icn8);
/*     */     
/* 382 */     BusinessEventDTO eventDto1 = new BusinessEventDTO();
/* 383 */     eventDto1.setAaz002(cxjbdto.getAaz002());
/* 384 */     eventDto1.setAaz309("Icn9");
/* 385 */     Long aaz308_icn9 = null;
/*     */     try {
/* 387 */       aaz308_icn9 = BusinessLogBS.initializeBusEvent(eventDto1);
/* 388 */     } catch (Exception e) {
/* 389 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 391 */     Icn9 icn9 = new Icn9();
/* 392 */     Icn9Id icn9id = new Icn9Id();
/* 393 */     icn9id.setAac001(cxjbdto.getAac001());
/* 394 */     icn9id.setAae007(cxjbdto.getAaa040beg());
/* 395 */     icn9id.setAae008(cxjbdto.getAaa040end());
/* 396 */     icn9id.setAae011(name);
/* 397 */     icn9id.setAae036(date);
/* 398 */     icn9id.setAaz002(cxjbdto.getAaz002());
/* 399 */     icn9id.setAaz308(aaz308_icn9);
/* 400 */     icn9id.setEnc001(cxjbdto.getEnc001());
/* 401 */     icn9id.setAae009(Long.valueOf(cxjbdto.getJfys()));
/* 402 */     icn9.setId(icn9id);
/* 403 */     sess.save(icn9);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\ChengxiangjubaoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
