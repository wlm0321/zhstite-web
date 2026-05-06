/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.democraticreview;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HKC4DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Ea52;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk02;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk03;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk04;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk05;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk06;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk09;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk11;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk12;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk20;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk22;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk40;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk41;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk41Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk42;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk42Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk43;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk44;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk45;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK11DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK12DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.democraticreview.DemocraticReviewFormDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DemocraticReviewBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   private List<HK11DTO> items2;
/*     */   private List<HK12DTO> items3;
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/*  52 */     return this.items;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/*  57 */     this.items = items;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<HK11DTO> getItems2() {
/*  62 */     return this.items2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems2(List<HK11DTO> items2) {
/*  67 */     this.items2 = items2;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<HK12DTO> getItems3() {
/*  72 */     return this.items3;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems3(List<HK12DTO> items3) {
/*  77 */     this.items3 = items3;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkHkc001(Long hkc001) throws AppException {
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     Ea52 Ea52 = (Ea52)sess.createQuery("from Ea52 where hkc602 = '9' and hkc001=" + hkc001).uniqueResult();
/*  90 */     if (Ea52 != null) {
/*  91 */       throw new AppException("璇ュ搴渷閲屾牳鏌ユ暟鎹湭杩斿洖锛侊紒");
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
/*     */   public AlterInfoDTO checkPerson(Long hkc001) throws AppException {
/* 103 */     checkHkc001(hkc001);
/* 104 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 105 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 108 */     Hk20 hk20 = (Hk20)sess.createQuery("from Hk20 a where hkc001=" + hkc001 + " and hkc053='1' " + 
/* 109 */         " and exists(from Hk01 where hkc001=a.hkc001 and aae100='1' )")
/*     */       
/* 111 */       .uniqueResult();
/* 112 */     if (hk20 == null) {
/* 113 */       dto.setMessage("銆愯浜哄憳杩樻湭鏍稿淇℃伅褰曞叆锛併€?);
/*     */     } else {
/* 115 */       BeanUtil.propertyCopy(hk20, dto);
/* 116 */       Hk05 hk05 = (Hk05)sess.createQuery("from Hk05 where hkc001=" + hk20.getHkc001()).uniqueResult();
/* 117 */       if (hk05 != null && (
/* 118 */         hk05.getHkc169().equals("1") || hk05.getHkc169().equals("3"))) {
/* 119 */         dto.setMessage(" 銆愯浜哄憳姘戜富璇勮缁撴灉宸茬粡鐧昏锛併€?);
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 124 */     Ac01 ac01_c = (Ac01)sess.createQuery("from Ac01 where aac001=" + hk20.getAac001()).uniqueResult();
/* 125 */     if (ac01_c == null) {
/* 126 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 128 */     dto.setAac003(ac01_c.getAac003());
/* 129 */     dto.setAae135(ac01_c.getAae135());
/* 130 */     dto.setAac004(ac01_c.getAac004());
/*     */     
/* 132 */     List<Hk20> hk20_list = sess.createQuery("from Hk20 where hkc001=" + hk20.getHkc001() + " and hkc053='1'").list();
/* 133 */     if (hk20_list == null || hk20_list.size() <= 0) {
/* 134 */       dto.setMessage("璇ヤ汉鍛樹笉瀛樺湪瀹℃牳鐨勪綆鏀跺叆鏍稿鐢宠淇℃伅锛?);
/* 135 */     } else if (hk20_list.size() > 1) {
/* 136 */       dto.setMessage("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湭瀹℃牳鐨勪綆鏀跺叆鏍稿鐢宠淇℃伅锛?);
/*     */     } else {
/* 138 */       BeanUtil.propertyCopy(hk20_list.get(0), dto);
/*     */     } 
/*     */ 
/*     */     
/* 142 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + hk20.getHkc001() + " and aae100='1'").uniqueResult();
/* 143 */     if (hk01 == null) {
/* 144 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 146 */     BeanUtil.propertyCopy(hk01, dto);
/* 147 */     List<Hk02> list_hkc2 = sess.createQuery("from Hk02 where hkc001=" + hk01.getHkc001()).list();
/* 148 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 149 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 150 */       for (Hk02 hkc2 : list_hkc2) {
/* 151 */         HKC2DTO hkc2dto = new HKC2DTO();
/* 152 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/* 153 */         if (ac01 == null) {
/* 154 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 156 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 157 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 158 */         hkc2dto.setAac003(ac01.getAac003());
/* 159 */         hkc2dto.setAae135(ac01.getAae135());
/* 160 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 162 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 163 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 164 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 167 */     dto.setHkc2Data(list);
/*     */     
/* 169 */     List<Hk11> list_hk11 = sess.createQuery("from Hk11 where hkc001=" + hk01.getHkc001()).list();
/* 170 */     List<HK11DTO> list_hk11dto = new ArrayList<HK11DTO>();
/* 171 */     if (list_hk11 != null && list_hk11.size() > 0) {
/* 172 */       for (Hk11 hk11 : list_hk11) {
/* 173 */         HK11DTO hk11dto = new HK11DTO();
/* 174 */         BeanUtil.propertyCopy(hk11, hk11dto);
/* 175 */         list_hk11dto.add(hk11dto);
/*     */       } 
/*     */     }
/* 178 */     dto.setHk11Data(list_hk11dto);
/*     */     
/* 180 */     List<Hk12> list_hk12 = sess.createQuery("from Hk12 where hkc001=" + hk01.getHkc001()).list();
/* 181 */     List<HK12DTO> list_hk12dto = new ArrayList<HK12DTO>();
/* 182 */     if (list_hk12 != null && list_hk12.size() > 0) {
/* 183 */       for (Hk12 hk12 : list_hk12) {
/* 184 */         HK12DTO hk12dto = new HK12DTO();
/* 185 */         BeanUtil.propertyCopy(hk12, hk12dto);
/* 186 */         list_hk12dto.add(hk12dto);
/*     */       } 
/*     */     }
/* 189 */     dto.setHk12Data(list_hk12dto);
/*     */     
/* 191 */     Hk03 hk03 = (Hk03)sess.createQuery("from Hk03 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 192 */     if (hk03 == null) {
/* 193 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 195 */     BeanUtil.propertyCopy(hk03, dto);
/*     */     
/* 197 */     Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 198 */     BeanUtil.propertyCopy(hk09, dto);
/*     */     
/* 200 */     if (dto.getHkc142().equals("8")) {
/* 201 */       Hk04 hk04 = (Hk04)sess.createQuery("from Hk04 where hkc506 = '1' and hkc001=" + hk01.getHkc001()).uniqueResult();
/* 202 */       if (hk04 == null) {
/* 203 */         throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 205 */       dto.setHkc505(hk04.getHkc505());
/*     */     } 
/*     */     
/* 208 */     dto.setHkc078(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 209 */     dto.setHkc079(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/* 210 */     return dto;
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
/*     */   public void save(DemocraticReviewFormDTO dto) throws AppException {
/* 222 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 225 */     if (dto.getHkc173().equals("1") && dto.getHkc174().equals("2")) {
/* 226 */       dto.setHkc169("1");
/*     */     } else {
/* 228 */       dto.setHkc169("3");
/*     */     } 
/* 230 */     Hk05 hk05 = (Hk05)sess.createQuery("from Hk05 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 231 */     if (hk05 == null) {
/* 232 */       hk05 = new Hk05();
/*     */     }
/* 234 */     BeanUtil.propertyCopy(dto, hk05);
/* 235 */     hk05.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 236 */     hk05.setAae012(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 237 */     hk05.setAae217(HBUtil.getSysdate());
/* 238 */     hk05.setOpseno(new Long(OpLogManager.getOpseno()));
/* 239 */     sess.saveOrUpdate(hk05);
/*     */ 
/*     */     
/* 242 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HK22");
/* 243 */     Hk22 hk22 = new Hk22();
/* 244 */     BeanUtil.propertyCopy(hk05, hk22);
/* 245 */     hk22.setAaz308(aaz308);
/* 246 */     hk22.setAaz002(dto.getAaz002());
/* 247 */     hk22.setOpseno(new Long(OpLogManager.getOpseno()));
/* 248 */     sess.save(hk22);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 253 */     Hk40 hk40 = (Hk40)sess.createQuery("from Hk40 where hkc001=" + dto.getHkc001() + " and aae100='1'").uniqueResult();
/* 254 */     if (hk40 == null) {
/* 255 */       hk40 = new Hk40();
/*     */     }
/* 257 */     BeanUtil.propertyCopy(dto, hk40);
/* 258 */     hk40.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 259 */     hk40.setAae100("1");
/* 260 */     sess.saveOrUpdate(hk40);
/*     */ 
/*     */ 
/*     */     
/* 264 */     List<Hk41> list_hk41 = sess.createQuery("from Hk41 where hkc001=" + dto.getHkc001()).list();
/* 265 */     if (list_hk41 != null && list_hk41.size() > 0) {
/* 266 */       for (Hk41 hk41 : list_hk41) {
/* 267 */         sess.delete(hk41);
/* 268 */         sess.flush();
/*     */       } 
/*     */     }
/*     */     
/* 272 */     Hk04 hk04 = (Hk04)sess.createQuery("from Hk04 where hkc001=" + dto.getHkc001() + " and hkc506='1'").uniqueResult();
/* 273 */     if (hk04 != null) {
/* 274 */       hk04.setHkc096(dto.getHkc096());
/* 275 */       hk04.setHkc507(dto.getHkc176());
/* 276 */       sess.update(hk04);
/*     */     } 
/*     */ 
/*     */     
/* 280 */     if (this.items != null && this.items.size() > 0) {
/* 281 */       for (int i = 0; i < this.items.size(); i++) {
/* 282 */         HKC2DTO hkc2dto = this.items.get(i);
/* 283 */         Hk41 hk41 = new Hk41();
/* 284 */         Hk41Id id = new Hk41Id();
/* 285 */         id.setAac001(hkc2dto.getAac001());
/* 286 */         id.setHkc001(dto.getHkc001());
/* 287 */         BeanUtil.propertyCopy(hkc2dto, hk41);
/* 288 */         hk41.setId(id);
/* 289 */         hk41.setHkc035(HBUtil.getSysdate());
/* 290 */         hk41.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */         
/* 292 */         sess.save(hk41);
/*     */         
/* 294 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 300 */     List<Hk44> list_hk44 = sess.createQuery("from Hk44 where hkc001=" + dto.getHkc001()).list();
/* 301 */     if (list_hk44 != null && list_hk44.size() > 0) {
/* 302 */       for (Hk44 hk44 : list_hk44) {
/* 303 */         sess.delete(hk44);
/* 304 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 309 */     if (this.items2 != null && this.items2.size() > 0) {
/* 310 */       for (int i = 0; i < this.items2.size(); i++) {
/* 311 */         HK11DTO hk11dto = this.items2.get(i);
/* 312 */         Hk44 hk44 = new Hk44();
/* 313 */         BeanUtil.propertyCopy(hk11dto, hk44);
/* 314 */         sess.save(hk44);
/*     */         
/* 316 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 322 */     List<Hk45> list_hk45 = sess.createQuery("from Hk45 where hkc001=" + dto.getHkc001()).list();
/* 323 */     if (list_hk45 != null && list_hk45.size() > 0) {
/* 324 */       for (Hk45 hk45 : list_hk45) {
/* 325 */         sess.delete(hk45);
/* 326 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 331 */     if (this.items3 != null && this.items3.size() > 0) {
/* 332 */       for (int i = 0; i < this.items3.size(); i++) {
/* 333 */         HK12DTO hk12dto = this.items3.get(i);
/* 334 */         Hk45 hk45 = new Hk45();
/* 335 */         BeanUtil.propertyCopy(hk12dto, hk45);
/* 336 */         sess.save(hk45);
/*     */         
/* 338 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 343 */     Hk42 hk42 = (Hk42)sess.createQuery("from Hk42 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 344 */     if (hk42 == null) {
/* 345 */       hk42 = new Hk42();
/* 346 */       Hk42Id id = new Hk42Id();
/* 347 */       BeanUtil.propertyCopy(dto, id);
/* 348 */       hk42.setId(id);
/*     */     } 
/* 350 */     BeanUtil.propertyCopy(dto, hk42);
/* 351 */     sess.saveOrUpdate(hk42);
/*     */ 
/*     */ 
/*     */     
/* 355 */     Hk43 hk43 = (Hk43)sess.createQuery("from Hk43 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 356 */     if (hk43 == null) {
/* 357 */       hk43 = new Hk43();
/*     */     }
/* 359 */     BeanUtil.propertyCopy(dto, hk43);
/* 360 */     sess.saveOrUpdate(hk43);
/*     */     
/* 362 */     CivilUtil cu = new CivilUtil();
/*     */     
/* 364 */     HK25DTO hk25dto = new HK25DTO();
/* 365 */     hk25dto.setAac001(dto.getAac001());
/* 366 */     hk25dto.setHkc001(dto.getHkc001());
/*     */     
/* 368 */     hk25dto.setHkc310("3");
/* 369 */     hk25dto.setHkc037(dto.getHkc037());
/* 370 */     hk25dto.setHkc312("1");
/*     */     
/* 372 */     if (dto.getHkc169().equals("1")) {
/* 373 */       hk25dto.setHkc313("0");
/* 374 */       hk25dto.setHkc184("1");
/*     */     } else {
/* 376 */       hk25dto.setHkc313("3");
/*     */     } 
/*     */     
/* 379 */     hk25dto.setHkc314("1");
/* 380 */     hk25dto.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 381 */     hk25dto.setHkc316("1");
/*     */     
/* 383 */     cu.saveHK25(hk25dto);
/*     */     
/* 385 */     dto.setAae100("1");
/*     */ 
/*     */     
/* 388 */     Hk06 hk06_old = (Hk06)sess.createQuery("from Hk06 where hkc001=" + dto.getHkc001() + " and aae100='1'").uniqueResult();
/* 389 */     if (hk06_old != null) {
/* 390 */       hk06_old.setAae100("0");
/* 391 */       sess.update(hk06_old);
/*     */     } 
/*     */ 
/*     */     
/* 395 */     dto.setAaz308(BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HK06"));
/* 396 */     Hk06 hk06 = new Hk06();
/* 397 */     hk06.setOpseno(hk22.getOpseno());
/* 398 */     BeanUtil.propertyCopy(dto, hk06);
/* 399 */     sess.save(hk06);
/*     */ 
/*     */     
/* 402 */     HKC4DTO hkc4dto = new HKC4DTO();
/* 403 */     BeanUtil.propertyCopy(dto, hkc4dto);
/* 404 */     hkc4dto.setHkc051("H10002");
/* 405 */     if (dto.getHkc169().equals("1")) {
/* 406 */       hkc4dto.setHkc184("1");
/*     */     } else {
/* 408 */       hkc4dto.setHkc184("3");
/*     */     } 
/*     */     
/* 411 */     cu.changeHkc4(hkc4dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\democraticreview\DemocraticReviewBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
