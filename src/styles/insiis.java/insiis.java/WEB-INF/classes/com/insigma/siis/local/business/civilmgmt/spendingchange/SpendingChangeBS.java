/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.spendingchange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk46;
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
/*     */ 
/*     */ public class SpendingChangeBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public AlterInfoDTO checkPerson(String aac001) throws AppException {
/*  38 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  39 */     HBSession sess = HBUtil.getHBSession();
/*  40 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1' and hkc009 in(5,6)").list();
/*  41 */     if (list_hkc1 == null || list_hkc1.size() == 0)
/*  42 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒"); 
/*  43 */     if (list_hkc1 != null && list_hkc1.size() > 1) {
/*  44 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湁鏁堢殑浣庝繚鐢宠淇℃伅锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  49 */     Hkc1 hkc1 = list_hkc1.get(0);
/*  50 */     if (hkc1 == null) {
/*  51 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */     }
/*  53 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from  Hkc9 where hkc001=" + hkc1.getHkc001() + " and hkc050='1'").uniqueResult();
/*  54 */     if (hkc9 != null) {
/*  55 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑鍙樻洿淇℃伅锛?);
/*     */     }
/*     */     
/*  58 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */     
/*  60 */     Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + aac001 + " and aae116!='2' and eae003='83'").uniqueResult();
/*  61 */     if (ac60 == null) {
/*  62 */       throw new AppException("璇ヤ汉鍛樹笉浜彈姝ｅ父鍙戞斁鐨勪綆淇濆緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  67 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/*  68 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  69 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  70 */       for (Hkc2 hkc2 : list_hkc2) {
/*  71 */         HKC2DTO hkc2dto = new HKC2DTO();
/*  72 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  73 */         if (ac01 == null) {
/*  74 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/*  76 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  77 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  78 */         hkc2dto.setAac003(ac01.getAac003());
/*  79 */         hkc2dto.setAae135(ac01.getAae135());
/*  80 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/*  82 */         hkc2dto.setAac006((String)ac01.getAac006());
/*  83 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*     */         
/*  85 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/*  88 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/*  91 */     Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  92 */     if (hkc3 != null) {
/*  93 */       BeanUtil.propertyCopy(hkc3, dto);
/*     */     }
/*  95 */     Hk46 hk46 = (Hk46)sess.createQuery("from Hk46 where hkc506 ='1' and hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  96 */     if (hk46 != null) {
/*  97 */       dto.setHkc505(hk46.getHkc505());
/*     */     }
/*     */ 
/*     */     
/* 101 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 102 */     if (hkc8 != null) {
/* 103 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */     
/* 106 */     dto.setEac061(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 115 */     return dto;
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
/* 127 */     HBSession sess = HBUtil.getHBSession();
/* 128 */     CivilUtil cu = new CivilUtil();
/* 129 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKC9");
/* 130 */     dto.setHkc053("1");
/*     */     
/* 132 */     Hkc9 oldhkc9 = (Hkc9)sess.createQuery("from  Hkc9 where hkc001=" + dto.getHkc001() + " and hkc050='1'").uniqueResult();
/* 133 */     if (oldhkc9 != null) {
/* 134 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑鍙樻洿淇℃伅锛?);
/*     */     }
/*     */     
/* 137 */     Hkc9 hkc9 = new Hkc9();
/* 138 */     BeanUtil.propertyCopy(dto, hkc9);
/* 139 */     hkc9.setHkc050("6");
/* 140 */     hkc9.setAaz308(aaz308);
/* 141 */     hkc9.setAae002((new SysCal()).getPyym());
/*     */     
/* 143 */     hkc9.setEae003("83");
/* 144 */     sess.save(hkc9);
/*     */ 
/*     */     
/* 147 */     List<ArchivesAlterDetailDTO> list = cu.compare(dto);
/* 148 */     if (list != null) {
/* 149 */       for (ArchivesAlterDetailDTO archivesAlterDetailDTO : list) {
/* 150 */         Hkcd hkcd = new Hkcd();
/* 151 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, hkcd);
/* 152 */         HkcdId id = new HkcdId();
/* 153 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, id);
/* 154 */         id.setAaz308(aaz308);
/* 155 */         hkcd.setId(id);
/* 156 */         sess.save(hkcd);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 161 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 162 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 163 */       for (Hkc2 hkc2 : list_hkc2) {
/* 164 */         Hkcc hkcc = new Hkcc();
/* 165 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCC");
/* 166 */         BeanUtil.propertyCopy(hkc2, hkcc);
/* 167 */         BeanUtil.propertyCopy(hkc2.getId(), hkcc);
/* 168 */         hkcc.setAaz308(aaz308);
/* 169 */         hkcc.setAae100("0");
/* 170 */         hkcc.setAaz002(dto.getAaz002());
/* 171 */         sess.save(hkcc);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 176 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 177 */       for (Hkc2 hkc2 : list_hkc2) {
/* 178 */         sess.delete(hkc2);
/* 179 */         sess.flush();
/*     */       } 
/*     */     }
/*     */     
/* 183 */     if (this.items != null) {
/* 184 */       for (int i = 0; i < this.items.size(); i++) {
/* 185 */         HKC2DTO hkc2dto = this.items.get(i);
/* 186 */         Hkcc hkcc = new Hkcc();
/* 187 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCC");
/* 188 */         BeanUtil.propertyCopy(hkc2dto, hkcc);
/* 189 */         hkcc.setAaz308(aaz308);
/* 190 */         hkcc.setAaz002(dto.getAaz002());
/* 191 */         hkcc.setHkc001(dto.getHkc001());
/* 192 */         hkcc.setHkc035(HBUtil.getSysdate());
/* 193 */         hkcc.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 194 */         hkcc.setAae100("1");
/* 195 */         sess.save(hkcc);
/*     */         
/* 197 */         Hkc2 hkc2 = new Hkc2();
/* 198 */         Hkc2Id id = new Hkc2Id();
/* 199 */         BeanUtil.propertyCopy(hkcc, hkc2);
/* 200 */         BeanUtil.propertyCopy(hkcc, id);
/* 201 */         hkc2.setId(id);
/* 202 */         sess.save(hkc2);
/* 203 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 209 */     if (dto.getHkc053().equals("1")) {
/* 210 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 211 */           "from Hkc1 where hkc001=" + dto.getHkc001() + " and aae100='1'")
/* 212 */         .uniqueResult();
/* 213 */       if (hkc1 == null) {
/* 214 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/*     */ 
/*     */       
/* 218 */       cu.setItems(list);
/* 219 */       cu.setNewValue(hkc1, "HKC1");
/* 220 */       if (hkc1.getHkc700() == null) {
/* 221 */         hkc1.setHkc700(dto.getHkc700());
/* 222 */         hkc1.setHkc701(dto.getHkc701());
/* 223 */         hkc1.setHkc702(dto.getHkc702());
/*     */       } 
/* 225 */       sess.update(hkc1);
/*     */       
/* 227 */       Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 228 */           "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 229 */       if (hkc3 == null) {
/* 230 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 232 */       cu.setNewValue(hkc3, "HKC3");
/* 233 */       sess.update(hkc3);
/*     */       
/* 235 */       Hk46 hk46 = (Hk46)sess.createQuery(
/* 236 */           "from Hk46 where hkc506='1' and hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 237 */       if (hk46 == null) {
/* 238 */         throw new AppException("瀹跺涵鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 240 */       hk46.setHkc096(dto.getHkc096());
/* 241 */       sess.update(hk46);
/*     */ 
/*     */ 
/*     */       
/* 245 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 246 */       if (hkc8 != null) {
/* 247 */         cu.setNewValue(hkc8, "HKC8");
/* 248 */         sess.update(hkc8);
/*     */       } 
/*     */       
/* 251 */       Long f = Long.valueOf(0L);
/* 252 */       if (cu.getItems() != null && cu.getItems().size() > 0) {
/* 253 */         for (ArchivesAlterDetailDTO adto : cu.getItems()) {
/* 254 */           if (adto.getEae015().equals("AAC001")) {
/* 255 */             f = Long.valueOf(Long.parseLong(adto.getEae017()));
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/* 260 */       Ac60 ac60 = (Ac60)sess.createQuery("from Ac60  where aac001=" + hkc1.getAac001() + " and eae003='83'").uniqueResult();
/* 261 */       if (ac60 != null) {
/* 262 */         ac60.setAae008(hkc1.getAae008());
/* 263 */         ac60.setAae010(hkc1.getAae010());
/* 264 */         sess.update(ac60);
/*     */       } 
/*     */       
/* 267 */       if (f.intValue() != 0)
/*     */       {
/* 269 */         throw new AppException("瑕佷慨鏀规埛涓讳俊鎭浣跨敤<寰呴亣浜彈浜哄憳淇℃伅璋冩暣>妯″潡锛?);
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
/* 308 */     HK25DTO dto1 = new HK25DTO();
/* 309 */     dto1.setHkc001(dto.getHkc001());
/* 310 */     dto1.setAac001(dto.getAac001());
/* 311 */     dto1.setAaz308(hkc9.getAaz308());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 317 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 318 */     dto1.setHkc037(dto.getHkc037());
/* 319 */     dto1.setHkc312("1");
/* 320 */     dto1.setHkc313("1");
/* 321 */     dto1.setHkc314("1");
/* 322 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 323 */     dto1.setHkc316("1");
/*     */ 
/*     */     
/* 326 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/* 330 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/* 334 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\spendingchange\SpendingChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
