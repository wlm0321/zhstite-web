/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.infoalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk25;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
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
/*     */ public class InfoAlterBS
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
/*  51 */     Hk25 hk25 = (Hk25)sess.createQuery("from  Hk25 where hkc001=" + hkc1.getHkc001() + " and hkc312='1' and hkc313='0' and hkc314='1'").uniqueResult();
/*  52 */     if (hk25 != null) {
/*  53 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑<" + hk25.getTitle() + ">淇℃伅锛?);
/*     */     }
/*  55 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from  Hkc9 where hkc001=" + hkc1.getHkc001() + " and hkc050='1'").uniqueResult();
/*  56 */     if (hkc9 != null) {
/*  57 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑鍙樻洿淇℃伅锛?);
/*     */     }
/*  59 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */     
/*  61 */     Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + aac001 + " and aae116!='2' and eae003='80'").uniqueResult();
/*  62 */     if (ac60 == null) {
/*  63 */       throw new AppException("璇ヤ汉鍛樹笉浜彈姝ｅ父鍙戞斁鐨勪綆淇濆緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  68 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/*  69 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  70 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  71 */       for (Hkc2 hkc2 : list_hkc2) {
/*  72 */         HKC2DTO hkc2dto = new HKC2DTO();
/*  73 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  74 */         if (ac01 == null) {
/*  75 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/*  77 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  78 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  79 */         hkc2dto.setAac003(ac01.getAac003());
/*  80 */         hkc2dto.setAae135(ac01.getAae135());
/*  81 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/*  83 */         hkc2dto.setAac006((String)ac01.getAac006());
/*  84 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*     */         
/*  86 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/*  89 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/*  92 */     Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  93 */     if (hkc3 != null) {
/*  94 */       BeanUtil.propertyCopy(hkc3, dto);
/*     */     }
/*     */ 
/*     */     
/*  98 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  99 */     if (hkc8 != null) {
/* 100 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */     
/* 103 */     dto.setEac061(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 112 */     return dto;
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
/* 124 */     HBSession sess = HBUtil.getHBSession();
/* 125 */     CivilUtil cu = new CivilUtil();
/* 126 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKC9");
/*     */     
/* 128 */     Hkc9 oldhkc9 = (Hkc9)sess.createQuery("from  Hkc9 where hkc001=" + dto.getHkc001() + " and hkc050='1'").uniqueResult();
/* 129 */     if (oldhkc9 != null) {
/* 130 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑鍙樻洿淇℃伅锛?);
/*     */     }
/*     */     
/* 133 */     Hkc9 hkc9 = new Hkc9();
/* 134 */     BeanUtil.propertyCopy(dto, hkc9);
/* 135 */     hkc9.setAaz308(aaz308);
/* 136 */     hkc9.setAae002((new SysCal()).getPyym());
/* 137 */     hkc9.setHkc050("1");
/* 138 */     hkc9.setEae003("80");
/* 139 */     sess.save(hkc9);
/*     */ 
/*     */     
/* 142 */     List<ArchivesAlterDetailDTO> list = cu.compare(dto);
/* 143 */     if (list != null) {
/* 144 */       for (ArchivesAlterDetailDTO archivesAlterDetailDTO : list) {
/* 145 */         Hkcd hkcd = new Hkcd();
/* 146 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, hkcd);
/* 147 */         HkcdId id = new HkcdId();
/* 148 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, id);
/* 149 */         id.setAaz308(aaz308);
/* 150 */         hkcd.setId(id);
/* 151 */         sess.save(hkcd);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 156 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 157 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 158 */       for (Hkc2 hkc2 : list_hkc2) {
/* 159 */         Hkcc hkcc = new Hkcc();
/* 160 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCC");
/* 161 */         BeanUtil.propertyCopy(hkc2, hkcc);
/* 162 */         BeanUtil.propertyCopy(hkc2.getId(), hkcc);
/* 163 */         hkcc.setAaz308(aaz308);
/* 164 */         hkcc.setAae100("0");
/* 165 */         hkcc.setAaz002(dto.getAaz002());
/* 166 */         sess.save(hkcc);
/*     */       } 
/*     */     }
/*     */     
/* 170 */     if (this.items != null) {
/* 171 */       int aae144 = 0;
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
/* 183 */         if (hkcc.getHkc072().equals("8")) {
/* 184 */           aae144++;
/*     */         }
/* 186 */         sess.save(hkcc);
/*     */       } 
/* 188 */       if (aae144 > 1) {
/* 189 */         throw new AppException("涓嶅厑璁稿嚭鐜颁袱涓互涓婁笌鎴蜂富鍏崇郴涓烘湰浜?!!");
/*     */       }
/*     */     } 
/* 192 */     Long hkc311 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311")));
/* 193 */     HK25DTO dto1 = new HK25DTO();
/* 194 */     dto1.setHkc001(dto.getHkc001());
/* 195 */     dto1.setAac001(dto.getAac001());
/* 196 */     dto1.setAaz308(hkc9.getAaz308());
/* 197 */     dto1.setHkc310("4");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 203 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 204 */     dto1.setHkc037(dto.getHkc037());
/* 205 */     dto1.setHkc312("1");
/* 206 */     dto1.setHkc313("0");
/* 207 */     dto1.setHkc314("1");
/* 208 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 209 */     dto1.setHkc316("1");
/* 210 */     dto1.setHkc311(hkc311);
/*     */     
/* 212 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/* 216 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/* 220 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\infoalter\InfoAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
