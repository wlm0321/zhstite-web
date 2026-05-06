/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.infochange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc9;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcc;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkcd;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.HkcdId;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.InfoRegFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InfoChangeBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public AlterInfoDTO checkPerson(String aac001) throws AppException {
/*  36 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1' and hkc009 in(1,2)").list();
/*  39 */     if (list_hkc1 == null || list_hkc1.size() == 0)
/*  40 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒"); 
/*  41 */     if (list_hkc1 != null && list_hkc1.size() > 1) {
/*  42 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湁鏁堢殑浣庝繚鐢宠淇℃伅锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  47 */     Hkc1 hkc1 = list_hkc1.get(0);
/*  48 */     if (hkc1 == null) {
/*  49 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */     }
/*  51 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from  Hkc9 where hkc001=" + hkc1.getHkc001() + " and hkc050='1'").uniqueResult();
/*  52 */     if (hkc9 != null) {
/*  53 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑鍙樻洿淇℃伅锛?);
/*     */     }
/*     */     
/*  56 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */     
/*  58 */     Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + aac001 + " and aae116!='2' and eae003='80'").uniqueResult();
/*  59 */     if (ac60 == null) {
/*  60 */       throw new AppException("璇ヤ汉鍛樹笉浜彈姝ｅ父鍙戞斁鐨勪綆淇濆緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  65 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/*  66 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  67 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  68 */       for (Hkc2 hkc2 : list_hkc2) {
/*  69 */         HKC2DTO hkc2dto = new HKC2DTO();
/*  70 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  71 */         if (ac01 == null) {
/*  72 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/*  74 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  75 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  76 */         hkc2dto.setAac003(ac01.getAac003());
/*  77 */         hkc2dto.setAae135(ac01.getAae135());
/*  78 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/*  80 */         hkc2dto.setAac006((String)ac01.getAac006());
/*  81 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*     */         
/*  83 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/*  86 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/*  89 */     Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  90 */     if (hkc3 != null) {
/*  91 */       BeanUtil.propertyCopy(hkc3, dto);
/*     */     }
/*     */ 
/*     */     
/*  95 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  96 */     if (hkc8 != null) {
/*  97 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */     
/* 100 */     dto.setEac061(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 109 */     return dto;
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
/*     */   public void save(InfoRegFormDTO dto) throws AppException {
/* 121 */     HBSession sess = HBUtil.getHBSession();
/* 122 */     CivilUtil cu = new CivilUtil();
/* 123 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKC9");
/* 124 */     dto.setHkc053("1");
/*     */     
/* 126 */     Hkc9 oldhkc9 = (Hkc9)sess.createQuery("from  Hkc9 where hkc001=" + dto.getHkc001() + " and hkc050='1'").uniqueResult();
/* 127 */     if (oldhkc9 != null) {
/* 128 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑鍙樻洿淇℃伅锛?);
/*     */     }
/*     */     
/* 131 */     Hkc9 hkc9 = new Hkc9();
/* 132 */     BeanUtil.propertyCopy(dto, hkc9);
/* 133 */     hkc9.setHkc050("6");
/* 134 */     hkc9.setAaz308(aaz308);
/* 135 */     hkc9.setAae002((new SysCal()).getPyym());
/*     */     
/* 137 */     hkc9.setEae003("80");
/* 138 */     sess.save(hkc9);
/*     */ 
/*     */     
/* 141 */     List<ArchivesAlterDetailDTO> list = cu.compare(dto);
/* 142 */     if (list != null) {
/* 143 */       for (ArchivesAlterDetailDTO archivesAlterDetailDTO : list) {
/* 144 */         Hkcd hkcd = new Hkcd();
/* 145 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, hkcd);
/* 146 */         HkcdId id = new HkcdId();
/* 147 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, id);
/* 148 */         id.setAaz308(aaz308);
/* 149 */         hkcd.setId(id);
/* 150 */         sess.save(hkcd);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 155 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 156 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 157 */       for (Hkc2 hkc2 : list_hkc2) {
/* 158 */         Hkcc hkcc = new Hkcc();
/* 159 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCC");
/* 160 */         BeanUtil.propertyCopy(hkc2, hkcc);
/* 161 */         BeanUtil.propertyCopy(hkc2.getId(), hkcc);
/* 162 */         hkcc.setAaz308(aaz308);
/* 163 */         hkcc.setAae100("0");
/* 164 */         hkcc.setAaz002(dto.getAaz002());
/* 165 */         sess.save(hkcc);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 170 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 171 */       for (Hkc2 hkc2 : list_hkc2) {
/* 172 */         sess.delete(hkc2);
/* 173 */         sess.flush();
/*     */       } 
/*     */     }
/*     */     
/* 177 */     if (this.items != null) {
/* 178 */       for (int i = 0; i < this.items.size(); i++) {
/* 179 */         HKC2DTO hkc2dto = this.items.get(i);
/* 180 */         Hkcc hkcc = new Hkcc();
/* 181 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCC");
/* 182 */         BeanUtil.propertyCopy(hkc2dto, hkcc);
/* 183 */         hkcc.setAaz308(aaz308);
/* 184 */         hkcc.setAaz002(dto.getAaz002());
/* 185 */         hkcc.setHkc001(dto.getHkc001());
/* 186 */         hkcc.setHkc035(HBUtil.getSysdate());
/* 187 */         hkcc.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 188 */         hkcc.setAae100("1");
/* 189 */         sess.save(hkcc);
/*     */         
/* 191 */         Hkc2 hkc2 = new Hkc2();
/* 192 */         Hkc2Id id = new Hkc2Id();
/* 193 */         BeanUtil.propertyCopy(hkcc, hkc2);
/* 194 */         BeanUtil.propertyCopy(hkcc, id);
/* 195 */         hkc2.setId(id);
/* 196 */         sess.save(hkc2);
/* 197 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 203 */     if (dto.getHkc053().equals("1")) {
/* 204 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 205 */           "from Hkc1 where hkc001=" + dto.getHkc001() + " and aae100='1'")
/* 206 */         .uniqueResult();
/* 207 */       if (hkc1 == null) {
/* 208 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/*     */ 
/*     */       
/* 212 */       cu.setItems(list);
/* 213 */       cu.setNewValue(hkc1, "HKC1");
/* 214 */       if (hkc1.getHkc700() == null) {
/* 215 */         hkc1.setHkc700(dto.getHkc700());
/* 216 */         hkc1.setHkc701(dto.getHkc701());
/* 217 */         hkc1.setHkc702(dto.getHkc702());
/*     */       } 
/* 219 */       sess.update(hkc1);
/*     */       
/* 221 */       Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 222 */           "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 223 */       if (hkc3 == null) {
/* 224 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 226 */       cu.setNewValue(hkc3, "HKC3");
/* 227 */       sess.update(hkc3);
/*     */ 
/*     */       
/* 230 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 231 */       if (hkc8 != null) {
/* 232 */         cu.setNewValue(hkc8, "HKC8");
/* 233 */         sess.update(hkc8);
/*     */       } 
/*     */       
/* 236 */       Long f = Long.valueOf(0L);
/* 237 */       if (cu.getItems() != null && cu.getItems().size() > 0) {
/* 238 */         for (ArchivesAlterDetailDTO adto : cu.getItems()) {
/* 239 */           if (adto.getEae015().equals("AAC001")) {
/* 240 */             f = Long.valueOf(Long.parseLong(adto.getEae017()));
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/* 245 */       Ac60 ac60 = (Ac60)sess.createQuery("from Ac60  where aac001=" + hkc1.getAac001() + " and eae003='80'").uniqueResult();
/* 246 */       if (ac60 != null) {
/* 247 */         ac60.setAae008(hkc1.getAae008());
/* 248 */         ac60.setAae010(hkc1.getAae010());
/* 249 */         sess.update(ac60);
/*     */       } 
/*     */       
/* 252 */       if (f.intValue() != 0)
/*     */       {
/* 254 */         throw new AppException("瑕佷慨鏀规埛涓讳俊鎭浣跨敤<寰呴亣浜彈浜哄憳淇℃伅璋冩暣>妯″潡锛?);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 293 */     HK25DTO dto1 = new HK25DTO();
/* 294 */     dto1.setHkc001(dto.getHkc001());
/* 295 */     dto1.setAac001(dto.getAac001());
/* 296 */     dto1.setAaz308(hkc9.getAaz308());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 302 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 303 */     dto1.setHkc037(dto.getHkc037());
/* 304 */     dto1.setHkc312("1");
/* 305 */     dto1.setHkc313("1");
/* 306 */     dto1.setHkc314("1");
/* 307 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 308 */     dto1.setHkc316("1");
/*     */ 
/*     */     
/* 311 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/* 315 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/* 319 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\infochange\InfoChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
