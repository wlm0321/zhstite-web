/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.edgeinfoalteraudit;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.RepBusinessDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.RepSectionDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.RepStandardDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc9;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcc;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EdgeInfoAlterAuditBS
/*     */ {
/*     */   public List<TownCheckDTO> checkPerson(String aac001) throws AppException {
/*  53 */     List<TownCheckDTO> list = new ArrayList<TownCheckDTO>();
/*     */     
/*  55 */     HBSession sess = HBUtil.getHBSession();
/*  56 */     String str = "";
/*  57 */     if (aac001 != null && !aac001.equals("")) {
/*  58 */       str = " and a.aac001='" + aac001 + "'";
/*     */     }
/*  60 */     CommonQueryBS query_person = new CommonQueryBS();
/*  61 */     query_person.setConnection(sess.connection());
/*     */     
/*  63 */     String sql = "select a.aaz002,a.aaz308,a.hkc001,d.aac001,d.aac003,d.aae135,a.hkc037, b.aaa121 hkc051,a.eac060 hkc052, e.operatorname hkc078,to_char(b.aae217,'yyyy-mm-dd') hkc079,a.hkc303 from hkc9 a,Ae02 b,ac01 d,sysuser e,hkc1 f  where a.aaz002=b.aaz002 and a.hkc001=f.hkc001 and e.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  67 */       new CivilUtil()).filterArea() + ")" + 
/*  68 */       " and  a.hkc050='4' and a.eae003='81' and b.aaa121='H00025' and f.aac001=d.aac001  and b.aae011=e.username" + 
/*  69 */       str;
/*  70 */     query_person.setQuerySQL(sql);
/*  71 */     Vector<?> vector_person = query_person.query();
/*  72 */     Iterator<?> iterator_person = vector_person.iterator();
/*  73 */     while (iterator_person.hasNext()) {
/*  74 */       HashMap tmp = (HashMap)iterator_person.next();
/*  75 */       TownCheckDTO dto = new TownCheckDTO();
/*  76 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  77 */       list.add(dto);
/*     */     } 
/*  79 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(String aac001, String aaz002, String aaz308) throws AppException {
/*  84 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*  86 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + aaz308).uniqueResult();
/*  87 */     if (hkc9 == null) {
/*  88 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/*  90 */     dto.setEac060(hkc9.getEac060());
/*  91 */     dto.setEac061(hkc9.getEac061());
/*  92 */     dto.setHkc052_z(hkc9.getHkc304());
/*  93 */     dto.setHkc303(hkc9.getHkc303());
/*     */     
/*  95 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/*  96 */         "from Hkc1 where aac001=" + aac001 + " and aae100='1'")
/*  97 */       .uniqueResult();
/*  98 */     if (hkc1 == null) {
/*  99 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 101 */     CivilUtil cu = new CivilUtil();
/* 102 */     cu.load(Long.valueOf(Long.parseLong(aaz308)));
/* 103 */     cu.setNewValue(hkc1, "HKC1");
/* 104 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */     
/* 107 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/* 108 */     if (ac == null) {
/* 109 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 111 */     dto.setAac003(ac.getAac003());
/* 112 */     dto.setAac004(ac.getAac004());
/* 113 */     dto.setAae135(ac.getAae135());
/* 114 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 119 */     List<Hkcc> list_hkc2 = sess.createQuery(
/* 120 */         "from Hkcc where aaz002=" + aaz002 + " and aae100='1'").list();
/* 121 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 122 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 123 */       for (Hkcc hkcc : list_hkc2) {
/* 124 */         HKC2DTO hkc2dto = new HKC2DTO();
/* 125 */         Ac01 ac01 = (Ac01)sess.createQuery(
/* 126 */             "from Ac01 where aac001=" + hkcc.getAac001())
/* 127 */           .uniqueResult();
/* 128 */         if (ac01 == null) {
/* 129 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 131 */         BeanUtil.propertyCopy(hkcc, hkc2dto);
/* 132 */         hkc2dto.setAac003(ac01.getAac003());
/* 133 */         hkc2dto.setAae135(ac01.getAae135());
/* 134 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 136 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 137 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkcc.getHkc024())));
/* 138 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 141 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/* 144 */     Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 145 */         "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 146 */     if (hkc3 == null) {
/* 147 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 149 */     cu.setNewValue(hkc3, "HKC3");
/* 150 */     BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */     
/* 153 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 154 */     if (hkc8 != null) {
/* 155 */       cu.setNewValue(hkc8, "HKC8");
/* 156 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     } 
/* 158 */     dto.setHkc078_q(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 159 */     dto.setHkc079_q(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 160 */     return dto;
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
/* 172 */     HBSession sess = HBUtil.getHBSession();
/* 173 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from Hkc9 where aaz308=" + dto.getAaz308()).uniqueResult();
/* 174 */     if (hkc9 == null) {
/* 175 */       throw new AppException("涓嶅瓨鍦ㄤ慨鏀逛簨浠朵俊鎭紒");
/*     */     }
/* 177 */     if (!hkc9.getHkc050().equals("4")) {
/* 178 */       throw new AppException("璇ヤ俊鎭凡缁忓鎵癸紒");
/*     */     }
/* 180 */     if (dto.getHkc053().equals("1")) {
/* 181 */       hkc9.setHkc050("6");
/*     */     } else {
/* 183 */       hkc9.setHkc050("7");
/*     */     } 
/* 185 */     hkc9.setAae013(dto.getAae013());
/* 186 */     hkc9.setEac061(dto.getEac061());
/* 187 */     dto.setHkc001(hkc9.getHkc001());
/* 188 */     dto.setAac001(hkc9.getAac001());
/* 189 */     sess.update(hkc9);
/*     */ 
/*     */     
/* 192 */     if (dto.getHkc053().equals("1")) {
/* 193 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 194 */           "from Hkc1 where hkc001=" + dto.getHkc001() + " and aae100='1'")
/* 195 */         .uniqueResult();
/* 196 */       if (hkc1 == null) {
/* 197 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 199 */       CivilUtil cu = new CivilUtil();
/* 200 */       cu.load(dto.getAaz308());
/* 201 */       cu.setNewValue(hkc1, "HKC1");
/* 202 */       sess.update(hkc1);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 207 */       List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 208 */       if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 209 */         for (Hkc2 hkc2 : list_hkc2) {
/* 210 */           sess.delete(hkc2);
/* 211 */           sess.flush();
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 216 */       List<Hkcc> list_hkcc = sess.createQuery(
/* 217 */           "from Hkcc where aaz002=" + dto.getAaz002() + " and aae100='1'").list();
/* 218 */       if (list_hkc2 != null && list_hkcc.size() > 0) {
/* 219 */         for (Hkcc hkcc : list_hkcc) {
/* 220 */           Hkc2 hkc2 = new Hkc2();
/* 221 */           Hkc2Id id = new Hkc2Id();
/* 222 */           BeanUtil.propertyCopy(hkcc, hkc2);
/* 223 */           BeanUtil.propertyCopy(hkcc, id);
/* 224 */           hkc2.setId(id);
/* 225 */           sess.save(hkc2);
/* 226 */           sess.flush();
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 231 */       Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 232 */           "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 233 */       if (hkc3 == null) {
/* 234 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 236 */       cu.setNewValue(hkc3, "HKC3");
/* 237 */       sess.update(hkc3);
/*     */ 
/*     */       
/* 240 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 241 */       if (hkc8 != null) {
/* 242 */         cu.setNewValue(hkc8, "HKC8");
/* 243 */         sess.update(hkc8);
/*     */       } 
/*     */       
/* 246 */       Long f = Long.valueOf(0L);
/* 247 */       boolean flag = false;
/* 248 */       if (cu.getItems() != null && cu.getItems().size() > 0) {
/* 249 */         for (ArchivesAlterDetailDTO adto : cu.getItems()) {
/* 250 */           if (adto.getEae015().equals("AAC001")) {
/* 251 */             f = Long.valueOf(Long.parseLong(adto.getEae017()));
/*     */           }
/* 253 */           if (adto.getEae015().equals("HKC077")) {
/* 254 */             flag = true;
/*     */           }
/*     */         } 
/*     */       }
/* 258 */       if (f.intValue() != 0) {
/*     */         
/* 260 */         Ac60 ac60_old = (Ac60)sess.createQuery("from Ac60  where aac001=" + f + " and eae003='81'").uniqueResult();
/* 261 */         Long eae007 = ac60_old.getEae007();
/* 262 */         sess.delete(ac60_old);
/*     */ 
/*     */         
/* 265 */         Ac60 ac601 = new Ac60();
/* 266 */         Ac60Id id = new Ac60Id();
/* 267 */         id.setAac001(dto.getAac001());
/* 268 */         id.setEae003("81");
/* 269 */         BeanUtil.propertyCopy(hkc1, ac601);
/* 270 */         ac601.setId(id);
/* 271 */         ac601.setEae007(eae007);
/* 272 */         ac601.setAaz001(Long.valueOf(0L));
/* 273 */         ac601.setAaz159(Long.valueOf(0L));
/* 274 */         ac601.setAae116("0");
/* 275 */         ac601.setAae145("11");
/* 276 */         ac601.setAae008(hkc1.getAae008());
/* 277 */         ac601.setAae010(hkc1.getAae010());
/* 278 */         sess.save(ac601);
/*     */ 
/*     */ 
/*     */         
/* 282 */         List<Ac61> ac61_old = sess.createQuery("from Ac61 a where aac001=" + f + " and exists(from Aa17 where aaa036=a.aaa036 and eae003='81')").list();
/* 283 */         for (Ac61 ac61 : ac61_old) {
/* 284 */           ac61.setAac001(hkc1.getAac001());
/* 285 */           if (ac61.getAaa036().equals("810001")) {
/* 286 */             ac61.setAae019(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/*     */           }
/* 288 */           sess.update(ac61);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 296 */         Ac61 ac61 = (Ac61)sess.createQuery("from Ac61 a where aac001=" + dto.getAac001() + " and aaa036='810001'").uniqueResult();
/* 297 */         if (ac61 != null) {
/* 298 */           ac61.setAae019(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 299 */           sess.update(ac61);
/*     */         } 
/*     */       } 
/*     */       
/* 303 */       Ac60 ac60_up = (Ac60)sess.createQuery("from Ac60  where aac001=" + hkc1.getAac001() + " and eae003='81'").uniqueResult();
/*     */       
/* 305 */       if (ac60_up != null) {
/* 306 */         ac60_up.setAae008(hkc1.getAae008());
/* 307 */         ac60_up.setAae010(hkc1.getAae010());
/* 308 */         sess.update(ac60_up);
/*     */       } 
/*     */ 
/*     */       
/* 312 */       SysCal syscal = new SysCal();
/* 313 */       Long eac064_s = Long.valueOf(0L);
/* 314 */       String eac064_s_temp = dto.getEac061().replace("-", "").substring(0, 8);
/* 315 */       Ea04 ea04 = (Ea04)sess.createQuery(
/* 316 */           "from Ea04 where eaz065<= trunc(last_day(to_date(" + eac064_s_temp + ",'yyyy-mm-dd')),'dd') and trunc(last_day(to_date(" + eac064_s_temp + ",'yyyy-mm-dd')),'dd') <=eaz067")
/* 317 */         .uniqueResult();
/* 318 */       if (ea04 != null) {
/* 319 */         eac064_s = ea04.getAae002();
/*     */       } else {
/* 321 */         int i_year = Integer.parseInt(eac064_s_temp.substring(0, 4));
/* 322 */         int i_month = Integer.parseInt(eac064_s_temp.substring(4, 6));
/* 323 */         String errDate = getLastDayOfMonth(i_year, i_month);
/* 324 */         throw new AppException("璇疯仈绯荤郴缁熺鐞嗗憳澧炲姞鏀粯涓氬姟鏈熶负" + errDate + "鎵€鍦ㄥ尯闂寸殑绯荤粺鎿嶄綔鏃ュ巻锛?);
/*     */       } 
/* 326 */       Long eac064_e = DateUtil.addMonths(syscal, -1, 4);
/* 327 */       Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + dto.getAac001() + " and eae003='81'").uniqueResult();
/* 328 */       int months = DateUtil.monthsBetween_L(eac064_e, eac064_s) + 1;
/* 329 */       if (months > 0) {
/* 330 */         List<RepSectionDTO> lst = new ArrayList<RepSectionDTO>();
/* 331 */         RepSectionDTO dtoa = new RepSectionDTO();
/* 332 */         dtoa.setAae019(hkc1.getHkc077());
/* 333 */         dtoa.setEac064_s(eac064_s);
/* 334 */         dtoa.setEac064_e(eac064_e);
/* 335 */         RepStandardDTO dtob = new RepStandardDTO();
/* 336 */         dtob.setHkc180(hkc1.getHkc180());
/* 337 */         dtob.setHkc181(hkc1.getHkc181());
/* 338 */         dtob.setHkc182(hkc1.getHkc182());
/* 339 */         dtob.setHkc183(hkc1.getHkc183());
/* 340 */         lst = (new CivilUtil()).getStandard(dtoa, dtob);
/* 341 */         for (int i = 0; i < lst.size(); i++) {
/* 342 */           RepBusinessDTO rbdto = new RepBusinessDTO();
/* 343 */           rbdto.setAaz002(dto.getAaz002());
/* 344 */           rbdto.setAac001(hkc1.getAac001());
/* 345 */           rbdto.setAae002(hkc1.getAae002());
/* 346 */           rbdto.setAae008(hkc1.getAae008());
/* 347 */           rbdto.setAae009(ac60.getAae009());
/* 348 */           rbdto.setAae010(hkc1.getAae010());
/* 349 */           rbdto.setAae013("浣庢敹鍏ヤ汉鍛樺緟閬囪皟鏁磋ˉ鍙戞墸鍥?);
/* 350 */           rbdto.setAae019(((RepSectionDTO)lst.get(i)).getAae019());
/* 351 */           rbdto.setEac046(((RepSectionDTO)lst.get(i)).getAae019());
/* 352 */           rbdto.setAae145(ac60.getAae145());
/* 353 */           rbdto.setAaz001(ac60.getAaz001());
/* 354 */           rbdto.setAaz159(ac60.getAaz159());
/* 355 */           rbdto.setEac014(ac60.getEac014());
/* 356 */           rbdto.setEac015(ac60.getEac015());
/* 357 */           rbdto.setEac016(ac60.getEac016());
/*     */           
/* 359 */           rbdto.setEac064_s(((RepSectionDTO)lst.get(i)).getEac064_s());
/* 360 */           rbdto.setEac064_e(((RepSectionDTO)lst.get(i)).getEac064_e());
/* 361 */           rbdto.setEae003("81");
/*     */           
/* 363 */           rbdto.setEaz049(ac60.getEaz049());
/*     */           
/* 365 */           rbdto.setAae140("81");
/* 366 */           rbdto.setAae042(eac064_s);
/*     */ 
/*     */ 
/*     */           
/* 370 */           rbdto.setEic023("60");
/* 371 */           (new CivilUtil()).RepOrBackBusiness(rbdto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 378 */     HK25DTO dto1 = new HK25DTO();
/* 379 */     dto1.setHkc001(dto.getHkc001());
/* 380 */     dto1.setAac001(dto.getAac001());
/* 381 */     dto1.setAaz308(hkc9.getAaz308());
/* 382 */     dto1.setHkc310("6");
/* 383 */     dto1.setHkc037(dto.getHkc037());
/* 384 */     dto1.setHkc312("1");
/* 385 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 386 */       dto1.setHkc313("1");
/*     */     } else {
/* 388 */       dto1.setHkc313("0");
/*     */     } 
/* 390 */     dto1.setHkc314("1");
/* 391 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 392 */     dto1.setHkc316("3");
/* 393 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 396 */     (new CivilUtil()).saveHK25(dto1);
/* 397 */     BusinessLogBS.auditBusLog(dto.getAaz002(), "1", "2");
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
/*     */   public static String getLastDayOfMonth(int year, int month) {
/* 413 */     Calendar cal = Calendar.getInstance();
/*     */     
/* 415 */     cal.set(1, year);
/*     */     
/* 417 */     cal.set(2, month - 1);
/*     */     
/* 419 */     int lastDay = cal.getActualMaximum(5);
/*     */     
/* 421 */     cal.set(5, lastDay);
/*     */     
/* 423 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/* 424 */     String lastDayOfMonth = sdf.format(cal.getTime());
/*     */     
/* 426 */     return lastDayOfMonth;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\edgeinfoalteraudit\EdgeInfoAlterAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
