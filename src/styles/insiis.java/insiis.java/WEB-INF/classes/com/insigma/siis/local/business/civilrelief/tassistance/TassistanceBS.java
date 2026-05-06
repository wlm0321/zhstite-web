/*     */ package WEB.com.insigma.siis.local.business.civilrelief.tassistance;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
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
/*     */ import com.insigma.siis.local.business.civilrelief.entity.Hxl1;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.districtcheck.DistrictCheckDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.towncheck.TownCheckDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Calendar;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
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
/*     */ public class TassistanceBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  68 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*  71 */     String str = "";
/*  72 */     if (aac001 != null && !aac001.equals("")) {
/*  73 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  75 */     CommonQueryBS query_person = new CommonQueryBS();
/*  76 */     query_person.setConnection(sess.connection());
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
/*  97 */     String sql2 = "select a.hkc001,a.aac001,d.aac003,d.aae135,c.hkc037,'H10006' hkc051,e.hkc052,e.hkc053,c.hkc075,c.hkc076,c.hkc077,e.hkc078,e.hkc079,e.hkc078 hkc078_z,e.hkc079 hkc079_z,a.hkc142 from hk40 a,hk25 b,hk06 c,ac01 d,hk07 e,Ae02 f,sysuser g ,hk01 h where a.hkc001=b.hkc001 and a.hkc001=c.hkc001 and e.aaz002=f.aaz002 and f.aae011=g.username and g.userid in(" + (
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 103 */       new CivilUtil()).filterArea() + ") " + 
/* 104 */       "and a.aac001=d.aac001 and a.hkc001=e.hkc001 and a.hkc142 in('6') " + 
/* 105 */       "and (b.hkc312='1' and b.hkc313='1' and b.hkc314='1' and b.hkc310='3') and h.aae100='2' and a.hkc001=h.hkc001 " + str;
/*     */     
/* 107 */     query_person.setQuerySQL(sql2);
/* 108 */     Vector<?> vector_person2 = query_person.query();
/* 109 */     Iterator<?> iterator_person2 = vector_person2.iterator();
/* 110 */     while (iterator_person2.hasNext()) {
/* 111 */       HashMap tmp = (HashMap)iterator_person2.next();
/* 112 */       TownCheckDTO dto = new TownCheckDTO();
/* 113 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 114 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */     
/* 118 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(InterfaceQueryDTO ifdto) throws AppException {
/* 123 */     Long aac001 = ifdto.getAac001();
/* 124 */     Long hkc001 = ifdto.getHkc001();
/* 125 */     String aaa121 = ifdto.getAaa121();
/* 126 */     AlterInfoDTO dto = new AlterInfoDTO();
/*     */     
/* 128 */     HBSession sess = HBUtil.getHBSession();
/* 129 */     if (aaa121 == "H10006" || aaa121.equals("H10006")) {
/* 130 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + hkc001 + 
/* 131 */           " and aae100='2'").uniqueResult();
/* 132 */       if (hk01 == null) {
/* 133 */         throw new AppException("璇ヤ汉鍛樼殑鏍稿鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/*     */       
/* 136 */       Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 137 */       BeanUtil.propertyCopy(hk40, dto);
/*     */       
/* 139 */       Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk40.getAac001()).uniqueResult();
/* 140 */       if (ac == null) {
/* 141 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 143 */       dto.setAac003(ac.getAac003());
/* 144 */       dto.setAac004(ac.getAac004());
/* 145 */       dto.setAae135(ac.getAae135());
/* 146 */       dto.setAac006((String)ac.getAac006());
/*     */       
/* 148 */       List<Hk41> list_hk41 = sess.createQuery(
/* 149 */           "from Hk41 where hkc001=" + hk40.getHkc001()).list();
/* 150 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 151 */       if (list_hk41 != null && list_hk41.size() > 0) {
/* 152 */         for (Hk41 hk41 : list_hk41) {
/* 153 */           HKC2DTO hkc2dto = new HKC2DTO();
/* 154 */           Ac01 ac01 = (Ac01)sess.createQuery(
/* 155 */               "from Ac01 where aac001=" + hk41.getId().getAac001())
/* 156 */             .uniqueResult();
/* 157 */           if (ac01 == null) {
/* 158 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 160 */           BeanUtil.propertyCopy(hk41, hkc2dto);
/* 161 */           BeanUtil.propertyCopy(hk41.getId(), hkc2dto);
/* 162 */           hkc2dto.setAac003(ac01.getAac003());
/* 163 */           hkc2dto.setAae135(ac01.getAae135());
/* 164 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/* 166 */           hkc2dto.setAac006((String)ac01.getAac006());
/* 167 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hk41.getHkc024())));
/* 168 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/* 171 */       dto.setHkc2Data(list);
/*     */       
/* 173 */       Hk42 hk42 = (Hk42)sess.createQuery(
/* 174 */           "from Hk42 where hkc001=" + hk40.getHkc001()).uniqueResult();
/* 175 */       if (hk42 == null) {
/* 176 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 178 */       BeanUtil.propertyCopy(hk42, dto);
/*     */ 
/*     */       
/* 181 */       Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 182 */       if (hk09 != null) {
/* 183 */         BeanUtil.propertyCopy(hk09, dto);
/*     */       }
/*     */       
/* 186 */       Hk06 hk06 = (Hk06)sess.createQuery(
/* 187 */           "from Hk06 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 188 */       if (hk06 == null) {
/* 189 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 191 */       BeanUtil.propertyCopy(hk06, dto);
/*     */       
/* 193 */       Hk07 hk07 = (Hk07)sess.createQuery("from Hk07 where hkc001=" + dto.getHkc001()).uniqueResult();
/*     */ 
/*     */       
/* 196 */       dto.setHkc078_z(hk07.getHkc078());
/* 197 */       dto.setHkc079_z(hk07.getHkc079());
/* 198 */       dto.setHkc052_z(hk07.getHkc052());
/* 199 */       dto.setHkc037_z(hk07.getHkc037());
/* 200 */       dto.setHkc189(hk07.getHkc189());
/*     */     } else {
/*     */       
/* 203 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 204 */           "from Hkc1 where aac001=" + aac001 + " and hkc320='0'")
/* 205 */         .uniqueResult();
/* 206 */       if (hkc1 == null) {
/* 207 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 209 */       BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */       
/* 212 */       Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/* 213 */       if (ac == null) {
/* 214 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 216 */       dto.setAac003(ac.getAac003());
/* 217 */       dto.setAac004(ac.getAac004());
/* 218 */       dto.setAae135(ac.getAae135());
/* 219 */       dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 224 */       List<Hkc2> list_hkc2 = sess.createQuery(
/* 225 */           "from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/* 226 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 227 */       if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 228 */         for (Hkc2 hkc2 : list_hkc2) {
/* 229 */           HKC2DTO hkc2dto = new HKC2DTO();
/* 230 */           Ac01 ac01 = (Ac01)sess.createQuery(
/* 231 */               "from Ac01 where aac001=" + hkc2.getId().getAac001())
/* 232 */             .uniqueResult();
/* 233 */           if (ac01 == null) {
/* 234 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/* 236 */           BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 237 */           BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 238 */           hkc2dto.setAac003(ac01.getAac003());
/* 239 */           hkc2dto.setAae135(ac01.getAae135());
/* 240 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/* 242 */           hkc2dto.setAac006((String)ac01.getAac006());
/* 243 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 244 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/* 247 */       dto.setHkc2Data(list);
/*     */       
/* 249 */       Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 250 */           "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 251 */       if (hkc3 == null) {
/* 252 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 254 */       BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */       
/* 257 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 258 */       if (hkc8 != null) {
/* 259 */         BeanUtil.propertyCopy(hkc8, dto);
/*     */       }
/*     */       
/* 262 */       Hkc5 hkc5 = (Hkc5)sess.createQuery(
/* 263 */           "from Hkc5 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 264 */       if (hkc5 == null) {
/* 265 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 267 */       BeanUtil.propertyCopy(hkc5, dto);
/*     */       
/* 269 */       Hkc6 hkc6 = (Hkc6)sess.createQuery("from Hkc6 where hkc001=" + dto.getHkc001()).uniqueResult();
/*     */ 
/*     */       
/* 272 */       dto.setHkc189(hkc6.getHkc189());
/* 273 */       dto.setHkc078_z(hkc6.getHkc078());
/* 274 */       dto.setHkc079_z(hkc6.getHkc079());
/* 275 */       dto.setHkc052_z(hkc6.getHkc052());
/* 276 */       dto.setHkc037_z(hkc6.getHkc037());
/*     */     } 
/* 278 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 279 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 280 */     return dto;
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
/* 291 */     HBSession sess = HBUtil.getHBSession();
/* 292 */     String hkc051 = dto.getHkc051();
/* 293 */     Long hkc001 = dto.getHkc001();
/* 294 */     if (hkc051 == "H10006" || hkc051.equals("H10006")) {
/* 295 */       InterfaceQueryDTO dtoif = new InterfaceQueryDTO();
/* 296 */       BeanUtil.propertyCopy(dto, dtoif);
/* 297 */       dtoif.setAaa121(hkc051);
/* 298 */       hkc001 = (new CivilUtil()).dataTrans(dtoif);
/* 299 */       dto.setHkc001(hkc001);
/*     */     } 
/* 301 */     Hkc7 hkc7 = (Hkc7)sess.createQuery("from Hkc7 where hkc001=" + hkc001).uniqueResult();
/* 302 */     Long opseno = new Long(OpLogManager.getOpseno());
/* 303 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCB");
/* 304 */     if (hkc7 != null) {
/* 305 */       BeanUtil.propertyCopy(dto, hkc7);
/* 306 */       hkc7.setHkc052(dto.getHkc052_q());
/* 307 */       hkc7.setHkc078(dto.getHkc078_q());
/* 308 */       hkc7.setHkc079(dto.getHkc079_q());
/* 309 */       hkc7.setOpseno(opseno);
/* 310 */       sess.update(hkc7);
/*     */     } else {
/*     */       
/* 313 */       hkc7 = new Hkc7();
/* 314 */       BeanUtil.propertyCopy(dto, hkc7);
/* 315 */       hkc7.setHkc051("1");
/* 316 */       hkc7.setHkc052(dto.getHkc052_q());
/* 317 */       hkc7.setHkc078(dto.getHkc078_q());
/* 318 */       hkc7.setHkc079(dto.getHkc079_q());
/* 319 */       hkc7.setOpseno(opseno);
/* 320 */       sess.save(hkc7);
/*     */     } 
/*     */ 
/*     */     
/* 324 */     Hkcb hkcb = new Hkcb();
/* 325 */     BeanUtil.propertyCopy(hkc7, hkcb);
/* 326 */     hkcb.setAaz308(aaz308);
/* 327 */     hkcb.setOpseno(opseno);
/* 328 */     sess.save(hkcb);
/*     */     
/* 330 */     Hkc4 hkc4 = (Hkc4)sess.createQuery("from Hkc4 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 331 */     if (hkc4 == null) {
/* 332 */       throw new AppException("瀹℃壒璁板綍涓嶅瓨鍦紒");
/*     */     }
/* 334 */     if (dto.getHkc053() == null || dto.getHkc053().equals("")) {
/* 335 */       throw new AppException("璇烽€夋嫨璁惧鏍哥粨鏋滐紒");
/*     */     }
/* 337 */     if (dto.getHkc053().equals("1")) {
/* 338 */       hkc4.setHkc050("6");
/* 339 */     } else if (dto.getHkc053().equals("2")) {
/* 340 */       hkc4.setHkc050("8");
/*     */     } else {
/* 342 */       hkc4.setHkc050("7");
/*     */     } 
/* 344 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 345 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 346 */       if (hk01 != null) {
/* 347 */         hk01.setAae100("0");
/* 348 */         sess.update(hk01);
/*     */       } 
/* 350 */       if (dto.getHkc053().equals("3")) {
/* 351 */         Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 352 */         if (hkc1 != null) {
/* 353 */           hkc1.setAae100("0");
/* 354 */           sess.update(hkc1);
/*     */         } 
/*     */       } 
/*     */     } 
/* 358 */     hkc4.setHkc051("H00008");
/* 359 */     hkc4.setAaz002(dto.getAaz002());
/* 360 */     sess.update(hkc4);
/*     */     
/* 362 */     HK25DTO dto1 = new HK25DTO();
/* 363 */     dto1.setHkc001(dto.getHkc001());
/* 364 */     dto1.setAac001(dto.getAac001());
/* 365 */     dto1.setHkc310("2");
/* 366 */     dto1.setHkc037(dto.getHkc037());
/* 367 */     dto1.setHkc312("1");
/* 368 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 369 */       dto1.setHkc313("1");
/*     */     } else {
/* 371 */       dto1.setHkc313("0");
/*     */     } 
/* 373 */     dto1.setHkc314("1");
/* 374 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 375 */     dto1.setHkc316("3");
/* 376 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 379 */     Hxl1 hxl1 = new Hxl1();
/* 380 */     Long sq_hxl001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HXL001")));
/* 381 */     hxl1.setAac001(dto.getAac001());
/* 382 */     hxl1.setAae002(Long.valueOf(Long.parseLong(dto.getHkc076())));
/* 383 */     hxl1.setAae013(dto.getAae013());
/* 384 */     hxl1.setAaz002(dto.getAaz002());
/* 385 */     hxl1.setHkc001(dto.getHkc001());
/* 386 */     hxl1.setHkc037(dto.getHkc037());
/* 387 */     hxl1.setHkc035(DateUtil.stringToDate(dto.getHkc079_q(), "yyyy-MM-dd"));
/* 388 */     hxl1.setHkc036(dto.getHkc078_q());
/* 389 */     hxl1.setHxl002(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 390 */     hxl1.setHxl001(sq_hxl001);
/* 391 */     hxl1.setHxl003("0");
/* 392 */     sess.save(hxl1);
/*     */ 
/*     */     
/* 395 */     (new CivilUtil()).saveHK25(dto1);
/*     */ 
/*     */     
/* 398 */     if (hkc4.getHkc050().equals("6")) {
/* 399 */       Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc320='0' and hkc001=" + dto.getHkc001()).uniqueResult();
/* 400 */       if (hkc1 == null) {
/* 401 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */       }
/* 403 */       hkc1.setHkc178(DateUtil.stringToDate(String.valueOf(dto.getHkc076()) + "01", "yyyyMMdd"));
/* 404 */       hkc1.setHkc077(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 405 */       hkc1.setAae100("1");
/* 406 */       hkc1.setHkc320("1");
/* 407 */       hkc1.setAae002(Long.valueOf(DateUtil.sysDateToNum().longValue() / 100L));
/* 408 */       sess.update(hkc1);
/*     */       
/* 410 */       Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 411 */       if (hkc5 == null) {
/* 412 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏉戞牳瀵规剰瑙侊紒");
/*     */       }
/* 414 */       hkc5.setHkc077(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 415 */       sess.update(hkc5);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 547 */     else if (hkc4.getHkc050().equals("7")) {
/* 548 */       Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc320='0' and hkc001=" + dto.getHkc001()).uniqueResult();
/* 549 */       if (hkc1 == null) {
/* 550 */         throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */       }
/* 552 */       hkc1.setHkc320("2");
/* 553 */       sess.update(hkc1);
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
/* 569 */     Calendar cal = Calendar.getInstance();
/*     */     
/* 571 */     cal.set(1, year);
/*     */     
/* 573 */     cal.set(2, month - 1);
/*     */     
/* 575 */     int lastDay = cal.getActualMaximum(5);
/*     */     
/* 577 */     cal.set(5, lastDay);
/*     */     
/* 579 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/* 580 */     String lastDayOfMonth = sdf.format(cal.getTime());
/*     */     
/* 582 */     return lastDayOfMonth;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilrelief\tassistance\TassistanceBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
