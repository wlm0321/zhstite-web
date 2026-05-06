/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.districtcheck;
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
/*     */ import com.insigma.siis.local.business.civilmgmt.districtedgecheck.DistrictEdgeCheckBS;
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
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc6;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc7;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcb;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcp;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea04;
/*     */ import com.insigma.siis.local.module.civilmgmt.districtcheck.DistrictCheckDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Calendar;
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
/*     */ public class DistrictCheckBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  73 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     String str = "";
/*  77 */     if (aac001 != null && !aac001.equals("")) {
/*  78 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  80 */     CommonQueryBS query_person = new CommonQueryBS();
/*  81 */     query_person.setConnection(sess.connection());
/*     */     
/*  83 */     String sql1 = "select a.hkc001,a.aac001,d.aac003,d.aae135,c.hkc037, b.hkc051,e.hkc052,e.hkc053,c.hkc075,c.hkc076,c.hkc077,e.hkc078,e.hkc079, e.hkc078 hkc078_z,e.hkc079 hkc079_z  from hkc1 a,hkc4 b,hkc5 c,ac01 d,hkc6 e,Ae02 f,sysuser g  where a.hkc001=b.hkc001 and a.hkc001=c.hkc001 and e.aaz002=f.aaz002 and f.aae011=g.username and g.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  87 */       new CivilUtil()).filterArea() + ")" + 
/*  88 */       " and  a.hkc320='0' and a.aac001=d.aac001  and b.hkc050='4' " + 
/*  89 */       " and a.hkc001=e.hkc001 and a.hkc009 in('1','2') " + 
/*  90 */       str;
/*     */     
/*  92 */     query_person.setQuerySQL(sql1);
/*  93 */     Vector<?> vector_person = query_person.query();
/*  94 */     Iterator<?> iterator_person = vector_person.iterator();
/*  95 */     while (iterator_person.hasNext()) {
/*  96 */       HashMap tmp = (HashMap)iterator_person.next();
/*  97 */       TownCheckDTO dto = new TownCheckDTO();
/*  98 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  99 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */     
/* 103 */     String sql2 = "select a.hkc001,a.aac001,d.aac003,d.aae135,c.hkc037,'H10006' hkc051,e.hkc052,e.hkc053,c.hkc075,c.hkc076,c.hkc077,e.hkc078,e.hkc079,e.hkc078 hkc078_z,e.hkc079 hkc079_z from hk40 a,hk25 b,hk06 c,ac01 d,hk07 e,Ae02 f,sysuser g,hk01 h where a.hkc001=b.hkc001 and a.hkc001=c.hkc001 and e.aaz002=f.aaz002 and f.aae011=g.username and g.userid in(" + (
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 109 */       new CivilUtil()).filterArea() + ") " + 
/* 110 */       "and a.aac001=d.aac001 and a.hkc001=e.hkc001 and a.hkc142 in('1') and b.hkc184='1' and e.aae100='1' " + 
/* 111 */       "and (b.hkc312='1' and b.hkc313='1' and b.hkc314='1' and b.hkc310='3') and h.aae100='2' and a.hkc001=h.hkc001 " + str;
/*     */     
/* 113 */     query_person.setQuerySQL(sql2);
/* 114 */     Vector<?> vector_person2 = query_person.query();
/* 115 */     Iterator<?> iterator_person2 = vector_person2.iterator();
/* 116 */     while (iterator_person2.hasNext()) {
/* 117 */       HashMap tmp = (HashMap)iterator_person2.next();
/* 118 */       TownCheckDTO dto = new TownCheckDTO();
/* 119 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 120 */       list.add(dto);
/*     */     } 
/*     */     
/* 123 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(InterfaceQueryDTO ifdto) throws AppException {
/* 128 */     Long aac001 = ifdto.getAac001();
/* 129 */     Long hkc001 = ifdto.getHkc001();
/* 130 */     String aaa121 = ifdto.getAaa121();
/* 131 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     if (aaa121 == "H10006" || aaa121.equals("H10006")) {
/*     */       
/* 135 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + hkc001 + 
/* 136 */           " and aae100='2'").uniqueResult();
/* 137 */       if (hk01 == null) {
/* 138 */         throw new AppException("璇ヤ汉鍛樼殑鏍稿鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/*     */       
/* 141 */       Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 142 */       BeanUtil.propertyCopy(hk40, dto);
/*     */       
/* 144 */       Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk40.getAac001()).uniqueResult();
/* 145 */       if (ac == null) {
/* 146 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 148 */       dto.setAac003(ac.getAac003());
/* 149 */       dto.setAac004(ac.getAac004());
/* 150 */       dto.setAae135(ac.getAae135());
/* 151 */       dto.setAac006((String)ac.getAac006());
/*     */       
/* 153 */       List<Hk41> list_hk41 = sess.createQuery(
/* 154 */           "from Hk41 where hkc001=" + hk40.getHkc001()).list();
/* 155 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 156 */       if (list_hk41 != null && list_hk41.size() > 0) {
/* 157 */         for (Hk41 hk41 : list_hk41) {
/* 158 */           HKC2DTO hkc2dto = new HKC2DTO();
/* 159 */           Ac01 ac01 = (Ac01)sess.createQuery(
/* 160 */               "from Ac01 where aac001=" + hk41.getId().getAac001())
/* 161 */             .uniqueResult();
/* 162 */           if (ac01 == null) {
/* 163 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 165 */           BeanUtil.propertyCopy(hk41, hkc2dto);
/* 166 */           BeanUtil.propertyCopy(hk41.getId(), hkc2dto);
/* 167 */           hkc2dto.setAac003(ac01.getAac003());
/* 168 */           hkc2dto.setAae135(ac01.getAae135());
/* 169 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/* 171 */           hkc2dto.setAac006((String)ac01.getAac006());
/* 172 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hk41.getHkc024())));
/* 173 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/* 176 */       dto.setHkc2Data(list);
/*     */       
/* 178 */       Hk42 hk42 = (Hk42)sess.createQuery(
/* 179 */           "from Hk42 where hkc001=" + hk40.getHkc001()).uniqueResult();
/* 180 */       if (hk42 == null) {
/* 181 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 183 */       BeanUtil.propertyCopy(hk42, dto);
/*     */ 
/*     */       
/* 186 */       Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk40.getHkc001()).uniqueResult();
/* 187 */       if (hk09 != null) {
/* 188 */         BeanUtil.propertyCopy(hk09, dto);
/*     */       }
/*     */       
/* 191 */       Hk06 hk06 = (Hk06)sess.createQuery(
/* 192 */           "from Hk06 where aae100='1' and hkc001=" + hk40.getHkc001()).uniqueResult();
/* 193 */       if (hk06 == null) {
/* 194 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 196 */       BeanUtil.propertyCopy(hk06, dto);
/*     */       
/* 198 */       Hk07 hk07 = (Hk07)sess.createQuery("from Hk07 where aae100='1' and hkc001=" + dto.getHkc001()).uniqueResult();
/*     */ 
/*     */       
/* 201 */       dto.setHkc078_z(hk07.getHkc078());
/* 202 */       dto.setHkc079_z(hk07.getHkc079());
/* 203 */       dto.setHkc189(hk07.getHkc189());
/* 204 */       dto.setHkc052_z(hk07.getHkc052());
/* 205 */       dto.setHkc037_z(hk07.getHkc037());
/*     */     } else {
/* 207 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 208 */           "from Hkc1 where aac001=" + aac001 + " and hkc320='0'")
/* 209 */         .uniqueResult();
/* 210 */       if (hkc1 == null) {
/* 211 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 213 */       BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */       
/* 216 */       Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/* 217 */       if (ac == null) {
/* 218 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 220 */       dto.setAac003(ac.getAac003());
/* 221 */       dto.setAac004(ac.getAac004());
/* 222 */       dto.setAae135(ac.getAae135());
/* 223 */       dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 228 */       List<Hkc2> list_hkc2 = sess.createQuery(
/* 229 */           "from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/* 230 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 231 */       if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 232 */         for (Hkc2 hkc2 : list_hkc2) {
/* 233 */           HKC2DTO hkc2dto = new HKC2DTO();
/* 234 */           Ac01 ac01 = (Ac01)sess.createQuery(
/* 235 */               "from Ac01 where aac001=" + hkc2.getId().getAac001())
/* 236 */             .uniqueResult();
/* 237 */           if (ac01 == null) {
/* 238 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 240 */           BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 241 */           BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 242 */           hkc2dto.setAac003(ac01.getAac003());
/* 243 */           hkc2dto.setAae135(ac01.getAae135());
/* 244 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/* 246 */           hkc2dto.setAac006((String)ac01.getAac006());
/* 247 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 248 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/* 251 */       dto.setHkc2Data(list);
/*     */       
/* 253 */       Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 254 */           "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 255 */       if (hkc3 == null) {
/* 256 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 258 */       BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */       
/* 261 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 262 */       if (hkc8 != null) {
/* 263 */         BeanUtil.propertyCopy(hkc8, dto);
/*     */       }
/*     */       
/* 266 */       Hkc5 hkc5 = (Hkc5)sess.createQuery(
/* 267 */           "from Hkc5 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 268 */       if (hkc5 == null) {
/* 269 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 271 */       BeanUtil.propertyCopy(hkc5, dto);
/*     */       
/* 273 */       Hkc6 hkc6 = (Hkc6)sess.createQuery("from Hkc6 where hkc001=" + dto.getHkc001()).uniqueResult();
/*     */ 
/*     */       
/* 276 */       dto.setHkc078_z(hkc6.getHkc078());
/* 277 */       dto.setHkc079_z(hkc6.getHkc079());
/* 278 */       dto.setHkc052_z(hkc6.getHkc052());
/* 279 */       dto.setHkc037_z(hkc6.getHkc037());
/* 280 */       dto.setHkc189(hkc6.getHkc189());
/*     */     } 
/* 282 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 283 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 284 */     return dto;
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
/*     */   public void save(DistrictCheckDTO dto) throws AppException {
/* 296 */     HBSession sess = HBUtil.getHBSession();
/* 297 */     String hkc051 = dto.getHkc051();
/* 298 */     Long hkc001 = dto.getHkc001();
/* 299 */     if (hkc051 == "H10006" || hkc051.equals("H10006")) {
/* 300 */       InterfaceQueryDTO dtoif = new InterfaceQueryDTO();
/* 301 */       BeanUtil.propertyCopy(dto, dtoif);
/* 302 */       dtoif.setAaa121(hkc051);
/* 303 */       hkc001 = (new CivilUtil()).dataTrans(dtoif);
/* 304 */       dto.setHkc001(hkc001);
/*     */     } 
/*     */     
/* 307 */     Hkc7 hkc7 = (Hkc7)sess.createQuery("from Hkc7 where hkc001=" + hkc001).uniqueResult();
/* 308 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 309 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCB");
/* 310 */     if (hkc7 != null) {
/* 311 */       BeanUtil.propertyCopy(dto, hkc7);
/* 312 */       hkc7.setHkc052(dto.getHkc052_q());
/* 313 */       hkc7.setHkc078(dto.getHkc078_q());
/* 314 */       hkc7.setHkc079(dto.getHkc079_q());
/* 315 */       hkc7.setOpseno(opseno);
/* 316 */       sess.update(hkc7);
/*     */     } else {
/*     */       
/* 319 */       hkc7 = new Hkc7();
/* 320 */       BeanUtil.propertyCopy(dto, hkc7);
/* 321 */       hkc7.setHkc051("1");
/* 322 */       hkc7.setHkc052(dto.getHkc052_q());
/* 323 */       hkc7.setHkc078(dto.getHkc078_q());
/* 324 */       hkc7.setHkc079(dto.getHkc079_q());
/* 325 */       hkc7.setOpseno(opseno);
/* 326 */       sess.save(hkc7);
/*     */     } 
/*     */ 
/*     */     
/* 330 */     Hkcb hkcb = new Hkcb();
/* 331 */     BeanUtil.propertyCopy(hkc7, hkcb);
/* 332 */     hkcb.setAaz308(aaz308);
/* 333 */     hkcb.setOpseno(opseno);
/* 334 */     sess.save(hkcb);
/*     */     
/* 336 */     String hkc050 = null;
/* 337 */     if (dto.getHkc053() == null || dto.getHkc053().equals("")) {
/* 338 */       throw new AppException("璇烽€夋嫨璁惧鏍哥粨鏋滐紒");
/*     */     }
/* 340 */     if (dto.getHkc053().equals("1")) {
/* 341 */       hkc050 = "6";
/* 342 */     } else if (dto.getHkc053().equals("2")) {
/* 343 */       hkc050 = "8";
/*     */     } else {
/* 345 */       hkc050 = "7";
/*     */     } 
/* 347 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 348 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 349 */       if (hk01 != null) {
/* 350 */         hk01.setAae100("0");
/* 351 */         sess.update(hk01);
/*     */       } 
/* 353 */       if (dto.getHkc053().equals("3")) {
/* 354 */         Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 355 */         if (hkc1 != null) {
/* 356 */           hkc1.setAae100("0");
/* 357 */           sess.update(hkc1);
/*     */         } 
/*     */       } 
/*     */     } 
/* 361 */     if (hkc051 != "H10006" && !hkc051.equals("H10006")) {
/* 362 */       Hkc4 hkc4 = (Hkc4)sess.createQuery("from Hkc4 where hkc001=" + hkc001).uniqueResult();
/* 363 */       if (hkc4 == null) {
/* 364 */         throw new AppException("瀹℃壒璁板綍涓嶅瓨鍦紒");
/*     */       }
/* 366 */       hkc4.setHkc050(hkc050);
/* 367 */       hkc4.setHkc051("H00004");
/* 368 */       hkc4.setAaz002(dto.getAaz002());
/* 369 */       sess.update(hkc4);
/*     */     } 
/*     */ 
/*     */     
/* 373 */     if (dto.getHkc053().equals("1")) {
/* 374 */       Hkcp hkcp = (Hkcp)sess.createQuery("from Hkcp where hkc001=" + hkc001).uniqueResult();
/* 375 */       if (hkcp == null) {
/* 376 */         Hkcp hkcp_new = new Hkcp();
/* 377 */         hkcp_new.setHkc001(hkc001);
/* 378 */         hkcp_new.setHkc323(Long.valueOf(0L));
/* 379 */         hkcp_new.setHkc325("1");
/* 380 */         sess.save(hkcp_new);
/*     */       } else {
/* 382 */         hkcp.setHkc323(Long.valueOf(0L));
/* 383 */         hkcp.setHkc324(null);
/* 384 */         hkcp.setHkc325("1");
/* 385 */         sess.update(hkcp);
/*     */       } 
/* 387 */     } else if (dto.getHkc053().equals("3")) {
/* 388 */       Hkcp hkcp = (Hkcp)sess.createQuery("from Hkcp where hkc001=" + hkc001).uniqueResult();
/* 389 */       if (hkcp == null) {
/* 390 */         Hkcp hkcp_new = new Hkcp();
/* 391 */         hkcp_new.setHkc001(hkc001);
/* 392 */         hkcp_new.setHkc323(Long.valueOf(0L));
/* 393 */         hkcp_new.setHkc325("2");
/* 394 */         sess.save(hkcp_new);
/*     */       } else {
/* 396 */         hkcp.setHkc323(Long.valueOf(0L));
/* 397 */         hkcp.setHkc324(null);
/* 398 */         hkcp.setHkc325("2");
/* 399 */         sess.update(hkcp);
/*     */       } 
/*     */     } 
/*     */     
/* 403 */     HK25DTO dto1 = new HK25DTO();
/* 404 */     dto1.setHkc001(hkc001);
/* 405 */     dto1.setAac001(dto.getAac001());
/* 406 */     dto1.setHkc310("1");
/* 407 */     dto1.setHkc037(dto.getHkc037());
/* 408 */     dto1.setHkc312("1");
/* 409 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 410 */       dto1.setHkc313("1");
/*     */     } else {
/* 412 */       dto1.setHkc313("0");
/*     */     } 
/* 414 */     dto1.setHkc314("1");
/* 415 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 416 */     dto1.setHkc316("3");
/* 417 */     dto1.setHkc052(dto.getHkc052_q());
/* 418 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 421 */     (new CivilUtil()).saveHK25(dto1);
/*     */ 
/*     */     
/* 424 */     if (hkc050.equals("6"))
/* 425 */     { Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc320='0' and hkc001=" + hkc001).uniqueResult();
/* 426 */       if (hkc1 == null) {
/* 427 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */       }
/* 429 */       hkc1.setHkc178(DateUtil.stringToDate(dto.getHkc076(), "yyyy-MM-dd"));
/* 430 */       hkc1.setHkc077(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 431 */       hkc1.setAae100("1");
/* 432 */       hkc1.setHkc320("1");
/* 433 */       hkc1.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 434 */       sess.update(hkc1);
/*     */       
/* 436 */       if (hkc051 != "H10006" && !hkc051.equals("H10006")) {
/* 437 */         Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + hkc001).uniqueResult();
/* 438 */         if (hkc5 == null) {
/* 439 */           throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏉戞牳瀵规剰瑙侊紒");
/*     */         }
/* 441 */         hkc5.setHkc077(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 442 */         sess.update(hkc5);
/*     */       } 
/*     */       
/* 445 */       Long sq_lsjlid = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_LSJLID")));
/* 446 */       Ac60 ac60_delete = (Ac60)sess.createQuery("from Ac60 where eae003='80' and aac001=" + dto.getAac001()).uniqueResult();
/* 447 */       if (ac60_delete != null) {
/* 448 */         Ac60_lsjl ac60_lsjl = new Ac60_lsjl();
/* 449 */         BeanUtil.propertyCopy(ac60_delete, ac60_lsjl);
/* 450 */         ac60_lsjl.setId(sq_lsjlid);
/* 451 */         ac60_lsjl.setAac001(ac60_delete.getId().getAac001());
/* 452 */         ac60_lsjl.setEae003(ac60_delete.getId().getEae003());
/* 453 */         ac60_lsjl.setOpseno(opseno);
/* 454 */         ac60_lsjl.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 455 */         ac60_lsjl.setAae012(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 456 */         ac60_lsjl.setAae217(HBUtil.getSysdate());
/* 457 */         sess.save(ac60_lsjl);
/* 458 */         sess.delete(ac60_delete);
/*     */       } 
/*     */       
/* 461 */       String hql = "select a.aaa036 from Aa17 a where a.eae003='80'";
/* 462 */       Query query = sess.createQuery(hql);
/* 463 */       List<String> list = query.list();
/* 464 */       for (int i = 0; i < list.size(); i++) {
/*     */         
/* 466 */         Ac61 ac61_delete = (Ac61)sess.createQuery("from Ac61 where aaa036=" + ((String)list.get(i)).toString() + " and aac001=" + dto.getAac001()).uniqueResult();
/* 467 */         if (ac61_delete != null) {
/* 468 */           Ac61_lsjl ac61_lsjl = new Ac61_lsjl();
/* 469 */           BeanUtil.propertyCopy(ac61_delete, ac61_lsjl);
/* 470 */           ac61_lsjl.setId(sq_lsjlid);
/* 471 */           ac61_lsjl.setOpseno(opseno);
/* 472 */           ac61_lsjl.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 473 */           ac61_lsjl.setAae012(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 474 */           ac61_lsjl.setAae217(HBUtil.getSysdate());
/* 475 */           sess.save(ac61_lsjl);
/* 476 */           sess.delete(ac61_delete);
/*     */         } 
/*     */       } 
/*     */       
/* 480 */       Ac60 ac60 = new Ac60();
/* 481 */       Ac60Id id = new Ac60Id();
/* 482 */       id.setAac001(dto.getAac001());
/* 483 */       id.setEae003("80");
/* 484 */       BeanUtil.propertyCopy(dto, ac60);
/* 485 */       ac60.setId(id);
/* 486 */       ac60.setEae007(Long.valueOf(Long.parseLong(dto.getHkc076().replace("-", "").substring(0, 6))));
/* 487 */       ac60.setAaz001(Long.valueOf(0L));
/* 488 */       ac60.setAaz159(Long.valueOf(0L));
/* 489 */       ac60.setAae116("0");
/* 490 */       ac60.setAae145("11");
/* 491 */       ac60.setAae008(hkc1.getAae008());
/* 492 */       ac60.setAae010(hkc1.getAae010());
/* 493 */       sess.save(ac60);
/*     */       
/* 495 */       Ac61 ac61 = new Ac61();
/* 496 */       ac61.setAac001(dto.getAac001());
/* 497 */       ac61.setAaa036("800001");
/* 498 */       ac61.setAae019(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 499 */       ac61.setAae041(ac60.getEae007());
/* 500 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 501 */       sess.save(ac61);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 506 */       SysCal syscal = new SysCal();
/* 507 */       Long eac064_s = Long.valueOf(0L);
/*     */       
/* 509 */       String eac064_s_temp = dto.getHkc076().replace("-", "").substring(0, 8);
/* 510 */       Ea04 ea04 = (Ea04)sess.createQuery(
/* 511 */           "from Ea04 where eaz065<= trunc(to_date(" + eac064_s_temp + ",'yyyy-mm-dd'),'dd') and trunc(to_date(" + eac064_s_temp + ",'yyyy-mm-dd'),'dd') <=eaz067")
/* 512 */         .uniqueResult();
/* 513 */       if (ea04 != null) {
/* 514 */         eac064_s = ea04.getAae002();
/*     */       } else {
/* 516 */         int i_year = Integer.parseInt(eac064_s_temp.substring(0, 4));
/* 517 */         int i_month = Integer.parseInt(eac064_s_temp.substring(4, 6));
/* 518 */         String errDate = getLastDayOfMonth(i_year, i_month);
/* 519 */         throw new AppException("璇疯仈绯荤郴缁熺鐞嗗憳澧炲姞鏀粯涓氬姟鏈熶负" + errDate + "鎵€鍦ㄥ尯闂寸殑绯荤粺鎿嶄綔鏃ュ巻锛?);
/*     */       } 
/* 521 */       Long eac064_e = DateUtil.addMonths(syscal, -1, 4);
/* 522 */       int months = DateUtil.monthsBetween_L(eac064_e, eac064_s) + 1;
/* 523 */       if (months > 0) {
/* 524 */         List<RepSectionDTO> lst = new ArrayList<RepSectionDTO>();
/* 525 */         RepSectionDTO dtoa = new RepSectionDTO();
/* 526 */         dtoa.setAae019(ac61.getAae019());
/* 527 */         dtoa.setEac064_s(eac064_s);
/* 528 */         dtoa.setEac064_e(eac064_e);
/* 529 */         RepStandardDTO dtob = new RepStandardDTO();
/* 530 */         dtob.setHkc180(hkc1.getHkc180());
/* 531 */         dtob.setHkc181(hkc1.getHkc181());
/* 532 */         dtob.setHkc182(hkc1.getHkc182());
/* 533 */         dtob.setHkc183(hkc1.getHkc183());
/* 534 */         lst = (new CivilUtil()).getStandard(dtoa, dtob);
/* 535 */         for (int j = 0; j < lst.size(); j++) {
/* 536 */           RepBusinessDTO rbdto = new RepBusinessDTO();
/* 537 */           rbdto.setAaz002(dto.getAaz002());
/* 538 */           rbdto.setAac001(hkc1.getAac001());
/* 539 */           rbdto.setAae002(hkc1.getAae002());
/* 540 */           rbdto.setAae008(hkc1.getAae008());
/* 541 */           rbdto.setAae009(ac60.getAae009());
/* 542 */           rbdto.setAae010(hkc1.getAae010());
/* 543 */           rbdto.setAae013("浣庝繚鏂板浜哄憳琛ュ彂");
/* 544 */           rbdto.setAae019(((RepSectionDTO)lst.get(j)).getAae019());
/* 545 */           rbdto.setEac046(((RepSectionDTO)lst.get(j)).getAae019());
/* 546 */           rbdto.setAae145(ac60.getAae145());
/* 547 */           rbdto.setAaz001(ac60.getAaz001());
/* 548 */           rbdto.setAaz159(ac60.getAaz159());
/* 549 */           rbdto.setEac014(ac60.getEac014());
/* 550 */           rbdto.setEac015(ac60.getEac015());
/* 551 */           rbdto.setEac016(ac60.getEac016());
/*     */           
/* 553 */           rbdto.setEac064_s(((RepSectionDTO)lst.get(j)).getEac064_s());
/* 554 */           rbdto.setEac064_e(((RepSectionDTO)lst.get(j)).getEac064_e());
/* 555 */           rbdto.setEae003(id.getEae003());
/*     */           
/* 557 */           rbdto.setEaz049(ac60.getEaz049());
/*     */           
/* 559 */           rbdto.setAae140(id.getEae003());
/* 560 */           rbdto.setAae042(eac064_s);
/*     */ 
/*     */ 
/*     */           
/* 564 */           rbdto.setEic023("60");
/*     */           
/* 566 */           (new CivilUtil()).RepOrBackBusiness(rbdto);
/*     */         } 
/*     */       } 
/* 569 */       DistrictEdgeCheckBS aecbs = new DistrictEdgeCheckBS();
/* 570 */       aecbs.linkCollection1(hkc1.getAac001(), aaz308); }
/* 571 */     else if (hkc050.equals("7"))
/* 572 */     { Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc320='0' and hkc001=" + dto.getHkc001()).uniqueResult();
/* 573 */       if (hkc1 == null) {
/* 574 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */       }
/* 576 */       hkc1.setHkc320("2");
/* 577 */       sess.update(hkc1); }
/* 578 */     else { hkc050.equals("8"); }
/*     */   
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
/*     */   public static String getLastDayOfMonth(int year, int month) {
/* 597 */     Calendar cal = Calendar.getInstance();
/*     */     
/* 599 */     cal.set(1, year);
/*     */     
/* 601 */     cal.set(2, month - 1);
/*     */     
/* 603 */     int lastDay = cal.getActualMaximum(5);
/*     */     
/* 605 */     cal.set(5, lastDay);
/*     */     
/* 607 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/* 608 */     String lastDayOfMonth = sdf.format(cal.getTime());
/*     */     
/* 610 */     return lastDayOfMonth;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\districtcheck\DistrictCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
