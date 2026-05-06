/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.newedgeinfomodify;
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
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.oldedgeinfomodify.OldEdgeInfoModifyFormDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ 
/*     */ public class NewEdgeInfoModifyBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public AlterInfoDTO checkPerson(Long aac001) throws AppException {
/*  31 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and hkc320='0' and hkc009 in(3,4)").list();
/*  34 */     if (list_hkc1 == null || list_hkc1.size() == 0)
/*  35 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勮竟缂樻埛淇℃伅锛?); 
/*  36 */     if (list_hkc1 != null && list_hkc1.size() > 1) {
/*  37 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湁鏁堢殑杈圭紭鎴风敵璇蜂俊鎭紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  42 */     Hkc1 hkc1 = list_hkc1.get(0);
/*  43 */     if (hkc1 == null) {
/*  44 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪鏈夋晥鐨勮竟缂樻埛淇℃伅锛?);
/*     */     }
/*  46 */     Hkc7 hkc7 = (Hkc7)sess.createQuery("from Hkc7 where hkc001=" + hkc1.getHkc001() + " and hkc053='1'").uniqueResult();
/*  47 */     if (hkc7 != null) {
/*  48 */       throw new AppException("璇ヤ俊鎭凡缁忓尯瀹℃壒閫氳繃锛岄渶瑕佸埌杈圭紭鎴蜂俊鎭彉鏇存ā鍧椾慨鏀癸紒");
/*     */     }
/*  50 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */     
/*  53 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/*  54 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  55 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  56 */       for (Hkc2 hkc2 : list_hkc2) {
/*  57 */         HKC2DTO hkc2dto = new HKC2DTO();
/*  58 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  59 */         if (ac01 == null) {
/*  60 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/*  62 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  63 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  64 */         hkc2dto.setAac003(ac01.getAac003());
/*  65 */         hkc2dto.setAae135(ac01.getAae135());
/*  66 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/*  68 */         hkc2dto.setAac006((String)ac01.getAac006());
/*  69 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*     */         
/*  71 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/*  74 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/*  77 */     Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  78 */     if (hkc3 != null) {
/*  79 */       BeanUtil.propertyCopy(hkc3, dto);
/*     */     }
/*     */ 
/*     */     
/*  83 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  84 */     if (hkc8 != null) {
/*  85 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */ 
/*     */     
/*  89 */     Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  90 */     if (hkc5 == null) {
/*  91 */       throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */     }
/*  93 */     BeanUtil.propertyCopy(hkc5, dto);
/*     */ 
/*     */     
/*  96 */     return dto;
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
/*     */   public void save(OldEdgeInfoModifyFormDTO dto) throws AppException {
/* 108 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 110 */     Hkc7 hkc7 = (Hkc7)sess.createQuery("from Hkc7 where hkc001=" + dto.getHkc001() + " and hkc053='1'").uniqueResult();
/* 111 */     if (hkc7 != null) {
/* 112 */       throw new AppException("璇ヤ俊鎭凡缁忓尯瀹℃壒閫氳繃锛岄渶瑕佸埌浣庝繚淇℃伅鍙樻洿妯″潡淇敼锛?);
/*     */     }
/*     */     
/* 115 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where hkc001=" + dto.getHkc001() + " and hkc320='0' and hkc009 in(3,4)").uniqueResult();
/* 116 */     if (hkc1 == null) {
/* 117 */       throw new AppException("瑕佷慨鏀瑰熀鏈俊鎭笉瀛樺湪锛?);
/*     */     }
/* 119 */     Date hkc035 = hkc1.getHkc035();
/* 120 */     dto.setHkc036(hkc1.getHkc036());
/* 121 */     dto.setAae100("0");
/*     */     
/* 123 */     BeanUtil.propertyCopy(dto, hkc1);
/* 124 */     hkc1.setHkc035(hkc035);
/* 125 */     hkc1.setHkc320("0");
/* 126 */     sess.update(hkc1);
/*     */ 
/*     */     
/* 129 */     List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 130 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 131 */       for (Hkc2 hkc2 : list_hkc2) {
/* 132 */         sess.delete(hkc2);
/* 133 */         sess.flush();
/*     */       } 
/*     */     }
/* 136 */     if (this.items != null) {
/* 137 */       for (int i = 0; i < this.items.size(); i++) {
/* 138 */         HKC2DTO hkc2dto = this.items.get(i);
/* 139 */         Hkc2 hkc2 = new Hkc2();
/* 140 */         Hkc2Id id = new Hkc2Id();
/* 141 */         id.setAac001(hkc2dto.getAac001());
/* 142 */         id.setHkc001(Long.valueOf(Long.parseLong(dto.getHkc001())));
/* 143 */         BeanUtil.propertyCopy(hkc2dto, hkc2);
/* 144 */         hkc2.setId(id);
/* 145 */         hkc2.setHkc035(HBUtil.getSysdate());
/* 146 */         hkc2.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */         
/* 148 */         sess.save(hkc2);
/* 149 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 154 */     Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 155 */     BeanUtil.propertyCopy(dto, hkc3);
/* 156 */     sess.update(hkc3);
/*     */     
/* 158 */     Long aaz002 = Long.valueOf(Long.parseLong(dto.getAaz002()));
/* 159 */     Hkc4 hkc4 = (Hkc4)sess.createQuery("from Hkc4 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 160 */     if (!hkc4.getHkc050().equals("2") && !hkc4.getHkc050().equals("8")) {
/* 161 */       throw new AppException("璇ヤ俊鎭凡缁忓鏍?涓嶈兘淇敼锛?);
/*     */     }
/* 163 */     hkc4.setAaz002(aaz002);
/* 164 */     hkc4.setHkc050("2");
/* 165 */     dto.setHkc051(hkc4.getHkc051());
/*     */     
/* 167 */     sess.update(hkc4);
/*     */     
/* 169 */     Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 170 */     BeanUtil.propertyCopy(dto, hkc5);
/* 171 */     hkc5.setAaz002(aaz002);
/*     */ 
/*     */     
/* 174 */     sess.update(hkc5);
/*     */     
/* 176 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 177 */     BeanUtil.propertyCopy(dto, hkc8);
/* 178 */     sess.update(hkc8);
/*     */     
/* 180 */     HK25DTO dto1 = new HK25DTO();
/* 181 */     dto1.setHkc001(hkc1.getHkc001());
/* 182 */     dto1.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/* 183 */     dto1.setHkc310("2");
/* 184 */     dto1.setHkc037(dto.getHkc037());
/* 185 */     dto1.setHkc312("1");
/* 186 */     dto1.setHkc313("0");
/* 187 */     dto1.setHkc314("1");
/* 188 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 189 */     dto1.setHkc316("2");
/*     */ 
/*     */     
/* 192 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/* 196 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/* 200 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\newedgeinfomodify\NewEdgeInfoModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
