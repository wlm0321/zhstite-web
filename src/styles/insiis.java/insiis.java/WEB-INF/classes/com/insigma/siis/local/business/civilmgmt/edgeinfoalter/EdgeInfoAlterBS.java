/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.edgeinfoalter;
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
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.InfoRegFormDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class EdgeInfoAlterBS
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
/*  61 */     Ac60 ac60 = (Ac60)sess.createQuery("from Ac60 where aac001=" + aac001 + " and aae116!='2' and eae003='81'").uniqueResult();
/*  62 */     if (ac60 == null) {
/*  63 */       throw new AppException("璇ヤ汉鍛樹笉浜彈杈圭紭鎴峰緟閬囷紒");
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
/* 106 */     return dto;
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
/* 118 */     HBSession sess = HBUtil.getHBSession();
/* 119 */     CivilUtil cu = new CivilUtil();
/* 120 */     Long aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKC9");
/*     */     
/* 122 */     Hkc9 oldhkc9 = (Hkc9)sess.createQuery("from  Hkc9 where hkc001=" + dto.getHkc001() + " and hkc050='1'").uniqueResult();
/* 123 */     if (oldhkc9 != null) {
/* 124 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄨ繕鏈鏍哥殑鍙樻洿淇℃伅锛?);
/*     */     }
/*     */     
/* 127 */     Hkc9 hkc9 = new Hkc9();
/* 128 */     BeanUtil.propertyCopy(dto, hkc9);
/* 129 */     hkc9.setAaz308(aaz308);
/* 130 */     hkc9.setAae002((new SysCal()).getPyym());
/* 131 */     hkc9.setHkc050("1");
/* 132 */     hkc9.setEae003("81");
/* 133 */     sess.save(hkc9);
/*     */ 
/*     */     
/* 136 */     List<ArchivesAlterDetailDTO> list = cu.compare(dto);
/* 137 */     if (list != null) {
/* 138 */       for (ArchivesAlterDetailDTO archivesAlterDetailDTO : list) {
/* 139 */         Hkcd hkcd = new Hkcd();
/* 140 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, hkcd);
/* 141 */         HkcdId id = new HkcdId();
/* 142 */         BeanUtil.propertyCopy(archivesAlterDetailDTO, id);
/* 143 */         id.setAaz308(aaz308);
/* 144 */         hkcd.setId(id);
/* 145 */         sess.save(hkcd);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 150 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 151 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 152 */       for (Hkc2 hkc2 : list_hkc2) {
/* 153 */         Hkcc hkcc = new Hkcc();
/* 154 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCC");
/* 155 */         BeanUtil.propertyCopy(hkc2, hkcc);
/* 156 */         BeanUtil.propertyCopy(hkc2.getId(), hkcc);
/* 157 */         hkcc.setAaz308(aaz308);
/* 158 */         hkcc.setAae100("0");
/* 159 */         hkcc.setAaz002(dto.getAaz002());
/* 160 */         sess.save(hkcc);
/*     */       } 
/*     */     }
/*     */     
/* 164 */     if (this.items != null) {
/* 165 */       int hkc072 = 0;
/* 166 */       for (int i = 0; i < this.items.size(); i++) {
/* 167 */         HKC2DTO hkc2dto = this.items.get(i);
/* 168 */         Hkcc hkcc = new Hkcc();
/* 169 */         aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "HKCC");
/* 170 */         BeanUtil.propertyCopy(hkc2dto, hkcc);
/* 171 */         hkcc.setAaz308(aaz308);
/* 172 */         hkcc.setAaz002(dto.getAaz002());
/* 173 */         hkcc.setHkc001(dto.getHkc001());
/* 174 */         hkcc.setHkc035(HBUtil.getSysdate());
/* 175 */         hkcc.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 176 */         hkcc.setAae100("1");
/* 177 */         if (hkcc.getHkc072().equals("8")) {
/* 178 */           hkc072++;
/*     */         }
/* 180 */         sess.save(hkcc);
/*     */       } 
/* 182 */       if (hkc072 > 1) {
/* 183 */         throw new AppException("涓嶅厑璁稿嚭鐜颁袱涓互涓婁笌鎴蜂富鍏崇郴涓烘湰浜?!!");
/*     */       }
/*     */     } 
/* 186 */     Long hkc311 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311")));
/* 187 */     HK25DTO dto1 = new HK25DTO();
/* 188 */     dto1.setHkc001(dto.getHkc001());
/* 189 */     dto1.setAac001(dto.getAac001());
/* 190 */     dto1.setAaz308(hkc9.getAaz308());
/* 191 */     dto1.setHkc310("6");
/* 192 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 193 */     dto1.setHkc037(dto.getHkc037());
/* 194 */     dto1.setHkc312("1");
/* 195 */     dto1.setHkc313("0");
/* 196 */     dto1.setHkc314("1");
/* 197 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 198 */     dto1.setHkc316("1");
/* 199 */     dto1.setHkc311(hkc311);
/*     */ 
/*     */     
/* 202 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/* 206 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/* 210 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\edgeinfoalter\EdgeInfoAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
