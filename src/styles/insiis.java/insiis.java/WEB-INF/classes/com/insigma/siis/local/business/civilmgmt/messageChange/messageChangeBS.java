/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.messageChange;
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
/*     */ 
/*     */ public class messageChangeBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public AlterInfoDTO checkPerson(String aac001) throws AppException {
/*  37 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1' and hkc009 in ('5','6')").list();
/*  40 */     if (list_hkc1 == null || list_hkc1.size() == 0)
/*  41 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒"); 
/*  42 */     if (list_hkc1 != null && list_hkc1.size() > 1) {
/*  43 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湁鏁堢殑浣庝繚鐢宠淇℃伅锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  48 */     Hkc1 hkc1 = list_hkc1.get(0);
/*  49 */     if (hkc1 == null) {
/*  50 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */     }
/*  52 */     Hk25 hk25 = (Hk25)sess.createQuery("from  Hk25 where hkc001=" + hkc1.getHkc001() + " and hkc312='1' and hkc313='0' and hkc314='1'").uniqueResult();
/*  53 */     if (hk25 != null) {
/*  54 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑<" + hk25.getTitle() + ">淇℃伅锛?);
/*     */     }
/*  56 */     Hkc9 hkc9 = (Hkc9)sess.createQuery("from  Hkc9 where hkc001=" + hkc1.getHkc001() + " and hkc050='1'").uniqueResult();
/*  57 */     if (hkc9 != null) {
/*  58 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑鍙樻洿淇℃伅锛?);
/*     */     }
/*  60 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */     
/*  63 */     Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + aac001 + " and aae116!='2' and eae003='83'").uniqueResult();
/*  64 */     if (ac60 == null) {
/*  65 */       throw new AppException("璇ヤ汉鍛樹笉浜彈姝ｅ父鍙戞斁鐨勬敮鍑哄瀷璐洶寰呴亣锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  70 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/*  71 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  72 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  73 */       for (Hkc2 hkc2 : list_hkc2) {
/*  74 */         HKC2DTO hkc2dto = new HKC2DTO();
/*  75 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  76 */         if (ac01 == null) {
/*  77 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/*  79 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  80 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  81 */         hkc2dto.setAac003(ac01.getAac003());
/*  82 */         hkc2dto.setAae135(ac01.getAae135());
/*  83 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/*  85 */         hkc2dto.setAac006((String)ac01.getAac006());
/*  86 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*     */         
/*  88 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/*  91 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/*  94 */     Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  95 */     if (hkc3 != null) {
/*  96 */       BeanUtil.propertyCopy(hkc3, dto);
/*     */     }
/*     */ 
/*     */     
/* 100 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 101 */     if (hkc8 != null) {
/* 102 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */     
/* 105 */     dto.setEac061(DateUtil.dateToString(HBUtil.getSysdate(), "yyyy-MM-dd"));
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
/* 118 */     return dto;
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
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     CivilUtil cu = new CivilUtil();
/* 132 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKC9");
/*     */     
/* 134 */     Hkc9 oldhkc9 = (Hkc9)sess.createQuery("from  Hkc9 where hkc001=" + dto.getHkc001() + " and hkc050='1'").uniqueResult();
/* 135 */     if (oldhkc9 != null) {
/* 136 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑鍙樻洿淇℃伅锛?);
/*     */     }
/*     */     
/* 139 */     Hkc9 hkc9 = new Hkc9();
/* 140 */     BeanUtil.propertyCopy(dto, hkc9);
/* 141 */     hkc9.setAaz308(aaz308);
/* 142 */     hkc9.setAae002((new SysCal()).getPyym());
/* 143 */     hkc9.setHkc050("1");
/* 144 */     hkc9.setEae003("83");
/* 145 */     sess.save(hkc9);
/*     */ 
/*     */     
/* 148 */     List<ArchivesAlterDetailDTO> list = cu.compare(dto);
/* 149 */     if (list != null) {
/* 150 */       for (ArchivesAlterDetailDTO archivesAlterDetailDTO : list) {
/* 151 */         Hkcd hkcd = new Hkcd();
/* 152 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, hkcd);
/* 153 */         HkcdId id = new HkcdId();
/* 154 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, id);
/* 155 */         id.setAaz308(aaz308);
/* 156 */         hkcd.setId(id);
/* 157 */         sess.save(hkcd);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 162 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 163 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 164 */       for (Hkc2 hkc2 : list_hkc2) {
/* 165 */         Hkcc hkcc = new Hkcc();
/* 166 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCC");
/* 167 */         BeanUtil.propertyCopy(hkc2, hkcc);
/* 168 */         BeanUtil.propertyCopy(hkc2.getId(), hkcc);
/* 169 */         hkcc.setAaz308(aaz308);
/* 170 */         hkcc.setAae100("0");
/* 171 */         hkcc.setAaz002(dto.getAaz002());
/* 172 */         sess.save(hkcc);
/*     */       } 
/*     */     }
/*     */     
/* 176 */     if (this.items != null) {
/* 177 */       int hkc072 = 0;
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
/* 189 */         if (hkcc.getHkc072().equals("8")) {
/* 190 */           hkc072++;
/*     */         }
/* 192 */         sess.save(hkcc);
/*     */       } 
/* 194 */       if (hkc072 > 1) {
/* 195 */         throw new AppException("涓嶅厑璁稿嚭鐜颁袱涓互涓婁笌鎴蜂富鍏崇郴涓烘湰浜?!!");
/*     */       }
/*     */     } 
/* 198 */     Long hkc311 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311")));
/* 199 */     HK25DTO dto1 = new HK25DTO();
/* 200 */     dto1.setHkc001(dto.getHkc001());
/* 201 */     dto1.setAac001(dto.getAac001());
/* 202 */     dto1.setAaz308(hkc9.getAaz308());
/* 203 */     dto1.setHkc310("9");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 209 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 210 */     dto1.setHkc037(dto.getHkc037());
/* 211 */     dto1.setHkc312("1");
/* 212 */     dto1.setHkc313("0");
/* 213 */     dto1.setHkc314("1");
/* 214 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 215 */     dto1.setHkc316("1");
/* 216 */     dto1.setHkc311(hkc311);
/*     */     
/* 218 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/* 222 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/* 226 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\messageChange\messageChangeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
