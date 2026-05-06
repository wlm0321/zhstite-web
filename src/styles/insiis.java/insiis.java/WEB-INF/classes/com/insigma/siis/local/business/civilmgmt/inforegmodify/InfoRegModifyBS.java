/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.inforegmodify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc6;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc7;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforegmodify.InfoRegModifyFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InfoRegModifyBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/*  34 */     return this.items;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/*  39 */     this.items = items;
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
/*     */   public AlterInfoDTO checkPerson(Long aac001) throws AppException {
/*  51 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  52 */     String message = "";
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  55 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where aac001=" + aac001 + " and hkc009 in('1','2') and aae100='1'").uniqueResult();
/*  56 */     if (hkc1 == null) {
/*  57 */       message = "璇ヤ汉鍛樹笉鏄綆淇濆緟閬囦韩鍙椾汉鍛橈紒";
/*     */     } else {
/*  59 */       BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */       
/*  62 */       List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/*  63 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  64 */       if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  65 */         for (Hkc2 hkc2 : list_hkc2) {
/*  66 */           HKC2DTO hkc2dto = new HKC2DTO();
/*  67 */           Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  68 */           if (ac01 == null) {
/*  69 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/*  71 */           BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  72 */           BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  73 */           hkc2dto.setAac003(ac01.getAac003());
/*  74 */           hkc2dto.setAae135(ac01.getAae135());
/*  75 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/*  77 */           hkc2dto.setAac006((String)ac01.getAac006());
/*  78 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*     */           
/*  80 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/*  83 */       dto.setHkc2Data(list);
/*     */ 
/*     */       
/*  86 */       Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  87 */       if (hkc3 != null) {
/*  88 */         BeanUtil.propertyCopy(hkc3, dto);
/*     */       }
/*     */ 
/*     */       
/*  92 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  93 */       if (hkc8 != null) {
/*  94 */         BeanUtil.propertyCopy(hkc8, dto);
/*     */       }
/*     */ 
/*     */       
/*  98 */       Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  99 */       if (hkc5 == null) {
/* 100 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 102 */       BeanUtil.propertyCopy(hkc5, dto);
/*     */ 
/*     */       
/* 105 */       Hkc6 hkc6 = (Hkc6)sess.createQuery("from Hkc6 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 106 */       if (hkc6 == null) {
/* 107 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 109 */       dto.setHkc052_z(hkc6.getHkc052());
/* 110 */       dto.setHkc078_z(hkc6.getHkc078());
/* 111 */       dto.setHkc079_z(hkc6.getHkc079());
/*     */ 
/*     */       
/* 114 */       Hkc7 hkc7 = (Hkc7)sess.createQuery("from Hkc7 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 115 */       if (hkc7 == null) {
/* 116 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 118 */       dto.setHkc052_q(hkc7.getHkc052());
/* 119 */       dto.setHkc078_q(hkc7.getHkc078());
/* 120 */       dto.setHkc079_q(hkc7.getHkc079());
/*     */     } 
/*     */     
/* 123 */     (new CivilUtil()).checkUserArea((String)aac001);
/*     */     
/* 125 */     dto.setMessage(message);
/* 126 */     return dto;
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
/*     */   
/*     */   public void save(InfoRegModifyFormDTO dto) throws AppException {
/* 139 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 142 */     Hkc1 hkc1 = (Hkc1)session.createQuery("from Hkc1 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 143 */     if (hkc1 == null) {
/* 144 */       throw new AppException("璇ヤ汉鍛樼殑浣庝繚鍩虹淇℃伅涓嶅瓨鍦?");
/*     */     }
/*     */     
/* 147 */     dto.setHkc035(DateUtil.dateToString(hkc1.getHkc035(), "yyyy-MM-dd"));
/* 148 */     dto.setHkc036(hkc1.getHkc036());
/* 149 */     dto.setHkc001((String)hkc1.getHkc001());
/* 150 */     dto.setAae100(hkc1.getAae100());
/*     */     
/* 152 */     BeanUtil.propertyCopy(dto, hkc1);
/* 153 */     session.update(hkc1);
/*     */ 
/*     */     
/* 156 */     List<Hkc2> list_hkc2 = session.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 157 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 158 */       for (Hkc2 hkc2 : list_hkc2) {
/* 159 */         session.delete(hkc2);
/* 160 */         session.flush();
/*     */       } 
/*     */     }
/* 163 */     if (this.items != null) {
/* 164 */       for (int i = 0; i < this.items.size(); i++) {
/* 165 */         HKC2DTO hkc2dto = this.items.get(i);
/* 166 */         Hkc2 hkc2 = new Hkc2();
/* 167 */         Hkc2Id id = new Hkc2Id();
/* 168 */         id.setAac001(hkc2dto.getAac001());
/* 169 */         id.setHkc001(hkc1.getHkc001());
/* 170 */         BeanUtil.propertyCopy(hkc2dto, hkc2);
/* 171 */         hkc2.setId(id);
/* 172 */         hkc2.setHkc035(hkc1.getHkc035());
/* 173 */         hkc2.setHkc036(hkc1.getHkc036());
/*     */         
/* 175 */         session.save(hkc2);
/* 176 */         session.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 181 */     Hkc3 hkc3 = (Hkc3)session.createQuery("from Hkc3 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 182 */     BeanUtil.propertyCopy(dto, hkc3);
/* 183 */     session.update(hkc3);
/*     */ 
/*     */     
/* 186 */     Hkc5 hkc5 = (Hkc5)session.createQuery("from Hkc5 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 187 */     dto.setAaz002((String)hkc5.getAaz002());
/* 188 */     dto.setHkc051(hkc5.getHkc051());
/* 189 */     BeanUtil.propertyCopy(dto, hkc5);
/* 190 */     session.update(hkc5);
/*     */ 
/*     */     
/* 193 */     Hkc8 hkc8 = (Hkc8)session.createQuery("from Hkc8 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 194 */     BeanUtil.propertyCopy(dto, hkc8);
/* 195 */     session.update(hkc8);
/*     */ 
/*     */     
/* 198 */     Hkc6 hkc6 = (Hkc6)session.createQuery("from Hkc6 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 199 */     hkc6.setHkc052(dto.getHkc052_z());
/* 200 */     hkc6.setHkc078(dto.getHkc078_z());
/* 201 */     hkc6.setHkc079(dto.getHkc079_z());
/* 202 */     session.update(hkc6);
/*     */ 
/*     */     
/* 205 */     Hkc7 hkc7 = (Hkc7)session.createQuery("from Hkc7 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 206 */     hkc7.setHkc052(dto.getHkc052_q());
/* 207 */     hkc7.setHkc078(dto.getHkc078_q());
/* 208 */     hkc7.setHkc079(dto.getHkc079_q());
/* 209 */     session.update(hkc7);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 214 */     Ac60 ac60 = (Ac60)session.createQuery("from Ac60 where aac001=" + dto.getAac001() + " and eae003 in('80','81') and aae116='0'").uniqueResult();
/* 215 */     BeanUtil.propertyCopy(dto, ac60);
/* 216 */     ac60.setEae007(Long.valueOf(Long.parseLong(DateUtil.dateToString(dto.getHkc178(), "yyyyMM"))));
/* 217 */     ac60.setAaz001(Long.valueOf(0L));
/* 218 */     ac60.setAaz159(Long.valueOf(0L));
/* 219 */     ac60.setAae116("0");
/* 220 */     ac60.setAae145("11");
/* 221 */     session.update(ac60);
/*     */ 
/*     */     
/* 224 */     Ac61 ac61 = (Ac61)session.createQuery("from Ac61 where aac001=" + dto.getAac001() + " and aaa036 in('800001','810001')").uniqueResult();
/* 225 */     ac61.setAae019(dto.getHkc077());
/* 226 */     ac61.setAae041(ac60.getEae007());
/* 227 */     session.update(ac61);
/*     */     
/* 229 */     HK25DTO dto1 = new HK25DTO();
/* 230 */     dto1.setHkc001(hkc1.getHkc001());
/* 231 */     dto1.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/*     */ 
/*     */     
/* 234 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\inforegmodify\InfoRegModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
