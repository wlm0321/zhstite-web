/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.inforeg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk01;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk02;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk03;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk09;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.InfoRegFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class InfoRegBS {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public personInfoDTO checkPerson(String aac001) throws AppException {
/*  39 */     personInfoDTO dto = new personInfoDTO();
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1'").list();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  46 */     List<Hkc1> list_hkc1_2 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and hkc320='0'").list();
/*  47 */     if (list_hkc1_2 != null && list_hkc1_2.size() >= 1) {
/*  48 */       throw new AppException("璇ヤ汉鍛樺凡缁忓瓨鍦ㄤ綆淇濈敵璇蜂俊鎭紒");
/*     */     }
/*     */ 
/*     */     
/*  52 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 a where aac001=" + aac001 + " and aae100='1' and hkc142='0'" + 
/*  53 */         " and exists(from Hk25 where hkc313='1' and a.hkc001=hkc001 and hkc184='1' and hkc310='3')").uniqueResult();
/*  54 */     if (hk01 != null) {
/*  55 */       dto.setMessage("璇ヤ汉鍛樺瓨鍦ㄤ綆淇濇牳瀵逛俊鎭紝鏄惁鑾峰彇锛?);
/*     */     }
/*  57 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  58 */     if (ac01 == null) {
/*  59 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  61 */     BeanUtil.propertyCopy(ac01, dto);
/*  62 */     dto.setHkc078(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  63 */     dto.setHkc079(DateUtil.formatDate(HBUtil.getSysdate()));
/*  64 */     personInfoDTO MedicareType = getMedicareTypeFromKc51(Long.valueOf(Long.parseLong(aac001)));
/*  65 */     dto.setHkc033(MedicareType.getHkc033());
/*  66 */     dto.setHkc034(MedicareType.getHkc034());
/*  67 */     dto.setEac149(MedicareType.getEac149());
/*  68 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public personInfoDTO checkModifyPerson(String aac001) throws AppException {
/*  79 */     personInfoDTO dto = new personInfoDTO();
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1' and hkc009 in(1,2)").list();
/*  82 */     if (list_hkc1 != null && list_hkc1.size() > 1) {
/*  83 */       throw new AppException("璇ヤ汉鍛樺瓨鍦ㄥ鏉℃湁鏁堢殑浣庝繚鐢宠淇℃伅锛?);
/*     */     }
/*  85 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  86 */     if (ac01 == null) {
/*  87 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  89 */     BeanUtil.propertyCopy(ac01, dto);
/*  90 */     dto.setHkc078(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  91 */     dto.setHkc079(DateUtil.formatDate(HBUtil.getSysdate()));
/*  92 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public AlterInfoDTO takeInfo(String aac001) throws AppException {
/*  97 */     AlterInfoDTO dto = new AlterInfoDTO();
/*  98 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 100 */     Hk01 hk01 = (Hk01)sess.createQuery("from Hk01 a where aac001=" + aac001 + " and aae100='1' and hkc142='0'" + 
/* 101 */         " and exists(from Hk25 where hkc313='1' and a.hkc001=hkc001 and hkc184='1' and hkc310='3')").uniqueResult();
/* 102 */     if (hk01 == null) {
/* 103 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 105 */     BeanUtil.propertyCopy(hk01, dto);
/* 106 */     List<Hk02> list_hkc2 = sess.createQuery("from Hk02 where hkc001=" + hk01.getHkc001()).list();
/* 107 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 108 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 109 */       for (Hk02 hkc2 : list_hkc2) {
/* 110 */         HKC2DTO hkc2dto = new HKC2DTO();
/* 111 */         Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc2.getId().getAac001()).uniqueResult();
/* 112 */         if (ac01 == null) {
/* 113 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 115 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 116 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 117 */         hkc2dto.setAac003(ac01.getAac003());
/* 118 */         hkc2dto.setAae135(ac01.getAae135());
/* 119 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 121 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 122 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 123 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 126 */     dto.setHkc2Data(list);
/*     */     
/* 128 */     Hk03 hk03 = (Hk03)sess.createQuery("from Hk03 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 129 */     if (hk03 == null) {
/* 130 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 132 */     BeanUtil.propertyCopy(hk03, dto);
/*     */     
/* 134 */     Hk09 hk09 = (Hk09)sess.createQuery("from Hk09 where hkc001=" + hk01.getHkc001()).uniqueResult();
/* 135 */     BeanUtil.propertyCopy(hk09, dto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 142 */     return dto;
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
/* 154 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 157 */     dto.setHkc035(HBUtil.getSysdate());
/* 158 */     dto.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */     
/* 160 */     Hkc1 hkc1 = new Hkc1();
/* 161 */     BeanUtil.propertyCopy(dto, hkc1);
/* 162 */     Long hkc001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC001")));
/* 163 */     dto.setHkc001(hkc001);
/*     */     
/* 165 */     hkc1.setHkc001(hkc001);
/* 166 */     hkc1.setAae100("0");
/* 167 */     hkc1.setHkc320("0");
/* 168 */     sess.save(hkc1);
/*     */ 
/*     */     
/* 171 */     if (this.items != null) {
/* 172 */       for (int i = 0; i < this.items.size(); i++) {
/* 173 */         HKC2DTO hkc2dto = this.items.get(i);
/* 174 */         Hkc2 hkc2 = new Hkc2();
/* 175 */         Hkc2Id hkc2Id = new Hkc2Id();
/* 176 */         hkc2Id.setAac001(hkc2dto.getAac001());
/* 177 */         hkc2Id.setHkc001(hkc001);
/* 178 */         BeanUtil.propertyCopy(hkc2dto, hkc2);
/* 179 */         hkc2.setId(hkc2Id);
/* 180 */         hkc2.setHkc035(HBUtil.getSysdate());
/* 181 */         hkc2.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 182 */         hkc2.setHkc305("1");
/* 183 */         sess.save(hkc2);
/* 184 */         sess.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 189 */     Hkc3 hkc3 = new Hkc3();
/* 190 */     Hkc3Id id = new Hkc3Id();
/* 191 */     id.setAac001(dto.getAac001());
/* 192 */     id.setHkc001(hkc001);
/* 193 */     BeanUtil.propertyCopy(dto, hkc3);
/* 194 */     hkc3.setId(id);
/* 195 */     sess.save(hkc3);
/*     */     
/* 197 */     Long aaz002 = dto.getAaz002();
/* 198 */     Hkc4 hkc4 = new Hkc4();
/* 199 */     Hkc4Id id_4 = new Hkc4Id();
/* 200 */     id_4.setAac001(dto.getAac001());
/* 201 */     id_4.setHkc001(hkc001);
/* 202 */     hkc4.setAaz002(aaz002);
/*     */     
/* 204 */     hkc4.setHkc050("2");
/* 205 */     hkc4.setHkc051(dto.getHkc051());
/*     */ 
/*     */     
/* 208 */     hkc4.setId(id_4);
/* 209 */     sess.save(hkc4);
/*     */     
/* 211 */     Hkc5 hkc5 = new Hkc5();
/* 212 */     Hkc5Id id_5 = new Hkc5Id();
/* 213 */     id_5.setAac001(dto.getAac001());
/* 214 */     id_5.setHkc001(hkc001);
/* 215 */     BeanUtil.propertyCopy(dto, hkc5);
/* 216 */     hkc5.setAaz002(aaz002);
/* 217 */     hkc5.setId(id_5);
/*     */ 
/*     */     
/* 220 */     hkc5.setHkc053("1");
/*     */ 
/*     */     
/* 223 */     sess.save(hkc5);
/*     */ 
/*     */     
/* 226 */     Hkc8 hkc8 = new Hkc8();
/* 227 */     BeanUtil.propertyCopy(dto, hkc8);
/* 228 */     sess.save(hkc8);
/*     */     
/* 230 */     Long hkc311 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311")));
/* 231 */     HK25DTO dto1 = new HK25DTO();
/* 232 */     dto1.setHkc001(hkc001);
/* 233 */     dto1.setAac001(dto.getAac001());
/* 234 */     if (dto.getHkc051().equals("H00001")) {
/* 235 */       dto1.setHkc310("1");
/*     */     } else {
/* 237 */       dto1.setHkc310("2");
/*     */     } 
/* 239 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 240 */     dto1.setHkc037(dto.getHkc037());
/* 241 */     dto1.setHkc312("1");
/* 242 */     dto1.setHkc313("0");
/* 243 */     dto1.setHkc314("1");
/* 244 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 245 */     dto1.setHkc316("1");
/* 246 */     dto1.setHkc311(hkc311);
/*     */ 
/*     */ 
/*     */     
/* 250 */     (new CivilUtil()).saveHK25(dto1);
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
/*     */   public List<HKC2DTO> getItems() {
/* 312 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/* 316 */     this.items = items;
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
/*     */   public personInfoDTO getMedicareTypeFromKc51(Long aac001) {
/* 328 */     personInfoDTO dto = new personInfoDTO();
/* 329 */     String sql = "select b.aae140 ,b.eae020 ,b.aae013 ,a.eac149 from ac01 a ,kc51 b where a.aac001=b.aac001 and a.aac001='" + 
/* 330 */       aac001 + "' order by b.ekz004 desc";
/* 331 */     HBSession sess = HBUtil.getHBSession();
/* 332 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/* 333 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 334 */     String aae140 = null;
/* 335 */     String aea020 = null;
/* 336 */     String aae013 = null;
/* 337 */     String eac149 = null;
/* 338 */     if (ite.hasNext()) {
/* 339 */       Object[] obj = ite.next();
/* 340 */       if (obj[0] != null && !obj[0].equals("")) {
/* 341 */         aae140 = obj[0].toString();
/*     */       }
/* 343 */       if (obj[1] != null && !obj[1].equals("")) {
/* 344 */         aea020 = obj[1].toString();
/*     */       }
/* 346 */       if (obj[2] != null && !obj[2].equals("")) {
/* 347 */         aae013 = obj[2].toString();
/*     */       }
/* 349 */       if (obj[3] != null && !obj[3].equals("")) {
/* 350 */         eac149 = obj[3].toString();
/*     */       }
/*     */     } 
/* 353 */     if (aae140 != null) {
/* 354 */       if (aae013 != null && aae013.equals("") && aae013.equals("鍚堜綔鍖荤枟")) {
/* 355 */         dto.setHkc033("6");
/* 356 */       } else if (aae140 != null && aae140.equals("") && aae140.equals("22")) {
/* 357 */         dto.setHkc033("5");
/* 358 */       } else if (aae140 != null && aae140.equals("") && aae140.equals("23")) {
/* 359 */         dto.setHkc033("4");
/* 360 */       } else if (aae140 != null && aae140.equals("") && aae140.equals("29")) {
/* 361 */         dto.setHkc033("1");
/* 362 */       } else if (aea020 != null && aea020.equals("") && aea020.equals("20")) {
/* 363 */         dto.setHkc033("3");
/* 364 */       } else if (aea020 != null && aea020.equals("") && aea020.equals("24")) {
/* 365 */         dto.setHkc033("2");
/*     */       } else {
/* 367 */         dto.setHkc033("8");
/*     */       } 
/* 369 */       dto.setHkc034("1");
/* 370 */       dto.setEac149(eac149);
/*     */     } 
/* 372 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\inforeg\InfoRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
