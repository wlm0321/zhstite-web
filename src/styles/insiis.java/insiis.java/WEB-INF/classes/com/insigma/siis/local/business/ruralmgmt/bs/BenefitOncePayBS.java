/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitOncePayDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Icn4;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Ict2;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitOncePayBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitOncePayDTO benefitOncePayDTO;
/*     */   
/*     */   public BenefitOncePayDTO getBenefitOncePayDTO() {
/*  45 */     return this.benefitOncePayDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitOncePayDTO(BenefitOncePayDTO benefitOncePayDTO) {
/*  49 */     this.benefitOncePayDTO = benefitOncePayDTO;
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
/*     */   public BenefitConfirmDTO calculateBenefit(BenefitConfirmDTO benefitConfirmDTO) throws AppException {
/*  62 */     Long now_time = (new SysCal()).getPyym();
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     CommonQueryBS query = new CommonQueryBS();
/*  65 */     query.setConnection(sess.connection());
/*  66 */     query.setQuerySQL("select count (distinct a.eac064) month  from AC82 t,ac83 a where t.eaz047=a.eaz047 and t.eae003='14'and t.aac001=" + benefitConfirmDTO.getAac001());
/*  67 */     Vector<?> vector = query.query();
/*  68 */     Iterator<?> iterator = vector.iterator();
/*     */     
/*  70 */     Long x = null;
/*  71 */     String aaa = null;
/*  72 */     if (iterator.hasNext()) {
/*  73 */       HashMap obj = (HashMap)iterator.next();
/*     */       
/*  75 */       aaa = (String)obj.get("month");
/*  76 */       x = Long.valueOf(aaa);
/*     */     } 
/*     */     
/*  79 */     String hql = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='14')";
/*  80 */     Query query1 = sess.createQuery(hql);
/*  81 */     query1.setLong("aac001", benefitConfirmDTO.getAac001().longValue());
/*  82 */     List<Ac61> list_ac61 = query1.list();
/*     */     
/*  84 */     Double aa = Double.valueOf(0.0D);
/*  85 */     for (Ac61 ac61 : list_ac61) {
/*  86 */       if (ac61.getAae041().longValue() <= now_time.intValue() && ac61.getAae041() != null && (
/*  87 */         ac61.getAae042() == null || ac61.getAae042().longValue() >= now_time.intValue())) {
/*  88 */         aa = Double.valueOf(aa.doubleValue() + ac61.getAae019().doubleValue());
/*     */       }
/*     */     } 
/*     */     
/*  92 */     Double eac046 = Double.valueOf(142.7798992D * (1.0D - Math.pow(0.992996212D, (120L - x.longValue()))) * aa.doubleValue());
/*  93 */     benefitConfirmDTO.setEac046(Double.valueOf(Arith.round(eac046.doubleValue(), 2)));
/*     */     
/*  95 */     return benefitConfirmDTO;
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
/*     */   public Object save() throws AppException {
/* 107 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 110 */     Ict2 ict2 = new Ict2();
/* 111 */     BeanUtil.propertyCopy(this.benefitOncePayDTO, ict2);
/*     */     
/* 113 */     ict2.setEac070("2");
/* 114 */     sess.save(ict2);
/*     */ 
/*     */     
/* 117 */     Ac72 ac72 = new Ac72();
/* 118 */     BeanUtil.propertyCopy(this.benefitOncePayDTO, ac72);
/* 119 */     sess.save(ac72);
/*     */     
/* 121 */     Ac73Id id = null;
/* 122 */     Ac73 ac73 = null;
/*     */ 
/*     */     
/* 125 */     if (this.benefitOncePayDTO.getEac046().doubleValue() != 0.0D) {
/* 126 */       id = new Ac73Id();
/* 127 */       id.setAaz308(this.benefitOncePayDTO.getAaz308());
/* 128 */       id.setAaa036("140002");
/* 129 */       ac73 = new Ac73();
/* 130 */       ac73.setId(id);
/* 131 */       ac73.setAae019(this.benefitOncePayDTO.getEac046());
/* 132 */       sess.save(ac73);
/*     */     } 
/* 134 */     super.save();
/* 135 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 145 */     HBSession sess = HBUtil.getHBSession();
/* 146 */     Ict2 ict2 = (Ict2)sess.load(Ict2.class, aaz308);
/* 147 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 148 */     this.benefitOncePayDTO = new BenefitOncePayDTO();
/* 149 */     BeanUtil.propertyCopy(ict2, this.benefitOncePayDTO);
/* 150 */     this.benefitOncePayDTO.setEac059("9003");
/* 151 */     BeanUtil.propertyCopy(ac72, this.benefitOncePayDTO);
/* 152 */     super.load(aaz308);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 162 */     super.audit();
/* 163 */     BankAccountInfoBS.setInsureStateIsTerminate(getBenefitOncePayDTO().getAaz159(), getBenefitOncePayDTO().getAaz308());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/* 170 */     HBSession sess = HBUtil.getHBSession();
/* 171 */     String hql = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 172 */     Query query = sess.createQuery(hql);
/* 173 */     query.setLong("aac001", aac001.longValue());
/* 174 */     query.setString("eae003", "14");
/* 175 */     List<Ac60> list = query.list();
/*     */     
/* 177 */     if (list.isEmpty()) {
/* 178 */       throw new AppException("璇ヤ汉鍛樹笉鏄啘淇濋€€浼戜汉鍛?涓嶈兘鍔炵悊閫€浼戠粓姝?");
/*     */     }
/*     */     
/* 181 */     String hql4 = "from Ict2 ic where ic.aac001=:aac001";
/* 182 */     Query query4 = sess.createQuery(hql4);
/* 183 */     query4.setLong("aac001", aac001.longValue());
/* 184 */     List<Ict2> list4 = query4.list();
/*     */     
/* 186 */     if (list4.size() > 0) {
/* 187 */       String hql6 = "from Aa50 a where a.aaz308=:aaz308 '";
/* 188 */       Query query6 = sess.createQuery(hql6);
/* 189 */       query6.setLong("aaz308", ((Ict2)list4.get(0)).getAaz308().longValue());
/* 190 */       List<Aa50> list6 = query6.list();
/* 191 */       if (!((Aa50)list6.get(0)).getAae016().equals("1")) {
/* 192 */         throw new AppException("璇ヤ汉鍛樺姙鐞嗚繃鍐滀繚缁堟鏀粯,浣嗘湭瀹℃牳锛?);
/*     */       }
/* 194 */       throw new AppException("宸茬粡鍔炵悊杩囧啘淇濈粓姝㈡敮浠橈紒");
/*     */     } 
/*     */ 
/*     */     
/* 198 */     Ac60 ac60 = list.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 204 */     if (ac60.getAae116().equals("1")) {
/* 205 */       throw new AppException("寰呴亣鍙戞斁鐘舵€佹槸鏆傚仠鐘舵€?璇峰厛鍋氭仮澶嶏紒");
/*     */     }
/* 207 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*     */ 
/*     */     
/* 210 */     if (ac60 != null) {
/* 211 */       CopyIgnoreProperty.copy(ac60, benefitChangedDTO);
/* 212 */       OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 213 */       SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(ac60.getAaz001());
/* 214 */       benefitChangedDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 215 */       benefitChangedDTO.setAab004(orgInfoPublicDTO.getAab004());
/*     */     } 
/*     */ 
/*     */     
/* 219 */     BenefitConfirmBS benefitConfirmBS = new BenefitConfirmBS();
/* 220 */     BenefitConfirmDTO dto1 = new BenefitConfirmDTO();
/* 221 */     dto1 = benefitConfirmBS.foundmessage(aac001);
/* 222 */     benefitChangedDTO.setEnc110(dto1.getEnc110());
/*     */     
/* 224 */     Double aa = Double.valueOf(0.0D);
/* 225 */     String sql = "select sum(a.aae019) from Ac82 t ,Ac83 a where t.aac001=" + aac001 + " and t.eaz047=a.eaz047 and t.eae003='14' ";
/* 226 */     System.out.println(sql);
/* 227 */     Query query1 = sess.createQuery(sql);
/* 228 */     Iterator<?> iterator_s = query1.iterate();
/* 229 */     while (iterator_s.hasNext()) {
/* 230 */       aa = (Double)iterator_s.next();
/*     */     }
/* 232 */     benefitChangedDTO.setEac046_1(aa);
/*     */ 
/*     */     
/* 235 */     Long bb = null;
/* 236 */     String sqls = "select min(a.eac064) from Ac82 t ,Ac83 a where t.aac001=" + aac001 + " and t.eaz047=a.eaz047 and t.eae003='14' ";
/* 237 */     System.out.println(sqls);
/* 238 */     Query querys = sess.createQuery(sqls);
/* 239 */     Iterator<?> iterator_ss = querys.iterate();
/* 240 */     while (iterator_ss.hasNext()) {
/* 241 */       bb = (Long)iterator_ss.next();
/*     */     }
/*     */     
/* 244 */     benefitChangedDTO.setAae002s(bb);
/* 245 */     String hql2 = "from Icn4 ac where ac.id.aac001=:aac001 and ac.id.aae140=:aae140";
/* 246 */     Query query2 = sess.createQuery(hql2);
/* 247 */     query2.setLong("aac001", aac001.longValue());
/* 248 */     query2.setString("aae140", "14");
/* 249 */     List<Icn4> list2 = query2.list();
/* 250 */     Icn4 icn4 = list2.get(0);
/* 251 */     benefitChangedDTO.setAic162(String.valueOf(DateUtil.getYM(icn4.getAic162())));
/*     */     
/* 253 */     return benefitChangedDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO takeBindingBankCard(Long aac001) throws AppException {
/* 264 */     OnceBenefitDTO dto = new OnceBenefitDTO();
/* 265 */     String sql_kc54 = "select aae008 ,aae010,eaz049,aae009  from kc54 where aac001='" + aac001 + "'" + 
/* 266 */       " and (aae145='11' or aae145 ='51')and eaz050='1' and aae100='1'";
/* 267 */     HBSession sess = HBUtil.getHBSession();
/* 268 */     SQLQuery sQLQuery = sess.createSQLQuery(sql_kc54);
/* 269 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 270 */     if (ite.hasNext()) {
/* 271 */       Object[] obj = ite.next();
/* 272 */       if (obj[0] != null && !obj[0].equals("")) {
/* 273 */         dto.setAae008(obj[0].toString());
/* 274 */         dto.setAae010(obj[1].toString());
/* 275 */         if (obj[2] != null) {
/* 276 */           dto.setEaz049(obj[2].toString());
/*     */         }
/* 278 */         dto.setAae009(obj[3].toString());
/*     */       } 
/*     */     } 
/* 281 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OnceBenefitDTO getReciAcc(String aae136) {
/* 292 */     OnceBenefitDTO dto = new OnceBenefitDTO();
/* 293 */     HBSession sess = HBUtil.getHBSession();
/* 294 */     List<Kc54> list_kc54 = sess.createQuery("select a from Kc54 a,Ac01 b where a.aac001=b.aac001 and a.eaz050='1' and a.aae100='1' and b.aae135=:aae136 order by a.eke100 desc")
/* 295 */       .setString("aae136", aae136).list();
/* 296 */     if (list_kc54.size() > 0) {
/*     */       
/* 298 */       dto.setAae008(((Kc54)list_kc54.get(0)).getAae008());
/* 299 */       dto.setAae009(((Kc54)list_kc54.get(0)).getAae009());
/* 300 */       dto.setAae010(((Kc54)list_kc54.get(0)).getAae010());
/*     */     } 
/* 302 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\BenefitOncePayBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
