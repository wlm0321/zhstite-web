/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.districtedgecheck;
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
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea04;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn3;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acp2;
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
/*     */ public class DistrictEdgeCheckBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  72 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     String str = "";
/*  76 */     if (aac001 != null && !aac001.equals("")) {
/*  77 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  79 */     CommonQueryBS query_person = new CommonQueryBS();
/*  80 */     query_person.setConnection(sess.connection());
/*     */     
/*  82 */     String sql = "select a.hkc001,a.aac001,d.aac003,d.aae135,c.hkc037, b.hkc051,e.hkc052,e.hkc053,c.hkc075,c.hkc076,c.hkc077,e.hkc078,e.hkc079, e.hkc078 hkc078_z,e.hkc079 hkc079_z  from hkc1 a,hkc4 b,hkc5 c,ac01 d,hkc6 e ,Ae02 f,sysuser g  where a.hkc001=b.hkc001 and a.hkc001=c.hkc001 and e.aaz002=f.aaz002 and f.aae011=g.username and g.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  86 */       new CivilUtil()).filterArea() + ")" + 
/*  87 */       " and  a.hkc320='0' and a.aac001=d.aac001  and b.hkc050='4' " + 
/*  88 */       " and a.hkc001=e.hkc001 and a.hkc009 in('3','4') " + 
/*  89 */       str;
/*  90 */     query_person.setQuerySQL(sql);
/*  91 */     Vector<?> vector_person = query_person.query();
/*  92 */     Iterator<?> iterator_person = vector_person.iterator();
/*  93 */     while (iterator_person.hasNext()) {
/*  94 */       HashMap tmp = (HashMap)iterator_person.next();
/*  95 */       TownCheckDTO dto = new TownCheckDTO();
/*  96 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  97 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */     
/* 101 */     String sql2 = "select a.hkc001,a.aac001,d.aac003,d.aae135,c.hkc037,'H10006' hkc051,e.hkc052,e.hkc053,c.hkc075,c.hkc076,c.hkc077,e.hkc078,e.hkc079,e.hkc078 hkc078_z,e.hkc079 hkc079_z from hk40 a,hk25 b,hk06 c,ac01 d,hk07 e,Ae02 f,sysuser g ,hk01 h where a.hkc001=b.hkc001 and a.hkc001=c.hkc001 and e.aaz002=f.aaz002 and f.aae011=g.username and g.userid in(" + (
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 107 */       new CivilUtil()).filterArea() + ") " + 
/* 108 */       "and a.aac001=d.aac001 and a.hkc001=e.hkc001 and a.hkc142 in('2') " + 
/* 109 */       "and (b.hkc312='1' and b.hkc313='1' and b.hkc314='1' and b.hkc310='3') and h.aae100='2' and a.hkc001=h.hkc001 " + str;
/*     */     
/* 111 */     query_person.setQuerySQL(sql2);
/* 112 */     Vector<?> vector_person2 = query_person.query();
/* 113 */     Iterator<?> iterator_person2 = vector_person2.iterator();
/* 114 */     while (iterator_person2.hasNext()) {
/* 115 */       HashMap tmp = (HashMap)iterator_person2.next();
/* 116 */       TownCheckDTO dto = new TownCheckDTO();
/* 117 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 118 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */     
/* 122 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(InterfaceQueryDTO ifdto) throws AppException {
/* 127 */     Long aac001 = ifdto.getAac001();
/* 128 */     Long hkc001 = ifdto.getHkc001();
/* 129 */     String aaa121 = ifdto.getAaa121();
/* 130 */     AlterInfoDTO dto = new AlterInfoDTO();
/*     */     
/* 132 */     HBSession sess = HBUtil.getHBSession();
/* 133 */     if (aaa121 == "H10006" || aaa121.equals("H10006")) {
/* 134 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + hkc001 + 
/* 135 */           " and aae100='2'").uniqueResult();
/* 136 */       if (hk01 == null) {
/* 137 */         throw new AppException("璇ヤ汉鍛樼殑鏍稿鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/*     */       
/* 140 */       Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 141 */       BeanUtil.propertyCopy(hk40, dto);
/*     */       
/* 143 */       Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk40.getAac001()).uniqueResult();
/* 144 */       if (ac == null) {
/* 145 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 147 */       dto.setAac003(ac.getAac003());
/* 148 */       dto.setAac004(ac.getAac004());
/* 149 */       dto.setAae135(ac.getAae135());
/* 150 */       dto.setAac006((String)ac.getAac006());
/*     */       
/* 152 */       List<Hk41> list_hk41 = sess.createQuery(
/* 153 */           "from Hk41 where hkc001=" + hk40.getHkc001()).list();
/* 154 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 155 */       if (list_hk41 != null && list_hk41.size() > 0) {
/* 156 */         for (Hk41 hk41 : list_hk41) {
/* 157 */           HKC2DTO hkc2dto = new HKC2DTO();
/* 158 */           Ac01 ac01 = (Ac01)sess.createQuery(
/* 159 */               "from Ac01 where aac001=" + hk41.getId().getAac001())
/* 160 */             .uniqueResult();
/* 161 */           if (ac01 == null) {
/* 162 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 164 */           BeanUtil.propertyCopy(hk41, hkc2dto);
/* 165 */           BeanUtil.propertyCopy(hk41.getId(), hkc2dto);
/* 166 */           hkc2dto.setAac003(ac01.getAac003());
/* 167 */           hkc2dto.setAae135(ac01.getAae135());
/* 168 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/* 170 */           hkc2dto.setAac006((String)ac01.getAac006());
/* 171 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hk41.getHkc024())));
/* 172 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/* 175 */       dto.setHkc2Data(list);
/*     */       
/* 177 */       Hk42 hk42 = (Hk42)sess.createQuery(
/* 178 */           "from Hk42 where hkc001=" + hk40.getHkc001()).uniqueResult();
/* 179 */       if (hk42 == null) {
/* 180 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 182 */       BeanUtil.propertyCopy(hk42, dto);
/*     */ 
/*     */       
/* 185 */       Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 186 */       if (hk09 != null) {
/* 187 */         BeanUtil.propertyCopy(hk09, dto);
/*     */       }
/*     */       
/* 190 */       Hk06 hk06 = (Hk06)sess.createQuery(
/* 191 */           "from Hk06 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 192 */       if (hk06 == null) {
/* 193 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 195 */       BeanUtil.propertyCopy(hk06, dto);
/*     */       
/* 197 */       Hk07 hk07 = (Hk07)sess.createQuery("from Hk07 where hkc001=" + dto.getHkc001()).uniqueResult();
/*     */ 
/*     */       
/* 200 */       dto.setHkc078_z(hk07.getHkc078());
/* 201 */       dto.setHkc079_z(hk07.getHkc079());
/* 202 */       dto.setHkc052_z(hk07.getHkc052());
/* 203 */       dto.setHkc037_z(hk07.getHkc037());
/* 204 */       dto.setHkc189(hk07.getHkc189());
/*     */     } else {
/*     */       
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
/* 276 */       dto.setHkc189(hkc6.getHkc189());
/* 277 */       dto.setHkc078_z(hkc6.getHkc078());
/* 278 */       dto.setHkc079_z(hkc6.getHkc079());
/* 279 */       dto.setHkc052_z(hkc6.getHkc052());
/* 280 */       dto.setHkc037_z(hkc6.getHkc037());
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
/*     */   public void save(DistrictCheckDTO dto) throws AppException {
/* 295 */     HBSession sess = HBUtil.getHBSession();
/* 296 */     String hkc051 = dto.getHkc051();
/* 297 */     Long hkc001 = dto.getHkc001();
/* 298 */     if (hkc051 == "H10006" || hkc051.equals("H10006")) {
/* 299 */       InterfaceQueryDTO dtoif = new InterfaceQueryDTO();
/* 300 */       BeanUtil.propertyCopy(dto, dtoif);
/* 301 */       dtoif.setAaa121(hkc051);
/* 302 */       hkc001 = (new CivilUtil()).dataTrans(dtoif);
/* 303 */       dto.setHkc001(hkc001);
/*     */     } 
/* 305 */     Hkc7 hkc7 = (Hkc7)sess.createQuery("from Hkc7 where hkc001=" + hkc001).uniqueResult();
/* 306 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 307 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCB");
/* 308 */     if (hkc7 != null) {
/* 309 */       BeanUtil.propertyCopy(dto, hkc7);
/* 310 */       hkc7.setHkc052(dto.getHkc052_q());
/* 311 */       hkc7.setHkc078(dto.getHkc078_q());
/* 312 */       hkc7.setHkc079(dto.getHkc079_q());
/* 313 */       hkc7.setOpseno(opseno);
/* 314 */       sess.update(hkc7);
/*     */     } else {
/*     */       
/* 317 */       hkc7 = new Hkc7();
/* 318 */       BeanUtil.propertyCopy(dto, hkc7);
/* 319 */       hkc7.setHkc051("1");
/* 320 */       hkc7.setHkc052(dto.getHkc052_q());
/* 321 */       hkc7.setHkc078(dto.getHkc078_q());
/* 322 */       hkc7.setHkc079(dto.getHkc079_q());
/* 323 */       hkc7.setOpseno(opseno);
/* 324 */       sess.save(hkc7);
/*     */     } 
/*     */ 
/*     */     
/* 328 */     Hkcb hkcb = new Hkcb();
/* 329 */     BeanUtil.propertyCopy(hkc7, hkcb);
/* 330 */     hkcb.setAaz308(aaz308);
/* 331 */     hkcb.setOpseno(opseno);
/* 332 */     sess.save(hkcb);
/*     */     
/* 334 */     Hkc4 hkc4 = (Hkc4)sess.createQuery("from Hkc4 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 335 */     if (hkc4 == null) {
/* 336 */       throw new AppException("瀹℃壒璁板綍涓嶅瓨鍦紒");
/*     */     }
/* 338 */     if (dto.getHkc053() == null || dto.getHkc053().equals("")) {
/* 339 */       throw new AppException("璇烽€夋嫨璁惧鏍哥粨鏋滐紒");
/*     */     }
/* 341 */     if (dto.getHkc053().equals("1")) {
/* 342 */       hkc4.setHkc050("6");
/* 343 */     } else if (dto.getHkc053().equals("2")) {
/* 344 */       hkc4.setHkc050("8");
/*     */     } else {
/* 346 */       hkc4.setHkc050("7");
/*     */     } 
/* 348 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 349 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 350 */       if (hk01 != null) {
/* 351 */         hk01.setAae100("0");
/* 352 */         sess.update(hk01);
/*     */       } 
/* 354 */       if (dto.getHkc053().equals("3")) {
/* 355 */         Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 356 */         if (hkc1 != null) {
/* 357 */           hkc1.setAae100("0");
/* 358 */           sess.update(hkc1);
/*     */         } 
/*     */       } 
/*     */     } 
/* 362 */     hkc4.setHkc051("H00008");
/* 363 */     hkc4.setAaz002(dto.getAaz002());
/* 364 */     sess.update(hkc4);
/*     */     
/* 366 */     HK25DTO dto1 = new HK25DTO();
/* 367 */     dto1.setHkc001(dto.getHkc001());
/* 368 */     dto1.setAac001(dto.getAac001());
/* 369 */     dto1.setHkc310("2");
/* 370 */     dto1.setHkc037(dto.getHkc037());
/* 371 */     dto1.setHkc312("1");
/* 372 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 373 */       dto1.setHkc313("1");
/*     */     } else {
/* 375 */       dto1.setHkc313("0");
/*     */     } 
/* 377 */     dto1.setHkc314("1");
/* 378 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 379 */     dto1.setHkc316("3");
/* 380 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 383 */     (new CivilUtil()).saveHK25(dto1);
/*     */ 
/*     */     
/* 386 */     if (hkc4.getHkc050().equals("6")) {
/* 387 */       Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc320='0' and hkc001=" + dto.getHkc001()).uniqueResult();
/* 388 */       if (hkc1 == null) {
/* 389 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */       }
/* 391 */       hkc1.setHkc178(DateUtil.stringToDate(dto.getHkc076(), "yyyy-MM-dd"));
/* 392 */       hkc1.setHkc077(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 393 */       hkc1.setAae100("1");
/* 394 */       hkc1.setHkc320("1");
/* 395 */       hkc1.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 396 */       sess.update(hkc1);
/*     */       
/* 398 */       Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 399 */       if (hkc5 == null) {
/* 400 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏉戞牳瀵规剰瑙侊紒");
/*     */       }
/* 402 */       hkc5.setHkc077(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 403 */       sess.update(hkc5);
/*     */       
/* 405 */       Ac60 ac60 = new Ac60();
/* 406 */       Ac60Id id = new Ac60Id();
/* 407 */       id.setAac001(dto.getAac001());
/* 408 */       id.setEae003("81");
/* 409 */       Long sq_lsjlid = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_LSJLID")));
/* 410 */       BeanUtil.propertyCopy(dto, ac60);
/* 411 */       Ac60 ac60_up = (Ac60)sess.createQuery("from Ac60  where aac001=" + dto.getAac001() + " and eae003='81'").uniqueResult();
/*     */       
/* 413 */       if (ac60_up != null) {
/* 414 */         Ac60_lsjl ac60_lsjl = new Ac60_lsjl();
/* 415 */         BeanUtil.propertyCopy(ac60_up, ac60_lsjl);
/* 416 */         ac60_lsjl.setId(sq_lsjlid);
/* 417 */         ac60_lsjl.setAac001(id.getAac001());
/* 418 */         ac60_lsjl.setEae003(id.getEae003());
/* 419 */         ac60_lsjl.setOpseno(opseno);
/* 420 */         ac60_lsjl.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 421 */         ac60_lsjl.setAae012(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 422 */         ac60_lsjl.setAae217(HBUtil.getSysdate());
/* 423 */         sess.save(ac60_lsjl);
/*     */         
/* 425 */         ac60_up.setEae007(Long.valueOf(Long.parseLong(dto.getHkc076().replace("-", "").substring(0, 6))));
/* 426 */         ac60_up.setAaz001(Long.valueOf(0L));
/* 427 */         ac60_up.setAaz159(Long.valueOf(0L));
/* 428 */         ac60_up.setAae116("0");
/* 429 */         ac60_up.setAae145("11");
/* 430 */         ac60_up.setAae008(hkc1.getAae008());
/* 431 */         ac60_up.setAae010(hkc1.getAae010());
/* 432 */         sess.update(ac60_up);
/*     */       } else {
/* 434 */         ac60.setId(id);
/* 435 */         ac60.setEae007(Long.valueOf(Long.parseLong(dto.getHkc076().replace("-", "").substring(0, 6))));
/* 436 */         ac60.setAaz001(Long.valueOf(0L));
/* 437 */         ac60.setAaz159(Long.valueOf(0L));
/* 438 */         ac60.setAae116("0");
/* 439 */         ac60.setAae145("11");
/* 440 */         ac60.setAae008(hkc1.getAae008());
/* 441 */         ac60.setAae010(hkc1.getAae010());
/* 442 */         sess.save(ac60);
/*     */       } 
/*     */       
/* 445 */       Ac61 ac61 = new Ac61();
/* 446 */       Ac61 ac61_up = (Ac61)sess.createQuery("from Ac61  where aac001=" + dto.getAac001() + " and aaa036='810001'").uniqueResult();
/* 447 */       if (ac61_up != null) {
/* 448 */         Ac61_lsjl ac61_lsjl = new Ac61_lsjl();
/* 449 */         BeanUtil.propertyCopy(ac61_up, ac61_lsjl);
/* 450 */         ac61_lsjl.setId(sq_lsjlid);
/* 451 */         ac61_lsjl.setOpseno(opseno);
/* 452 */         ac61_lsjl.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 453 */         ac61_lsjl.setAae012(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 454 */         ac61_lsjl.setAae217(HBUtil.getSysdate());
/* 455 */         sess.save(ac61_lsjl);
/*     */         
/* 457 */         ac61_up.setAac001(dto.getAac001());
/* 458 */         ac61_up.setAaa036("810001");
/* 459 */         ac61_up.setAae019(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 460 */         ac61_up.setAae041(Long.valueOf(Long.parseLong(dto.getHkc076().replace("-", "").substring(0, 6))));
/* 461 */         sess.update(ac61_up);
/*     */       } else {
/* 463 */         ac61.setAac001(dto.getAac001());
/* 464 */         ac61.setAaa036("810001");
/* 465 */         ac61.setAae019(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 466 */         ac61.setAae041(Long.valueOf(Long.parseLong(dto.getHkc076().replace("-", "").substring(0, 6))));
/* 467 */         ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 468 */         sess.save(ac61);
/*     */       } 
/*     */ 
/*     */       
/* 472 */       SysCal syscal = new SysCal();
/* 473 */       Long eac064_s = Long.valueOf(0L);
/*     */       
/* 475 */       String eac064_s_temp = dto.getHkc076().replace("-", "").substring(0, 8);
/* 476 */       Ea04 ea04 = (Ea04)sess.createQuery(
/* 477 */           "from Ea04 where eaz065<= trunc(last_day(to_date(" + eac064_s_temp + ",'yyyy-mm-dd')),'dd') and trunc(last_day(to_date(" + eac064_s_temp + ",'yyyy-mm-dd')),'dd') <=eaz067")
/* 478 */         .uniqueResult();
/* 479 */       if (ea04 != null) {
/* 480 */         eac064_s = ea04.getAae002();
/*     */       } else {
/* 482 */         int i_year = Integer.parseInt(eac064_s_temp.substring(0, 4));
/* 483 */         int i_month = Integer.parseInt(eac064_s_temp.substring(4, 6));
/* 484 */         String errDate = getLastDayOfMonth(i_year, i_month);
/* 485 */         throw new AppException("璇疯仈绯荤郴缁熺鐞嗗憳澧炲姞鏀粯涓氬姟鏈熶负" + errDate + "鎵€鍦ㄥ尯闂寸殑绯荤粺鎿嶄綔鏃ュ巻锛?);
/*     */       } 
/* 487 */       Long eac064_e = DateUtil.addMonths(syscal, -1, 4);
/* 488 */       int months = DateUtil.monthsBetween_L(eac064_e, eac064_s) + 1;
/* 489 */       if (months > 0) {
/* 490 */         List<RepSectionDTO> lst = new ArrayList<RepSectionDTO>();
/* 491 */         RepSectionDTO dtoa = new RepSectionDTO();
/* 492 */         dtoa.setAae019(ac61.getAae019());
/* 493 */         dtoa.setEac064_s(eac064_s);
/* 494 */         dtoa.setEac064_e(eac064_e);
/* 495 */         RepStandardDTO dtob = new RepStandardDTO();
/* 496 */         dtob.setHkc180(hkc1.getHkc180());
/* 497 */         dtob.setHkc181(hkc1.getHkc181());
/* 498 */         dtob.setHkc182(hkc1.getHkc182());
/* 499 */         dtob.setHkc183(hkc1.getHkc183());
/* 500 */         lst = (new CivilUtil()).getStandard(dtoa, dtob);
/* 501 */         for (int i = 0; i < lst.size(); i++) {
/* 502 */           RepBusinessDTO rbdto = new RepBusinessDTO();
/* 503 */           rbdto.setAaz002(dto.getAaz002());
/* 504 */           rbdto.setAac001(hkc1.getAac001());
/* 505 */           rbdto.setAae002(hkc1.getAae002());
/* 506 */           rbdto.setAae008(hkc1.getAae008());
/* 507 */           rbdto.setAae009(ac60.getAae009());
/* 508 */           rbdto.setAae010(hkc1.getAae010());
/* 509 */           rbdto.setAae013("浣庢敹鍏ユ柊澧炰汉鍛樿ˉ鍙?);
/* 510 */           rbdto.setAae019(((RepSectionDTO)lst.get(i)).getAae019());
/* 511 */           rbdto.setEac046(((RepSectionDTO)lst.get(i)).getAae019());
/* 512 */           rbdto.setAae145(ac60.getAae145());
/* 513 */           rbdto.setAaz001(ac60.getAaz001());
/* 514 */           rbdto.setAaz159(ac60.getAaz159());
/* 515 */           rbdto.setEac014(ac60.getEac014());
/* 516 */           rbdto.setEac015(ac60.getEac015());
/* 517 */           rbdto.setEac016(ac60.getEac016());
/*     */           
/* 519 */           rbdto.setEac064_s(((RepSectionDTO)lst.get(i)).getEac064_s());
/* 520 */           rbdto.setEac064_e(((RepSectionDTO)lst.get(i)).getEac064_e());
/* 521 */           rbdto.setEae003(id.getEae003());
/*     */           
/* 523 */           rbdto.setEaz049(ac60.getEaz049());
/*     */           
/* 525 */           rbdto.setAae140(id.getEae003());
/* 526 */           rbdto.setAae042(eac064_s);
/*     */ 
/*     */ 
/*     */           
/* 530 */           rbdto.setEic023("60");
/*     */           
/* 532 */           (new CivilUtil()).RepOrBackBusiness(rbdto);
/*     */         } 
/*     */       } 
/* 535 */       linkCollection2(hkc1.getAac001(), aaz308);
/* 536 */     } else if (hkc4.getHkc050().equals("7")) {
/* 537 */       Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc320='0' and hkc001=" + dto.getHkc001()).uniqueResult();
/* 538 */       if (hkc1 == null) {
/* 539 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */       }
/* 541 */       hkc1.setHkc320("2");
/* 542 */       sess.update(hkc1);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void linkCollection1(Long aac001, Long aaz308) throws AppException {
/* 551 */     HBSession sess = HBUtil.getHBSession();
/* 552 */     Query query = sess.createQuery("from Hkc1 where aac001=:aac001 and aae100='1' and hkc012 in('1','2','3','4') and hkc320 in(null,'1')");
/* 553 */     query.setLong("aac001", aac001.longValue());
/* 554 */     List<Hkc1> li_Hkc1 = query.list();
/* 555 */     if (li_Hkc1.size() > 0) {
/* 556 */       linkCollectionCore(li_Hkc1.get(0), "01", aaz308);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void linkCollection2(Long aac001, Long aaz308) throws AppException {
/* 565 */     HBSession sess = HBUtil.getHBSession();
/* 566 */     Query query = sess.createQuery("from Hkc1 where aac001=:aac001 and aae100='1' and hkc015 in('1','2','3','4','5') and hkc320 in(null,'1')");
/* 567 */     query.setLong("aac001", aac001.longValue());
/* 568 */     List<Hkc1> li_Hkc1 = query.list();
/* 569 */     if (li_Hkc1.size() > 0) {
/* 570 */       Hkc1 hkc1 = li_Hkc1.get(0);
/* 571 */       if (hkc1.getAab301().equals("330403") || hkc1.getAab301().equals("330411")) {
/* 572 */         linkCollectionCore(li_Hkc1.get(0), "05", aaz308);
/* 573 */       } else if (hkc1.getAab301().equals("330402")) {
/* 574 */         Ac01 ac01 = sess.createQuery("from Ac01 where aac001=" + aac001).list().get(0);
/* 575 */         String bor = ac01.getAae135().substring(6, 14);
/* 576 */         Long b = Long.valueOf(Long.parseLong(bor));
/* 577 */         Long sys = DateUtil.sysDateToNum();
/* 578 */         if (sys.longValue() - b.longValue() > 600000L || sys.longValue() - b.longValue() < 180000L)
/* 579 */         { linkCollectionCore(li_Hkc1.get(0), "02", aaz308); }
/* 580 */         else { linkCollectionCore(li_Hkc1.get(0), "00", aaz308); }
/*     */       
/*     */       } else {
/*     */         return;
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void linkCollectionCore(Hkc1 hkc1, String eac133, Long aaz308) throws AppException {
/* 590 */     HBSession sess = HBUtil.getHBSession();
/* 591 */     Acp2 acp2 = new Acp2();
/* 592 */     Acn2 acn2 = new Acn2();
/* 593 */     Acn3 acn3 = new Acn3();
/* 594 */     Query query = sess.createQuery("from Acp2 where aac001=:aac001 and aae100='1'");
/* 595 */     query.setLong("aac001", hkc1.getAac001().longValue());
/* 596 */     List<Acp2> li_ap = query.list();
/* 597 */     if (li_ap.size() > 0) {
/* 598 */       if (((Acp2)li_ap.get(0)).getAaz308() == null)
/* 599 */         ((Acp2)li_ap.get(0)).setAaz308(aaz308); 
/* 600 */       ((Acp2)li_ap.get(0)).setAac001(hkc1.getAac001());
/* 601 */       ((Acp2)li_ap.get(0)).setAae100("1");
/* 602 */       ((Acp2)li_ap.get(0)).setEac133(eac133);
/* 603 */       ((Acp2)li_ap.get(0)).setEac181("01");
/* 604 */       ((Acp2)li_ap.get(0)).setEac182("1");
/* 605 */       sess.update(li_ap.get(0));
/*     */     } else {
/* 607 */       acp2.setAaz308(aaz308);
/* 608 */       acp2.setAac001(hkc1.getAac001());
/* 609 */       acp2.setAae100("1");
/* 610 */       acp2.setEac133(eac133);
/* 611 */       acp2.setEac181("01");
/* 612 */       acp2.setEac182("1");
/* 613 */       sess.save(acp2);
/*     */     } 
/* 615 */     query = sess.createQuery("from Acn2 where aac001=:aac001");
/* 616 */     query.setLong("aac001", hkc1.getAac001().longValue());
/* 617 */     List<Acn2> li_a2 = query.list();
/* 618 */     if (li_a2.size() > 0) {
/*     */ 
/*     */ 
/*     */       
/* 622 */       ((Acn2)li_a2.get(0)).setEac133(eac133);
/* 623 */       sess.update(li_a2.get(0));
/* 624 */       CopyIgnoreProperty.copy(acn2, acn3);
/*     */     } else {
/* 626 */       acn2.setAac001(hkc1.getAac001());
/* 627 */       acn2.setEac130(hkc1.getEab009());
/* 628 */       acn2.setEac131(hkc1.getEab030());
/* 629 */       acn2.setEac133(eac133);
/* 630 */       sess.save(acn2);
/*     */     } 
/* 632 */     query = sess.createQuery("from Acn3 where aac001=:aac001");
/* 633 */     query.setLong("aac001", hkc1.getAac001().longValue());
/* 634 */     List<Acn3> li_a3 = query.list();
/* 635 */     if (li_a3.size() > 0) {
/* 636 */       if (((Acn3)li_a3.get(0)).getAaz308() == null)
/* 637 */         ((Acn3)li_a3.get(0)).setAaz308(aaz308); 
/* 638 */       ((Acn3)li_a3.get(0)).setEac133(eac133);
/* 639 */       sess.update(li_a3.get(0));
/*     */     } else {
/* 641 */       acn3.setAac001(hkc1.getAac001());
/* 642 */       acn3.setEac130(hkc1.getEab009());
/* 643 */       acn3.setEac131(hkc1.getEab030());
/* 644 */       acn3.setEac133(eac133);
/* 645 */       acn3.setAaz308(aaz308);
/* 646 */       sess.save(acn3);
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
/*     */   public static String getLastDayOfMonth(int year, int month) {
/* 661 */     Calendar cal = Calendar.getInstance();
/*     */     
/* 663 */     cal.set(1, year);
/*     */     
/* 665 */     cal.set(2, month - 1);
/*     */     
/* 667 */     int lastDay = cal.getActualMaximum(5);
/*     */     
/* 669 */     cal.set(5, lastDay);
/*     */     
/* 671 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/* 672 */     String lastDayOfMonth = sdf.format(cal.getTime());
/*     */     
/* 674 */     return lastDayOfMonth;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\districtedgecheck\DistrictEdgeCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
