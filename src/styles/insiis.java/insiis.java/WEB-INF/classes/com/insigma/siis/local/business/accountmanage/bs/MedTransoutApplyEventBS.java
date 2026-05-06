/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedTransoutApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedicalAccountInterfaceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac27;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Kc05;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalAccountBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.DecimalFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedTransoutApplyEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private MedTransoutApplyDTO medTransoutApplyDTO;
/*     */   private Kc05 kc05;
/*     */   
/*     */   public void audit() throws AppException {
/*  57 */     HBSession sess = HBUtil.getHBSession();
/*  58 */     if (this.kc05 != null) {
/*  59 */       Ac02 ac02 = (Ac02)sess.load(Ac02.class, this.kc05.getAaz159());
/*  60 */       HashMap hp = MedicalAccountBS.computeMedAccount(this.kc05.getAac001(), ac02.getAae140());
/*  61 */       Double principal_d = (Double)hp.get("principal_d");
/*  62 */       Double principal_l = (Double)hp.get("principal_l");
/*     */       
/*  64 */       DecimalFormat df = new DecimalFormat(".##");
/*  65 */       Double principal = Double.valueOf(df.format(principal_d.doubleValue() + principal_l.doubleValue()));
/*     */       
/*  67 */       Double interest = (Double)hp.get("interest");
/*  68 */       MedicalAccountBS.medAccountDraw(this.kc05.getAac001(), ac02.getAae140(), 
/*  69 */           "019", principal, interest, this.kc05.getAaz308());
/*  70 */       SysCal sysCal = new SysCal();
/*  71 */       OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/*  72 */       PersonPublicBS perBs = new PersonPublicBS();
/*  73 */       PersonPublicDTO perDto = perBs.findPersonInfo(this.kc05.getAac001());
/*  74 */       SaveOrgInsDTO orgDto = orgBs.getInfoByAaz001(this.kc05.getAaz001());
/*  75 */       AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/*  76 */       if (this.kc05.getAkc111().doubleValue() == 0.0D) {
/*     */         return;
/*     */       }
/*  79 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, this.kc05.getAaz002());
/*  80 */       dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/*  81 */       mp.setAaa121(ae02.getAaa121());
/*  82 */       mp.setAac001(this.kc05.getAac001());
/*  83 */       mp.setAae002(sysCal.getOpym());
/*  84 */       mp.setAae008(this.kc05.getAac080());
/*  85 */       mp.setAae009(this.kc05.getEac073());
/*  86 */       mp.setAae010(this.kc05.getAac078());
/*  87 */       mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  88 */       mp.setAae145("21");
/*  89 */       mp.setAaz001(this.kc05.getAaz001());
/*  90 */       mp.setAaz002(this.kc05.getAaz002());
/*  91 */       mp.setEad031(this.kc05.getAkc111());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  99 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 100 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_lx = new AccountJsonObjectDTO.FinancePara(dto);
/* 101 */       if (ac02.getEac070() != null && (ac02.getEac070().equalsIgnoreCase("1") || ac02.getEac070().equalsIgnoreCase("2"))) {
/* 102 */         fp_bj.setAaa157("202346");
/*     */       } else {
/* 104 */         fp_bj.setAaa157("202336");
/*     */       } 
/* 106 */       fp_bj.setEad018(this.kc05.getAae019());
/*     */       
/* 108 */       List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/* 109 */       fpLst.add(fp_bj);
/* 110 */       if (this.kc05.getAae239() != null && !this.kc05.getAae239().equals("0")) {
/* 111 */         fp_lx.setAaa157("202336");
/* 112 */         fp_lx.setEad018(this.kc05.getAae239());
/* 113 */         fpLst.add(fp_lx);
/*     */       } 
/* 115 */       dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/* 116 */       bp.setAac003(perDto.getAac003());
/* 117 */       bp.setAab004(orgDto.getAab004());
/* 118 */       bp.setAaz159(this.kc05.getAaz159());
/* 119 */       bp.setAab001(orgDto.getAab001());
/* 120 */       bp.setEac001(perDto.getEac001());
/* 121 */       bp.setAab019(orgDto.getAab019());
/* 122 */       bp.setAab020(orgDto.getAab020());
/* 123 */       bp.setAaa121("A20024");
/* 124 */       dto.setBillOfDocumentPara(bp);
/* 125 */       dto.setFinanceParaLst(fpLst);
/* 126 */       dto.setMainInfoPara(mp);
/* 127 */       String backMsg = MedicalAccountInterfaceBS.medicalAccountCollectApply(dto);
/* 128 */       JSONObject jObj = JSONObject.fromObject(backMsg);
/* 129 */       if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0")) {
/* 130 */         Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/* 131 */         this.kc05.setEad001(ead001);
/* 132 */         sess.update(this.kc05);
/*     */       } else {
/* 134 */         throw new AppException(jObj.getString("rv_msg"));
/*     */       } 
/*     */       
/* 137 */       Query query = HBUtil.getHBSession().createQuery("from Ac43 a where a.aac001=:aac001 and aae140='20' and eac002='0' and aae017='0' and (aaa121 in ('A10020','A10025') or aaa115 in ('009','010')) and aae078='1'");
/*     */       
/* 139 */       query.setLong("aac001", this.kc05.getAac001().longValue());
/* 140 */       List<Ac43> ac43Lst = query.list();
/* 141 */       if (ac43Lst.size() > 0) {
/* 142 */         for (int j = 0; j < ac43Lst.size(); j++) {
/* 143 */           Ac43 ac43 = new Ac43();
/* 144 */           ac43 = ac43Lst.get(j);
/* 145 */           ac43.setAae017("2");
/* 146 */           sess.update(ac43);
/*     */         } 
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
/*     */   public void load(Long aaz308) throws AppException {
/* 159 */     HBSession sess = HBUtil.getHBSession();
/* 160 */     Query query = sess.createQuery("from Kc05 a where a.aaz308=:aaz308");
/* 161 */     query.setLong("aaz308", aaz308.longValue());
/* 162 */     List<Kc05> kc05Lst = query.list();
/* 163 */     if (kc05Lst.size() > 0) {
/* 164 */       this.kc05 = kc05Lst.get(0);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/* 176 */     HBSession sess = HBUtil.getHBSession();
/* 177 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 178 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 179 */     eventDto.setAaz002(this.medTransoutApplyDTO.getAaz002());
/* 180 */     eventDto.setAaz309("AC27");
/*     */ 
/*     */     
/*     */     try {
/* 184 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 185 */     } catch (Exception e) {
/* 186 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 188 */     Long aaz265 = new Long(HBUtil.getSequence("SQ_AAZ265"));
/* 189 */     Ac27 ac27 = new Ac27();
/* 190 */     Kc05 kc05 = new Kc05();
/* 191 */     CopyIgnoreProperty.copy(this.medTransoutApplyDTO, ac27);
/* 192 */     ac27.setAaz308(aaz308);
/* 193 */     ac27.setAae035(DateUtil.sysDateToNum());
/* 194 */     sess.save(ac27);
/*     */     
/* 196 */     CopyIgnoreProperty.copy(this.medTransoutApplyDTO, kc05);
/*     */     
/* 198 */     kc05.setAae033(Long.valueOf(bs.findlasttime(this.medTransoutApplyDTO.getAaz159()) + "20"));
/* 199 */     kc05.setAaz265(aaz265);
/* 200 */     kc05.setAaz308(aaz308);
/* 201 */     sess.save(kc05);
/* 202 */     updateKc51(kc05.getAac001());
/* 203 */     return null;
/*     */   }
/*     */   
/*     */   public MedTransoutApplyDTO getMedTransoutApplyDTO() {
/* 207 */     return this.medTransoutApplyDTO;
/*     */   }
/*     */   
/*     */   public void setMedTransoutApplyDTO(MedTransoutApplyDTO medTransoutApplyDTO) {
/* 211 */     this.medTransoutApplyDTO = medTransoutApplyDTO;
/*     */   }
/*     */   
/*     */   public MedTransoutApplyDTO getTransinformation(String aac078) throws AppException {
/* 215 */     MedTransoutApplyDTO outDTO = new MedTransoutApplyDTO();
/* 216 */     HBSession session = HBUtil.getHBSession();
/* 217 */     SQLQuery query = null;
/* 218 */     query = session.createSQLQuery("select aae008 aac080,aae009 eac073 from ad11 where ead001 = (select ead001 from (select ead001 from ad11 where aae010 = '" + 
/* 219 */         aac078 + "' order by ead001 desc) where rownum =1)");
/* 220 */     Object[] obj = (Object[])query.uniqueResult();
/* 221 */     if (obj != null) {
/* 222 */       if (obj[0] != null) {
/* 223 */         outDTO.setAac080(obj[0].toString());
/*     */       }
/* 225 */       if (obj[1] != null) {
/* 226 */         outDTO.setEac073(obj[1].toString());
/*     */       }
/*     */     } 
/*     */     
/* 230 */     SQLQuery queryIc03 = null;
/* 231 */     queryIc03 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004,aac080 aac080,eac073 eac073 from kc05 where aaz265 = (select aaz265 from (select aaz265 from kc05 where aac078 = '" + 
/* 232 */         aac078 + "' order by aaz265 desc) where rownum =1)");
/* 233 */     Object[] objIc03 = (Object[])queryIc03.uniqueResult();
/* 234 */     if (objIc03 != null) {
/* 235 */       if (objIc03[0] != null) {
/* 236 */         outDTO.setAac077(objIc03[0].toString());
/*     */       }
/* 238 */       if (objIc03[1] != null) {
/* 239 */         outDTO.setAac076(objIc03[1].toString());
/*     */       }
/* 241 */       if (objIc03[2] != null) {
/* 242 */         outDTO.setAac079(objIc03[2].toString());
/*     */       }
/* 244 */       if (objIc03[3] != null) {
/* 245 */         outDTO.setAae004(objIc03[3].toString());
/*     */       }
/* 247 */       if (objIc03[4] != null) {
/* 248 */         outDTO.setAac080(objIc03[4].toString());
/*     */       }
/* 250 */       if (objIc03[5] != null) {
/* 251 */         outDTO.setEac073(objIc03[5].toString());
/*     */       }
/*     */     } 
/* 254 */     return outDTO;
/*     */   }
/*     */   
/*     */   public MedTransoutApplyDTO getSIInfo(String aac079) throws AppException {
/* 258 */     MedTransoutApplyDTO outDTO = new MedTransoutApplyDTO();
/* 259 */     HBSession session = HBUtil.getHBSession();
/* 260 */     SQLQuery queryIc03 = null;
/* 261 */     queryIc03 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004,aac080 aac080,eac073 eac073,aac078 aac078,aae013 aae013 from kc05 where aaz265 = (select aaz265 from (select aaz265 from kc05 where aac079 = '" + 
/* 262 */         aac079 + "' order by aaz265 desc) where rownum =1)");
/* 263 */     Object[] objIc03 = (Object[])queryIc03.uniqueResult();
/* 264 */     if (objIc03 != null) {
/* 265 */       if (objIc03[0] != null) {
/* 266 */         outDTO.setAac077(objIc03[0].toString());
/*     */       }
/* 268 */       if (objIc03[1] != null) {
/* 269 */         outDTO.setAac076(objIc03[1].toString());
/*     */       }
/* 271 */       if (objIc03[2] != null) {
/* 272 */         outDTO.setAac079(objIc03[2].toString());
/*     */       }
/* 274 */       if (objIc03[3] != null) {
/* 275 */         outDTO.setAae004(objIc03[3].toString());
/*     */       }
/* 277 */       if (objIc03[4] != null) {
/* 278 */         outDTO.setAac080(objIc03[4].toString());
/*     */       }
/* 280 */       if (objIc03[5] != null) {
/* 281 */         outDTO.setEac073(objIc03[5].toString());
/*     */       }
/* 283 */       if (objIc03[6] != null) {
/* 284 */         outDTO.setAac078(objIc03[6].toString());
/*     */       }
/* 286 */       if (objIc03[7] != null) {
/* 287 */         outDTO.setAae013(objIc03[7].toString());
/*     */       }
/*     */     } 
/* 290 */     return outDTO;
/*     */   }
/*     */   
/*     */   public void updateKc51(Long aac001) throws AppException {
/* 294 */     HBSession sess = HBUtil.getHBSession();
/* 295 */     Query query = sess.createQuery("from Kc51 a where a.aac001=:aac001 order by a.aae030 desc").setLong("aac001", aac001.longValue());
/* 296 */     if (query.list().size() > 0) {
/* 297 */       Kc51 kc51 = query.list().get(0);
/* 298 */       kc51.setAae100("0");
/* 299 */       sess.update(kc51);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Kc05 getKc05() {
/* 305 */     return this.kc05;
/*     */   }
/*     */   
/*     */   public void setKc05(Kc05 kc05) {
/* 309 */     this.kc05 = kc05;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\MedTransoutApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
