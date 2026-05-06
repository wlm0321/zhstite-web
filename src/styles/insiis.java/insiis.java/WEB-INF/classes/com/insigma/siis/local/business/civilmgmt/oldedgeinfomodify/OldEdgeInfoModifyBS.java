/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.oldedgeinfomodify;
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
/*     */ import com.insigma.siis.local.module.civilmgmt.oldedgeinfomodify.OldEdgeInfoModifyFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ public class OldEdgeInfoModifyBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/*  39 */     return this.items;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/*  44 */     this.items = items;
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
/*  56 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  57 */     String message = "";
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  60 */     Hkc1 hkc1 = (Hkc1)sess.createQuery("from Hkc1 where aac001=" + aac001 + " and hkc009 in('3','4') and aae100='1'").uniqueResult();
/*  61 */     if (hkc1 == null) {
/*  62 */       message = "璇ヤ汉鍛樹笉鏄綆淇濊竟缂樻埛浜哄憳锛?;
/*     */     } else {
/*  64 */       BeanUtil.propertyCopy(hkc1, dto);
/*     */ 
/*     */       
/*  67 */       List<Hkc2> list_hkc2 = sess.createQuery("from Hkc2 where hkc001=" + hkc1.getHkc001()).list();
/*  68 */       List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/*  69 */       if (list_hkc2 != null && list_hkc2.size() > 0) {
/*  70 */         for (Hkc2 hkc2 : list_hkc2) {
/*  71 */           HKC2DTO hkc2dto = new HKC2DTO();
/*  72 */           Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/*  73 */           if (ac01 == null) {
/*  74 */             throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */           }
/*  76 */           BeanUtil.propertyCopy(hkc2, hkc2dto);
/*  77 */           BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/*  78 */           hkc2dto.setAac003(ac01.getAac003());
/*  79 */           hkc2dto.setAae135(ac01.getAae135());
/*  80 */           hkc2dto.setAac004(ac01.getAac004());
/*     */           
/*  82 */           hkc2dto.setAac006((String)ac01.getAac006());
/*  83 */           hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/*     */           
/*  85 */           list.add(hkc2dto);
/*     */         } 
/*     */       }
/*  88 */       dto.setHkc2Data(list);
/*     */ 
/*     */       
/*  91 */       Hkc3 hkc3 = (Hkc3)sess.createQuery("from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  92 */       if (hkc3 != null) {
/*  93 */         BeanUtil.propertyCopy(hkc3, dto);
/*     */       }
/*     */ 
/*     */       
/*  97 */       Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/*  98 */       if (hkc8 != null) {
/*  99 */         BeanUtil.propertyCopy(hkc8, dto);
/*     */       }
/*     */ 
/*     */       
/* 103 */       Hkc5 hkc5 = (Hkc5)sess.createQuery("from Hkc5 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 104 */       if (hkc5 == null) {
/* 105 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 107 */       BeanUtil.propertyCopy(hkc5, dto);
/*     */ 
/*     */       
/* 110 */       Hkc6 hkc6 = (Hkc6)sess.createQuery("from Hkc6 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 111 */       if (hkc6 == null) {
/* 112 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 114 */       dto.setHkc052_z(hkc6.getHkc052());
/* 115 */       dto.setHkc078_z(hkc6.getHkc078());
/* 116 */       dto.setHkc079_z(hkc6.getHkc079());
/*     */ 
/*     */       
/* 119 */       Hkc7 hkc7 = (Hkc7)sess.createQuery("from Hkc7 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 120 */       if (hkc7 == null) {
/* 121 */         throw new AppException("鏉戝鏍告剰瑙佷笉瀛樺湪!");
/*     */       }
/* 123 */       dto.setHkc052_q(hkc7.getHkc052());
/* 124 */       dto.setHkc078_q(hkc7.getHkc078());
/* 125 */       dto.setHkc079_q(hkc7.getHkc079());
/*     */     } 
/*     */     
/* 128 */     (new CivilUtil()).checkUserArea((String)aac001);
/*     */     
/* 130 */     dto.setMessage(message);
/* 131 */     return dto;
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
/*     */   public void save(OldEdgeInfoModifyFormDTO dto) throws AppException {
/* 144 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 147 */     Hkc1 hkc1 = (Hkc1)session.createQuery("from Hkc1 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 148 */     if (hkc1 == null) {
/* 149 */       throw new AppException("璇ヤ汉鍛樼殑浣庝繚鍩虹淇℃伅涓嶅瓨鍦?");
/*     */     }
/*     */     
/* 152 */     dto.setHkc035(DateUtil.dateToString(hkc1.getHkc035(), "yyyy-MM-dd"));
/* 153 */     dto.setHkc036(hkc1.getHkc036());
/* 154 */     dto.setHkc001((String)hkc1.getHkc001());
/* 155 */     dto.setAae100(hkc1.getAae100());
/*     */     
/* 157 */     BeanUtil.propertyCopy(dto, hkc1);
/* 158 */     session.update(hkc1);
/*     */ 
/*     */     
/* 161 */     List<Hkc2> list_hkc2 = session.createQuery("from Hkc2 where hkc001=" + dto.getHkc001()).list();
/* 162 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 163 */       for (Hkc2 hkc2 : list_hkc2) {
/* 164 */         session.delete(hkc2);
/* 165 */         session.flush();
/*     */       } 
/*     */     }
/* 168 */     if (this.items != null) {
/* 169 */       for (int i = 0; i < this.items.size(); i++) {
/* 170 */         HKC2DTO hkc2dto = this.items.get(i);
/* 171 */         Hkc2 hkc2 = new Hkc2();
/* 172 */         Hkc2Id id = new Hkc2Id();
/* 173 */         id.setAac001(hkc2dto.getAac001());
/* 174 */         id.setHkc001(hkc1.getHkc001());
/* 175 */         BeanUtil.propertyCopy(hkc2dto, hkc2);
/* 176 */         hkc2.setId(id);
/* 177 */         hkc2.setHkc035(hkc1.getHkc035());
/* 178 */         hkc2.setHkc036(hkc1.getHkc036());
/*     */         
/* 180 */         session.save(hkc2);
/* 181 */         session.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 186 */     Hkc3 hkc3 = (Hkc3)session.createQuery("from Hkc3 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 187 */     BeanUtil.propertyCopy(dto, hkc3);
/* 188 */     session.update(hkc3);
/*     */ 
/*     */     
/* 191 */     Hkc5 hkc5 = (Hkc5)session.createQuery("from Hkc5 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 192 */     dto.setAaz002((String)hkc5.getAaz002());
/* 193 */     dto.setHkc051(hkc5.getHkc051());
/* 194 */     BeanUtil.propertyCopy(dto, hkc5);
/* 195 */     session.update(hkc5);
/*     */ 
/*     */     
/* 198 */     Hkc8 hkc8 = (Hkc8)session.createQuery("from Hkc8 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 199 */     BeanUtil.propertyCopy(dto, hkc8);
/* 200 */     session.update(hkc8);
/*     */ 
/*     */     
/* 203 */     Hkc6 hkc6 = (Hkc6)session.createQuery("from Hkc6 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 204 */     hkc6.setHkc052(dto.getHkc052_z());
/* 205 */     hkc6.setHkc078(dto.getHkc078_z());
/* 206 */     hkc6.setHkc079(dto.getHkc079_z());
/* 207 */     session.update(hkc6);
/*     */ 
/*     */     
/* 210 */     Hkc7 hkc7 = (Hkc7)session.createQuery("from Hkc7 where hkc001=" + dto.getHkc001()).uniqueResult();
/* 211 */     hkc7.setHkc052(dto.getHkc052_q());
/* 212 */     hkc7.setHkc078(dto.getHkc078_q());
/* 213 */     hkc7.setHkc079(dto.getHkc079_q());
/* 214 */     session.update(hkc7);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 219 */     Ac60 ac60 = (Ac60)session.createQuery("from Ac60 where aac001=" + dto.getAac001() + " and eae003 in('80','81') and aae116='0'").uniqueResult();
/* 220 */     BeanUtil.propertyCopy(dto, ac60);
/* 221 */     ac60.setEae007(Long.valueOf(Long.parseLong(DateUtil.dateToString(dto.getHkc178(), "yyyyMM"))));
/* 222 */     ac60.setAaz001(Long.valueOf(0L));
/* 223 */     ac60.setAaz159(Long.valueOf(0L));
/* 224 */     ac60.setAae116("0");
/* 225 */     ac60.setAae145("11");
/* 226 */     session.update(ac60);
/*     */ 
/*     */     
/* 229 */     Ac61 ac61 = (Ac61)session.createQuery("from Ac61 where aac001=" + dto.getAac001() + " and aaa036 in('800001','810001')").uniqueResult();
/* 230 */     ac61.setAae019(dto.getHkc077());
/* 231 */     ac61.setAae041(ac60.getEae007());
/* 232 */     session.update(ac61);
/*     */     
/* 234 */     HK25DTO dto1 = new HK25DTO();
/* 235 */     dto1.setHkc001(hkc1.getHkc001());
/* 236 */     dto1.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/*     */ 
/*     */     
/* 239 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\oldedgeinfomodify\OldEdgeInfoModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
