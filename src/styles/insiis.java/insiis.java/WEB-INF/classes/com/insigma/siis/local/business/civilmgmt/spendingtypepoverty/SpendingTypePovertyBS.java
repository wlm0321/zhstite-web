/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.spendingtypepoverty;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60_lsjl;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61_lsjl;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.RepBusinessDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.RepSectionDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.RepStandardDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk04;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk06;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk07;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk09;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk40;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk41;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk42;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk46;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc6;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc7;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcb;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea04;
/*     */ import com.insigma.siis.local.module.civilmedical.civilmedclaimsaudit.CivilMedClaimsAuditDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.spendingtypepoverty.SpendingTypePovertyDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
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
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class SpendingTypePovertyBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  77 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     String str = "";
/*  81 */     if (aac001 != null && !aac001.equals("")) {
/*  82 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  84 */     CommonQueryBS query_person = new CommonQueryBS();
/*  85 */     query_person.setConnection(sess.connection());
/*     */     
/*  87 */     String sql = "select a.hkc001,a.aac001,d.aac003,d.aae135,c.hkc037, b.hkc051,e.hkc052,e.hkc053,c.hkc075,c.hkc076,c.hkc077,e.hkc078,e.hkc079, e.hkc078 hkc078_z,e.hkc079 hkc079_z  from hkc1 a,hkc4 b,hkc5 c,ac01 d,hkc6 e ,Ae02 f,sysuser g  where a.hkc001=b.hkc001 and a.hkc001=c.hkc001 and e.aaz002=f.aaz002 and f.aae011=g.username and g.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  91 */       new CivilUtil()).filterArea() + ")" + 
/*  92 */       " and  a.hkc320='0' and a.aac001=d.aac001  and b.hkc050='4' " + 
/*  93 */       " and a.hkc001=e.hkc001 " + 
/*  94 */       str;
/*  95 */     query_person.setQuerySQL(sql);
/*  96 */     Vector<?> vector_person = query_person.query();
/*  97 */     Iterator<?> iterator_person = vector_person.iterator();
/*  98 */     while (iterator_person.hasNext()) {
/*  99 */       HashMap tmp = (HashMap)iterator_person.next();
/* 100 */       TownCheckDTO dto = new TownCheckDTO();
/* 101 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 102 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */     
/* 106 */     String sql2 = "select a.hkc001,a.aac001,d.aac003,d.aae135,c.hkc037,'H10006' hkc051,e.hkc052,e.hkc053,c.hkc075,c.hkc076,c.hkc077,e.hkc078,e.hkc079,e.hkc078 hkc078_z,e.hkc079 hkc079_z from hk40 a,hk25 b,hk06 c,ac01 d,hk07 e,Ae02 f,sysuser g ,hk01 h where a.hkc001=b.hkc001 and a.hkc001=c.hkc001 and c.aae100 = '1' and e.aae100 = '1' and e.aaz002=f.aaz002 and f.aae011=g.username and g.userid in(" + (
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 112 */       new CivilUtil()).filterArea() + ") " + 
/* 113 */       "and a.aac001=d.aac001 and a.hkc001=e.hkc001 and a.hkc142 in('8') " + 
/* 114 */       "and (b.hkc312='1' and b.hkc313='1' and b.hkc314='1' and b.hkc310='3') and h.aae100='2' and a.hkc001=h.hkc001 " + str;
/*     */     
/* 116 */     query_person.setQuerySQL(sql2);
/* 117 */     Vector<?> vector_person2 = query_person.query();
/* 118 */     Iterator<?> iterator_person2 = vector_person2.iterator();
/* 119 */     while (iterator_person2.hasNext()) {
/* 120 */       HashMap tmp = (HashMap)iterator_person2.next();
/* 121 */       TownCheckDTO dto = new TownCheckDTO();
/* 122 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 123 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */     
/* 127 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(InterfaceQueryDTO ifdto) throws AppException {
/* 132 */     Long aac001 = ifdto.getAac001();
/* 133 */     Long hkc001 = ifdto.getHkc001();
/* 134 */     String aaa121 = ifdto.getAaa121();
/* 135 */     AlterInfoDTO dto = new AlterInfoDTO();
/*     */     
/* 137 */     HBSession sess = HBUtil.getHBSession();
/* 138 */     if (aaa121 == "H10006" || aaa121.equals("H10006")) {
/* 139 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + hkc001 + 
/* 140 */           " and aae100='2'").uniqueResult();
/* 141 */       if (hk01 == null) {
/* 142 */         throw new AppException("璇ヤ汉鍛樼殑鏍稿鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/*     */       
/* 145 */       Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 146 */       BeanUtil.propertyCopy(hk40, dto);
/*     */       
/* 148 */       Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk40.getAac001()).uniqueResult();
/* 149 */       if (ac == null) {
/* 150 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 152 */       dto.setAac003(ac.getAac003());
/* 153 */       dto.setAac004(ac.getAac004());
/* 154 */       dto.setAae135(ac.getAae135());
/* 155 */       dto.setAac006((String)ac.getAac006());
/*     */       
/* 157 */       List<Hk41> list_hk41 = sess.createQuery(
/* 158 */           "from Hk41 where hkc001=" + hk40.getHkc001()).list();
/* 159 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 160 */       if (list_hk41 != null && list_hk41.size() > 0) {
/* 161 */         for (Hk41 hk41 : list_hk41) {
/* 162 */           HKC2DTO hkc2dto = new HKC2DTO();
/* 163 */           Ac01 ac01 = (Ac01)sess.createQuery(
/* 164 */               "from Ac01 where aac001=" + hk41.getId().getAac001())
/* 165 */             .uniqueResult();
/* 166 */           if (ac01 == null) {
/* 167 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 169 */           BeanUtil.propertyCopy(hk41, hkc2dto);
/* 170 */           BeanUtil.propertyCopy(hk41.getId(), hkc2dto);
/* 171 */           hkc2dto.setAac003(ac01.getAac003());
/* 172 */           hkc2dto.setAae135(ac01.getAae135());
/* 173 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/* 175 */           hkc2dto.setAac006((String)ac01.getAac006());
/* 176 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hk41.getHkc024())));
/* 177 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/* 180 */       dto.setHkc2Data(list);
/*     */ 
/*     */ 
/*     */       
/* 184 */       String sqlb = "select aac001, aae030, aae031 from acn6t where aac001 =" + dto.getAac001() + 
/* 185 */         " and hkc001=" + dto.getHkc001() + " and hkc050='0'";
/* 186 */       SQLQuery sQLQuery = sess.createSQLQuery(sqlb);
/* 187 */       Iterator<Object[]> ite2 = sQLQuery.list().iterator();
/* 188 */       if (ite2.hasNext()) {
/* 189 */         Object[] obj = ite2.next();
/* 190 */         if (obj[0] != null && !obj[0].equals("")) {
/*     */           
/* 192 */           dto.setAke010S(obj[1].toString());
/* 193 */           dto.setAke010E(obj[2].toString());
/*     */         } 
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 199 */       Hk42 hk42 = (Hk42)sess.createQuery(
/* 200 */           "from Hk42 where hkc001=" + hk40.getHkc001()).uniqueResult();
/* 201 */       if (hk42 == null) {
/* 202 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 204 */       BeanUtil.propertyCopy(hk42, dto);
/*     */ 
/*     */       
/* 207 */       Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 208 */       if (hk09 != null) {
/* 209 */         BeanUtil.propertyCopy(hk09, dto);
/*     */       }
/*     */       
/* 212 */       Hk04 hk04 = (Hk04)sess.createQuery("from Hk04 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 213 */       if (hk04 != null) {
/* 214 */         dto.setHkc505(hk04.getHkc505());
/* 215 */         dto.setHkc503(hk04.getHkc503());
/* 216 */         dto.setHkc502(hk04.getHkc502());
/* 217 */         dto.setHkc504(hk04.getHkc504());
/* 218 */         dto.setHkc509(hk04.getHkc509());
/*     */       } 
/*     */       
/* 221 */       Hk06 hk06 = (Hk06)sess.createQuery(
/* 222 */           "from Hk06 where aae100 = '1' and hkc001=" + hk01.getHkc001()).uniqueResult();
/* 223 */       if (hk06 == null) {
/* 224 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 226 */       BeanUtil.propertyCopy(hk06, dto);
/*     */       
/* 228 */       Hk07 hk07 = (Hk07)sess.createQuery("from Hk07 where aae100 = '1' and hkc001=" + dto.getHkc001()).uniqueResult();
/*     */ 
/*     */       
/* 231 */       dto.setHkc078_z(hk07.getHkc078());
/* 232 */       dto.setHkc079_z(hk07.getHkc079());
/* 233 */       dto.setHkc052_z(hk07.getHkc052());
/* 234 */       dto.setHkc037_z(hk07.getHkc037());
/* 235 */       dto.setHkc189(hk07.getHkc189());
/*     */     } else {
/*     */       
/* 238 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 239 */           "from Hkc1 where aac001=" + aac001 + " and hkc320='0'")
/* 240 */         .uniqueResult();
/* 241 */       if (hkc1 == null) {
/* 242 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 244 */       BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */       
/* 247 */       Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/* 248 */       if (ac == null) {
/* 249 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 251 */       dto.setAac003(ac.getAac003());
/* 252 */       dto.setAac004(ac.getAac004());
/* 253 */       dto.setAae135(ac.getAae135());
/* 254 */       dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 259 */       List<Hkc2> list_hkc2 = sess.createQuery(
/* 260 */           "from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/* 261 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 262 */       if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 263 */         for (Hkc2 hkc2 : list_hkc2) {
/* 264 */           HKC2DTO hkc2dto = new HKC2DTO();
/* 265 */           Ac01 ac01 = (Ac01)sess.createQuery(
/* 266 */               "from Ac01 where aac001=" + hkc2.getId().getAac001())
/* 267 */             .uniqueResult();
/* 268 */           if (ac01 == null) {
/* 269 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 271 */           BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 272 */           BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 273 */           hkc2dto.setAac003(ac01.getAac003());
/* 274 */           hkc2dto.setAae135(ac01.getAae135());
/* 275 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/* 277 */           hkc2dto.setAac006((String)ac01.getAac006());
/* 278 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 279 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/* 282 */       dto.setHkc2Data(list);
/*     */       
/* 284 */       Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 285 */           "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 286 */       if (hkc3 == null) {
/* 287 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 289 */       BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */       
/* 292 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 293 */       if (hkc8 != null) {
/* 294 */         BeanUtil.propertyCopy(hkc8, dto);
/*     */       }
/*     */       
/* 297 */       Hkc5 hkc5 = (Hkc5)sess.createQuery(
/* 298 */           "from Hkc5 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 299 */       if (hkc5 == null) {
/* 300 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 302 */       BeanUtil.propertyCopy(hkc5, dto);
/*     */       
/* 304 */       Hkc6 hkc6 = (Hkc6)sess.createQuery("from Hkc6 where hkc001=" + dto.getHkc001()).uniqueResult();
/*     */ 
/*     */       
/* 307 */       dto.setHkc189(hkc6.getHkc189());
/* 308 */       dto.setHkc078_z(hkc6.getHkc078());
/* 309 */       dto.setHkc079_z(hkc6.getHkc079());
/* 310 */       dto.setHkc052_z(hkc6.getHkc052());
/* 311 */       dto.setHkc037_z(hkc6.getHkc037());
/*     */     } 
/* 313 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 314 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 315 */     return dto;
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
/*     */   public void save(SpendingTypePovertyDTO dto) throws AppException, ParseException {
/* 327 */     HBSession sess = HBUtil.getHBSession();
/* 328 */     String hkc051 = dto.getHkc051();
/* 329 */     Long hkc001 = dto.getHkc001();
/* 330 */     if (hkc051 == "H10006" || hkc051.equals("H10006")) {
/* 331 */       InterfaceQueryDTO dtoif = new InterfaceQueryDTO();
/* 332 */       BeanUtil.propertyCopy(dto, dtoif);
/* 333 */       dtoif.setAaa121(hkc051);
/* 334 */       hkc001 = (new CivilUtil()).dataTrans(dtoif);
/* 335 */       dto.setHkc001(hkc001);
/*     */     } 
/*     */     
/* 338 */     Hk04 hk04 = (Hk04)sess.createQuery("from Hk04 where hkc506 = '1' and hkc001=" + hkc001).uniqueResult();
/* 339 */     if (hk04 != null) {
/* 340 */       hk04.setHkc506("0");
/* 341 */       sess.update(hk04);
/* 342 */       Hk46 hk46 = (Hk46)sess.createQuery("from Hk46 where hkc506 = '1' and aac001=" + dto.getAac001()).uniqueResult();
/* 343 */       if (hk46 != null) {
/* 344 */         hk46.setHkc506("0");
/* 345 */         sess.update(hk46);
/*     */       } 
/* 347 */       Hk46 hk46_1 = new Hk46();
/* 348 */       hk46_1.setAac001(hk04.getAac001());
/* 349 */       hk46_1.setHkc001(hkc001);
/* 350 */       hk46_1.setHkc096(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 351 */       hk46_1.setHkc501(hk04.getHkc501());
/* 352 */       hk46_1.setHkc502(hk04.getHkc502());
/* 353 */       hk46_1.setHkc503(hk04.getHkc503());
/* 354 */       hk46_1.setHkc504(hk04.getHkc504());
/* 355 */       hk46_1.setHkc505(hk04.getHkc505());
/* 356 */       hk46_1.setHkc508(hk04.getHkc508());
/* 357 */       hk46_1.setHkc509(hk04.getHkc509());
/* 358 */       hk46_1.setHkc506("1");
/* 359 */       hk46_1.setHkc507(hk04.getHkc507());
/* 360 */       sess.save(hk46_1);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 365 */     Hkc7 hkc7 = (Hkc7)sess.createQuery("from Hkc7 where hkc001=" + hkc001).uniqueResult();
/* 366 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 367 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCB");
/* 368 */     if (hkc7 != null) {
/* 369 */       BeanUtil.propertyCopy(dto, hkc7);
/* 370 */       hkc7.setHkc052(dto.getHkc052_q());
/* 371 */       hkc7.setHkc078(dto.getHkc078_q());
/* 372 */       hkc7.setHkc079(dto.getHkc079_q());
/* 373 */       hkc7.setOpseno(opseno);
/* 374 */       sess.update(hkc7);
/*     */     } else {
/*     */       
/* 377 */       hkc7 = new Hkc7();
/* 378 */       BeanUtil.propertyCopy(dto, hkc7);
/* 379 */       hkc7.setHkc051("1");
/* 380 */       hkc7.setHkc052(dto.getHkc052_q());
/* 381 */       hkc7.setHkc078(dto.getHkc078_q());
/* 382 */       hkc7.setHkc079(dto.getHkc079_q());
/* 383 */       hkc7.setOpseno(opseno);
/* 384 */       sess.save(hkc7);
/*     */     } 
/*     */ 
/*     */     
/* 388 */     Hkcb hkcb = new Hkcb();
/* 389 */     BeanUtil.propertyCopy(hkc7, hkcb);
/* 390 */     hkcb.setAaz308(aaz308);
/* 391 */     hkcb.setOpseno(opseno);
/* 392 */     sess.save(hkcb);
/*     */     
/* 394 */     Hkc4 hkc4 = (Hkc4)sess.createQuery("from Hkc4 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 395 */     if (hkc4 == null) {
/* 396 */       throw new AppException("瀹℃壒璁板綍涓嶅瓨鍦紒");
/*     */     }
/* 398 */     if (dto.getHkc053() == null || dto.getHkc053().equals("")) {
/* 399 */       throw new AppException("璇烽€夋嫨璁惧鏍哥粨鏋滐紒");
/*     */     }
/* 401 */     if (dto.getHkc053().equals("1")) {
/* 402 */       hkc4.setHkc050("6");
/* 403 */     } else if (dto.getHkc053().equals("2")) {
/* 404 */       hkc4.setHkc050("8");
/*     */     } else {
/* 406 */       hkc4.setHkc050("7");
/*     */     } 
/* 408 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 409 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 410 */       if (hk01 != null) {
/* 411 */         hk01.setAae100("0");
/* 412 */         sess.update(hk01);
/*     */       } 
/* 414 */       if (dto.getHkc053().equals("3")) {
/* 415 */         Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 416 */         if (hkc1 != null) {
/* 417 */           hkc1.setAae100("0");
/* 418 */           sess.update(hkc1);
/*     */         } 
/*     */       } 
/*     */     } 
/* 422 */     hkc4.setHkc051("H00008");
/* 423 */     hkc4.setAaz002(dto.getAaz002());
/* 424 */     sess.update(hkc4);
/*     */     
/* 426 */     HK25DTO dto1 = new HK25DTO();
/* 427 */     dto1.setHkc001(dto.getHkc001());
/* 428 */     dto1.setAac001(dto.getAac001());
/* 429 */     dto1.setHkc310("2");
/* 430 */     dto1.setHkc037(dto.getHkc037());
/* 431 */     dto1.setHkc312("1");
/* 432 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 433 */       dto1.setHkc313("1");
/*     */     } else {
/* 435 */       dto1.setHkc313("0");
/*     */     } 
/* 437 */     dto1.setHkc314("1");
/* 438 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 439 */     dto1.setHkc316("3");
/* 440 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 443 */     (new CivilUtil()).saveHK25(dto1);
/*     */ 
/*     */     
/* 446 */     if (hkc4.getHkc050().equals("6")) {
/* 447 */       Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc320='0' and hkc001=" + dto.getHkc001()).uniqueResult();
/* 448 */       if (hkc1 == null) {
/* 449 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪俊鎭紒");
/*     */       }
/* 451 */       hkc1.setHkc178(DateUtil.stringToDate(dto.getHkc076(), "yyyy-MM-dd"));
/* 452 */       hkc1.setHkc077(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 453 */       hkc1.setAae100("1");
/* 454 */       hkc1.setHkc320("1");
/* 455 */       hkc1.setHkc009("5");
/* 456 */       hkc1.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 457 */       sess.update(hkc1);
/*     */       
/* 459 */       Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 460 */       if (hkc5 == null) {
/* 461 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏉戞牳瀵规剰瑙侊紒");
/*     */       }
/* 463 */       hkc5.setHkc077(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 464 */       sess.update(hkc5);
/*     */       
/* 466 */       Ac60 ac60 = new Ac60();
/* 467 */       Ac60Id id = new Ac60Id();
/* 468 */       id.setAac001(dto.getAac001());
/* 469 */       id.setEae003("83");
/* 470 */       Long sq_lsjlid = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_LSJLID")));
/* 471 */       BeanUtil.propertyCopy(dto, ac60);
/* 472 */       Ac60 ac60_up = (Ac60)sess.createQuery("from Ac60  where aac001=" + dto.getAac001() + " and eae003='83'").uniqueResult();
/*     */       
/* 474 */       if (ac60_up != null) {
/* 475 */         Ac60_lsjl ac60_lsjl = new Ac60_lsjl();
/* 476 */         BeanUtil.propertyCopy(ac60_up, ac60_lsjl);
/* 477 */         ac60_lsjl.setId(sq_lsjlid);
/* 478 */         ac60_lsjl.setAac001(id.getAac001());
/* 479 */         ac60_lsjl.setEae003(id.getEae003());
/* 480 */         ac60_lsjl.setOpseno(opseno);
/* 481 */         ac60_lsjl.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 482 */         ac60_lsjl.setAae012(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 483 */         ac60_lsjl.setAae217(HBUtil.getSysdate());
/* 484 */         sess.save(ac60_lsjl);
/* 485 */         String eae007 = dto.getHkc076().replace("-", "").substring(0, 6);
/* 486 */         ac60_up.setEae007(Long.valueOf(Long.parseLong(eae007)));
/* 487 */         ac60_up.setAaz001(Long.valueOf(0L));
/* 488 */         ac60_up.setAaz159(Long.valueOf(0L));
/* 489 */         ac60_up.setAae116("0");
/* 490 */         ac60_up.setAae145("11");
/* 491 */         SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
/* 492 */         Date date = sdf.parse(eae007);
/* 493 */         Calendar calendar = Calendar.getInstance();
/* 494 */         calendar.setTime(date);
/* 495 */         calendar.add(2, 11);
/* 496 */         String eae008 = sdf.format(calendar.getTime());
/* 497 */         ac60_up.setEae008(Long.valueOf(Long.parseLong(eae008)));
/* 498 */         ac60_up.setAae008(hkc1.getAae008());
/* 499 */         ac60_up.setAae010(hkc1.getAae010());
/* 500 */         sess.update(ac60_up);
/*     */       } else {
/* 502 */         ac60.setId(id);
/* 503 */         String eae007 = dto.getHkc076().replace("-", "").substring(0, 6);
/* 504 */         ac60.setEae007(Long.valueOf(Long.parseLong(eae007)));
/* 505 */         ac60.setAaz001(Long.valueOf(0L));
/* 506 */         ac60.setAaz159(Long.valueOf(0L));
/* 507 */         ac60.setAae116("0");
/* 508 */         ac60.setAae145("11");
/* 509 */         SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
/* 510 */         Date date = sdf.parse(eae007);
/* 511 */         Calendar calendar = Calendar.getInstance();
/* 512 */         calendar.setTime(date);
/* 513 */         calendar.add(2, 11);
/* 514 */         String eae008 = sdf.format(calendar.getTime());
/* 515 */         ac60.setEae008(Long.valueOf(Long.parseLong(eae008)));
/* 516 */         ac60.setAae008(hkc1.getAae008());
/* 517 */         ac60.setAae010(hkc1.getAae010());
/* 518 */         sess.save(ac60);
/*     */       } 
/*     */       
/* 521 */       Ac61 ac61 = new Ac61();
/* 522 */       Ac61 ac61_up = (Ac61)sess.createQuery("from Ac61  where aac001=" + dto.getAac001() + " and aaa036='830001'").uniqueResult();
/* 523 */       if (ac61_up != null) {
/* 524 */         Ac61_lsjl ac61_lsjl = new Ac61_lsjl();
/* 525 */         BeanUtil.propertyCopy(ac61_up, ac61_lsjl);
/* 526 */         ac61_lsjl.setId(sq_lsjlid);
/* 527 */         ac61_lsjl.setOpseno(opseno);
/* 528 */         ac61_lsjl.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 529 */         ac61_lsjl.setAae012(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 530 */         ac61_lsjl.setAae217(HBUtil.getSysdate());
/* 531 */         sess.save(ac61_lsjl);
/*     */         
/* 533 */         ac61_up.setAac001(dto.getAac001());
/* 534 */         ac61_up.setAaa036("830001");
/* 535 */         ac61_up.setAae019(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 536 */         String eae007 = dto.getHkc076().replace("-", "").substring(0, 6);
/* 537 */         SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
/* 538 */         Date date = sdf.parse(eae007);
/* 539 */         Calendar calendar = Calendar.getInstance();
/* 540 */         calendar.setTime(date);
/* 541 */         calendar.add(2, 11);
/* 542 */         String eae008 = sdf.format(calendar.getTime());
/* 543 */         ac61_up.setAae041(Long.valueOf(Long.parseLong(eae007)));
/* 544 */         ac61_up.setAae042(Long.valueOf(Long.parseLong(eae008)));
/* 545 */         sess.update(ac61_up);
/*     */       } else {
/* 547 */         ac61.setAac001(dto.getAac001());
/* 548 */         ac61.setAaa036("830001");
/* 549 */         ac61.setAae019(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 550 */         String eae007 = dto.getHkc076().replace("-", "").substring(0, 6);
/* 551 */         SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
/* 552 */         Date date = sdf.parse(eae007);
/* 553 */         Calendar calendar = Calendar.getInstance();
/* 554 */         calendar.setTime(date);
/* 555 */         calendar.add(2, 11);
/* 556 */         String eae008 = sdf.format(calendar.getTime());
/* 557 */         ac61.setAae041(Long.valueOf(Long.parseLong(eae007)));
/* 558 */         ac61.setAae042(Long.valueOf(Long.parseLong(eae008)));
/* 559 */         ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 560 */         sess.save(ac61);
/*     */       } 
/*     */ 
/*     */       
/* 564 */       SysCal syscal = new SysCal();
/* 565 */       Long eac064_s = Long.valueOf(0L);
/*     */       
/* 567 */       String eac064_s_temp = dto.getHkc076().replace("-", "").substring(0, 8);
/* 568 */       Ea04 ea04 = (Ea04)sess.createQuery(
/* 569 */           "from Ea04 where eaz065<= trunc(to_date(" + eac064_s_temp + ",'yyyy-mm-dd'),'dd') and trunc(to_date(" + eac064_s_temp + ",'yyyy-mm-dd'),'dd') <=eaz067")
/* 570 */         .uniqueResult();
/* 571 */       if (ea04 != null) {
/* 572 */         eac064_s = ea04.getAae002();
/*     */       } else {
/* 574 */         int i_year = Integer.parseInt(eac064_s_temp.substring(0, 4));
/* 575 */         int i_month = Integer.parseInt(eac064_s_temp.substring(4, 6));
/* 576 */         String errDate = getLastDayOfMonth(i_year, i_month);
/* 577 */         throw new AppException("璇疯仈绯荤郴缁熺鐞嗗憳澧炲姞鏀粯涓氬姟鏈熶负" + errDate + "鎵€鍦ㄥ尯闂寸殑绯荤粺鎿嶄綔鏃ュ巻锛?);
/*     */       } 
/* 579 */       Long eac064_e = DateUtil.addMonths(syscal, -1, 4);
/* 580 */       int months = DateUtil.monthsBetween_L(eac064_e, eac064_s) + 1;
/* 581 */       if (months > 0) {
/* 582 */         List<RepSectionDTO> lst = new ArrayList<RepSectionDTO>();
/* 583 */         RepSectionDTO dtoa = new RepSectionDTO();
/* 584 */         dtoa.setAae019(ac61.getAae019());
/* 585 */         dtoa.setEac064_s(eac064_s);
/* 586 */         dtoa.setEac064_e(eac064_e);
/* 587 */         RepStandardDTO dtob = new RepStandardDTO();
/* 588 */         dtob.setHkc180(hkc1.getHkc180());
/* 589 */         dtob.setHkc181(hkc1.getHkc181());
/* 590 */         dtob.setHkc182(hkc1.getHkc182());
/* 591 */         dtob.setHkc183(hkc1.getHkc183());
/* 592 */         lst = (new CivilUtil()).getStandard(dtoa, dtob);
/* 593 */         for (int i = 0; i < lst.size(); i++) {
/* 594 */           RepBusinessDTO rbdto = new RepBusinessDTO();
/* 595 */           rbdto.setAaz002(dto.getAaz002());
/* 596 */           rbdto.setAac001(hkc1.getAac001());
/* 597 */           rbdto.setAae002(hkc1.getAae002());
/* 598 */           rbdto.setAae008(hkc1.getAae008());
/* 599 */           rbdto.setAae009(ac60.getAae009());
/* 600 */           rbdto.setAae010(hkc1.getAae010());
/* 601 */           rbdto.setAae013("浣庢敹鍏ユ柊澧炰汉鍛樿ˉ鍙?);
/* 602 */           rbdto.setAae019(((RepSectionDTO)lst.get(i)).getAae019());
/* 603 */           rbdto.setEac046(((RepSectionDTO)lst.get(i)).getAae019());
/* 604 */           rbdto.setAae145(ac60.getAae145());
/* 605 */           rbdto.setAaz001(ac60.getAaz001());
/* 606 */           rbdto.setAaz159(ac60.getAaz159());
/* 607 */           rbdto.setEac014(ac60.getEac014());
/* 608 */           rbdto.setEac015(ac60.getEac015());
/* 609 */           rbdto.setEac016(ac60.getEac016());
/*     */           
/* 611 */           rbdto.setEac064_s(((RepSectionDTO)lst.get(i)).getEac064_s());
/* 612 */           rbdto.setEac064_e(((RepSectionDTO)lst.get(i)).getEac064_e());
/* 613 */           rbdto.setEae003(id.getEae003());
/*     */           
/* 615 */           rbdto.setEaz049(ac60.getEaz049());
/*     */           
/* 617 */           rbdto.setAae140(id.getEae003());
/* 618 */           rbdto.setAae042(eac064_s);
/*     */ 
/*     */ 
/*     */           
/* 622 */           rbdto.setEic023("60");
/*     */           
/* 624 */           (new CivilUtil()).RepOrBackBusiness(rbdto);
/*     */         } 
/*     */       } 
/* 627 */     } else if (hkc4.getHkc050().equals("7")) {
/* 628 */       Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc320='0' and hkc001=" + dto.getHkc001()).uniqueResult();
/* 629 */       if (hkc1 == null) {
/* 630 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪俊鎭紒");
/*     */       }
/* 632 */       hkc1.setHkc320("2");
/* 633 */       sess.update(hkc1);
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String getLastDayOfMonth(int year, int month) {
/* 649 */     Calendar cal = Calendar.getInstance();
/*     */     
/* 651 */     cal.set(1, year);
/*     */     
/* 653 */     cal.set(2, month - 1);
/*     */     
/* 655 */     int lastDay = cal.getActualMaximum(5);
/*     */     
/* 657 */     cal.set(5, lastDay);
/*     */     
/* 659 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/* 660 */     String lastDayOfMonth = sdf.format(cal.getTime());
/*     */     
/* 662 */     return lastDayOfMonth;
/*     */   }
/*     */   
/*     */   public CivilMedClaimsAuditDTO takeMedExpenses(CivilMedClaimsAuditDTO dto) throws AppException {
/* 666 */     CivilMedClaimsAuditDTO redto = new CivilMedClaimsAuditDTO();
/* 667 */     HBSession sess = HBUtil.getHBSession();
/* 668 */     CommonQueryBS query = new CommonQueryBS();
/* 669 */     query.setConnection(sess.connection());
/*     */ 
/*     */     
/* 672 */     Ac01 ac01 = (Ac01)sess.createQuery(
/* 673 */         "from Ac01 where aac001=" + dto.getAac001()).uniqueResult();
/* 674 */     if (ac01 == null) {
/* 675 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 677 */     redto.setAac003(ac01.getAac003());
/* 678 */     redto.setAae135(ac01.getAae135());
/*     */ 
/*     */     
/* 681 */     String jtaac001 = dto.getJtaac001();
/* 682 */     String[] jts = jtaac001.split("a");
/* 683 */     String j = "'"; byte b; int i; String[] arrayOfString1;
/* 684 */     for (i = (arrayOfString1 = jts).length, b = 0; b < i; ) { String jt = arrayOfString1[b];
/* 685 */       j = String.valueOf(j) + jt + "','"; b++; }
/*     */     
/* 687 */     j = j.substring(3, j.length() - 2);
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
/*     */     
/* 750 */     String sqlS = "select aac001,aaz001,aac003,eac001,aae135,aab004,aae044,ekb065,ekb066,aaz308,aaz216,aae283,aaz217,akc194,expcla from (";
/*     */ 
/*     */     
/* 753 */     String sql0 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065, t.ekb066 - nvl((select sum(eke022) from kc22  where aaz216 = t.aaz216 and aae283 = t.aae283  and ake001 = '7000000000000001'),0) - nvl((select sum(akc268) from kc22 where aaz216 = t.aaz216 and aae283 = t.aae283),0) ekb066, t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,decode(v.aae100 ,'1','0','0','2','9') expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q,acn7t v where t.aac001 = q.aac001 and v.hkc001=" + 
/*     */ 
/*     */ 
/*     */       
/* 757 */       dto.getHkc001() + " and v.aaz308_kc25=t.aaz308 and " + 
/* 758 */       "t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 in (" + j + ") and t.ake010>=" + 
/* 759 */       dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/* 760 */       "and not exists (select 1 from acn7 where aaz308_kc25=t.aaz308) " + 
/* 761 */       "and exists (select 1 from acn7t where aaz308_kc25=t.aaz308) ";
/*     */     
/* 763 */     String sql1 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065, t.ekb066,t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'1' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 in (" + 
/*     */       
/* 765 */       j + ") and t.ake010>=" + 
/* 766 */       dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/* 767 */       "and exists (select 1 from acn7 where aaz308_kc25=t.aaz308)";
/*     */     
/* 769 */     String sql2 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065, t.ekb066, t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'3' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 in (" + 
/*     */ 
/*     */       
/* 772 */       j + ") and t.ake010>=" + 
/* 773 */       dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/* 774 */       "and not exists (select 1 from acn7 where aaz308_kc25=t.aaz308) " + 
/* 775 */       "and not exists (select 1 from acn7t where aaz308_kc25=t.aaz308) ";
/*     */     
/* 777 */     String sqlE = ") where ake010>=" + dto.getAke010S() + " and ake010<=" + dto.getAke010E() + " and aka077='0' " + 
/* 778 */       "order by akc194 desc";
/*     */ 
/*     */     
/* 781 */     String sqlMT = "select aac001,aaz001,aac003,eac001,aae135,aab004,aae044,ekb065,0 ekb066,aaz308,aaz216,aaz283 aae283,aaz217,to_date(akc194,'yyyy-mm-dd hh24:mi:ss'),expcla,to_number(to_char(sysdate,'yyyymmdd')) ake010,'0' aka077 from hk60 t where t.aac001 in (" + 
/*     */ 
/*     */       
/* 784 */       j + ") and t.hkc001=" + dto.getHkc001();
/*     */     
/* 786 */     String sql = String.valueOf(sqlS) + sql0 + " union all " + sql1 + " union all " + sql2 + " union all " + sqlMT + sqlE;
/* 787 */     query.setQuerySQL(sql);
/* 788 */     Vector<?> vector = query.query();
/* 789 */     Iterator<?> iterator = vector.iterator();
/* 790 */     List<MedExpensesDTO> expData = new ArrayList<MedExpensesDTO>();
/* 791 */     if (iterator != null)
/*     */     {
/* 793 */       while (iterator.hasNext()) {
/*     */         
/* 795 */         HashMap tmp = (HashMap)iterator.next();
/* 796 */         Long aac001 = Long.valueOf(Long.parseLong(tmp.get("aac001").toString()));
/* 797 */         Long aaz001 = Long.valueOf(Long.parseLong(tmp.get("aaz001").toString()));
/* 798 */         String aac003 = tmp.get("aac003").toString();
/* 799 */         String eac001 = tmp.get("eac001").toString();
/* 800 */         String aae135 = tmp.get("aae135").toString();
/* 801 */         String aab004 = tmp.get("aab004").toString();
/* 802 */         String aae044 = tmp.get("aae044").toString();
/* 803 */         Double ekb065 = Double.valueOf(Double.parseDouble(tmp.get("ekb065").toString()));
/* 804 */         Double ekb066 = Double.valueOf(Double.parseDouble(tmp.get("ekb066").toString()));
/*     */ 
/*     */         
/* 807 */         Long aaz308 = Long.valueOf(Long.parseLong(tmp.get("aaz308").toString()));
/* 808 */         Long aaz216 = Long.valueOf(Long.parseLong(tmp.get("aaz216").toString()));
/* 809 */         Long aae283 = Long.valueOf(Long.parseLong(tmp.get("aae283").toString()));
/* 810 */         Long aaz217 = Long.valueOf(Long.parseLong(tmp.get("aaz217").toString()));
/* 811 */         String expcla = tmp.get("expcla").toString();
/* 812 */         String akc194 = tmp.get("akc194").toString();
/* 813 */         MedExpensesDTO expdto = new MedExpensesDTO();
/* 814 */         expdto.setAac001(aac001);
/* 815 */         expdto.setAaz001(aaz001);
/* 816 */         expdto.setAac003(aac003);
/* 817 */         expdto.setEac001(eac001);
/* 818 */         expdto.setAae135(aae135);
/* 819 */         expdto.setAab004(aab004);
/* 820 */         expdto.setAae044(aae044);
/* 821 */         expdto.setEkb065(ekb065);
/* 822 */         expdto.setEkb066(ekb066);
/*     */         
/* 824 */         expdto.setAaz308(aaz308);
/* 825 */         expdto.setAaz216(aaz216);
/* 826 */         expdto.setAae283(aae283);
/* 827 */         expdto.setAaz217(aaz217);
/* 828 */         expdto.setExpcla(expcla);
/* 829 */         expdto.setAkc194(akc194);
/* 830 */         expData.add(expdto);
/*     */       } 
/*     */     }
/* 833 */     redto.setExpData(expData);
/*     */     
/* 835 */     CommonQueryBS queryHkc001 = new CommonQueryBS();
/* 836 */     queryHkc001.setConnection(sess.connection());
/* 837 */     String sqlHkc001 = "select * from hk01 t where t.hkc001 = " + dto.getHkc001();
/* 838 */     queryHkc001.setQuerySQL(sqlHkc001);
/* 839 */     Vector<?> vectorHkc001 = queryHkc001.query();
/* 840 */     Iterator<?> iteratorH = vectorHkc001.iterator();
/* 841 */     if (iteratorH != null)
/*     */     {
/* 843 */       while (iteratorH.hasNext()) {
/*     */         
/* 845 */         HashMap tmp = (HashMap)iteratorH.next();
/* 846 */         Long hkc001 = Long.valueOf(Long.parseLong(tmp.get("hkc001").toString()));
/* 847 */         String hkc009 = null;
/* 848 */         if (tmp.get("hkc009") != null) {
/* 849 */           hkc009 = tmp.get("hkc009").toString();
/*     */         }
/* 851 */         String hkc010 = null;
/* 852 */         if (tmp.get("hkc010") != null) {
/* 853 */           hkc010 = tmp.get("hkc010").toString();
/*     */         }
/* 855 */         String hkc013 = null;
/* 856 */         if (tmp.get("hkc013") != null) {
/* 857 */           hkc013 = tmp.get("hkc013").toString();
/*     */         }
/* 859 */         Double hkc014 = null;
/* 860 */         if (tmp.get("hkc014") != null) {
/* 861 */           hkc014 = Double.valueOf(Double.parseDouble(tmp.get("hkc014").toString()));
/*     */         }
/* 863 */         String hkc200 = null;
/* 864 */         if (tmp.get("hkc200") != null) {
/* 865 */           hkc200 = tmp.get("hkc200").toString();
/*     */         }
/* 867 */         String aae008 = null;
/* 868 */         if (tmp.get("aae008") != null) {
/* 869 */           aae008 = tmp.get("aae008").toString();
/*     */         }
/* 871 */         String aae010 = null;
/* 872 */         if (tmp.get("aae010") != null) {
/* 873 */           aae010 = tmp.get("aae010").toString();
/*     */         }
/* 875 */         String hkc301 = null;
/* 876 */         if (tmp.get("hkc301") != null) {
/* 877 */           hkc301 = tmp.get("hkc301").toString();
/*     */         }
/* 879 */         redto.setHkc001(hkc001);
/* 880 */         redto.setHkc009(hkc009);
/* 881 */         redto.setHkc010(hkc010);
/* 882 */         redto.setHkc013(hkc013);
/* 883 */         redto.setHkc014(hkc014);
/* 884 */         redto.setHkc200(hkc200);
/* 885 */         redto.setAae008(aae008);
/* 886 */         redto.setAae010(aae010);
/* 887 */         redto.setHkc301(hkc301);
/*     */       } 
/*     */     }
/* 890 */     return redto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\spendingtypepoverty\SpendingTypePovertyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
