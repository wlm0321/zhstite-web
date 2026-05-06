/*     */ package WEB.com.insigma.siis.local.business.civilmedical.civilmedclaimsaudit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.Aa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.RepBusinessDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.RepSectionDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.RepStandardDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk06;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk07;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk09;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk40;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk41;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk42;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc6;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn6;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn7;
/*     */ import com.insigma.siis.local.module.civilmedical.civilmedclaimsaudit.CivilMedClaimsAuditDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.civilmedreimbursed.MedExpensesDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import java.util.GregorianCalendar;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilMedClaimsAuditBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public List<CivilMedClaimsAuditDTO> checkPerson(String aac001) throws AppException {
/*  81 */     List<CivilMedClaimsAuditDTO> list = new ArrayList<CivilMedClaimsAuditDTO>();
/*     */     
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*  84 */     String str = "";
/*  85 */     if (aac001 != null && !aac001.equals("")) {
/*  86 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  88 */     CommonQueryBS query_person = new CommonQueryBS();
/*  89 */     query_person.setConnection(sess.connection());
/*     */     
/*  91 */     String sql1 = "select a.hkc001,a.aac001,d.aac003,d.aae135,b.hkc037,'H10001' hkc051,b.hkc052 hkc052,b.hkc184 hkc053,' ' hkc075,null hkc076,null hkc077,b.aae011 hkc078,b.aae217 hkc079,decode(a.hkc142,'4','4','5','5','10','5','0') flag,a.hkc142 from hk01 a, hk25 b, ac01 d, sysuser g where a.hkc001 = b.hkc001 and a.hkc036 = g.username and g.userid in (" + (
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  96 */       new CivilUtil()).filterArea() + ") and " + 
/*  97 */       "a.aac001 = d.aac001 and b.hkc312='1' and b.functionid in ('58a58c619cb49c2e657e2797fe1fce18','5892bc5592160fc47221a52a0893765a') " + 
/*  98 */       "and b.hkc313='1' and b.hkc314='1' and a.hkc142 in ('4','5','10') " + 
/*     */       
/* 100 */       "and not exists (select 1 from hk25 where hkc001=a.hkc001 and functionid='35be775c3140a136146c88bec34dc2f1') " + 
/* 101 */       str;
/*     */     
/* 103 */     query_person.setQuerySQL(sql1);
/* 104 */     Vector<?> vector_person = query_person.query();
/* 105 */     Iterator<?> iterator_person = vector_person.iterator();
/* 106 */     while (iterator_person.hasNext()) {
/* 107 */       HashMap tmp = (HashMap)iterator_person.next();
/* 108 */       CivilMedClaimsAuditDTO dto = new CivilMedClaimsAuditDTO();
/* 109 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 110 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 115 */     String sql2 = "select a.hkc001,a.aac001,d.aac003,d.aae135,b.hkc037,'H10006' hkc051,b.hkc052 hkc052,b.hkc184 hkc053,' ' hkc075,null hkc076,null hkc077,b.aae011 hkc078,b.aae217 hkc079,'1' flag,a.hkc142 from hk01 a, hk25 b, ac01 d,sysuser g where a.hkc001 = b.hkc001 and a.hkc036 = g.username and g.userid in (" + (
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 120 */       new CivilUtil()).filterArea() + ") and " + 
/* 121 */       "a.aac001 = d.aac001 and b.hkc184 in ('1') and b.hkc312='1' " + 
/* 122 */       "and b.hkc313='1' and b.hkc314='1' and a.hkc142='4' " + 
/* 123 */       "and exists (select 1 from hk25 where hkc001=a.hkc001 and functionid='677ba783b2c57ec12e17cca41c470048') " + 
/* 124 */       "and not exists (select 1 from hk25 where hkc001=a.hkc001 and functionid='35be775c3140a136146c88bec34dc2f1') " + 
/* 125 */       str;
/*     */     
/* 127 */     query_person.setQuerySQL(sql2);
/* 128 */     Vector<?> vector_person2 = query_person.query();
/* 129 */     Iterator<?> iterator_person2 = vector_person2.iterator();
/* 130 */     while (iterator_person2.hasNext()) {
/* 131 */       HashMap tmp = (HashMap)iterator_person2.next();
/* 132 */       CivilMedClaimsAuditDTO dto = new CivilMedClaimsAuditDTO();
/* 133 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 134 */       list.add(dto);
/*     */     } 
/*     */     
/* 137 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(InterfaceQueryDTO ifdto) throws AppException {
/* 142 */     Long aac001 = ifdto.getAac001();
/* 143 */     Long hkc001 = ifdto.getHkc001();
/* 144 */     String aaa121 = ifdto.getAaa121();
/* 145 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 146 */     HBSession sess = HBUtil.getHBSession();
/* 147 */     if (aaa121 == "H10006" || aaa121.equals("H10006")) {
/*     */       
/* 149 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + hkc001 + 
/* 150 */           " and aae100='2'").uniqueResult();
/* 151 */       if (hk01 == null) {
/* 152 */         throw new AppException("璇ヤ汉鍛樼殑鏍稿鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/*     */       
/* 155 */       Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 156 */       BeanUtil.propertyCopy(hk40, dto);
/*     */       
/* 158 */       Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk40.getAac001()).uniqueResult();
/* 159 */       if (ac == null) {
/* 160 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 162 */       dto.setAac003(ac.getAac003());
/* 163 */       dto.setAac004(ac.getAac004());
/* 164 */       dto.setAae135(ac.getAae135());
/* 165 */       dto.setAac006((String)ac.getAac006());
/*     */       
/* 167 */       List<Hk41> list_hk41 = sess.createQuery(
/* 168 */           "from Hk41 where hkc001=" + hk40.getHkc001()).list();
/* 169 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 170 */       if (list_hk41 != null && list_hk41.size() > 0) {
/* 171 */         for (Hk41 hk41 : list_hk41) {
/* 172 */           HKC2DTO hkc2dto = new HKC2DTO();
/* 173 */           Ac01 ac01 = (Ac01)sess.createQuery(
/* 174 */               "from Ac01 where aac001=" + hk41.getId().getAac001())
/* 175 */             .uniqueResult();
/* 176 */           if (ac01 == null) {
/* 177 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 179 */           BeanUtil.propertyCopy(hk41, hkc2dto);
/* 180 */           BeanUtil.propertyCopy(hk41.getId(), hkc2dto);
/* 181 */           hkc2dto.setAac003(ac01.getAac003());
/* 182 */           hkc2dto.setAae135(ac01.getAae135());
/* 183 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/* 185 */           hkc2dto.setAac006((String)ac01.getAac006());
/* 186 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hk41.getHkc024())));
/* 187 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/* 190 */       dto.setHkc2Data(list);
/*     */       
/* 192 */       Hk42 hk42 = (Hk42)sess.createQuery(
/* 193 */           "from Hk42 where hkc001=" + hk40.getHkc001()).uniqueResult();
/* 194 */       if (hk42 == null) {
/* 195 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 197 */       BeanUtil.propertyCopy(hk42, dto);
/*     */ 
/*     */       
/* 200 */       Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk40.getHkc001()).uniqueResult();
/* 201 */       if (hk09 != null) {
/* 202 */         BeanUtil.propertyCopy(hk09, dto);
/*     */       }
/*     */       
/* 205 */       Hk06 hk06 = (Hk06)sess.createQuery(
/* 206 */           "from Hk06 where hkc001=" + hk40.getHkc001()).uniqueResult();
/* 207 */       if (hk06 == null) {
/* 208 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 210 */       BeanUtil.propertyCopy(hk06, dto);
/*     */       
/* 212 */       Hk07 hk07 = (Hk07)sess.createQuery("from Hk07 where hkc001=" + dto.getHkc001()).uniqueResult();
/*     */ 
/*     */       
/* 215 */       dto.setHkc078_z(hk07.getHkc078());
/* 216 */       dto.setHkc079_z(hk07.getHkc079());
/* 217 */       dto.setHkc189(hk07.getHkc189());
/* 218 */       dto.setHkc052_z(hk07.getHkc052());
/* 219 */       dto.setHkc037_z(hk07.getHkc037());
/*     */     } else {
/* 221 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 222 */           "from Hkc1 where aac001=" + aac001 + " and hkc320='0'")
/* 223 */         .uniqueResult();
/* 224 */       if (hkc1 == null) {
/* 225 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 227 */       BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */       
/* 230 */       Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/* 231 */       if (ac == null) {
/* 232 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 234 */       dto.setAac003(ac.getAac003());
/* 235 */       dto.setAac004(ac.getAac004());
/* 236 */       dto.setAae135(ac.getAae135());
/* 237 */       dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 242 */       List<Hkc2> list_hkc2 = sess.createQuery(
/* 243 */           "from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/* 244 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 245 */       if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 246 */         for (Hkc2 hkc2 : list_hkc2) {
/* 247 */           HKC2DTO hkc2dto = new HKC2DTO();
/* 248 */           Ac01 ac01 = (Ac01)sess.createQuery(
/* 249 */               "from Ac01 where aac001=" + hkc2.getId().getAac001())
/* 250 */             .uniqueResult();
/* 251 */           if (ac01 == null) {
/* 252 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 254 */           BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 255 */           BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 256 */           hkc2dto.setAac003(ac01.getAac003());
/* 257 */           hkc2dto.setAae135(ac01.getAae135());
/* 258 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/* 260 */           hkc2dto.setAac006((String)ac01.getAac006());
/* 261 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 262 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/* 265 */       dto.setHkc2Data(list);
/*     */       
/* 267 */       Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 268 */           "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 269 */       if (hkc3 == null) {
/* 270 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 272 */       BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */       
/* 275 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 276 */       if (hkc8 != null) {
/* 277 */         BeanUtil.propertyCopy(hkc8, dto);
/*     */       }
/*     */       
/* 280 */       Hkc5 hkc5 = (Hkc5)sess.createQuery(
/* 281 */           "from Hkc5 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 282 */       if (hkc5 == null) {
/* 283 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 285 */       BeanUtil.propertyCopy(hkc5, dto);
/*     */       
/* 287 */       Hkc6 hkc6 = (Hkc6)sess.createQuery("from Hkc6 where hkc001=" + dto.getHkc001()).uniqueResult();
/*     */ 
/*     */       
/* 290 */       dto.setHkc078_z(hkc6.getHkc078());
/* 291 */       dto.setHkc079_z(hkc6.getHkc079());
/* 292 */       dto.setHkc052_z(hkc6.getHkc052());
/* 293 */       dto.setHkc037_z(hkc6.getHkc037());
/* 294 */       dto.setHkc189(hkc6.getHkc189());
/*     */     } 
/* 296 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 297 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 298 */     return dto;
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
/*     */   public void save(CivilMedClaimsAuditDTO dto) throws AppException {
/* 311 */     HBSession sess = HBUtil.getHBSession();
/* 312 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 313 */     Long aae002 = (new SysCal()).getOpym();
/* 314 */     Long aaz002 = dto.getAaz002();
/* 315 */     String hkc184 = dto.getHkc053();
/* 316 */     String hkc052 = dto.getHkc052();
/* 317 */     String adflag = "0";
/* 318 */     String flag = dto.getFlag();
/*     */ 
/*     */     
/* 321 */     if (dto.getHkc053() == "1" || dto.getHkc053().equals("1")) {
/* 322 */       Long aae030 = Long.valueOf(99999999L);
/* 323 */       Long aae031 = Long.valueOf(0L);
/* 324 */       Long aaz308_hk25 = BusinessLogBS.initializeBusEvent(aaz002, "HK25");
/*     */       
/* 326 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 327 */       if (hk01 == null) {
/* 328 */         throw new AppException("缁忔祹鏍稿鐢宠淇℃伅涓嶅瓨鍦?");
/*     */       }
/* 330 */       hk01.setAae100("0");
/* 331 */       hk01.setHkc200(dto.getHkc200());
/* 332 */       hk01.setAae008(dto.getAae008());
/* 333 */       hk01.setAae010(dto.getAae010());
/* 334 */       hk01.setHkc301(dto.getHkc301());
/* 335 */       sess.update(hk01);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 340 */       JSONArray jList = JSONArray.fromObject(dto.getGridexpData());
/* 341 */       for (int i = 0; i < jList.size(); i++) {
/* 342 */         JSONObject jObj = jList.getJSONObject(i);
/* 343 */         String expcla = jObj.getString("expcla");
/* 344 */         if (expcla != "1" && !expcla.equals("1")) {
/* 345 */           Acn7 acn7 = new Acn7();
/* 346 */           String aae100 = "0";
/* 347 */           boolean checked = jObj.getBoolean("check");
/* 348 */           Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACN7");
/*     */           
/* 350 */           Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 351 */           Long aaz001 = null;
/* 352 */           if (jObj.containsKey("aaz001")) {
/* 353 */             aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 359 */           Long hkc001 = dto.getHkc001();
/* 360 */           Double ekb065 = Double.valueOf(jObj.getDouble("ekb065"));
/* 361 */           String bxbl = jObj.getString("bxbl");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 367 */           Long aaz308_kc25 = Long.valueOf(jObj.getLong("aaz308"));
/* 368 */           String akc194 = jObj.getString("akc194");
/* 369 */           Long aae030t = Long.valueOf(Long.parseLong(String.valueOf(akc194.substring(0, 4)) + akc194.substring(5, 7) + akc194.substring(8, 10)));
/* 370 */           if (aae030t.longValue() < aae030.longValue()) {
/* 371 */             aae030 = aae030t;
/*     */           }
/* 373 */           if (checked) {
/* 374 */             aae100 = "1";
/* 375 */             acn7.setAaz308(aaz308);
/* 376 */             acn7.setAac001(aac001);
/* 377 */             acn7.setAaz001(aaz001);
/* 378 */             acn7.setHkc001(hkc001);
/* 379 */             acn7.setEkb065(ekb065);
/* 380 */             acn7.setBxbl(bxbl);
/* 381 */             acn7.setAaz308_kc25(aaz308_kc25);
/* 382 */             acn7.setAaz308_hk25(aaz308_hk25);
/* 383 */             acn7.setAae100(aae100);
/* 384 */             sess.save(acn7);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 389 */       if (flag == "1" || flag == "4" || flag.equals("1") || flag.equals("4")) {
/* 390 */         if (dto.getBxzq() == "鏃? || dto.getBxzq().equals("鏃?)) {
/* 391 */           adflag = "1";
/*     */         } else {
/* 393 */           String aae030_zq = null;
/* 394 */           String aae031_zq = null;
/* 395 */           String[] sarray = dto.getBxzq().split("~");
/* 396 */           if (sarray.length > 0) {
/* 397 */             aae030_zq = sarray[0].replace("-", "");
/* 398 */             aae031_zq = sarray[1].replace("-", "");
/*     */           } 
/* 400 */           if (dto.getAke010S().longValue() > Long.parseLong(aae031_zq)) {
/* 401 */             adflag = "1";
/*     */           }
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 407 */       if (adflag == "1" && adflag.equals("1")) {
/*     */         
/*     */         try {
/* 410 */           SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 411 */           Date date = sdf.parse(aae030.toString());
/* 412 */           GregorianCalendar gc = new GregorianCalendar();
/* 413 */           gc.setTime(date);
/* 414 */           gc.add(1, 1);
/* 415 */           gc.add(5, -1);
/* 416 */           Date dateadd = gc.getTime();
/* 417 */           aae031 = Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyyMMdd")).format(dateadd)));
/*     */         }
/* 419 */         catch (ParseException e) {
/*     */           
/* 421 */           throw new AppException("鏃堕棿鏍煎紡涓嶆纭紒<" + e.getMessage() + ">");
/*     */         } 
/*     */         
/* 424 */         Acn6 acn6 = new Acn6();
/* 425 */         acn6.setAaz308(aaz308_hk25);
/* 426 */         acn6.setAac001(dto.getAac001());
/*     */         
/* 428 */         acn6.setHkc001(dto.getHkc001());
/* 429 */         acn6.setAae030(aae030);
/* 430 */         acn6.setAae031(aae031);
/* 431 */         acn6.setHkc050("1");
/* 432 */         sess.save(acn6);
/*     */       } 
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
/* 495 */       SysCal syscal = new SysCal();
/*     */       
/* 497 */       Long eac064_s = DateUtil.addMonths(syscal, -1, 4);
/* 498 */       Long eac064_e = DateUtil.addMonths(syscal, -1, 4);
/* 499 */       int months = DateUtil.monthsBetween_L(eac064_e, eac064_s) + 1;
/* 500 */       if (months > 0) {
/* 501 */         List<RepSectionDTO> lst = new ArrayList<RepSectionDTO>();
/* 502 */         RepSectionDTO dtoa = new RepSectionDTO();
/* 503 */         dtoa.setAae019(dto.getExpsum());
/* 504 */         dtoa.setEac064_s(eac064_s);
/* 505 */         dtoa.setEac064_e(eac064_e);
/* 506 */         RepStandardDTO dtob = new RepStandardDTO();
/* 507 */         dtob.setHkc180(hk01.getHkc180());
/* 508 */         dtob.setHkc181(hk01.getHkc181());
/* 509 */         dtob.setHkc182(hk01.getHkc182());
/* 510 */         dtob.setHkc183(hk01.getHkc183());
/*     */         
/* 512 */         for (int j = 0; j < 1; j++) {
/* 513 */           RepBusinessDTO rbdto = new RepBusinessDTO();
/* 514 */           rbdto.setAaz002(dto.getAaz002());
/* 515 */           rbdto.setAac001(hk01.getAac001());
/* 516 */           rbdto.setAae002(eac064_s);
/* 517 */           rbdto.setAae008(hk01.getAae008());
/* 518 */           rbdto.setAae009(hk01.getHkc200());
/* 519 */           rbdto.setAae010(hk01.getAae010());
/* 520 */           rbdto.setAae013(hk01.getHkc001().toString());
/* 521 */           rbdto.setAae019(dto.getExpsum());
/* 522 */           rbdto.setEac046(dto.getExpsum());
/* 523 */           rbdto.setAae145("51");
/* 524 */           rbdto.setAaz001(Long.valueOf(0L));
/* 525 */           rbdto.setAaz159(Long.valueOf(0L));
/* 526 */           rbdto.setEac014(hk01.getHkc200());
/* 527 */           rbdto.setEac015(hk01.getHkc301());
/* 528 */           rbdto.setEac016(hk01.getHkc166());
/*     */           
/* 530 */           rbdto.setEac064_s(eac064_s);
/* 531 */           rbdto.setEac064_e(eac064_e);
/* 532 */           rbdto.setEae003("82");
/*     */           
/* 534 */           rbdto.setEaz049("");
/*     */           
/* 536 */           rbdto.setAae140("82");
/* 537 */           rbdto.setAae042(eac064_s);
/*     */ 
/*     */ 
/*     */           
/* 541 */           rbdto.setEic023("62");
/* 542 */           (new CivilUtil()).CivilOncePay(rbdto);
/*     */         } 
/*     */       } 
/*     */     } else {
/*     */       
/* 547 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 548 */       if (hk01 == null) {
/* 549 */         throw new AppException("缁忔祹鏍稿鐢宠淇℃伅涓嶅瓨鍦?");
/*     */       }
/* 551 */       hk01.setAae100("0");
/* 552 */       hk01.setHkc200(dto.getHkc200());
/* 553 */       hk01.setAae008(dto.getAae008());
/* 554 */       hk01.setAae010(dto.getAae010());
/* 555 */       hk01.setHkc301(dto.getHkc301());
/* 556 */       sess.update(hk01);
/*     */     } 
/*     */     
/* 559 */     HK25DTO dto1 = new HK25DTO();
/* 560 */     dto1.setHkc001(dto.getHkc001());
/* 561 */     dto1.setAac001(dto.getAac001());
/* 562 */     dto1.setHkc310("8");
/* 563 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 564 */     dto1.setHkc037((new CivilUtil()).takeUserArea());
/* 565 */     dto1.setHkc312("1");
/* 566 */     dto1.setHkc313("1");
/* 567 */     dto1.setHkc314("1");
/* 568 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 569 */     dto1.setHkc316("1");
/* 570 */     dto1.setAaz308(Long.valueOf(0L));
/* 571 */     dto1.setHkc184(hkc184);
/* 572 */     dto1.setHkc052(hkc052);
/*     */ 
/*     */ 
/*     */     
/* 576 */     (new CivilUtil()).saveHK25(dto1);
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
/*     */   public static String getLastDayOfMonth(int year, int month) {
/* 591 */     Calendar cal = Calendar.getInstance();
/*     */     
/* 593 */     cal.set(1, year);
/*     */     
/* 595 */     cal.set(2, month - 1);
/*     */     
/* 597 */     int lastDay = cal.getActualMaximum(5);
/*     */     
/* 599 */     cal.set(5, lastDay);
/*     */     
/* 601 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/* 602 */     String lastDayOfMonth = sdf.format(cal.getTime());
/*     */     
/* 604 */     return lastDayOfMonth;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz002() {
/* 610 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/* 614 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Aa10> takeUserAreaList(String userid) throws AppException {
/* 619 */     List<Aa10> list = new ArrayList<Aa10>();
/* 620 */     HBSession session = HBUtil.getHBSession();
/* 621 */     String sql = "select distinct t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301', 'EAB009', 'EAB030') and aae100 = '1') t start with t.aaa102 In (Select areaid From Sysuserarearef Where userid = '" + 
/*     */ 
/*     */       
/* 624 */       userid + "') connect by  t.aaa102 =PRIOR  t.aaa105";
/* 625 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 626 */     for (Object[] obj : it) {
/* 627 */       if (obj != null) {
/* 628 */         Aa10 aa10 = new Aa10();
/* 629 */         if (obj[0] != null) aa10.setAaa100(obj[0].toString()); 
/* 630 */         if (obj[1] != null) aa10.setAaa102(obj[1].toString());
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 635 */         list.add(aa10);
/*     */       } 
/*     */     } 
/* 638 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Aa10> takeElements(String aaa100, String aaa105) throws AppException {
/* 643 */     List<Aa10> list = new ArrayList<Aa10>();
/* 644 */     HBSession session = HBUtil.getHBSession();
/* 645 */     String sql = "select aaa100,aaa102,aaa103,aaa105,aae100,aaa104 from aa10 where aae100='1' and aaa100='" + aaa100 + "'";
/* 646 */     if (!aaa105.equals(null) && !aaa105.equals("")) {
/* 647 */       sql = String.valueOf(sql) + " and aaa105='" + aaa105 + "'";
/*     */     }
/* 649 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 650 */     for (Object[] obj : it) {
/* 651 */       if (obj != null) {
/* 652 */         Aa10 aa10 = new Aa10();
/* 653 */         if (obj[0] != null) aa10.setAaa100(obj[0].toString()); 
/* 654 */         if (obj[1] != null) aa10.setAaa102(obj[1].toString()); 
/* 655 */         if (obj[2] != null) aa10.setAaa103(obj[2].toString()); 
/* 656 */         if (obj[3] != null) aa10.setAaa105(obj[3].toString()); 
/* 657 */         if (obj[4] != null) aa10.setAae100(obj[4].toString()); 
/* 658 */         if (obj[5] != null) aa10.setAaa104(obj[5].toString()); 
/* 659 */         list.add(aa10);
/*     */       } 
/*     */     } 
/* 662 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<CivilMedClaimsAuditDTO> takePerson(String filter) throws AppException {
/* 667 */     List<CivilMedClaimsAuditDTO> list = new ArrayList<CivilMedClaimsAuditDTO>();
/* 668 */     HBSession session = HBUtil.getHBSession();
/* 669 */     String sql = "select hkc1.aac001,hkc1.hkc001,ac01.aac003,ac01.aae135,hkc1.hkc009,hkc1.hkc013,hkc1.hkc010, hkc1.hkc014,hkc1.hkc176,hkc1.hkc178,hkc1.hkc177  from Hkc1 ,Ac01  where hkc1.aac001=ac01.aac001";
/*     */ 
/*     */ 
/*     */     
/* 673 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 674 */     for (Object[] obj : it) {
/* 675 */       if (obj != null) {
/* 676 */         CivilMedClaimsAuditDTO dto = new CivilMedClaimsAuditDTO();
/* 677 */         dto.setAac001(new Long(obj[0].toString()));
/* 678 */         dto.setHkc001(new Long(obj[1].toString()));
/* 679 */         dto.setAac003(obj[2].toString());
/* 680 */         list.add(dto);
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 688 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlterInfoDTO checkFamilyInfo(Long hkc001) throws AppException {
/* 699 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 700 */     HBSession sess = HBUtil.getHBSession();
/* 701 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 702 */         "from Hkc1 where hkc001=" + hkc001 + " and aae100='1'")
/* 703 */       .uniqueResult();
/* 704 */     if (hkc1 == null) {
/* 705 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 707 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */     
/* 709 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc1.getAac001()).uniqueResult();
/* 710 */     if (ac == null) {
/* 711 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 713 */     dto.setAac003(ac.getAac003());
/* 714 */     dto.setAac004(ac.getAac004());
/* 715 */     dto.setAae135(ac.getAae135());
/* 716 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 721 */     List<Hkc2> list_hkc2 = sess.createQuery(
/* 722 */         "from Hkc2 where hkc001=" + hkc001).list();
/* 723 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 724 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 725 */       for (Hkc2 hkc2 : list_hkc2) {
/* 726 */         HKC2DTO hkc2dto = new HKC2DTO();
/* 727 */         Ac01 ac01 = (Ac01)sess.createQuery(
/* 728 */             "from Ac01 where aac001=" + hkc2.getId().getAac001())
/* 729 */           .uniqueResult();
/* 730 */         if (ac01 == null) {
/* 731 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 733 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 734 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 735 */         hkc2dto.setAac003(ac01.getAac003());
/* 736 */         hkc2dto.setAae135(ac01.getAae135());
/* 737 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 739 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 740 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 741 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 744 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/* 747 */     Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 748 */         "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 749 */     if (hkc3 == null) {
/* 750 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 752 */     BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */     
/* 755 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 756 */     if (hkc8 != null) {
/* 757 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */     
/* 760 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public CivilMedClaimsAuditDTO takeMedExpenses(CivilMedClaimsAuditDTO dto) throws AppException {
/* 765 */     CivilMedClaimsAuditDTO redto = new CivilMedClaimsAuditDTO();
/* 766 */     HBSession sess = HBUtil.getHBSession();
/* 767 */     CommonQueryBS query = new CommonQueryBS();
/* 768 */     query.setConnection(sess.connection());
/*     */ 
/*     */     
/* 771 */     Ac01 ac01 = (Ac01)sess.createQuery(
/* 772 */         "from Ac01 where aac001=" + dto.getAac001()).uniqueResult();
/* 773 */     if (ac01 == null) {
/* 774 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 776 */     redto.setAac003(ac01.getAac003());
/* 777 */     redto.setAae135(ac01.getAae135());
/*     */     
/* 779 */     if (dto.getFlag() == "5" || dto.getFlag().equals("5")) {
/* 780 */       redto.setAke010S(dto.getAke010S());
/* 781 */       redto.setAke010E(dto.getAke010E());
/* 782 */       redto.setBxzq(dto.getBxzq());
/* 783 */       redto.setBxzq_S(dto.getBxzq_S());
/* 784 */       redto.setBxzq_E(dto.getBxzq_E());
/*     */ 
/*     */     
/*     */     }
/* 788 */     else if (dto.getBxzqflag() == "0" || dto.getBxzqflag().equals("0")) {
/*     */       
/* 790 */       String sqla = "select max(aae030) aae030,max(aae031) aae031 from acn6 where aac001 =" + dto.getAac001();
/* 791 */       SQLQuery sQLQuery1 = sess.createSQLQuery(sqla);
/* 792 */       Iterator<Object[]> ite = sQLQuery1.list().iterator();
/* 793 */       if (ite.hasNext()) {
/* 794 */         Object[] obj = ite.next();
/* 795 */         if (obj[0] != null && !obj[0].equals("")) {
/* 796 */           String bxzqks = String.valueOf(obj[0].toString().substring(0, 4)) + "-" + obj[0].toString().substring(4, 6) + "-" + obj[0].toString().substring(6, 8);
/* 797 */           String bxzqjs = String.valueOf(obj[1].toString().substring(0, 4)) + "-" + obj[1].toString().substring(4, 6) + "-" + obj[1].toString().substring(6, 8);
/* 798 */           redto.setBxzq(String.valueOf(bxzqks) + "~" + bxzqjs);
/* 799 */           redto.setBxzq_S(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 800 */           redto.setBxzq_E(Long.valueOf(Long.parseLong(obj[1].toString())));
/*     */         } else {
/* 802 */           redto.setBxzq("鏃?);
/* 803 */           redto.setBxzq_S(Long.valueOf(0L));
/* 804 */           redto.setBxzq_E(Long.valueOf(0L));
/*     */         } 
/*     */       } else {
/* 807 */         redto.setBxzq("鏃?);
/* 808 */         redto.setBxzq_S(Long.valueOf(0L));
/* 809 */         redto.setBxzq_E(Long.valueOf(0L));
/*     */       } 
/* 811 */       redto.setBxzqflag("1");
/*     */ 
/*     */       
/* 814 */       String sqlb = "select aac001, aae030, aae031 from acn6t where aac001 =" + dto.getAac001() + 
/* 815 */         " and hkc001=" + dto.getHkc001() + " and hkc050='0'";
/* 816 */       SQLQuery sQLQuery2 = sess.createSQLQuery(sqlb);
/* 817 */       Iterator<Object[]> ite2 = sQLQuery2.list().iterator();
/* 818 */       if (ite2.hasNext()) {
/* 819 */         Object[] obj = ite2.next();
/* 820 */         if (obj[0] != null && !obj[0].equals("")) {
/* 821 */           dto.setAac001(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 822 */           dto.setAke010S(Long.valueOf(Long.parseLong(obj[1].toString())));
/* 823 */           dto.setAke010E(Long.valueOf(Long.parseLong(obj[2].toString())));
/* 824 */           redto.setAac001(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 825 */           redto.setAke010S(Long.valueOf(Long.parseLong(obj[1].toString())));
/* 826 */           redto.setAke010E(Long.valueOf(Long.parseLong(obj[2].toString())));
/*     */         } 
/*     */       } 
/*     */     } else {
/* 830 */       redto.setAke010S(dto.getAke010S());
/* 831 */       redto.setAke010E(dto.getAke010E());
/* 832 */       redto.setBxzq(dto.getBxzq());
/* 833 */       redto.setBxzq_S(dto.getBxzq_S());
/* 834 */       redto.setBxzq_E(dto.getBxzq_E());
/* 835 */       redto.setAac003(dto.getAac003());
/* 836 */       redto.setAae135(dto.getAae135());
/*     */     } 
/*     */ 
/*     */     
/* 840 */     String sqlS = "select aac001,aaz001,aac003,eac001,aae135,aab004,aae044,ekb065,bxbl,aaz308,aaz216,aae283,aaz217,akc194,expcla from (";
/*     */ 
/*     */     
/* 843 */     String sql0 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065,nvl(v.bxbl,'0') bxbl, t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,decode(v.aae100 ,'1','0','0','2','9') expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q,acn7t v where t.aac001 = q.aac001 and v.hkc001=" + 
/*     */       
/* 845 */       dto.getHkc001() + " and v.aaz308_kc25=t.aaz308 and " + 
/* 846 */       "t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 =" + dto.getAac001() + " and t.ake010>=" + 
/* 847 */       dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/* 848 */       "and not exists (select 1 from acn7 where aaz308_kc25=t.aaz308) " + 
/* 849 */       "and exists (select 1 from acn7t where aaz308_kc25=t.aaz308) ";
/*     */     
/* 851 */     String sql1 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065, '0' bxbl,t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'1' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 =" + 
/*     */       
/* 853 */       dto.getAac001() + " and t.ake010>=" + 
/* 854 */       dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/* 855 */       "and exists (select 1 from acn7 where aaz308_kc25=t.aaz308)";
/*     */     
/* 857 */     String sql2 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065, '0' bxbl, t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'3' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 =" + 
/*     */ 
/*     */       
/* 860 */       dto.getAac001() + " and t.ake010>=" + 
/* 861 */       dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/* 862 */       "and not exists (select 1 from acn7 where aaz308_kc25=t.aaz308) " + 
/* 863 */       "and not exists (select 1 from acn7t where aaz308_kc25=t.aaz308) ";
/*     */     
/* 865 */     String sqlE = ") where ake010>=" + dto.getAke010S() + " and ake010<=" + dto.getAke010E() + " and aka077='0' " + 
/* 866 */       "order by akc194 desc";
/*     */ 
/*     */     
/* 869 */     String sqlMT = "select aac001,aaz001,aac003,eac001,aae135,aab004,aae044,ekb065,bxbl,aaz308,aaz216,aaz283 aae283,aaz217,to_date(akc194,'yyyy-mm-dd hh24:mi:ss'),expcla,to_number(to_char(sysdate,'yyyymmdd')) ake010,'0' aka077 from hk60 t where t.aac001=" + 
/*     */ 
/*     */       
/* 872 */       dto.getAac001() + " and t.hkc001=" + dto.getHkc001();
/*     */     
/* 874 */     String sql = String.valueOf(sqlS) + sql0 + " union all " + sql1 + " union all " + sql2 + " union all " + sqlMT + sqlE;
/* 875 */     query.setQuerySQL(sql);
/* 876 */     Vector<?> vector = query.query();
/* 877 */     Iterator<?> iterator = vector.iterator();
/* 878 */     List<MedExpensesDTO> expData = new ArrayList<MedExpensesDTO>();
/* 879 */     if (iterator != null)
/*     */     {
/* 881 */       while (iterator.hasNext()) {
/*     */         
/* 883 */         HashMap tmp = (HashMap)iterator.next();
/* 884 */         Long aac001 = Long.valueOf(Long.parseLong(tmp.get("aac001").toString()));
/* 885 */         Long aaz001 = Long.valueOf(Long.parseLong(tmp.get("aaz001").toString()));
/* 886 */         String aac003 = tmp.get("aac003").toString();
/* 887 */         String eac001 = tmp.get("eac001").toString();
/* 888 */         String aae135 = tmp.get("aae135").toString();
/* 889 */         String aab004 = tmp.get("aab004").toString();
/* 890 */         String aae044 = tmp.get("aae044").toString();
/* 891 */         Double ekb065 = Double.valueOf(Double.parseDouble(tmp.get("ekb065").toString()));
/* 892 */         String bxbl = tmp.get("bxbl").toString();
/* 893 */         if (bxbl == "0" || bxbl.equals("0")) {
/* 894 */           bxbl = null;
/*     */         }
/* 896 */         Long aaz308 = Long.valueOf(Long.parseLong(tmp.get("aaz308").toString()));
/* 897 */         Long aaz216 = Long.valueOf(Long.parseLong(tmp.get("aaz216").toString()));
/* 898 */         Long aae283 = Long.valueOf(Long.parseLong(tmp.get("aae283").toString()));
/* 899 */         Long aaz217 = Long.valueOf(Long.parseLong(tmp.get("aaz217").toString()));
/* 900 */         String expcla = tmp.get("expcla").toString();
/* 901 */         String akc194 = tmp.get("akc194").toString();
/* 902 */         MedExpensesDTO expdto = new MedExpensesDTO();
/* 903 */         expdto.setAac001(aac001);
/* 904 */         expdto.setAaz001(aaz001);
/* 905 */         expdto.setAac003(aac003);
/* 906 */         expdto.setEac001(eac001);
/* 907 */         expdto.setAae135(aae135);
/* 908 */         expdto.setAab004(aab004);
/* 909 */         expdto.setAae044(aae044);
/* 910 */         expdto.setEkb065(ekb065);
/* 911 */         expdto.setBxbl(bxbl);
/* 912 */         expdto.setAaz308(aaz308);
/* 913 */         expdto.setAaz216(aaz216);
/* 914 */         expdto.setAae283(aae283);
/* 915 */         expdto.setAaz217(aaz217);
/* 916 */         expdto.setExpcla(expcla);
/* 917 */         expdto.setAkc194(akc194);
/* 918 */         expData.add(expdto);
/*     */       } 
/*     */     }
/* 921 */     redto.setExpData(expData);
/*     */     
/* 923 */     CommonQueryBS queryHkc001 = new CommonQueryBS();
/* 924 */     queryHkc001.setConnection(sess.connection());
/* 925 */     String sqlHkc001 = "select * from hk01 t where t.hkc001 = " + dto.getHkc001();
/* 926 */     queryHkc001.setQuerySQL(sqlHkc001);
/* 927 */     Vector<?> vectorHkc001 = queryHkc001.query();
/* 928 */     Iterator<?> iteratorH = vectorHkc001.iterator();
/* 929 */     if (iteratorH != null)
/*     */     {
/* 931 */       while (iteratorH.hasNext()) {
/*     */         
/* 933 */         HashMap tmp = (HashMap)iteratorH.next();
/* 934 */         Long hkc001 = Long.valueOf(Long.parseLong(tmp.get("hkc001").toString()));
/* 935 */         String hkc009 = null;
/* 936 */         if (tmp.get("hkc009") != null) {
/* 937 */           hkc009 = tmp.get("hkc009").toString();
/*     */         }
/* 939 */         String hkc010 = null;
/* 940 */         if (tmp.get("hkc010") != null) {
/* 941 */           hkc010 = tmp.get("hkc010").toString();
/*     */         }
/* 943 */         String hkc013 = null;
/* 944 */         if (tmp.get("hkc013") != null) {
/* 945 */           hkc013 = tmp.get("hkc013").toString();
/*     */         }
/* 947 */         Double hkc014 = null;
/* 948 */         if (tmp.get("hkc014") != null) {
/* 949 */           hkc014 = Double.valueOf(Double.parseDouble(tmp.get("hkc014").toString()));
/*     */         }
/* 951 */         String hkc200 = null;
/* 952 */         if (tmp.get("hkc200") != null) {
/* 953 */           hkc200 = tmp.get("hkc200").toString();
/*     */         }
/* 955 */         String aae008 = null;
/* 956 */         if (tmp.get("aae008") != null) {
/* 957 */           aae008 = tmp.get("aae008").toString();
/*     */         }
/* 959 */         String aae010 = null;
/* 960 */         if (tmp.get("aae010") != null) {
/* 961 */           aae010 = tmp.get("aae010").toString();
/*     */         }
/* 963 */         String hkc301 = null;
/* 964 */         if (tmp.get("hkc301") != null) {
/* 965 */           hkc301 = tmp.get("hkc301").toString();
/*     */         }
/* 967 */         redto.setHkc001(hkc001);
/* 968 */         redto.setHkc009(hkc009);
/* 969 */         redto.setHkc010(hkc010);
/* 970 */         redto.setHkc013(hkc013);
/* 971 */         redto.setHkc014(hkc014);
/* 972 */         redto.setHkc200(hkc200);
/* 973 */         redto.setAae008(aae008);
/* 974 */         redto.setAae010(aae010);
/* 975 */         redto.setHkc301(hkc301);
/*     */       } 
/*     */     }
/* 978 */     return redto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmedical\civilmedclaimsaudit\CivilMedClaimsAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
