/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.edgeinfochange;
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
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.InfoRegFormDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class EdgeInfoChangeBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public AlterInfoDTO checkPerson(Long aac001) throws AppException {
/*  36 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1' and hkc009 in('3','4')").list();
/*  39 */     if (list_hkc1 == null || list_hkc1.size() == 0)
/*  40 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勮竟缂樻埛淇℃伅锛?); 
/*  41 */     if (list_hkc1 != null && list_hkc1.size() > 1) {
/*  42 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湁鏁堢殑杈圭紭鎴蜂俊鎭紒");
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
/*  58 */     Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + aac001 + " and aae116!='2' and eae003='81'").uniqueResult();
/*  59 */     if (ac60 == null) {
/*  60 */       throw new AppException("璇ヤ汉鍛樹笉浜彈杈圭紭鎴峰緟閬囷紒");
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
/* 103 */     return dto;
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
/* 115 */     HBSession sess = HBUtil.getHBSession();
/* 116 */     CivilUtil cu = new CivilUtil();
/* 117 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKC9");
/* 118 */     dto.setHkc053("1");
/*     */     
/* 120 */     Hkc9 oldhkc9 = (Hkc9)sess.createQuery("from  Hkc9 where hkc001=" + dto.getHkc001() + " and hkc050='1'").uniqueResult();
/* 121 */     if (oldhkc9 != null) {
/* 122 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑鍙樻洿淇℃伅锛?);
/*     */     }
/*     */     
/* 125 */     Hkc9 hkc9 = new Hkc9();
/* 126 */     BeanUtil.propertyCopy(dto, hkc9);
/* 127 */     hkc9.setHkc050("6");
/* 128 */     hkc9.setAaz308(aaz308);
/* 129 */     hkc9.setAae002((new SysCal()).getPyym());
/*     */     
/* 131 */     hkc9.setEae003("81");
/* 132 */     sess.save(hkc9);
/*     */ 
/*     */     
/* 135 */     List<ArchivesAlterDetailDTO> list = cu.compare(dto);
/* 136 */     if (list != null) {
/* 137 */       for (ArchivesAlterDetailDTO archivesAlterDetailDTO : list) {
/* 138 */         Hkcd hkcd = new Hkcd();
/* 139 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, hkcd);
/* 140 */         HkcdId id = new HkcdId();
/* 141 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, id);
/* 142 */         id.setAaz308(aaz308);
/* 143 */         hkcd.setId(id);
/* 144 */         sess.save(hkcd);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 149 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 150 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 151 */       for (Hkc2 hkc2 : list_hkc2) {
/* 152 */         Hkcc hkcc = new Hkcc();
/* 153 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCC");
/* 154 */         BeanUtil.propertyCopy(hkc2, hkcc);
/* 155 */         BeanUtil.propertyCopy(hkc2.getId(), hkcc);
/* 156 */         hkcc.setAaz308(aaz308);
/* 157 */         hkcc.setAae100("0");
/* 158 */         hkcc.setAaz002(dto.getAaz002());
/* 159 */         sess.save(hkcc);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 164 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 165 */       for (Hkc2 hkc2 : list_hkc2) {
/* 166 */         sess.delete(hkc2);
/* 167 */         sess.flush();
/*     */       } 
/*     */     }
/*     */     
/* 171 */     if (this.items != null) {
/* 172 */       for (int i = 0; i < this.items.size(); i++) {
/* 173 */         HKC2DTO hkc2dto = this.items.get(i);
/* 174 */         Hkcc hkcc = new Hkcc();
/* 175 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCC");
/* 176 */         BeanUtil.propertyCopy(hkc2dto, hkcc);
/* 177 */         hkcc.setAaz308(aaz308);
/* 178 */         hkcc.setAaz002(dto.getAaz002());
/* 179 */         hkcc.setHkc001(dto.getHkc001());
/* 180 */         hkcc.setHkc035(HBUtil.getSysdate());
/* 181 */         hkcc.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 182 */         hkcc.setAae100("1");
/* 183 */         sess.save(hkcc);
/*     */         
/* 185 */         Hkc2 hkc2 = new Hkc2();
/* 186 */         Hkc2Id id = new Hkc2Id();
/* 187 */         BeanUtil.propertyCopy(hkcc, hkc2);
/* 188 */         BeanUtil.propertyCopy(hkcc, id);
/* 189 */         hkc2.setId(id);
/* 190 */         sess.save(hkc2);
/* 191 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 196 */     if (dto.getHkc053().equals("1")) {
/* 197 */       Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 198 */           "from Hkc1 where hkc001=" + dto.getHkc001() + " and aae100='1'")
/* 199 */         .uniqueResult();
/* 200 */       if (hkc1 == null) {
/* 201 */         throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */       }
/*     */       
/* 204 */       cu.setItems(list);
/* 205 */       cu.setNewValue(hkc1, "HKC1");
/* 206 */       if (hkc1.getHkc700() == null) {
/* 207 */         hkc1.setHkc700(dto.getHkc700());
/* 208 */         hkc1.setHkc701(dto.getHkc701());
/* 209 */         hkc1.setHkc702(dto.getHkc702());
/*     */       } 
/* 211 */       sess.update(hkc1);
/*     */       
/* 213 */       Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 214 */           "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 215 */       if (hkc3 == null) {
/* 216 */         throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */       }
/* 218 */       cu.setNewValue(hkc3, "HKC3");
/* 219 */       sess.update(hkc3);
/*     */ 
/*     */       
/* 222 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 223 */       if (hkc8 != null) {
/* 224 */         cu.setNewValue(hkc8, "HKC8");
/* 225 */         sess.update(hkc8);
/*     */       } 
/*     */       
/* 228 */       Long f = Long.valueOf(0L);
/* 229 */       if (cu.getItems() != null && cu.getItems().size() > 0) {
/* 230 */         for (ArchivesAlterDetailDTO adto : cu.getItems()) {
/* 231 */           if (adto.getEae015().equals("AAC001")) {
/* 232 */             f = Long.valueOf(Long.parseLong(adto.getEae017()));
/*     */           }
/*     */         } 
/*     */       }
/*     */       
/* 237 */       Ac60 ac60 = (Ac60)sess.createQuery("from Ac60  where aac001=" + hkc1.getAac001() + " and eae003='81'").uniqueResult();
/* 238 */       if (ac60 != null) {
/* 239 */         ac60.setAae008(hkc1.getAae008());
/* 240 */         ac60.setAae010(hkc1.getAae010());
/* 241 */         sess.update(ac60);
/*     */       } 
/*     */       
/* 244 */       if (f.intValue() != 0)
/*     */       {
/* 246 */         throw new AppException("瑕佷慨鏀规埛涓讳俊鎭浣跨敤<杈圭紭鎴蜂俊鎭皟鏁?妯″潡锛?);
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
/* 284 */     HK25DTO dto1 = new HK25DTO();
/* 285 */     dto1.setHkc001(dto.getHkc001());
/* 286 */     dto1.setAac001(dto.getAac001());
/* 287 */     dto1.setAaz308(hkc9.getAaz308());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 294 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 295 */     dto1.setHkc037(dto.getHkc037());
/* 296 */     dto1.setHkc312("1");
/* 297 */     dto1.setHkc313("1");
/* 298 */     dto1.setHkc314("1");
/* 299 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 300 */     dto1.setHkc316("1");
/*     */ 
/*     */     
/* 303 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/* 307 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/* 311 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\edgeinfochange\EdgeInfoChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
