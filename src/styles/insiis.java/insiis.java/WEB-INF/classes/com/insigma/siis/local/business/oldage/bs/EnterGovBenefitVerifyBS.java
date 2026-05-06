/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmSyzrDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic11;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EnterGovBenefitVerifyBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private RelationDTO relationDTO;
/*     */   
/*     */   public RetireAdminAuditDTO canEnjoyVerifyBenefit(Long aac001) throws AppException {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  48 */     List<Ic11> ic11List = sess.createQuery("from Ic11 a where a.aac001=:aac001 order by a.aaz308 desc").setLong("aac001", aac001.longValue()).list();
/*  49 */     if (ic11List.size() > 0) {
/*  50 */       if (((Ic11)ic11List.get(0)).getAae100().equals("1")) {
/*  51 */         throw new AppException("璇ヤ汉鍛樺緟閬囧凡缁忓鏍革紒");
/*     */       }
/*     */     } else {
/*  54 */       throw new AppException("璇ヤ汉鍛樺緟閬囪繕鏈牳瀹?璇峰厛鏍稿畾寰呴亣锛?);
/*     */     } 
/*     */     
/*  57 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/*  58 */     dto.setAac001(aac001);
/*  59 */     dto.setAae140(((Ic11)ic11List.get(0)).getAae140());
/*  60 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public AcceptConfirmSyzrDTO loadIC11(Long aac001, String aae140) throws AppException {
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     List<Ic11> ic11List = sess.createQuery("from Ic11 a where a.aac001=:aac001 order by a.aaz308 desc").setLong("aac001", aac001.longValue()).list();
/*  67 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, ((Ic11)ic11List.get(0)).getAaz308());
/*  68 */     AcceptConfirmSyzrDTO dto = new AcceptConfirmSyzrDTO();
/*  69 */     BeanUtil.propertyCopy(ic11List.get(0), dto);
/*  70 */     BeanUtil.propertyCopy(ac72, dto);
/*     */     
/*  72 */     String aae140_old = null;
/*  73 */     List<Ac60> ac60List = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','11')").setLong("aac001", aac001.longValue()).list();
/*  74 */     if (!ac60List.isEmpty()) {
/*  75 */       aae140_old = ((Ac60)ac60List.get(0)).getId().getEae003();
/*  76 */       dto.setAae140s(aae140_old);
/*  77 */       if (((Ic11)ic11List.get(0)).getAic161().equals("26") && aae140_old.equals("10")) {
/*  78 */         if (!aae140_old.equals(aae140)) {
/*  79 */           dto.setFlagSame("0");
/*     */         } else {
/*  81 */           dto.setFlagSame("1");
/*     */         }
/*     */       
/*  84 */       } else if (aae140_old.equals(aae140)) {
/*  85 */         dto.setFlagSame("0");
/*     */       } else {
/*  87 */         dto.setFlagSame("1");
/*     */       } 
/*     */     } else {
/*     */       
/*  91 */       aae140_old = ((Ic11)ic11List.get(0)).getAae140();
/*  92 */       dto.setAae140s(((Ic11)ic11List.get(0)).getAae140());
/*  93 */       dto.setFlagSame("1");
/*     */     } 
/*     */     
/*  96 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308 and aaa036 like '" + aae140 + "%'");
/*  97 */     query.setLong("aaz308", ((Ic11)ic11List.get(0)).getAaz308().longValue());
/*  98 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/*  99 */     List<BenefitConfirmItemDTO> ac73Item = new ArrayList<BenefitConfirmItemDTO>();
/* 100 */     while (ac73Lst.hasNext()) {
/* 101 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 102 */       Ac73 ac73 = ac73Lst.next();
/* 103 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 104 */       if (aae140_old != null && !aae140_old.equals(aae140)) {
/* 105 */         if (ac73.getId().getAaa036().equals("111012")) {
/* 106 */           benefitConfirmItemDTO.setAaa036("101020");
/*     */         }
/* 108 */         if (ac73.getId().getAaa036().equals("111014")) {
/* 109 */           benefitConfirmItemDTO.setAaa036("101014");
/*     */         }
/* 111 */         if (ac73.getId().getAaa036().equals("119064")) {
/* 112 */           benefitConfirmItemDTO.setAaa036("105041");
/*     */         }
/* 114 */         if (ac73.getId().getAaa036().equals("119065")) {
/* 115 */           benefitConfirmItemDTO.setAaa036("105042");
/*     */         }
/* 117 */         if (ac73.getId().getAaa036().equals("111015")) {
/* 118 */           benefitConfirmItemDTO.setAaa036("101040");
/*     */         }
/* 120 */         if (ac73.getId().getAaa036().equals("101010")) {
/* 121 */           benefitConfirmItemDTO.setAaa036("111011");
/*     */         }
/* 123 */         if (ac73.getId().getAaa036().equals("101020")) {
/* 124 */           benefitConfirmItemDTO.setAaa036("111012");
/*     */         }
/* 126 */         if (ac73.getId().getAaa036().equals("101030")) {
/* 127 */           benefitConfirmItemDTO.setAaa036("111013");
/*     */         }
/* 129 */         if (ac73.getId().getAaa036().equals("101040")) {
/* 130 */           benefitConfirmItemDTO.setAaa036("111015");
/*     */         }
/* 132 */         if (ac73.getId().getAaa036().equals("101050")) {
/* 133 */           benefitConfirmItemDTO.setAaa036("111016");
/*     */         }
/* 135 */         if (ac73.getId().getAaa036().equals("102001")) {
/* 136 */           benefitConfirmItemDTO.setAaa036("111017");
/*     */         }
/* 138 */         if (ac73.getId().getAaa036().equals("101065")) {
/* 139 */           benefitConfirmItemDTO.setAaa036("111018");
/*     */         }
/* 141 */         if (ac73.getId().getAaa036().equals("101064")) {
/* 142 */           benefitConfirmItemDTO.setAaa036("111020");
/*     */         }
/* 144 */         if (ac73.getId().getAaa036().equals("105041")) {
/* 145 */           benefitConfirmItemDTO.setAaa036("119064");
/*     */         }
/* 147 */         if (ac73.getId().getAaa036().equals("105042")) {
/* 148 */           benefitConfirmItemDTO.setAaa036("119065");
/*     */         }
/*     */         
/* 151 */         if (ac73.getId().getAaa036().equals("109811")) {
/* 152 */           benefitConfirmItemDTO.setAaa036("119811");
/*     */         }
/* 154 */         if (ac73.getId().getAaa036().equals("101060")) {
/* 155 */           benefitConfirmItemDTO.setAaa036("111062");
/*     */         }
/* 157 */         if (ac73.getId().getAaa036().equals("111062")) {
/* 158 */           benefitConfirmItemDTO.setAaa036("101060");
/*     */         }
/* 160 */         Aa17 aa171 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/*     */         
/* 162 */         ac73Item.add(benefitConfirmItemDTO);
/*     */         
/*     */         continue;
/*     */       } 
/* 166 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 167 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 168 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/*     */       
/* 170 */       ac73Item.add(benefitConfirmItemDTO);
/*     */     } 
/*     */ 
/*     */     
/* 174 */     dto.setAc73Item(ac73Item);
/* 175 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateIc11(Long aac001) throws AppException {
/* 181 */     HBSession sess = HBUtil.getHBSession();
/* 182 */     Query ic11Query = sess.createQuery("from Ic11 t where t.aac001=:aac001 and t.aae100='0'");
/* 183 */     ic11Query.setLong("aac001", aac001.longValue());
/* 184 */     List<Ic11> ic11Lst = ic11Query.list();
/* 185 */     for (int i = 0; i < ic11Lst.size(); i++) {
/* 186 */       ((Ic11)ic11Lst.get(i)).setAae100("1");
/* 187 */       sess.update(ic11Lst.get(i));
/*     */     } 
/* 189 */     sess.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 194 */     HBSession sess = HBUtil.getHBSession();
/* 195 */     Long aac001 = this.ic09DTO.getAac001();
/* 196 */     Query ic11Query = sess.createQuery("from Ic11 t where t.aac001=:aac001 and t.aae100='0'");
/* 197 */     ic11Query.setLong("aac001", aac001.longValue());
/* 198 */     List<Ic11> ic11Lst = ic11Query.list();
/* 199 */     for (int i = 0; i < ic11Lst.size(); i++) {
/* 200 */       ((Ic11)ic11Lst.get(i)).setAae100("1");
/* 201 */       sess.update(ic11Lst.get(i));
/*     */     } 
/* 203 */     sess.flush();
/*     */ 
/*     */ 
/*     */     
/* 207 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11')");
/* 208 */     ic10Query.setLong("aac001", aac001.longValue());
/*     */     
/* 210 */     List<Ic10> ic10Lst = ic10Query.list();
/* 211 */     if (ic10Lst.isEmpty()) {
/* 212 */       Ic10 ic10 = new Ic10();
/* 213 */       Ic10Id ic10Id = new Ic10Id();
/* 214 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 215 */       ic10Id.setAac001(this.ic09DTO.getAac001());
/* 216 */       ic10Id.setAae140(this.ic09DTO.getAae140());
/* 217 */       ic10.setId(ic10Id);
/* 218 */       ic10.setEkc008(Double.valueOf(0.0D));
/* 219 */       sess.save(ic10);
/*     */     } else {
/* 221 */       Ic10 ic10 = ic10Lst.get(0);
/* 222 */       Long ekc002 = ic10.getEkc002();
/* 223 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 224 */       ic10.setEkc002(ekc002);
/* 225 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 229 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11')");
/* 230 */     ac60Query.setLong("aac001", aac001.longValue());
/*     */     
/* 232 */     List<Ac60> ac60Lst = ac60Query.list();
/* 233 */     if (ac60Lst.isEmpty()) {
/* 234 */       Ac60 ac60 = new Ac60();
/* 235 */       Ac60Id ac60Id = new Ac60Id();
/* 236 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 237 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 238 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 239 */       ac60.setId(ac60Id);
/* 240 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 242 */       ac60.setAae116("0");
/* 243 */       sess.save(ac60);
/*     */     } else {
/* 245 */       Ac60 ac60 = ac60Lst.get(0);
/* 246 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 247 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 249 */       ac60.setAae116("0");
/* 250 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 255 */     String hql_ac61 = "from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('10','11')) and a.aaa036 in ('111012','111014','119064','119065','111015','101010','101020','101030','101040','101050','105041','105042','101060','101014','105045','111012','111013','119065','119064','111011','111016','111015','111505') ";
/*     */ 
/*     */     
/* 258 */     if (this.ic09DTO.getAic161().equals("26")) {
/* 259 */       hql_ac61 = "from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('10','11')) and a.aaa036 in ('111012','111014','119064','119065','111015','101010','101020','101030','101040','101050','105041','105042','101339','101060','101014','105045','111012','111013','119065','119064','111011','111016','111015','111505') ";
/*     */     }
/*     */ 
/*     */     
/* 263 */     List<Ac61> ac61List = sess.createQuery(hql_ac61)
/* 264 */       .setLong("aac001", aac001.longValue()).list(); int j;
/* 265 */     for (j = 0; j < ac61List.size(); j++) {
/* 266 */       sess.delete(ac61List.get(j));
/*     */     }
/* 268 */     sess.flush();
/* 269 */     for (j = 0; j < this.ac73ItemLst.size(); j++) {
/* 270 */       BenefitConfirmItemDTO benefitConfirmItemDTO = this.ac73ItemLst.get(j);
/* 271 */       Ac61 ac61 = new Ac61();
/* 272 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 273 */       ac61.setAaz179(aaz179);
/* 274 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 275 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 276 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 277 */       ac61.setAae041(this.ic09DTO.getEae007());
/* 278 */       sess.save(ac61);
/*     */     } 
/* 280 */     BankAccountInfoBS.setTreatmentIsRetire(this.ic09DTO.getAaz159(), this.ic09DTO.getAaz308());
/*     */     
/* 282 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 287 */     HBSession sess = HBUtil.getHBSession();
/* 288 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 289 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 290 */     this.ic09DTO = new AcceptConfirmDTO();
/* 291 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/* 292 */     BeanUtil.propertyCopy(ac72, this.ic09DTO);
/* 293 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 294 */     query.setLong("aaz308", aaz308.longValue());
/* 295 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 296 */     this.ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 297 */     while (ac73Lst.hasNext()) {
/* 298 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 299 */       Ac73 ac73 = ac73Lst.next();
/* 300 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 301 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 302 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 303 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/* 304 */       if (aa17.getEae004().equals("0")) {
/* 305 */         this.ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 311 */     Ic09 ic09 = new Ic09();
/* 312 */     BeanUtil.propertyCopy(this.ic09DTO, ic09);
/* 313 */     HBSession sess = HBUtil.getHBSession();
/* 314 */     ic09.setAkc021("1");
/* 315 */     sess.save(ic09);
/* 316 */     Ac72 ac72 = new Ac72();
/* 317 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 318 */     sess.save(ac72);
/* 319 */     Long aaz308 = this.ic09DTO.getAaz308();
/* 320 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/* 321 */       Ac73 ac73 = new Ac73();
/* 322 */       Ac73Id ac73Id = new Ac73Id();
/* 323 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 324 */       ac73Id.setAaz308(aaz308);
/* 325 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 326 */       ac73.setId(ac73Id);
/* 327 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 330 */     return null;
/*     */   }
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/* 334 */     return this.ic09DTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/* 339 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/* 344 */     return this.ac73ItemLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/* 349 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/* 354 */     return this.relationDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/* 359 */     this.relationDTO = relationDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterGovBenefitVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
