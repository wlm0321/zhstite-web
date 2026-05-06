/*     */ package WEB.com.insigma.siis.local.business.xianshangylzy.xsydylzcsq;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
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
/*     */ import com.insigma.siis.local.business.xianshangylzy.xsydylzcsq.MedTransoutApplyDTO;
/*     */ import com.insigma.siis.local.business.xianshangylzy.xsydylzcsq.MedicalAccountInterfaceBS;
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
/*     */ 
/*     */ 
/*     */ public class MedTransoutApplyEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private MedTransoutApplyDTO medTransoutApplyDTO;
/*     */   private Kc05 kc05;
/*     */   
/*     */   public void audit() throws AppException {
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     if (this.kc05 != null) {
/*  61 */       Ac02 ac02 = (Ac02)sess.load(Ac02.class, this.kc05.getAaz159());
/*  62 */       HashMap hp = MedicalAccountBS.computeMedAccount(this.kc05.getAac001(), ac02.getAae140());
/*  63 */       Double principal_d = (Double)hp.get("principal_d");
/*  64 */       Double principal_l = (Double)hp.get("principal_l");
/*     */       
/*  66 */       DecimalFormat df = new DecimalFormat(".##");
/*  67 */       Double principal = Double.valueOf(df.format(principal_d.doubleValue() + principal_l.doubleValue()));
/*     */       
/*  69 */       Double interest = (Double)hp.get("interest");
/*  70 */       MedicalAccountBS.medAccountDraw(this.kc05.getAac001(), ac02.getAae140(), 
/*  71 */           "019", principal, interest, this.kc05.getAaz308());
/*  72 */       SysCal sysCal = new SysCal();
/*  73 */       OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/*  74 */       PersonPublicBS perBs = new PersonPublicBS();
/*  75 */       PersonPublicDTO perDto = perBs.findPersonInfo(this.kc05.getAac001());
/*  76 */       SaveOrgInsDTO orgDto = orgBs.getInfoByAaz001(this.kc05.getAaz001());
/*  77 */       AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/*  78 */       if (this.kc05.getAkc111().doubleValue() == 0.0D) {
/*     */         return;
/*     */       }
/*  81 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, this.kc05.getAaz002());
/*  82 */       dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/*  83 */       mp.setAaa121(ae02.getAaa121());
/*  84 */       mp.setAac001(this.kc05.getAac001());
/*  85 */       mp.setAae002(sysCal.getOpym());
/*  86 */       mp.setAae008(this.kc05.getAac080());
/*  87 */       mp.setAae009(this.kc05.getEac073());
/*  88 */       mp.setAae010(this.kc05.getAac078());
/*  89 */       mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  90 */       mp.setAae145("21");
/*  91 */       mp.setAaz001(this.kc05.getAaz001());
/*  92 */       mp.setAaz002(this.kc05.getAaz002());
/*  93 */       mp.setEad031(this.kc05.getAkc111());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 101 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(dto);
/* 102 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp_lx = new AccountJsonObjectDTO.FinancePara(dto);
/* 103 */       if (ac02.getEac070() != null && (ac02.getEac070().equalsIgnoreCase("1") || ac02.getEac070().equalsIgnoreCase("2"))) {
/* 104 */         fp_bj.setAaa157("202346");
/*     */       } else {
/* 106 */         fp_bj.setAaa157("202336");
/*     */       } 
/* 108 */       fp_bj.setEad018(this.kc05.getAae019());
/*     */       
/* 110 */       List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/* 111 */       fpLst.add(fp_bj);
/* 112 */       if (this.kc05.getAae239() != null && !this.kc05.getAae239().equals("0")) {
/* 113 */         fp_lx.setAaa157("202336");
/* 114 */         fp_lx.setEad018(this.kc05.getAae239());
/* 115 */         fpLst.add(fp_lx);
/*     */       } 
/*     */       
/* 118 */       dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/* 119 */       bp.setAac003(perDto.getAac003());
/* 120 */       bp.setAab004(orgDto.getAab004());
/* 121 */       bp.setAaz159(this.kc05.getAaz159());
/* 122 */       bp.setAab001(orgDto.getAab001());
/* 123 */       bp.setEac001(perDto.getEac001());
/* 124 */       bp.setAab019(orgDto.getAab019());
/* 125 */       bp.setAab020(orgDto.getAab020());
/* 126 */       bp.setAaa121("A20024");
/* 127 */       dto.setBillOfDocumentPara(bp);
/* 128 */       dto.setFinanceParaLst(fpLst);
/* 129 */       dto.setMainInfoPara(mp);
/* 130 */       String backMsg = MedicalAccountInterfaceBS.medicalAccountCollectApply(dto);
/* 131 */       JSONObject jObj = JSONObject.fromObject(backMsg);
/* 132 */       if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0")) {
/* 133 */         Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/* 134 */         this.kc05.setEad001(ead001);
/* 135 */         sess.update(this.kc05);
/*     */       } else {
/* 137 */         throw new AppException(jObj.getString("rv_msg"));
/*     */       } 
/*     */ 
/*     */       
/* 141 */       Query query = HBUtil.getHBSession().createQuery("from Ac43 a where a.aac001=:aac001 and aae140='20' and eac002='0' and aae017='0' and (aaa121 in ('A10020','A10025') or aaa115 in ('009','010')) and aae078='1'");
/*     */       
/* 143 */       query.setLong("aac001", this.kc05.getAac001().longValue());
/* 144 */       List<Ac43> ac43Lst = query.list();
/* 145 */       if (ac43Lst.size() > 0) {
/* 146 */         for (int j = 0; j < ac43Lst.size(); j++) {
/* 147 */           Ac43 ac43 = new Ac43();
/* 148 */           ac43 = ac43Lst.get(j);
/* 149 */           ac43.setAae017("2");
/* 150 */           sess.update(ac43);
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
/* 163 */     HBSession sess = HBUtil.getHBSession();
/* 164 */     Query query = sess.createQuery("from Kc05 a where a.aaz308=:aaz308");
/* 165 */     query.setLong("aaz308", aaz308.longValue());
/* 166 */     List<Kc05> kc05Lst = query.list();
/* 167 */     if (kc05Lst.size() > 0) {
/* 168 */       this.kc05 = kc05Lst.get(0);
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
/* 180 */     HBSession sess = HBUtil.getHBSession();
/* 181 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 182 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 183 */     eventDto.setAaz002(this.medTransoutApplyDTO.getAaz002());
/* 184 */     eventDto.setAaz309("AC27");
/*     */ 
/*     */     
/*     */     try {
/* 188 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 189 */     } catch (Exception e) {
/* 190 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 192 */     Long aaz265 = new Long(HBUtil.getSequence("SQ_AAZ265"));
/* 193 */     Ac27 ac27 = new Ac27();
/* 194 */     Kc05 kc05 = new Kc05();
/* 195 */     CopyIgnoreProperty.copy(this.medTransoutApplyDTO, ac27);
/* 196 */     ac27.setAaz308(aaz308);
/* 197 */     ac27.setAae035(DateUtil.sysDateToNum());
/* 198 */     sess.save(ac27);
/*     */     
/* 200 */     CopyIgnoreProperty.copy(this.medTransoutApplyDTO, kc05);
/*     */     
/* 202 */     kc05.setAae033(Long.valueOf(bs.findlasttime(this.medTransoutApplyDTO.getAaz159()) + "20"));
/* 203 */     kc05.setAaz265(aaz265);
/* 204 */     kc05.setAaz308(aaz308);
/* 205 */     sess.save(kc05);
/* 206 */     updateKc51(kc05.getAac001());
/*     */     
/* 208 */     return null;
/*     */   }
/*     */   
/*     */   public MedTransoutApplyDTO getMedTransoutApplyDTO() {
/* 212 */     return this.medTransoutApplyDTO;
/*     */   }
/*     */   
/*     */   public void setMedTransoutApplyDTO(MedTransoutApplyDTO medTransoutApplyDTO) {
/* 216 */     this.medTransoutApplyDTO = medTransoutApplyDTO;
/*     */   }
/*     */   
/*     */   public MedTransoutApplyDTO getTransinformation(String aac078) throws AppException {
/* 220 */     MedTransoutApplyDTO outDTO = new MedTransoutApplyDTO();
/* 221 */     HBSession session = HBUtil.getHBSession();
/* 222 */     SQLQuery query = null;
/* 223 */     query = session.createSQLQuery("select aae008 aac080,aae009 eac073 from ad11 where ead001 = (select ead001 from (select ead001 from ad11 where aae010 = '" + 
/* 224 */         aac078 + "' order by ead001 desc) where rownum =1)");
/* 225 */     Object[] obj = (Object[])query.uniqueResult();
/* 226 */     if (obj != null) {
/* 227 */       if (obj[0] != null) {
/* 228 */         outDTO.setAac080(obj[0].toString());
/*     */       }
/* 230 */       if (obj[1] != null) {
/* 231 */         outDTO.setEac073(obj[1].toString());
/*     */       }
/*     */     } 
/*     */     
/* 235 */     SQLQuery queryIc03 = null;
/* 236 */     queryIc03 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004,aac080 aac080,eac073 eac073 from kc05 where aaz265 = (select aaz265 from (select aaz265 from kc05 where aac078 = '" + 
/* 237 */         aac078 + "' order by aaz265 desc) where rownum =1)");
/* 238 */     Object[] objIc03 = (Object[])queryIc03.uniqueResult();
/* 239 */     if (objIc03 != null) {
/* 240 */       if (objIc03[0] != null) {
/* 241 */         outDTO.setAac077(objIc03[0].toString());
/*     */       }
/* 243 */       if (objIc03[1] != null) {
/* 244 */         outDTO.setAac076(objIc03[1].toString());
/*     */       }
/* 246 */       if (objIc03[2] != null) {
/* 247 */         outDTO.setAac079(objIc03[2].toString());
/*     */       }
/* 249 */       if (objIc03[3] != null) {
/* 250 */         outDTO.setAae004(objIc03[3].toString());
/*     */       }
/* 252 */       if (objIc03[4] != null) {
/* 253 */         outDTO.setAac080(objIc03[4].toString());
/*     */       }
/* 255 */       if (objIc03[5] != null) {
/* 256 */         outDTO.setEac073(objIc03[5].toString());
/*     */       }
/*     */     } 
/* 259 */     return outDTO;
/*     */   }
/*     */   
/*     */   public MedTransoutApplyDTO getSIInfo(String aac079) throws AppException {
/* 263 */     MedTransoutApplyDTO outDTO = new MedTransoutApplyDTO();
/* 264 */     HBSession session = HBUtil.getHBSession();
/* 265 */     SQLQuery queryIc03 = null;
/* 266 */     queryIc03 = session.createSQLQuery("select aac077 aac077,aac076 aac076,aac079 aac079,aae004 aae004,aac080 aac080,eac073 eac073,aac078 aac078,aae013 aae013 from kc05 where aaz265 = (select aaz265 from (select aaz265 from kc05 where aac079 = '" + 
/* 267 */         aac079 + "' order by aaz265 desc) where rownum =1)");
/* 268 */     Object[] objIc03 = (Object[])queryIc03.uniqueResult();
/* 269 */     if (objIc03 != null) {
/* 270 */       if (objIc03[0] != null) {
/* 271 */         outDTO.setAac077(objIc03[0].toString());
/*     */       }
/* 273 */       if (objIc03[1] != null) {
/* 274 */         outDTO.setAac076(objIc03[1].toString());
/*     */       }
/* 276 */       if (objIc03[2] != null) {
/* 277 */         outDTO.setAac079(objIc03[2].toString());
/*     */       }
/* 279 */       if (objIc03[3] != null) {
/* 280 */         outDTO.setAae004(objIc03[3].toString());
/*     */       }
/* 282 */       if (objIc03[4] != null) {
/* 283 */         outDTO.setAac080(objIc03[4].toString());
/*     */       }
/* 285 */       if (objIc03[5] != null) {
/* 286 */         outDTO.setEac073(objIc03[5].toString());
/*     */       }
/* 288 */       if (objIc03[6] != null) {
/* 289 */         outDTO.setAac078(objIc03[6].toString());
/*     */       }
/* 291 */       if (objIc03[7] != null) {
/* 292 */         outDTO.setAae013(objIc03[7].toString());
/*     */       }
/*     */     } 
/* 295 */     return outDTO;
/*     */   }
/*     */   
/*     */   public void updateKc51(Long aac001) throws AppException {
/* 299 */     HBSession sess = HBUtil.getHBSession();
/* 300 */     Query query = sess.createQuery("from Kc51 a where a.aac001=:aac001 order by a.aae030 desc").setLong("aac001", aac001.longValue());
/* 301 */     if (query.list().size() > 0) {
/* 302 */       Kc51 kc51 = query.list().get(0);
/* 303 */       kc51.setAae100("0");
/* 304 */       sess.update(kc51);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Kc05 getKc05() {
/* 310 */     return this.kc05;
/*     */   }
/*     */   
/*     */   public void setKc05(Kc05 kc05) {
/* 314 */     this.kc05 = kc05;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\xianshangylzy\xsydylzcsq\MedTransoutApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
