/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.districtinfoalteraudit;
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
/*     */ public class DistrictInfoAlterAuditBS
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
/*  63 */     String sql = "select a.aaz002,a.aaz308,a.hkc001,f.aac001,d.aac003,d.aae135,a.hkc037, b.aaa121 hkc051,a.eac060 hkc052, e.operatorname hkc078,to_char(b.aae217,'yyyy-mm-dd') hkc079,a.hkc303 from hkc9 a,Ae02 b,ac01 d,sysuser e ,hkc1 f where a.aaz002=b.aaz002  and a.hkc001=f.hkc001  and e.userid in(" + (
/*     */ 
/*     */ 
/*     */       
/*  67 */       new CivilUtil()).filterArea() + ")" + 
/*  68 */       " and  a.hkc050='4' and a.eae003='80' and b.aaa121='H00020' and f.aac001=d.aac001  and b.aae011=e.username" + 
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
/*  92 */     dto.setHkc303(hkc9.getHkc303());
/*  93 */     dto.setHkc052_z(hkc9.getHkc304());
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
/* 185 */     Long aae002 = (new SysCal()).getPyym();
/* 186 */     hkc9.setAae002(aae002);
/* 187 */     hkc9.setAae013(dto.getAae013());
/* 188 */     hkc9.setEac061(dto.getEac061());
/* 189 */     dto.setHkc001(hkc9.getHkc001());
/* 190 */     dto.setAac001(hkc9.getAac001());
/* 191 */     sess.update(hkc9);
/*     */ 
/*     */     
/* 194 */     if (dto.getHkc053().equals("1")) {
/* 195 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 196 */           "from Hkc1 where hkc001=" + dto.getHkc001() + " and aae100='1'")
/* 197 */         .uniqueResult();
/* 198 */       if (hkc1 == null) {
/* 199 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 201 */       CivilUtil cu = new CivilUtil();
/* 202 */       cu.load(dto.getAaz308());
/* 203 */       cu.setNewValue(hkc1, "HKC1");
/* 204 */       hkc1.setHkc077(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 205 */       sess.update(hkc1);
/*     */ 
/*     */       
/* 208 */       List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 209 */       if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 210 */         for (Hkc2 hkc2 : list_hkc2) {
/* 211 */           sess.delete(hkc2);
/* 212 */           sess.flush();
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 217 */       List<Hkcc> list_hkcc = sess.createQuery(
/* 218 */           "from Hkcc where aaz002=" + dto.getAaz002() + " and aae100='1'").list();
/* 219 */       if (list_hkc2 != null && list_hkcc.size() > 0) {
/* 220 */         for (Hkcc hkcc : list_hkcc) {
/* 221 */           Hkc2 hkc2 = new Hkc2();
/* 222 */           Hkc2Id id = new Hkc2Id();
/* 223 */           BeanUtil.propertyCopy(hkcc, hkc2);
/* 224 */           BeanUtil.propertyCopy(hkcc, id);
/* 225 */           hkc2.setId(id);
/* 226 */           sess.save(hkc2);
/* 227 */           sess.flush();
/*     */         } 
/*     */       }
/*     */ 
/*     */       
/* 232 */       Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 233 */           "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 234 */       if (hkc3 == null) {
/* 235 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 237 */       cu.setNewValue(hkc3, "HKC3");
/* 238 */       sess.update(hkc3);
/*     */ 
/*     */       
/* 241 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 242 */       if (hkc8 != null) {
/* 243 */         cu.setNewValue(hkc8, "HKC8");
/* 244 */         sess.update(hkc8);
/*     */       } 
/*     */       
/* 247 */       Long f = Long.valueOf(0L);
/* 248 */       boolean flag = false;
/* 249 */       if (cu.getItems() != null && cu.getItems().size() > 0) {
/* 250 */         for (ArchivesAlterDetailDTO adto : cu.getItems()) {
/* 251 */           if (adto.getEae015().equals("AAC001")) {
/* 252 */             f = Long.valueOf(Long.parseLong(adto.getEae017()));
/*     */           }
/* 254 */           if (adto.getEae015().equals("HKC077")) {
/* 255 */             flag = true;
/*     */           }
/*     */         } 
/*     */       }
/* 259 */       if (f.intValue() != 0) {
/*     */         
/* 261 */         Ac60 ac60_old = (Ac60)sess.createQuery("from Ac60  where aac001=" + f + " and eae003='80'").uniqueResult();
/* 262 */         Long eae007 = ac60_old.getEae007();
/* 263 */         sess.delete(ac60_old);
/*     */ 
/*     */         
/* 266 */         Ac60 ac601 = new Ac60();
/* 267 */         Ac60Id id = new Ac60Id();
/* 268 */         id.setAac001(dto.getAac001());
/* 269 */         id.setEae003("80");
/* 270 */         BeanUtil.propertyCopy(hkc1, ac601);
/* 271 */         ac601.setId(id);
/* 272 */         ac601.setEae007(eae007);
/* 273 */         ac601.setAaz001(Long.valueOf(0L));
/* 274 */         ac601.setAaz159(Long.valueOf(0L));
/* 275 */         ac601.setAae116("0");
/* 276 */         ac601.setAae145("11");
/* 277 */         ac601.setAae008(hkc1.getAae008());
/* 278 */         ac601.setAae010(hkc1.getAae010());
/* 279 */         sess.save(ac601);
/*     */ 
/*     */ 
/*     */         
/* 283 */         List<Ac61> ac61_old = sess.createQuery("from Ac61 a where aac001=" + f + " and exists(from Aa17 where aaa036=a.aaa036 and eae003='80')").list();
/* 284 */         for (Ac61 ac61 : ac61_old) {
/* 285 */           ac61.setAac001(hkc1.getAac001());
/* 286 */           if (ac61.getAaa036().equals("800001")) {
/* 287 */             ac61.setAae019(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/*     */           }
/* 289 */           sess.update(ac61);
/*     */         
/*     */         }
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */         
/* 298 */         Ac61 ac61 = (Ac61)sess.createQuery("from Ac61 a where aac001=" + dto.getAac001() + " and aaa036='800001'").uniqueResult();
/* 299 */         ac61.setAae019(Double.valueOf(Double.parseDouble(dto.getHkc077())));
/* 300 */         sess.update(ac61);
/*     */       } 
/*     */       
/* 303 */       Ac60 ac60_up = (Ac60)sess.createQuery("from Ac60  where aac001=" + hkc1.getAac001() + " and eae003='80'").uniqueResult();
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
/* 327 */       Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + dto.getAac001() + " and eae003='80'").uniqueResult();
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
/* 344 */           rbdto.setAaz308(dto.getAaz308());
/* 345 */           rbdto.setAac001(hkc1.getAac001());
/* 346 */           rbdto.setAae002(hkc1.getAae002());
/* 347 */           rbdto.setAae008(hkc1.getAae008());
/* 348 */           rbdto.setAae009(ac60.getAae009());
/* 349 */           rbdto.setAae010(hkc1.getAae010());
/* 350 */           rbdto.setAae013("浣庝繚浜哄憳寰呴亣璋冩暣琛ュ彂鎵ｅ洖");
/* 351 */           rbdto.setAae019(((RepSectionDTO)lst.get(i)).getAae019());
/* 352 */           rbdto.setEac046(((RepSectionDTO)lst.get(i)).getAae019());
/* 353 */           rbdto.setAae145(ac60.getAae145());
/* 354 */           rbdto.setAaz001(ac60.getAaz001());
/* 355 */           rbdto.setAaz159(ac60.getAaz159());
/* 356 */           rbdto.setEac014(ac60.getEac014());
/* 357 */           rbdto.setEac015(ac60.getEac015());
/* 358 */           rbdto.setEac016(ac60.getEac016());
/*     */           
/* 360 */           rbdto.setEac064_s(((RepSectionDTO)lst.get(i)).getEac064_s());
/* 361 */           rbdto.setEac064_e(((RepSectionDTO)lst.get(i)).getEac064_e());
/* 362 */           rbdto.setEae003("80");
/*     */           
/* 364 */           rbdto.setEaz049(ac60.getEaz049());
/*     */           
/* 366 */           rbdto.setAae140("80");
/* 367 */           rbdto.setAae042(eac064_s);
/*     */ 
/*     */ 
/*     */           
/* 371 */           rbdto.setEic023("60");
/* 372 */           (new CivilUtil()).RepOrBackBusiness(rbdto);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 379 */     HK25DTO dto1 = new HK25DTO();
/* 380 */     dto1.setHkc001(dto.getHkc001());
/* 381 */     dto1.setAac001(dto.getAac001());
/* 382 */     dto1.setAaz308(dto.getAaz308());
/* 383 */     dto1.setHkc310("4");
/* 384 */     dto1.setHkc037(dto.getHkc037());
/* 385 */     dto1.setHkc312("1");
/* 386 */     if (dto.getHkc053().equals("1") || dto.getHkc053().equals("3")) {
/* 387 */       dto1.setHkc313("1");
/*     */     } else {
/* 389 */       dto1.setHkc313("0");
/*     */     } 
/* 391 */     dto1.setHkc314("1");
/* 392 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 393 */     dto1.setHkc316("3");
/* 394 */     dto1.setHkc184(dto.getHkc053());
/*     */ 
/*     */     
/* 397 */     (new CivilUtil()).saveHK25(dto1);
/* 398 */     BusinessLogBS.auditBusLog(dto.getAaz002(), "1", "2");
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
/*     */   public static String getLastDayOfMonth(int year, int month) {
/* 415 */     Calendar cal = Calendar.getInstance();
/*     */     
/* 417 */     cal.set(1, year);
/*     */     
/* 419 */     cal.set(2, month - 1);
/*     */     
/* 421 */     int lastDay = cal.getActualMaximum(5);
/*     */     
/* 423 */     cal.set(5, lastDay);
/*     */     
/* 425 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
/* 426 */     String lastDayOfMonth = sdf.format(cal.getTime());
/*     */     
/* 428 */     return lastDayOfMonth;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\districtinfoalteraudit\DistrictInfoAlterAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
