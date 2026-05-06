/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.applyinfomodify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilcheckmgmt.checkapply.ConResultDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.InterfaceQueryDTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk02;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk02Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk03;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk04;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk09;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk11;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk12;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk20;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk25;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.applyinfomodify.ApplyInfoModifyFormDTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK11DTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.checkapply.HK12DTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ApplyInfoModifyBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   private List<HK11DTO> items2;
/*     */   private List<HK12DTO> items3;
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/*  50 */     return this.items;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/*  55 */     this.items = items;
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
/*     */   public AlterInfoDTO checkPerson(InterfaceQueryDTO dtoinfo) throws AppException {
/*  67 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  68 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  70 */     Ac01 ac01_c = (Ac01)sess.createQuery("from Ac01 where aac001=" + dtoinfo.getAac001()).uniqueResult();
/*  71 */     if (ac01_c == null) {
/*  72 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  74 */     dto.setAac003(ac01_c.getAac003());
/*  75 */     dto.setAae135(ac01_c.getAae135());
/*  76 */     dto.setAac004(ac01_c.getAac004());
/*     */ 
/*     */ 
/*     */     
/*  80 */     Hk25 hk25_c = (Hk25)sess.createQuery("from Hk25 where hkc001=" + dtoinfo.getHkc001() + " and hkc312='1' and hkc313='0' and hkc314='1'").uniqueResult();
/*  81 */     if (hk25_c != null && 
/*  82 */       !hk25_c.getFunctionid().equalsIgnoreCase("58a58c619cb49c2e657e2797fe1fce18") && 
/*  83 */       !hk25_c.getFunctionid().equalsIgnoreCase("5892bc5592160fc47221a52a0893765a")) {
/*  84 */       throw new AppException("璇ヤ汉鍛樺凡鍦?<<" + hk25_c.getTitle() + ">>娴佺▼涓笉鑳借繘琛屼慨鏀?);
/*     */     }
/*     */ 
/*     */     
/*  88 */     List<Hk20> hk20_list = sess.createQuery("from Hk20 where hkc001=" + dtoinfo.getHkc001() + " and hkc142=" + dtoinfo.getHkc142()).list();
/*  89 */     if (hk20_list == null || hk20_list.size() <= 0) {
/*  90 */       dto.setMessage("璇ヤ汉鍛樹笉瀛樺湪鏈鏍哥殑浣庢敹鍏ユ牳瀵圭敵璇蜂俊鎭紒");
/*  91 */     } else if (hk20_list.size() > 1) {
/*  92 */       dto.setMessage("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湭瀹℃牳鐨勪綆鏀跺叆鏍稿鐢宠淇℃伅锛?);
/*     */     } else {
/*  94 */       BeanUtil.propertyCopy(hk20_list.get(0), dto);
/*     */     } 
/*     */ 
/*     */     
/*  98 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dtoinfo.getHkc001() + " and aae100 in ('1','2')").uniqueResult();
/*  99 */     if (hk01 == null) {
/* 100 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 102 */     BeanUtil.propertyCopy(hk01, dto);
/* 103 */     List<Hk02> list_hkc2 = sess.createQuery("from Hk02 where hkc001=" + hk01.getHkc001()).list();
/* 104 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 105 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 106 */       for (Hk02 hkc2 : list_hkc2) {
/* 107 */         HKC2DTO hkc2dto = new HKC2DTO();
/* 108 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/* 109 */         if (ac01 == null) {
/* 110 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 112 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 113 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 114 */         hkc2dto.setAac003(ac01.getAac003());
/* 115 */         hkc2dto.setAae135(ac01.getAae135());
/* 116 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 118 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 119 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 120 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 123 */     dto.setHkc2Data(list);
/*     */     
/* 125 */     List<Hk11> list_hk11 = sess.createQuery("from Hk11 where hkc001=" + hk01.getHkc001()).list();
/* 126 */     List<HK11DTO> list_hk11dto = new ArrayList<HK11DTO>();
/* 127 */     if (list_hk11 != null && list_hk11.size() > 0) {
/* 128 */       for (Hk11 hk11 : list_hk11) {
/* 129 */         HK11DTO hk11dto = new HK11DTO();
/* 130 */         BeanUtil.propertyCopy(hk11, hk11dto);
/* 131 */         list_hk11dto.add(hk11dto);
/*     */       } 
/*     */     }
/* 134 */     dto.setHk11Data(list_hk11dto);
/*     */     
/* 136 */     List<Hk12> list_hk12 = sess.createQuery("from Hk12 where hkc001=" + hk01.getHkc001()).list();
/* 137 */     List<HK12DTO> list_hk12dto = new ArrayList<HK12DTO>();
/* 138 */     if (list_hk12 != null && list_hk12.size() > 0) {
/* 139 */       for (Hk12 hk12 : list_hk12) {
/* 140 */         HK12DTO hk12dto = new HK12DTO();
/* 141 */         BeanUtil.propertyCopy(hk12, hk12dto);
/* 142 */         list_hk12dto.add(hk12dto);
/*     */       } 
/*     */     }
/* 145 */     dto.setHk12Data(list_hk12dto);
/*     */     
/* 147 */     Hk03 hk03 = (Hk03)sess.createQuery("from Hk03 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 148 */     if (hk03 == null) {
/* 149 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 151 */     BeanUtil.propertyCopy(hk03, dto);
/*     */     
/* 153 */     Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 154 */     BeanUtil.propertyCopy(hk09, dto);
/*     */     
/* 156 */     if (hk01.getHkc142().equals("8")) {
/* 157 */       Hk04 hk04 = (Hk04)sess.createQuery("from Hk04 where hkc506 = '1' and hkc001=" + hk01.getHkc001()).uniqueResult();
/* 158 */       if (hk04 == null) {
/* 159 */         throw new AppException("瀹跺涵鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 161 */       dto.setHkc502(hk04.getHkc502());
/* 162 */       dto.setHkc503(hk04.getHkc503());
/* 163 */       dto.setHkc504(hk04.getHkc504());
/* 164 */       dto.setHkc505(hk04.getHkc505());
/* 165 */       dto.setHkc509(hk04.getHkc509());
/*     */     } 
/*     */ 
/*     */     
/* 169 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public ConResultDTO checkCondition(InterfaceQueryDTO dto) throws AppException {
/* 174 */     ConResultDTO redto = new ConResultDTO();
/* 175 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*     */     try {
/* 178 */       Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 a where aac001=" + dto.getAac001() + " and hkc001<>" + dto.getHkc001() + " and aae100='1' and hkc142=" + dto.getHkc142()).uniqueResult();
/* 179 */       if (hk01 != null) {
/* 180 */         redto.setConRes(hk01.getHkc142());
/*     */       }
/* 182 */     } catch (Exception e) {
/* 183 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉″悓绫诲瀷鐨勬牳瀵规暟鎹?璇疯仈绯荤鐞嗗憳锛?);
/*     */     } 
/* 185 */     return redto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ApplyInfoModifyFormDTO dto) throws AppException {
/* 195 */     HBSession sess = HBUtil.getHBSession();
/* 196 */     Hk20 hk20 = (Hk20)sess.createQuery("from Hk20 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 197 */     if (hk20 == null) {
/* 198 */       throw new AppException("鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*     */     
/* 201 */     dto.setHkc053(hk20.getHkc053());
/* 202 */     dto.setAae011(hk20.getAae011());
/* 203 */     dto.setAae012(hk20.getAae012());
/* 204 */     dto.setAae217(hk20.getAae217());
/* 205 */     dto.setAae100("1");
/* 206 */     dto.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/* 208 */     BeanUtil.propertyCopy(dto, hk20);
/*     */     
/* 210 */     sess.update(hk20);
/*     */     
/* 212 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 213 */     if (hk01 == null) {
/* 214 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鐢宠淇℃伅锛?);
/*     */     }
/* 216 */     if (hk01.getAae100().equals("2")) {
/* 217 */       dto.setAae100(hk01.getAae100());
/*     */     }
/* 219 */     BeanUtil.propertyCopy(dto, hk01);
/* 220 */     sess.update(hk01);
/*     */ 
/*     */ 
/*     */     
/* 224 */     List<Hk02> list_hk02 = sess.createQuery("from Hk02 where hkc001=" + dto.getHkc001()).list();
/* 225 */     if (list_hk02 != null && list_hk02.size() > 0) {
/* 226 */       for (Hk02 hk02 : list_hk02) {
/* 227 */         sess.delete(hk02);
/* 228 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 235 */     if (this.items != null && this.items.size() > 0) {
/* 236 */       for (int i = 0; i < this.items.size(); i++) {
/* 237 */         HKC2DTO hkc2dto = this.items.get(i);
/* 238 */         Hk02 hk02 = new Hk02();
/* 239 */         Hk02Id id = new Hk02Id();
/* 240 */         id.setAac001(hkc2dto.getAac001());
/* 241 */         id.setHkc001(dto.getHkc001());
/* 242 */         BeanUtil.propertyCopy(hkc2dto, hk02);
/* 243 */         hk02.setId(id);
/* 244 */         hk02.setHkc035(HBUtil.getSysdate());
/* 245 */         hk02.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */         
/* 247 */         sess.save(hk02);
/*     */ 
/*     */ 
/*     */         
/* 251 */         sess.flush();
/*     */       } 
/*     */     }
/*     */     
/* 255 */     List<Hk11> list_hk11 = sess.createQuery("from Hk11 where hkc001=" + dto.getHkc001()).list();
/* 256 */     if (list_hk11 != null && list_hk11.size() > 0) {
/* 257 */       for (Hk11 hk11 : list_hk11) {
/* 258 */         sess.delete(hk11);
/* 259 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 265 */     if (this.items2 != null && this.items2.size() > 0) {
/* 266 */       for (int i = 0; i < this.items2.size(); i++) {
/* 267 */         HK11DTO hk11dto = this.items2.get(i);
/* 268 */         Hk11 hk11 = new Hk11();
/* 269 */         BeanUtil.propertyCopy(hk11dto, hk11);
/* 270 */         sess.save(hk11);
/*     */         
/* 272 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 277 */     List<Hk12> list_hk12 = sess.createQuery("from Hk12 where hkc001=" + dto.getHkc001()).list();
/* 278 */     if (list_hk12 != null && list_hk12.size() > 0) {
/* 279 */       for (Hk12 hk12 : list_hk12) {
/* 280 */         sess.delete(hk12);
/* 281 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 286 */     if (this.items3 != null && this.items3.size() > 0) {
/* 287 */       for (int i = 0; i < this.items3.size(); i++) {
/* 288 */         HK12DTO hk12dto = this.items3.get(i);
/* 289 */         Hk12 hk12 = new Hk12();
/* 290 */         BeanUtil.propertyCopy(hk12dto, hk12);
/* 291 */         sess.save(hk12);
/*     */         
/* 293 */         sess.flush();
/*     */       } 
/*     */     }
/*     */     
/* 297 */     Hk03 hk03 = (Hk03)sess.createQuery("from Hk03 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 298 */     if (hk03 != null) {
/* 299 */       BeanUtil.propertyCopy(dto, hk03);
/* 300 */       sess.update(hk03);
/*     */     } 
/* 302 */     Hk04 hk04 = (Hk04)sess.createQuery("from Hk04 where hkc506 = '1' and hkc001=" + dto.getHkc001()).uniqueResult();
/* 303 */     if (hk04 != null) {
/* 304 */       hk04.setHkc096(dto.getHkc096());
/* 305 */       hk04.setHkc502(dto.getHkc502());
/* 306 */       hk04.setHkc503(dto.getHkc503());
/* 307 */       hk04.setHkc504(dto.getHkc504());
/* 308 */       hk04.setHkc505(dto.getHkc505());
/* 309 */       hk04.setHkc509(dto.getHkc509());
/* 310 */       sess.update(hk04);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 315 */     Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 316 */     BeanUtil.propertyCopy(dto, hk09);
/* 317 */     sess.update(hk09);
/*     */     
/* 319 */     HK25DTO dto1 = new HK25DTO();
/* 320 */     dto1.setHkc001(dto.getHkc001());
/* 321 */     dto1.setAac001(dto.getAac001());
/* 322 */     dto1.setHkc310("3");
/* 323 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 324 */     dto1.setHkc037(dto.getHkc037());
/* 325 */     dto1.setHkc312("1");
/* 326 */     if (hk01.getAae100().equals("2")) {
/* 327 */       dto1.setHkc313("1");
/*     */     } else {
/* 329 */       dto1.setHkc313("0");
/*     */     } 
/* 331 */     dto1.setHkc314("1");
/* 332 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 333 */     dto1.setHkc316("1");
/*     */ 
/*     */     
/* 336 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<HK11DTO> getItems2() {
/* 341 */     return this.items2;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems2(List<HK11DTO> items2) {
/* 346 */     this.items2 = items2;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<HK12DTO> getItems3() {
/* 351 */     return this.items3;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems3(List<HK12DTO> items3) {
/* 356 */     this.items3 = items3;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\applyinfomodify\ApplyInfoModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
