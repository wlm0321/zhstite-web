/*     */ package WEB.com.insigma.siis.local.business.civilmgmt.oldinforeg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc4Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc5Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc6;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc6Id;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc7;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.personInfoDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmgmt.oldinforeg.OldInfoRegFormDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldInfoRegBS
/*     */ {
/*     */   private List<HKC2DTO> items;
/*     */   
/*     */   public List<HKC2DTO> getItems() {
/*  46 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<HKC2DTO> items) {
/*  50 */     this.items = items;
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
/*     */   public personInfoDTO checkPerson(String aac001) throws AppException {
/*  62 */     personInfoDTO dto = new personInfoDTO();
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  66 */     List<Hkc1> list_hkc1 = sess.createQuery("from Hkc1 where aac001=" + aac001 + " and aae100='1' and hkc009 in(1,2,3,4)").list();
/*  67 */     if (list_hkc1 != null && list_hkc1.size() >= 1) {
/*  68 */       throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗕綆淇濅俊鎭櫥璁帮紒");
/*     */     }
/*     */ 
/*     */     
/*  72 */     Ac01 ac01 = (Ac01)sess.createQuery("from Ac01 where aac001=" + aac001).uniqueResult();
/*  73 */     if (ac01 == null) {
/*  74 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/*  76 */     BeanUtil.propertyCopy(ac01, dto);
/*     */ 
/*     */     
/*  79 */     dto.setHkc078(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/*  80 */     dto.setHkc079(DateUtil.formatDate(HBUtil.getSysdate()));
/*     */     
/*  82 */     CivilUtil cu = new CivilUtil();
/*  83 */     personInfoDTO dto2 = cu.takeUserInfo();
/*  84 */     if (dto2 != null) {
/*  85 */       if (dto.getAab301() == null || dto.getAab301().equals("")) {
/*  86 */         dto.setAab301(dto2.getAab301());
/*     */       }
/*  88 */       if (dto.getEab009() == null || dto.getEab009().equals("")) {
/*  89 */         dto.setEab009(dto2.getEab009());
/*     */       }
/*  91 */       if (dto.getEab030() == null || dto.getEab030().equals("")) {
/*  92 */         dto.setEab030(dto2.getEab030());
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  97 */     cu.checkUserArea(aac001);
/*     */ 
/*     */ 
/*     */ 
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
/*     */   public personInfoDTO changeHkc009(String hkc009) throws AppException {
/* 113 */     personInfoDTO dto = new personInfoDTO();
/* 114 */     CivilUtil cu = new CivilUtil();
/* 115 */     boolean flag = false;
/* 116 */     if (hkc009 != null && hkc009.equals("3")) {
/* 117 */       flag = true;
/* 118 */       hkc009 = "1";
/*     */     } 
/* 120 */     if (hkc009 != null && hkc009.equals("4")) {
/* 121 */       flag = true;
/* 122 */       hkc009 = "2";
/*     */     } 
/* 124 */     if (hkc009 != null && hkc009.equals("5")) {
/* 125 */       flag = true;
/* 126 */       hkc009 = "1";
/*     */     } 
/* 128 */     if (hkc009 != null && hkc009.equals("6")) {
/* 129 */       flag = true;
/* 130 */       hkc009 = "2";
/*     */     } 
/* 132 */     if (flag) {
/* 133 */       dto.setHkc098(Double.valueOf(Arith.mul(cu.takeHkc098(hkc009).doubleValue(), 1.0D)));
/* 134 */       dto.setHkc182(Double.valueOf(Arith.mul(cu.takeHkc098("2").doubleValue(), 1.0D)));
/* 135 */       dto.setHkc183(Double.valueOf(Arith.mul(cu.takeHkc098("1").doubleValue(), 1.0D)));
/*     */     } else {
/* 137 */       dto.setHkc098(cu.takeHkc098(hkc009));
/* 138 */       dto.setHkc182(cu.takeHkc098("2"));
/* 139 */       dto.setHkc183(cu.takeHkc098("1"));
/*     */     } 
/* 141 */     return dto;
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
/*     */   public void save(OldInfoRegFormDTO dto) throws AppException {
/* 154 */     HBSession session = HBUtil.getHBSession();
/* 155 */     Long hkc001 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC001")));
/* 156 */     dto.setHkc035(DateUtil.dateToString((new SysCal()).getSysdate(), "yyyy-MM-dd"));
/* 157 */     dto.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 158 */     dto.setAae100("1");
/* 159 */     dto.setHkc001((String)hkc001);
/* 160 */     if (dto.getHkc009().equals("3") || dto.getHkc009().equals("4")) {
/* 161 */       dto.setHkc051("H00006");
/*     */     } else {
/* 163 */       dto.setHkc051("H00001");
/*     */     } 
/*     */ 
/*     */     
/* 167 */     Hkc1 hkc1 = new Hkc1();
/* 168 */     BeanUtil.propertyCopy(dto, hkc1);
/* 169 */     hkc1.setHkc001(hkc001);
/* 170 */     session.save(hkc1);
/*     */ 
/*     */     
/* 173 */     if (this.items != null && this.items.size() > 0) {
/* 174 */       for (int i = 0; i < this.items.size(); i++) {
/* 175 */         HKC2DTO hkc2dto = this.items.get(i);
/* 176 */         Hkc2 hkc2 = new Hkc2();
/* 177 */         Hkc2Id hkc2Id = new Hkc2Id();
/* 178 */         hkc2Id.setAac001(hkc2dto.getAac001());
/* 179 */         hkc2Id.setHkc001(hkc001);
/* 180 */         BeanUtil.propertyCopy(hkc2dto, hkc2);
/* 181 */         hkc2.setId(hkc2Id);
/* 182 */         hkc2.setHkc035(HBUtil.getSysdate());
/* 183 */         hkc2.setHkc036(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */         
/* 185 */         session.save(hkc2);
/* 186 */         session.flush();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 191 */     Hkc3 hkc3 = new Hkc3();
/* 192 */     Hkc3Id id = new Hkc3Id();
/* 193 */     id.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/* 194 */     id.setHkc001(hkc001);
/* 195 */     BeanUtil.propertyCopy(dto, hkc3);
/* 196 */     hkc3.setId(id);
/* 197 */     session.save(hkc3);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 202 */     Long aaz002 = Long.valueOf(Long.parseLong(dto.getAaz002()));
/* 203 */     Hkc4 hkc4 = new Hkc4();
/* 204 */     Hkc4Id id_4 = new Hkc4Id();
/* 205 */     id_4.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/* 206 */     id_4.setHkc001(hkc001);
/* 207 */     hkc4.setAaz002(aaz002);
/*     */     
/* 209 */     hkc4.setHkc050("6");
/* 210 */     hkc4.setHkc051(dto.getHkc051());
/*     */     
/* 212 */     hkc4.setId(id_4);
/* 213 */     session.save(hkc4);
/*     */ 
/*     */     
/* 216 */     Hkc5 hkc5 = new Hkc5();
/* 217 */     Hkc5Id id_5 = new Hkc5Id();
/* 218 */     id_5.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/* 219 */     id_5.setHkc001(hkc001);
/* 220 */     BeanUtil.propertyCopy(dto, hkc5);
/* 221 */     hkc5.setAaz002(aaz002);
/* 222 */     hkc5.setId(id_5);
/*     */     
/* 224 */     hkc5.setHkc051(dto.getHkc051());
/* 225 */     hkc5.setHkc053("1");
/* 226 */     session.save(hkc5);
/*     */ 
/*     */     
/* 229 */     Hkc8 hkc8 = new Hkc8();
/* 230 */     BeanUtil.propertyCopy(dto, hkc8);
/* 231 */     session.save(hkc8);
/*     */ 
/*     */     
/* 234 */     Hkc6 hkc6 = new Hkc6();
/* 235 */     Hkc6Id id_hkc6 = new Hkc6Id();
/* 236 */     id_hkc6.setHkc001(Long.valueOf(Long.parseLong(dto.getHkc001())));
/* 237 */     id_hkc6.setHkc051(dto.getHkc051());
/* 238 */     BeanUtil.propertyCopy(dto, hkc6);
/* 239 */     hkc6.setId(id_hkc6);
/* 240 */     hkc6.setHkc052(dto.getHkc052_z());
/* 241 */     hkc6.setHkc078(dto.getHkc078_z());
/* 242 */     hkc6.setHkc079(dto.getHkc079_z());
/* 243 */     session.save(hkc6);
/*     */ 
/*     */     
/* 246 */     Hkc7 hkc7 = new Hkc7();
/* 247 */     BeanUtil.propertyCopy(dto, hkc7);
/* 248 */     hkc7.setHkc051(dto.getHkc051());
/* 249 */     hkc7.setHkc052(dto.getHkc052_q());
/* 250 */     hkc7.setHkc078(dto.getHkc078_q());
/* 251 */     hkc7.setHkc079(dto.getHkc079_q());
/* 252 */     session.save(hkc7);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 257 */     Ac60 ac60 = new Ac60();
/* 258 */     Ac60Id id_ac60 = new Ac60Id();
/* 259 */     id_ac60.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/* 260 */     if (dto.getHkc009().equals("3") || dto.getHkc009().equals("4")) {
/* 261 */       id_ac60.setEae003("81");
/*     */     } else {
/* 263 */       id_ac60.setEae003("80");
/*     */     } 
/* 265 */     BeanUtil.propertyCopy(dto, ac60);
/* 266 */     ac60.setId(id_ac60);
/* 267 */     ac60.setEae007(Long.valueOf(Long.parseLong(DateUtil.dateToString(dto.getHkc178(), "yyyyMM"))));
/* 268 */     ac60.setAaz001(Long.valueOf(0L));
/* 269 */     ac60.setAaz159(Long.valueOf(0L));
/* 270 */     ac60.setAae116("0");
/* 271 */     ac60.setAae145("11");
/* 272 */     session.save(ac60);
/*     */ 
/*     */     
/* 275 */     Ac61 ac61 = new Ac61();
/* 276 */     ac61.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/* 277 */     if (dto.getHkc009().equals("3") || dto.getHkc009().equals("4")) {
/* 278 */       ac61.setAaa036("810001");
/*     */     } else {
/* 280 */       ac61.setAaa036("800001");
/*     */     } 
/* 282 */     ac61.setAae019(dto.getHkc077());
/* 283 */     ac61.setAae041(ac60.getEae007());
/* 284 */     ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 285 */     session.save(ac61);
/*     */     
/* 287 */     HK25DTO dto1 = new HK25DTO();
/* 288 */     dto1.setHkc001(hkc001);
/* 289 */     dto1.setAac001(Long.valueOf(Long.parseLong(dto.getAac001())));
/*     */ 
/*     */     
/* 292 */     (new CivilUtil()).saveHK25(dto1);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmgmt\oldinforeg\OldInfoRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
