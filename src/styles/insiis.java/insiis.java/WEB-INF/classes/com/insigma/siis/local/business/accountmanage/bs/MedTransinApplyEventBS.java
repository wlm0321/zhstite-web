/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedTransinApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Kc06;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac28;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic04;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Kc05;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.FundTransInRegEventBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedTransinApplyEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private MedTransinApplyDTO medTransinApplyDTO;
/*     */   private Kc05 kc05;
/*     */   private List<Kc06> list_kc06;
/*     */   
/*     */   public void audit() throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     SysCal syscal = new SysCal();
/*  47 */     if (this.kc05 != null) {
/*  48 */       Ac02 ac02 = (Ac02)sess.load(Ac02.class, this.kc05.getAaz159());
/*  49 */       String ezd001 = (new ShuXingAlterBS()).getPersonReg(this.kc05.getAaz159(), "1");
/*     */       
/*  51 */       if (this.kc05.getAkc111().doubleValue() != 0.0D)
/*  52 */         MedicalAccountBS.medAccountTransfer(this.kc05.getAac001(), this.kc05.getAaz159(), ac02.getAae140(), ezd001, "009", this.kc05.getAkc111(), this.kc05.getAaz308(), Long.valueOf(0L)); 
/*  53 */       if (this.kc05.getAae200() == null || this.kc05.getAae200().toString().equalsIgnoreCase("")) {
/*  54 */         ac02.setAic001(Long.valueOf(0L));
/*     */       } else {
/*  56 */         ac02.setAic001(this.kc05.getAae200());
/*     */       } 
/*  58 */       if (this.kc05.getAae201() == null)
/*  59 */         this.kc05.setAae201(Long.valueOf(0L)); 
/*  60 */       if (this.kc05.getAae201().longValue() != 0L) {
/*  61 */         Query query = sess.createQuery("from Ac20ac25 a where a.aaz159=:aaz159");
/*  62 */         query.setLong("aaz159", this.kc05.getAaz159().longValue());
/*  63 */         List<Ac20ac25> ac20Lst = query.list();
/*  64 */         Ac43 ac43 = new Ac43();
/*  65 */         ac43.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/*  66 */         ac43.setEaz058(Long.valueOf(0L));
/*  67 */         ac43.setEaz035(Long.valueOf(0L));
/*  68 */         if (ac20Lst == null || ac20Lst.isEmpty()) {
/*  69 */           ac43.setAic020(Double.valueOf(0.0D));
/*  70 */           ac43.setAaz289(Long.valueOf(0L));
/*  71 */           ac43.setEzd001("00");
/*     */         } else {
/*  73 */           ac43.setAaa027(((Ac20ac25)ac20Lst.get(0)).getAaa027());
/*  74 */           ac43.setAic020(((Ac20ac25)ac20Lst.get(0)).getAic020());
/*  75 */           ac43.setEac066(((Ac20ac25)ac20Lst.get(0)).getEac066());
/*  76 */           ac43.setAac013(((Ac20ac25)ac20Lst.get(0)).getAac013());
/*  77 */           ac43.setAaz157(((Ac20ac25)ac20Lst.get(0)).getAaz157());
/*  78 */           ac43.setAaz289(((Ac20ac25)ac20Lst.get(0)).getAaz289());
/*  79 */           ac43.setEzd001(((Ac20ac25)ac20Lst.get(0)).getEzd001());
/*     */         } 
/*     */         
/*  82 */         ac43.setAaz001(Long.valueOf("12172"));
/*  83 */         ac43.setAae002(syscal.getOpym());
/*  84 */         ac43.setAae003(syscal.getOpym());
/*  85 */         ac43.setAaa115("009");
/*  86 */         ac43.setAab033("3");
/*  87 */         ac43.setAac001(this.kc05.getAac001());
/*  88 */         ac43.setAae140(ac02.getAae140());
/*  89 */         ac43.setEac002("0");
/*  90 */         ac43.setEac003(Long.valueOf(0L));
/*  91 */         ac43.setAae020(Double.valueOf(0.0D));
/*  92 */         ac43.setAae021(Double.valueOf(0.0D));
/*  93 */         ac43.setAae022(Double.valueOf(0.0D));
/*  94 */         ac43.setAae023(Double.valueOf(this.kc05.getAkc111().doubleValue()));
/*  95 */         ac43.setAae024(Double.valueOf(0.0D));
/*  96 */         ac43.setAae025(Double.valueOf(0.0D));
/*  97 */         ac43.setAae026(Double.valueOf(0.0D));
/*  98 */         ac43.setAae027(Double.valueOf(0.0D));
/*  99 */         ac43.setAae028(Double.valueOf(0.0D));
/* 100 */         ac43.setAae029(Double.valueOf(0.0D));
/* 101 */         ac43.setAae058(Double.valueOf(0.0D));
/* 102 */         ac43.setAaz159(this.kc05.getAaz159());
/* 103 */         ac43.setAae017("0");
/* 104 */         ac43.setAae078("1");
/* 105 */         ac43.setAaz308(this.kc05.getAaz308());
/* 106 */         ac43.setAae079(syscal.getSysdate());
/* 107 */         sess.save(ac43);
/*     */ 
/*     */         
/* 110 */         if (this.list_kc06 != null && !this.list_kc06.isEmpty())
/*     */         {
/* 112 */           for (int i = 0; i < this.list_kc06.size(); i++) {
/* 113 */             for (int j = ((Kc06)this.list_kc06.get(i)).getAae041().intValue(); j <= ((Kc06)this.list_kc06.get(i)).getAae042().intValue(); j = DateUtil.addMonths(j, 1)) {
/* 114 */               Ac43 ac43_1 = new Ac43();
/* 115 */               ac43_1.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 116 */               ac43_1.setEaz058(Long.valueOf(0L));
/* 117 */               ac43_1.setEaz035(Long.valueOf(0L));
/* 118 */               if (ac20Lst == null || ac20Lst.isEmpty()) {
/* 119 */                 ac43_1.setAic020(Double.valueOf(0.0D));
/* 120 */                 ac43_1.setAaz289(Long.valueOf(0L));
/* 121 */                 ac43_1.setEzd001("00");
/*     */               } else {
/* 123 */                 ac43_1.setAic020(((Ac20ac25)ac20Lst.get(0)).getAic020());
/* 124 */                 ac43_1.setEac066(((Ac20ac25)ac20Lst.get(0)).getEac066());
/* 125 */                 ac43_1.setAac013(((Ac20ac25)ac20Lst.get(0)).getAac013());
/* 126 */                 ac43_1.setAaz289(((Ac20ac25)ac20Lst.get(0)).getAaz289());
/* 127 */                 ac43_1.setEzd001(((Ac20ac25)ac20Lst.get(0)).getEzd001());
/*     */               } 
/*     */               
/* 130 */               ac43_1.setAaz001(Long.valueOf("12172"));
/* 131 */               ac43_1.setAaz157(Long.valueOf(0L));
/* 132 */               ac43_1.setAaa027(((Kc06)this.list_kc06.get(i)).getAaa027());
/* 133 */               ac43_1.setAae002(syscal.getOpym());
/* 134 */               ac43_1.setAae003(Long.valueOf(j));
/* 135 */               ac43_1.setAaa115("010");
/* 136 */               ac43_1.setAab033("3");
/* 137 */               ac43_1.setAac001(this.kc05.getAac001());
/* 138 */               ac43_1.setAae140(ac02.getAae140());
/* 139 */               ac43_1.setEac002("0");
/* 140 */               if (checkAc43Aae003(this.kc05.getAaz159(), ac43_1.getAae003())) {
/* 141 */                 ac43_1.setEac003(Long.valueOf(1L));
/*     */               } else {
/* 143 */                 ac43_1.setEac003(Long.valueOf(0L));
/*     */               } 
/* 145 */               ac43_1.setAae020(Double.valueOf(0.0D));
/* 146 */               ac43_1.setAae021(Double.valueOf(0.0D));
/* 147 */               ac43_1.setAae022(Double.valueOf(0.0D));
/* 148 */               ac43_1.setAae023(Double.valueOf(0.0D));
/* 149 */               ac43_1.setAae024(Double.valueOf(0.0D));
/* 150 */               ac43_1.setAae025(Double.valueOf(0.0D));
/* 151 */               ac43_1.setAae026(Double.valueOf(0.0D));
/* 152 */               ac43_1.setAae027(Double.valueOf(0.0D));
/* 153 */               ac43_1.setAae028(Double.valueOf(0.0D));
/* 154 */               ac43_1.setAae029(Double.valueOf(0.0D));
/* 155 */               ac43_1.setAae058(Double.valueOf(0.0D));
/* 156 */               ac43_1.setAaz159(this.kc05.getAaz159());
/* 157 */               ac43_1.setAae017("0");
/* 158 */               ac43_1.setAae078("1");
/* 159 */               ac43_1.setAaz308(this.kc05.getAaz308());
/* 160 */               ac43_1.setAae079(syscal.getSysdate());
/* 161 */               sess.save(ac43_1);
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 171 */       sess.update(ac02);
/* 172 */       if (this.kc05.getEad137() != null && this.kc05.getEad137().longValue() > 0L) {
/* 173 */         FundTransInRegEventBS bs = new FundTransInRegEventBS();
/* 174 */         bs.updateAd55(this.kc05.getEad137(), "1");
/*     */       } 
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 193 */     HBSession sess = HBUtil.getHBSession();
/* 194 */     Query query = sess.createQuery("from Kc05 a where a.aaz308=:aaz308");
/* 195 */     query.setLong("aaz308", aaz308.longValue());
/* 196 */     List<Kc05> kc05Lst = query.list();
/* 197 */     if (kc05Lst.size() > 0) {
/* 198 */       this.kc05 = kc05Lst.get(0);
/* 199 */       query = sess.createQuery("from Kc06 a where a.aaz308=:aaz308");
/* 200 */       query.setLong("aaz308", aaz308.longValue());
/* 201 */       this.list_kc06 = query.list();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/* 212 */     HBSession sess = HBUtil.getHBSession();
/* 213 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 214 */     eventDto.setAaz002(this.medTransinApplyDTO.getAaz002());
/* 215 */     eventDto.setAaz309("AC28");
/*     */ 
/*     */     
/*     */     try {
/* 219 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 220 */     } catch (Exception e) {
/* 221 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 223 */     Long aaz265 = new Long(HBUtil.getSequence("SQ_AAZ265"));
/* 224 */     Ac28 ac28 = new Ac28();
/* 225 */     Kc05 kc05 = new Kc05();
/* 226 */     CopyIgnoreProperty.copy(this.medTransinApplyDTO, ac28);
/* 227 */     ac28.setAaz308(aaz308);
/* 228 */     ac28.setAae035(DateUtil.sysDateToNum());
/* 229 */     sess.save(ac28);
/*     */     
/* 231 */     CopyIgnoreProperty.copy(this.medTransinApplyDTO, kc05);
/* 232 */     kc05.setAaz265(aaz265);
/* 233 */     kc05.setAaz308(aaz308);
/* 234 */     sess.save(kc05);
/*     */     
/* 236 */     JSONArray jList = JSONArray.fromObject(this.medTransinApplyDTO.getAccountinData());
/* 237 */     for (int i = 0; i < jList.size(); i++) {
/* 238 */       JSONObject jObj = jList.getJSONObject(i);
/* 239 */       Long eaz289 = new Long(HBUtil.getSequence("SQ_EAZ289"));
/* 240 */       Kc06 kc06 = new Kc06();
/* 241 */       kc06.setEaz289(eaz289);
/* 242 */       kc06.setAaz308(aaz308);
/* 243 */       kc06.setAae041(Long.valueOf(jObj.getLong("aae041")));
/* 244 */       kc06.setAae042(Long.valueOf(jObj.getLong("aae042")));
/* 245 */       kc06.setAaa027(jObj.getString("aaa027"));
/* 246 */       if (jObj.containsKey("aac013")) {
/* 247 */         kc06.setAac013(jObj.getString("aac013"));
/*     */       }
/* 249 */       sess.save(kc06);
/*     */     } 
/*     */     
/* 252 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean checkAc43Aae003(Long aaz159, Long aae003) throws AppException {
/* 257 */     HBSession sess = HBUtil.getHBSession();
/* 258 */     Query query = sess.createQuery("from Ac43 a where a.aaz159=:aaz159 and a.aae003=:aae003 and a.eac002='0' and a.aae017='0' and a.eac003=1 ");
/* 259 */     query.setLong("aaz159", aaz159.longValue());
/* 260 */     query.setLong("aae003", aae003.longValue());
/* 261 */     List<Ac43> ac43Lst = query.list();
/* 262 */     if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 263 */       return false;
/*     */     }
/* 265 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public MedTransinApplyDTO getSIInfo(String aac079) throws AppException {
/* 270 */     MedTransinApplyDTO outDTO = new MedTransinApplyDTO();
/* 271 */     HBSession session = HBUtil.getHBSession();
/* 272 */     SQLQuery queryIc04 = null;
/* 273 */     queryIc04 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004 from ic04 where aaz266 = (select aaz266 from (select aaz266 from ic04 where aac079 = '" + 
/* 274 */         aac079 + "' and eac075 = '2' order by aaz266 desc) where rownum =1)");
/* 275 */     Object[] objIc04 = (Object[])queryIc04.uniqueResult();
/* 276 */     if (objIc04 != null) {
/* 277 */       if (objIc04[0] != null) {
/* 278 */         outDTO.setAac077(objIc04[0].toString());
/*     */       }
/* 280 */       if (objIc04[1] != null) {
/* 281 */         outDTO.setAac076(objIc04[1].toString());
/*     */       }
/* 283 */       if (objIc04[2] != null) {
/* 284 */         outDTO.setAac079(objIc04[2].toString());
/*     */       }
/* 286 */       if (objIc04[3] != null) {
/* 287 */         outDTO.setAae004(objIc04[3].toString());
/*     */       }
/*     */     } 
/* 290 */     return outDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveSIInfo(MedTransinApplyDTO dto) throws AppException {
/* 295 */     HBSession sess = HBUtil.getHBSession();
/* 296 */     String aac079 = dto.getAac079().toString();
/* 297 */     Query query = sess.createQuery("from Ic04 a where a.aac079=:aac079 and a.eac075='2' order by a.aaz266 desc");
/* 298 */     query.setString("aac079", aac079);
/* 299 */     List<Ic04> ic04Lst = query.list();
/* 300 */     if (ic04Lst != null && !ic04Lst.isEmpty()) {
/* 301 */       Ic04 ic04 = new Ic04();
/* 302 */       ic04 = ic04Lst.get(0);
/*     */       
/* 304 */       ic04.setAac076(dto.getAac076());
/* 305 */       ic04.setAac077(dto.getAac077());
/* 306 */       ic04.setAac078(dto.getAac078());
/* 307 */       ic04.setAac079(dto.getAac079());
/* 308 */       ic04.setAac080(dto.getAac080());
/* 309 */       ic04.setAae004(dto.getAae004());
/* 310 */       ic04.setEac071(dto.getEac071());
/* 311 */       ic04.setEac073(dto.getEac073());
/* 312 */       ic04.setEac075("2");
/* 313 */       sess.update(ic04);
/*     */     } else {
/* 315 */       Ic04 ic04 = new Ic04();
/* 316 */       ic04.setAaz266(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ266"))));
/* 317 */       ic04.setAac076(dto.getAac076());
/* 318 */       ic04.setAac077(dto.getAac077());
/* 319 */       ic04.setAac078(dto.getAac078());
/* 320 */       ic04.setAac079(dto.getAac079());
/* 321 */       ic04.setAac080(dto.getAac080());
/* 322 */       ic04.setAae004(dto.getAae004());
/* 323 */       ic04.setEac071(dto.getEac071());
/* 324 */       ic04.setEac073(dto.getEac073());
/* 325 */       ic04.setEac075("2");
/* 326 */       sess.save(ic04);
/*     */     } 
/*     */   }
/*     */   
/*     */   public MedTransinApplyDTO getMedTransinApplyDTO() {
/* 331 */     return this.medTransinApplyDTO;
/*     */   }
/*     */   
/*     */   public void setMedTransinApplyDTO(MedTransinApplyDTO medTransinApplyDTO) {
/* 335 */     this.medTransinApplyDTO = medTransinApplyDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Kc05 getKc05() {
/* 346 */     return this.kc05;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setKc05(Kc05 kc05) {
/* 357 */     this.kc05 = kc05;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\MedTransinApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
