/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.newinfomodify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc7;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.InfoRegFormDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ public class NewInfoModifyBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public AlterInfoDTO checkPerson(String aac001) throws AppException {
/*  30 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  31 */     HBSession sess = HBUtil.getHBSession();
/*  32 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and hkc320='0' and hkc009 in(1,2)").list();
/*  33 */     if (list_hkc1 == null || list_hkc1.size() == 0)
/*  34 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濈敵璇蜂俊鎭紒"); 
/*  35 */     if (list_hkc1 != null && list_hkc1.size() > 1) {
/*  36 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湁鏁堢殑浣庝繚鐢宠淇℃伅锛?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  41 */     Hkc1 hkc1 = list_hkc1.get(0);
/*  42 */     if (hkc1 == null) {
/*  43 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勪綆淇濅俊鎭紒");
/*     */     }
/*  45 */     Hkc7 hkc7 = (Hkc7)sess.createQuery("from Hkc7 where hkc001=" + hkc1.getHkc001() + " and hkc053='1'").uniqueResult();
/*  46 */     if (hkc7 != null) {
/*  47 */       throw new AppException("璇ヤ俊鎭凡缁忓尯瀹℃壒閫氳繃锛岄渶瑕佸埌浣庝繚淇℃伅鍙樻洿妯″潡淇敼锛?);
/*     */     }
/*  49 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */     
/*  52 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/*  53 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  54 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  55 */       for (Hkc2 hkc2 : list_hkc2) {
/*  56 */         HKC2DTO hkc2dto = new HKC2DTO();
/*  57 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  58 */         if (ac01 == null) {
/*  59 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/*  61 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  62 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  63 */         hkc2dto.setAac003(ac01.getAac003());
/*  64 */         hkc2dto.setAae135(ac01.getAae135());
/*  65 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/*  67 */         hkc2dto.setAac006((String)ac01.getAac006());
/*  68 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*     */         
/*  70 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/*  73 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/*  76 */     Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  77 */     if (hkc3 != null) {
/*  78 */       BeanUtil.propertyCopy(hkc3, dto);
/*     */     }
/*     */ 
/*     */     
/*  82 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  83 */     if (hkc8 != null) {
/*  84 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */ 
/*     */     
/*  88 */     Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  89 */     if (hkc5 == null) {
/*  90 */       throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */     }
/*  92 */     BeanUtil.propertyCopy(hkc5, dto);
/*     */ 
/*     */     
/*  95 */     return dto;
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
/* 107 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 109 */     Hkc7 hkc7 = (Hkc7)sess.createQuery("from Hkc7 where hkc001=" + dto.getHkc001() + " and hkc053='1'").uniqueResult();
/* 110 */     if (hkc7 != null) {
/* 111 */       throw new AppException("璇ヤ俊鎭凡缁忓尯瀹℃壒閫氳繃锛岄渶瑕佸埌浣庝繚淇℃伅鍙樻洿妯″潡淇敼锛?);
/*     */     }
/*     */     
/* 114 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc001=" + dto.getHkc001() + " and hkc320='0' and hkc009 in(1,2)").uniqueResult();
/* 115 */     if (hkc1 == null) {
/* 116 */       throw new AppException("瑕佷慨鏀瑰熀鏈俊鎭笉瀛樺湪锛?);
/*     */     }
/* 118 */     dto.setAae100("0");
/*     */     
/* 120 */     dto.setHkc035(hkc1.getHkc035());
/* 121 */     dto.setHkc036(hkc1.getHkc036());
/* 122 */     BeanUtil.propertyCopy(dto, hkc1);
/* 123 */     hkc1.setHkc320("0");
/* 124 */     sess.update(hkc1);
/*     */ 
/*     */     
/* 127 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 128 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 129 */       for (Hkc2 hkc2 : list_hkc2) {
/* 130 */         sess.delete(hkc2);
/* 131 */         sess.flush();
/*     */       } 
/*     */     }
/* 134 */     if (this.items != null) {
/* 135 */       for (int i = 0; i < this.items.size(); i++) {
/* 136 */         HKC2DTO hkc2dto = this.items.get(i);
/* 137 */         Hkc2 hkc2 = new Hkc2();
/* 138 */         Hkc2Id id = new Hkc2Id();
/* 139 */         id.setAac001(hkc2dto.getAac001());
/* 140 */         id.setHkc001(dto.getHkc001());
/* 141 */         BeanUtil.propertyCopy(hkc2dto, hkc2);
/* 142 */         hkc2.setId(id);
/* 143 */         hkc2.setHkc035(HBUtil.getSysdate());
/* 144 */         hkc2.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 145 */         hkc2.setHkc305("1");
/* 146 */         sess.save(hkc2);
/* 147 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 152 */     Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 153 */     BeanUtil.propertyCopy(dto, hkc3);
/* 154 */     sess.update(hkc3);
/*     */     
/* 156 */     Long aaz002 = dto.getAaz002();
/* 157 */     Hkc4 hkc4 = (Hkc4)sess.createQuery("from Hkc4 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 158 */     if (!hkc4.getHkc050().equals("2") && !hkc4.getHkc050().equals("8")) {
/* 159 */       throw new AppException("璇ヤ俊鎭凡缁忓鏍?涓嶈兘淇敼锛?);
/*     */     }
/* 161 */     hkc4.setAaz002(aaz002);
/* 162 */     hkc4.setHkc050("2");
/* 163 */     dto.setHkc051(hkc4.getHkc051());
/*     */     
/* 165 */     sess.update(hkc4);
/*     */     
/* 167 */     Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 168 */     BeanUtil.propertyCopy(dto, hkc5);
/* 169 */     hkc5.setAaz002(aaz002);
/*     */ 
/*     */     
/* 172 */     sess.update(hkc5);
/*     */     
/* 174 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 175 */     BeanUtil.propertyCopy(dto, hkc8);
/* 176 */     sess.update(hkc8);
/*     */     
/* 178 */     HK25DTO dto1 = new HK25DTO();
/* 179 */     dto1.setHkc001(hkc1.getHkc001());
/* 180 */     dto1.setAac001(dto.getAac001());
/* 181 */     dto1.setHkc310("1");
/* 182 */     dto1.setHkc037(dto.getHkc037());
/* 183 */     dto1.setHkc312("1");
/* 184 */     dto1.setHkc313("0");
/* 185 */     dto1.setHkc314("1");
/* 186 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 187 */     dto1.setHkc316("2");
/*     */ 
/*     */     
/* 190 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/* 194 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/* 198 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\newinfomodify\NewInfoModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
