/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageAccountBS;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic12;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EnterAccountbenefitBS
/*     */   extends BSSupport
/*     */   implements IEvent {
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/*  42 */     return this.ic09DTO;
/*     */   }
/*     */   
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/*  46 */     this.ic09DTO = ic09DTO;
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
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001) throws Exception {
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  62 */     List<Ac60> ac60temp = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10') and a.aae116<>'2'").setLong("aac001", aac001.longValue()).list();
/*  63 */     if (ac60temp.size() == 0) {
/*  64 */       throw new AppException("璇ヤ汉鍛樿繕鏈韩鍙椾紒涓氬吇鑰佸緟閬囷紒");
/*     */     }
/*     */     
/*  67 */     Ac60 ac60 = ac60temp.get(0);
/*     */ 
/*     */ 
/*     */     
/*  71 */     List<Ac60> ac60_jb = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('12') and a.aae116<>'2'").setLong("aac001", aac001.longValue()).list();
/*  72 */     if (ac60_jb.size() > 0) {
/*  73 */       throw new AppException("璇ヤ汉鍛樿繕鍦ㄤ韩鍙楀煄涔″眳姘戝吇鑰佸緟閬囷紝璇峰厛缁堟鍏跺緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  79 */     List<Ic09> ic09List = sess.createQuery("from Ic09 a where a.aac001=:aac001 and a.eic081='05' order by a.aaz308 desc").setLong("aac001", aac001.longValue()).list();
/*  80 */     if (ic09List.size() > 0) {
/*  81 */       Long aaz002 = ((Ic09)ic09List.get(0)).getAaz002();
/*  82 */       Ae02 ae02 = (Ae02)sess.get(Ae02.class, aaz002);
/*  83 */       if (ae02 != null && ae02.getAae016().equals("0")) {
/*  84 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔牳瀹氾紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */     
/*  88 */     List<Ic10> ic10List = sess.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140 in ('10')").setLong("aac001", aac001.longValue()).list();
/*  89 */     Ic10 ic10 = ic10List.get(0);
/*     */     
/*  91 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/*     */     
/*  93 */     Ac01 ac01_temp = (Ac01)sess.load(Ac01.class, aac001);
/*  94 */     dto.setAaz001(ac60.getAaz001());
/*  95 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/*  96 */     dto.setAab001(ab01.getAab001());
/*  97 */     dto.setAic161(ic10.getAic161());
/*  98 */     dto.setAic334s(DateUtil.numDateToStr(ac01_temp.getAac006()));
/*  99 */     dto.setAic162t(new Long(DateUtil.getYM(ic10.getAic162()).intValue()));
/* 100 */     dto.setAae200(ic10.getAae200());
/*     */     
/* 102 */     dto.setEab009(ac60.getEab009());
/* 103 */     dto.setEab030(ac60.getEab030());
/* 104 */     dto.setAae005(ac60.getAae005());
/* 105 */     dto.setAae006(ac60.getAae006());
/* 106 */     dto.setAae007(ac60.getAae007());
/*     */     
/* 108 */     dto.setAae008(ac60.getAae008());
/* 109 */     dto.setAae010(ac60.getAae010());
/*     */     
/* 111 */     RetireAdminAuditDTO tmp = new RetireAdminAuditDTO();
/*     */     
/* 113 */     tmp = getTotalAccount(aac001);
/*     */     
/* 115 */     dto.setEic083(tmp.getEic083());
/* 116 */     dto.setEic084(tmp.getEic084());
/*     */     
/* 118 */     dto.setAae201(Long.valueOf(ic10.getAae201().longValue() + tmp.getEic083().longValue()));
/*     */ 
/*     */ 
/*     */     
/* 122 */     int month = DateUtil.monthsBetween(DateUtil.getYM(DateUtil.parseDate(DateUtil.numDateToStr(ac01_temp.getAac006()))).intValue(), tmp.getAae079().intValue());
/* 123 */     dto.setEic085(getCalcMonths(new Long((month / 12))));
/*     */     
/* 125 */     dto.setEic086(Double.valueOf(Arith.div(dto.getEic084().doubleValue(), dto.getEic085().longValue(), 1)));
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 130 */     List<OnceBenefitItemDTO> list = new ArrayList<OnceBenefitItemDTO>();
/* 131 */     List<OnceBenefitItemDTO> list1 = new ArrayList<OnceBenefitItemDTO>();
/* 132 */     OnceBenefitItemDTO onceBenefitItemDTO = null;
/* 133 */     double eic110 = 0.0D;
/* 134 */     double eic009 = 0.0D;
/*     */     
/* 136 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveFixBenefitItems(aac001, "10");
/* 137 */     for (int i = 0; i < oldLst.size(); i++) {
/* 138 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(i)).getAaa036();
/* 139 */       Query aa17Query = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 140 */       aa17Query.setString("aaa036", aaa036);
/* 141 */       String aaa037 = aa17Query.list().get(0);
/* 142 */       double aae019 = ((FixBenefitItemDTO)oldLst.get(i)).getAae019().doubleValue();
/*     */       
/* 144 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 145 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 146 */       onceBenefitItemDTO.setAaa037(aaa037);
/* 147 */       onceBenefitItemDTO.setAae019(Double.valueOf(aae019));
/* 148 */       list.add(onceBenefitItemDTO);
/* 149 */       eic110 = Arith.add(eic110, aae019);
/*     */       
/* 151 */       onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 152 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 153 */       onceBenefitItemDTO.setAaa037(aaa037);
/* 154 */       onceBenefitItemDTO.setAae019(Double.valueOf(aae019));
/* 155 */       list1.add(onceBenefitItemDTO);
/* 156 */       eic009 = Arith.add(eic009, aae019);
/*     */     } 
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
/* 189 */     onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 190 */     onceBenefitItemDTO.setAaa036("101021");
/* 191 */     onceBenefitItemDTO.setAaa037("涓汉甯愭埛鍏昏€侀噾(221)");
/* 192 */     onceBenefitItemDTO.setAae019(dto.getEic086());
/* 193 */     list1.add(onceBenefitItemDTO);
/* 194 */     eic009 = Arith.add(eic009, dto.getEic086().doubleValue());
/*     */     
/* 196 */     dto.setList(list);
/* 197 */     dto.setList1(list1);
/*     */     
/* 199 */     dto.setEic009(Double.valueOf(eic009));
/* 200 */     dto.setEic110(Double.valueOf(eic110));
/*     */     
/* 202 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public RetireAdminAuditDTO getTotalAccount(Long aac001) throws AppException {
/* 207 */     HBSession session = HBUtil.getHBSession();
/* 208 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/* 209 */     CommonQueryBS query = new CommonQueryBS();
/* 210 */     query.setConnection(session.connection());
/* 211 */     String sql = "select nvl(sum(a.EAC003),0) as eac003,nvl(sum(a.aae023),0) as aae023,to_char(max(aae079),'yyyymm') as aae079 from Ac43 a where a.aac001=" + aac001 + " and a.aae140 ='10' and a.aae078='1' and a.aaa121='A21009'";
/* 212 */     query.setQuerySQL(sql);
/* 213 */     Vector<?> vector = query.query();
/* 214 */     Iterator<?> iterator = vector.iterator();
/* 215 */     if (iterator.hasNext()) {
/* 216 */       HashMap tmp = (HashMap)iterator.next();
/* 217 */       dto.setEic083(Long.valueOf(tmp.get("eac003").toString()));
/* 218 */       dto.setEic084(Double.valueOf(tmp.get("aae023").toString()));
/* 219 */       dto.setAae079(Long.valueOf(tmp.get("aae079").toString()));
/*     */     } else {
/* 221 */       dto.setEic083(new Long(0L));
/* 222 */       dto.setEic084(new Double(0.0D));
/* 223 */       dto.setAae079((new SysCal()).getPyym());
/*     */     } 
/* 225 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getCalcMonths(Long age) throws AppException {
/* 230 */     String field = "sbp_benefitpay.F_CalcLowMonthsFromIaa4( " + age + " )";
/* 231 */     String months = HBUtil.getValueFromTab(field, "dual", "");
/* 232 */     return Long.valueOf(months);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 240 */     HBSession sess = HBUtil.getHBSession();
/* 241 */     SysCal syscal = new SysCal();
/* 242 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, this.ic09DTO.getAaz308());
/* 243 */     if (ic09.getAae002() != syscal.getPyym()) {
/* 244 */       ic09.setAae002(syscal.getPyym());
/* 245 */       sess.update(ic09);
/*     */     } 
/* 247 */     sess.flush();
/*     */     
/* 249 */     Long aac001 = this.ic09DTO.getAac001();
/* 250 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140='10'");
/* 251 */     ic10Query.setLong("aac001", aac001.longValue());
/* 252 */     Ic10 ic10 = (Ic10)ic10Query.uniqueResult();
/* 253 */     ic10.setEic009(this.ic09DTO.getEic009());
/* 254 */     ic10.setAic167(this.ic09DTO.getAic167());
/* 255 */     ic10.setEic083(this.ic09DTO.getEic083());
/* 256 */     ic10.setEic084(this.ic09DTO.getEic084());
/* 257 */     ic10.setEic085(this.ic09DTO.getEic085());
/* 258 */     ic10.setEic086(this.ic09DTO.getEic086());
/* 259 */     ic10.setEic087(this.ic09DTO.getEic087());
/* 260 */     ic10.setEic022(this.ic09DTO.getEic022());
/* 261 */     sess.update(ic10);
/*     */ 
/*     */     
/* 264 */     if (this.ic09DTO.getEic086().doubleValue() > 0.0D) {
/* 265 */       Ac61 ac61 = new Ac61();
/* 266 */       ac61.setAaa036("101021");
/* 267 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 268 */       ac61.setAae019(this.ic09DTO.getEic086());
/* 269 */       ac61.setAae041((new SysCal()).getPyym());
/* 270 */       ac61.setAaz179(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179"))));
/* 271 */       sess.save(ac61);
/*     */     } 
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
/* 284 */     OldageAccountBS.calculatertOldAgeAccount(this.ic09DTO.getAaz159(), Long.valueOf(((new SysCal()).getPyym().longValue() / 100L - 1L) * 100L + 12L), "1");
/* 285 */     sess.flush();
/*     */     
/* 287 */     Query ic12Query = sess.createQuery("from Ic12 t where t.aaz159=:aaz159");
/* 288 */     ic12Query.setLong("aaz159", this.ic09DTO.getAaz159().longValue());
/* 289 */     List<Ic12> ic12List = ic12Query.list();
/* 290 */     for (Ic12 ic12 : ic12List) {
/* 291 */       if (ic12.getAae001().intValue() == (new SysCal()).getPyym().longValue() / 100L - 1L) {
/* 292 */         ic12.setAic200(Double.valueOf(Arith.add(ic12.getAic200().doubleValue(), this.ic09DTO.getEic084().doubleValue())));
/*     */       }
/* 294 */       ic12.setEac040("5");
/* 295 */       sess.update(ic12);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 300 */     HBSession sess = HBUtil.getHBSession();
/* 301 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 302 */     this.ic09DTO = new AcceptConfirmDTO();
/* 303 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/* 307 */     HBSession sess = HBUtil.getHBSession();
/* 308 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140='10'");
/* 309 */     ic10Query.setLong("aac001", this.ic09DTO.getAac001().longValue());
/* 310 */     Ic10 ic10 = (Ic10)ic10Query.uniqueResult();
/*     */     
/* 312 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='10'");
/* 313 */     ac60Query.setLong("aac001", this.ic09DTO.getAac001().longValue());
/* 314 */     Ac60 ac60 = (Ac60)ac60Query.uniqueResult();
/*     */     
/* 316 */     Ic09 ic09 = new Ic09();
/* 317 */     BeanUtil.propertyCopy(ic10, ic09);
/* 318 */     BeanUtil.propertyCopy(ac60, ic09);
/* 319 */     ic09.setAac001(this.ic09DTO.getAac001());
/* 320 */     ic09.setAae140("10");
/*     */     
/* 322 */     ic09.setAaz308(this.ic09DTO.getAaz308());
/* 323 */     ic09.setAaz002(this.ic09DTO.getAaz002());
/* 324 */     ic09.setAae002(this.ic09DTO.getAae002());
/* 325 */     ic09.setEie001("0");
/* 326 */     ic09.setEie002("1");
/* 327 */     ic09.setEae032("0");
/* 328 */     ic09.setEae033("0");
/* 329 */     ic09.setAkc021("0");
/* 330 */     ic09.setEae027(new Long(0L));
/* 331 */     ic09.setEac062(new Long(0L));
/* 332 */     ic09.setEac063(new Double(0.0D));
/* 333 */     ic09.setEic009(this.ic09DTO.getEic009());
/* 334 */     ic09.setAic167(Double.valueOf(Arith.div(Arith.add(Arith.mul(ic09.getAic165().doubleValue(), ic09.getAic167().doubleValue()), this.ic09DTO.getEic084().doubleValue()), Arith.add(ic09.getAic165().doubleValue(), this.ic09DTO.getEic084().doubleValue()), 4)));
/*     */     
/* 336 */     ic09.setEic081("05");
/* 337 */     ic09.setEic083(this.ic09DTO.getEic083());
/* 338 */     ic09.setEic084(this.ic09DTO.getEic084());
/* 339 */     ic09.setEic085(this.ic09DTO.getEic085());
/* 340 */     ic09.setEic086(this.ic09DTO.getEic086());
/* 341 */     ic09.setEic087(this.ic09DTO.getEic087());
/*     */     
/* 343 */     ic09.setAae201(this.ic09DTO.getAae201());
/* 344 */     ic09.setEic022(Long.valueOf(ic09.getEic022().longValue() + this.ic09DTO.getEic083().longValue()));
/* 345 */     sess.save(ic09);
/*     */     
/* 347 */     Iaa2 iaa2 = new Iaa2();
/* 348 */     Iaa2Id id = new Iaa2Id();
/* 349 */     id.setAaz308(this.ic09DTO.getAaz308());
/* 350 */     id.setEia003("1001");
/* 351 */     id.setEia004("4050");
/* 352 */     iaa2.setId(id);
/* 353 */     iaa2.setEia008(this.ic09DTO.getEic087().toString());
/* 354 */     sess.save(iaa2);
/*     */     
/* 356 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterAccountbenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
