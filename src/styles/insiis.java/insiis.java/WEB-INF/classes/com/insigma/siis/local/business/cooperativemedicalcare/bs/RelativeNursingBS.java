/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac82;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac83;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd1;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Acd2;
/*     */ import com.insigma.siis.local.business.common.search.JoinCorpDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac75;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursing.RelativeNursingDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RelativeNursingBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private Ac72 ac72;
/*     */   private Ac75 ac75;
/*     */   private Acd1 acd1;
/*     */   private Acd2 acd2;
/*     */   RelationDTO relationDTO;
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  52 */     return this.ac73ItemLst;
/*     */   }
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  55 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */   public RelationDTO getRelationDTO() {
/*  58 */     return this.relationDTO;
/*     */   }
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/*  61 */     this.relationDTO = relationDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkSame(Long aac001) throws AppException {
/*  70 */     HBSession sess = HBUtil.getHBSession();
/*  71 */     List<Ac75> li_ac75 = sess.createQuery("from Ac75 where aae016 in('0','1') and aae100='1' and aac001=" + aac001).list();
/*  72 */     if (li_ac75.size() > 0) throw new AppException("璇ヤ汉鍛樺凡鍋氳繃杩戜翰灞炴姢鐞嗘敮浠樺緟閬囨牳瀹氭垨鏈夋湭瀹℃牳璁板綍"); 
/*  73 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public RelativeNursingDTO getPersonById(Long aac001) throws AppException {
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*  79 */     List<Ac02> list = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aac008='1' and a.aae140 in ('25','20') order by a.aae140")
/*  80 */       .setLong("aac001", aac001.longValue()).list();
/*  81 */     RelativeNursingDTO dto = new RelativeNursingDTO();
/*  82 */     dto.setList(list);
/*  83 */     List<JoinCorpDTO> corps = new ArrayList<JoinCorpDTO>();
/*  84 */     SQLQuery query = sess.createSQLQuery("select distinct a.aab301,b.eab030,b.eab009 from Ae10 a,Ab01 b,(select * from ac20 union all select * from ac25) c where c.aaz001 = b.aaz001 and b.aaz001 = a.aaz001 and c.aac031 in ('1','2') and c.aac001=:aac001");
/*  85 */     query.setLong("aac001", aac001.longValue());
/*  86 */     Iterator<?> iterator = query.list().iterator();
/*  87 */     while (iterator.hasNext()) {
/*  88 */       Object[] obj = (Object[])iterator.next();
/*  89 */       JoinCorpDTO corp = new JoinCorpDTO();
/*  90 */       if (obj[0] != null)
/*  91 */         corp.setAaz001(Long.valueOf(obj[0].toString())); 
/*  92 */       if (obj[1] != null)
/*  93 */         corp.setAab004(obj[1].toString()); 
/*  94 */       if (obj[2] != null)
/*  95 */         corp.setAab001(obj[2].toString()); 
/*  96 */       corps.add(corp);
/*     */     } 
/*  98 */     dto.setCorps(corps);
/*  99 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object save(RelativeNursingDTO dto) throws AppException {
/* 104 */     Ac75 ac75 = new Ac75();
/* 105 */     BeanUtil.propertyCopy(dto, ac75);
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     ac75.setEke100(Long.valueOf(0L));
/* 108 */     List<Kc54> kc54list = sess.createQuery("from Kc54 where aac001=" + 
/* 109 */         dto.getAac001() + "  and eaz050='1' and aae100='1'").list();
/* 110 */     if (kc54list.size() > 0) {
/* 111 */       Kc54 kc54 = kc54list.get(0);
/* 112 */       ac75.setEke100(kc54.getEke100());
/*     */     } 
/* 114 */     ac75.setAae100("1");
/* 115 */     ac75.setAae036(new Date());
/* 116 */     ac75.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 117 */     ac75.setAae016("0");
/* 118 */     sess.save(ac75);
/* 119 */     Ac72 ac72 = new Ac72();
/* 120 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 121 */     sess.save(ac72);
/*     */     
/* 123 */     for (int i = 0; i < this.ac73ItemLst.size(); i++) {
/* 124 */       Ac73 ac73 = new Ac73();
/* 125 */       Ac73Id ac73Id = new Ac73Id();
/* 126 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 127 */       ac73Id.setAaz308(ac75.getAaz308());
/* 128 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 129 */       ac73.setId(ac73Id);
/* 130 */       sess.save(ac73);
/*     */     } 
/* 132 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 137 */     HBSession sess = HBUtil.getHBSession();
/* 138 */     this.ac75 = (Ac75)sess.load(Ac75.class, aaz308);
/* 139 */     this.ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/*     */     
/* 141 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 142 */     query.setLong("aaz308", aaz308.longValue());
/* 143 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 144 */     this.ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 145 */     while (ac73Lst.hasNext()) {
/* 146 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 147 */       Ac73 ac73 = ac73Lst.next();
/* 148 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 149 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 150 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 151 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/* 152 */       if (aa17.getEae004().equals("0")) {
/* 153 */         this.ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 161 */     HBSession sess = HBUtil.getHBSession();
/* 162 */     this.acd1 = (Acd1)sess.createQuery("from Acd1 where aaz308=" + aaz308).uniqueResult();
/* 163 */     this.acd2 = (Acd2)sess.createQuery("from Acd2 where aaz308=" + aaz308).uniqueResult();
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 168 */     HBSession sess = HBUtil.getHBSession();
/* 169 */     Long aac001 = this.ac75.getAac001();
/* 170 */     this.ac75.setAae016("1");
/* 171 */     this.ac75.setAae015(new Date());
/* 172 */     this.ac75.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 173 */     sess.update(this.ac75);
/*     */     
/* 175 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('27') and t.aae116 in ('0','1') and " + 
/* 176 */         Long.parseLong(this.ac75.getEnc012().toString().substring(0, 6)) + " between t.eae007 and nvl(t.eae008,209912)");
/* 177 */     ac60Query.setLong("aac001", aac001.longValue());
/* 178 */     List<Ac60> ac60Lst = ac60Query.list();
/* 179 */     if (ac60Lst.isEmpty()) {
/* 180 */       Ac60 ac60 = new Ac60();
/* 181 */       Ac60Id ac60Id = new Ac60Id();
/* 182 */       BeanUtil.propertyCopy(this.ac72, ac60);
/* 183 */       ac60.setAaz159(this.ac75.getAaz159());
/* 184 */       ac60.setEae007(Long.valueOf(Long.parseLong(this.ac75.getEnc012().toString().substring(0, 6))));
/* 185 */       ac60.setEab009(this.ac75.getEab009());
/* 186 */       ac60.setEab030(this.ac75.getEab030());
/*     */       
/* 188 */       ac60Id.setAac001(aac001);
/* 189 */       ac60Id.setEae003("27");
/* 190 */       ac60.setId(ac60Id);
/* 191 */       ac60.setAaz001(this.ac75.getAaz001());
/* 192 */       ac60.setAae116("0");
/* 193 */       sess.save(ac60);
/*     */     } else {
/* 195 */       Ac60 ac60 = ac60Lst.get(0);
/* 196 */       Ac60Id ac60Id = new Ac60Id();
/* 197 */       BeanUtil.propertyCopy(this.ac72, ac60);
/* 198 */       ac60.setAaz159(this.ac75.getAaz159());
/* 199 */       ac60.setEae007(Long.valueOf(Long.parseLong(this.ac75.getEnc012().toString().substring(0, 6))));
/* 200 */       ac60.setEab009(this.ac75.getEab009());
/* 201 */       ac60.setEab030(this.ac75.getEab030());
/* 202 */       ac60Id.setAac001(aac001);
/* 203 */       ac60Id.setEae003("27");
/* 204 */       ac60.setId(ac60Id);
/* 205 */       ac60.setAaz001(this.ac75.getAaz001());
/*     */       
/* 207 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 212 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('11'))")
/* 213 */       .setLong("aac001", aac001.longValue()).list(); int i;
/* 214 */     for (i = 0; i < ac61List.size(); i++) {
/* 215 */       sess.delete(ac61List.get(i));
/*     */     }
/* 217 */     sess.flush();
/* 218 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 219 */       BenefitConfirmItemDTO benefitConfirmItemDTO = this.ac73ItemLst.get(i);
/* 220 */       Ac61 ac61 = new Ac61();
/* 221 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 222 */       ac61.setAaz179(aaz179);
/* 223 */       ac61.setAac001(aac001);
/* 224 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 225 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 226 */       ac61.setAae041(Long.valueOf(Long.parseLong(this.ac75.getEnc012().toString().substring(0, 6))));
/* 227 */       sess.save(ac61);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit1() throws AppException {
/* 237 */     SysCal syscal = new SysCal();
/* 238 */     HBSession sess = HBUtil.getHBSession();
/* 239 */     Long eaz047 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ047")));
/* 240 */     Ac82 ac82 = new Ac82();
/* 241 */     Long eaz070 = null;
/* 242 */     Long eaz035 = null;
/* 243 */     eaz070 = new Long(HBUtil.getSequence("SQ_EAZ070"));
/* 244 */     eaz035 = Long.valueOf(0L);
/* 245 */     if (this.acd1 != null) {
/* 246 */       BeanUtil.propertyCopy(this.acd1, ac82);
/* 247 */       ac82.setEaz070(eaz070);
/* 248 */       ac82.setEaz035(eaz035);
/* 249 */       ac82.setEaz047(eaz047);
/* 250 */       ac82.setEae014("1");
/* 251 */       ac82.setEic013(Double.valueOf(0.0D));
/* 252 */       ac82.setAae002(syscal.getPyym());
/* 253 */       Ac83 ac83 = new Ac83();
/* 254 */       BeanUtil.propertyCopy(this.acd2, ac83);
/* 255 */       ac83.setEaz047(eaz047);
/* 256 */       ac83.setAaa036(this.acd2.getId().getAaa036());
/* 257 */       ac83.setEaz048(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ048"))));
/* 258 */       ac83.setEac064(this.acd2.getAae041());
/* 259 */       ac83.setAae019(this.acd2.getEac063());
/* 260 */       sess.save(ac82);
/* 261 */       sess.save(ac83);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\RelativeNursingBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
