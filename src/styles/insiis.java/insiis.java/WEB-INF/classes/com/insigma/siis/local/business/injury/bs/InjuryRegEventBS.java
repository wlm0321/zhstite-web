/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.VAc20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa01;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.injury.bs.AlreadyRegisterDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.CompanyInfoDTO;
/*     */ import com.insigma.siis.local.business.injury.bs.InjuryRegDTO;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc15;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class InjuryRegEventBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   private InjuryRegDTO injuryRegDTO;
/*     */   
/*     */   public InjuryRegDTO getInjuryRegDTO() {
/*  44 */     return this.injuryRegDTO;
/*     */   }
/*     */   
/*     */   public void setInjuryRegDTO(InjuryRegDTO injuryRegDTO) {
/*  48 */     this.injuryRegDTO = injuryRegDTO;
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
/*     */   public String loadInjuryTimeFlag() throws AppException {
/*  60 */     HBSession session = HBUtil.getHBSession();
/*  61 */     Aa01 aa01 = (Aa01)session.get(Aa01.class, "INJURY_TIME_FLAG");
/*     */     
/*  63 */     return aa01.getAaa005();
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
/*     */   public AlreadyRegisterDTO retrieveInjuryRegInfo(Long aac001) throws AppException {
/*  78 */     HBSession session = HBUtil.getHBSession();
/*  79 */     String hql = "from Lc31 a where a.aac001=:aac001 order by a.alc020 desc";
/*  80 */     Query query = session.createQuery(hql);
/*  81 */     query.setLong("aac001", aac001.longValue());
/*  82 */     List<Lc31> list = query.list();
/*  83 */     if (list == null || list.isEmpty()) {
/*  84 */       throw new AppException("璇ヤ汉鍛樿繕涓嶅瓨鍦ㄥ伐浼ょ櫥璁颁俊鎭紒");
/*     */     }
/*     */     
/*  87 */     Lc31 lc31 = list.get(0);
/*     */     
/*  89 */     AlreadyRegisterDTO alreadyRegisterDTO = new AlreadyRegisterDTO();
/*  90 */     alreadyRegisterDTO.setAlc020(lc31.getAlc020());
/*  91 */     alreadyRegisterDTO.setAlc027(CodeManager.getValueByCode("ALC027", lc31.getAlc027()));
/*     */ 
/*     */     
/*  94 */     return alreadyRegisterDTO;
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
/*     */   public CompanyInfoDTO findCompanyCode(CompanyInfoDTO dto) throws AppException {
/* 108 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 110 */     String hql = "from Ab01 a where a.aaz001=:aaz001";
/* 111 */     Query query = session.createQuery(hql);
/* 112 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 113 */     Ab01 ab01 = (Ab01)query.uniqueResult();
/* 114 */     if (ab01 == null) {
/* 115 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 117 */     dto.setAab001(ab01.getAab001());
/* 118 */     dto.setEab025(ab01.getEab025());
/*     */     
/* 120 */     hql = "from Ae10 a where a.aaz001=:aaz001";
/* 121 */     query = session.createQuery(hql);
/* 122 */     query.setLong("aaz001", dto.getAaz001().longValue());
/* 123 */     Ae10 ae10 = (Ae10)query.uniqueResult();
/* 124 */     if (ae10 == null) {
/* 125 */       throw new AppException("璇ュ崟浣嶄笉瀛樺湪锛佽涓庣鐞嗗憳鑱旂郴锛?);
/*     */     }
/* 127 */     dto.setAab004(ae10.getAab004());
/* 128 */     if (dto.getAac001() != null) {
/* 129 */       hql = "from Ac01 a where a.aac001='" + dto.getAac001() + "'";
/* 130 */       query = session.createQuery(hql);
/* 131 */       Ac01 ac01 = (Ac01)query.uniqueResult();
/* 132 */       dto.setAae135(ac01.getAae135());
/*     */       
/* 134 */       hql = "from Lc15 a where a.aae135='" + dto.getAae135() + "'";
/* 135 */       query = session.createQuery(hql);
/* 136 */       Lc15 lc15 = (Lc15)query.uniqueResult();
/* 137 */       if (lc15 != null) {
/* 138 */         dto.setBiaoji("1");
/*     */       } else {
/* 140 */         dto.setBiaoji("0");
/*     */       } 
/*     */     } 
/*     */     
/* 144 */     return dto;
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
/*     */   public void checkInjuryDate(Long aac001, Long aaz001) throws AppException {
/* 158 */     HBSession sess = HBUtil.getHBSession();
/* 159 */     String hql = "from VAc20 a where a.id.aac001=:aac001 and a.id.aae140='30' and a.id.aaz001=:aaz001 ";
/* 160 */     Query query = sess.createQuery(hql);
/* 161 */     query.setLong("aac001", aac001.longValue());
/* 162 */     query.setLong("aaz001", aaz001.longValue());
/* 163 */     List<VAc20> ac20Lst = query.list();
/* 164 */     if (ac20Lst.isEmpty()) {
/* 165 */       throw new AppException("璇ヤ汉鍛樹笌璇ュ崟浣嶆病鏈夊鎵樺叧绯伙紒");
/*     */     }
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
/*     */   public Object save() throws AppException {
/* 180 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 182 */     Lc31 lc31 = new Lc31();
/* 183 */     BeanUtil.propertyCopy(this.injuryRegDTO, lc31);
/*     */     
/* 185 */     lc31.setAaz127(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ127"))));
/*     */     
/* 187 */     lc31.setAae100("0");
/* 188 */     sess.save(lc31);
/* 189 */     return null;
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
/*     */   public void load(Long aaz308) throws AppException {
/* 203 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 205 */     String hql = "from Lc31 lc where lc.aaz308=:aaz308 and lc.aae100=:aae100";
/* 206 */     Query query = sess.createQuery(hql);
/* 207 */     query.setLong("aaz308", aaz308.longValue());
/* 208 */     query.setString("aae100", "0");
/* 209 */     Lc31 lc31 = (Lc31)query.uniqueResult();
/* 210 */     this.injuryRegDTO = new InjuryRegDTO();
/* 211 */     BeanUtil.propertyCopy(lc31, this.injuryRegDTO);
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
/*     */   public void audit() throws AppException {
/* 223 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 225 */     Long aaz308 = this.injuryRegDTO.getAaz308();
/*     */     
/* 227 */     String hql = "from Lc31 lc where lc.aaz308=:aaz308 and lc.aae100=:aae100";
/* 228 */     Query query = sess.createQuery(hql);
/* 229 */     query.setLong("aaz308", aaz308.longValue());
/* 230 */     query.setString("aae100", "0");
/* 231 */     Lc31 lc31 = (Lc31)query.uniqueResult();
/*     */     
/* 233 */     lc31.setAae100("1");
/* 234 */     sess.update(lc31);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkPersonInsureStateByAppointOrgAndDate(Long aac001, Long date) throws AppException {
/* 241 */     HBSession session = HBUtil.getHBSession();
/* 242 */     Query query = session.createQuery("from ac01 a where a.aac001 =:aac001  and a.aac007<:date ");
/* 243 */     query.setLong("aac001", aac001.longValue());
/* 244 */     query.setLong("date", date.longValue());
/* 245 */     List<Ac20ac25> list = query.list();
/* 246 */     if (list != null && list.size() > 0)
/* 247 */       return Boolean.valueOf(true); 
/* 248 */     return Boolean.valueOf(false);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkFuneral(Long aac001) throws AppException {
/* 258 */     HBSession sess = HBUtil.getHBSession();
/* 259 */     String hql = "Select a From Ic05 a where a.aac001=:aac001 and a.aic249<>0";
/* 260 */     Query query = sess.createQuery(hql);
/* 261 */     query.setLong("aac001", aac001.longValue());
/* 262 */     List<Ic05> list_ic05 = query.list();
/* 263 */     if (list_ic05.size() > 0) {
/* 264 */       hql = "select a from Acd1 a,Acd2 b,Ae02 c where a.aaz308=b.id.aaz308 and a.aaz002=c.aaz002 and c.aaa121='A20126' and b.id.aaa036='100003' and a.aac001=" + 
/* 265 */         aac001;
/* 266 */       query = sess.createQuery(hql);
/* 267 */       if (query.list().size() <= 0) {
/* 268 */         throw new AppException("璇ヤ汉鍛樺凡浜彈杩囦抚钁垂锛?);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateOrgBank(Long aaz001, Long aaz308, BankAccountInfoDTO dto) throws AppException {
/* 276 */     HBSession sess = HBUtil.getHBSession();
/* 277 */     Query query = sess.createQuery("from Ae52 a where a.aaz001=:aaz001 and a.aaa082=:aaa082 order by a.aaz311 desc");
/* 278 */     query.setLong("aaz001", aaz001.longValue());
/* 279 */     query.setString("aaa082", "230");
/* 280 */     List<Ae52> ae52Lst = query.list();
/* 281 */     if (ae52Lst.size() > 1) {
/* 282 */       throw new AppException("鍗曚綅瀛樺湪澶氫釜宸ヤ激鏀粯璐﹀彿");
/*     */     }
/*     */     
/* 285 */     if (ae52Lst.size() == 0 && dto.getEaz049() != null && !dto.getEaz049().equals("")) {
/* 286 */       Ae52 ae52 = new Ae52();
/* 287 */       ae52.setAaz311(Long.valueOf(HBUtil.getSequence("SQ_AAZ311")));
/* 288 */       ae52.setAaz001(aaz001);
/* 289 */       ae52.setAaz308(aaz308);
/* 290 */       ae52.setAaa082("230");
/* 291 */       ae52.setAae008(dto.getEaz049());
/* 292 */       ae52.setAae009(dto.getAae009());
/* 293 */       ae52.setAae010(dto.getAae010());
/* 294 */       sess.save(ae52);
/*     */     } else {
/*     */       
/* 297 */       Ae52 ae52 = ae52Lst.get(0);
/* 298 */       if (!ae52.getAae008().equals(dto.getEaz049()) || 
/* 299 */         !ae52.getAae009().equals(dto.getAae009()) || 
/* 300 */         !ae52.getAae010().equals(dto.getAae010())) {
/* 301 */         ae52.setAae008(dto.getEaz049());
/* 302 */         ae52.setAae009(dto.getAae009());
/* 303 */         ae52.setAae010(dto.getAae010());
/* 304 */         ae52.setAaz308(aaz308);
/* 305 */         sess.update(ae52);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
