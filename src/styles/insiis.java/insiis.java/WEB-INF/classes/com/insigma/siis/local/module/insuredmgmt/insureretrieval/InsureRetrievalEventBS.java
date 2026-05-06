/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insureretrieval;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldAgeAccountInterfaceBS;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic54;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac28;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac38;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ic03;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insureretrieval.InsureRetrievalDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class InsureRetrievalEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Ic03 ic03;
/*     */   
/*     */   public Object save(InsureRetrievalDTO dto) throws AppException {
/*     */     Long aaz308;
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  65 */     SysCal syscal = new SysCal();
/*  66 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  67 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  68 */     eventDto.setAaz002(dto.getAaz002());
/*  69 */     eventDto.setAaz309("AC28");
/*     */     
/*     */     try {
/*  72 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  73 */     } catch (Exception e) {
/*  74 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/*  77 */     Query query = HBUtil.getHBSession().createQuery(" from Ac02 a where a.aac001=:aac001 and a.aae140='10'");
/*  78 */     query.setLong("aac001", dto.getAac001().longValue());
/*  79 */     List<Ac02> ac02lst = query.list();
/*  80 */     if (ac02lst != null && !ac02lst.isEmpty()) {
/*  81 */       sess.delete(ac02lst.get(0));
/*     */     }
/*  83 */     sess.flush();
/*     */     
/*  85 */     Query query_2 = HBUtil.getHBSession().createQuery(" from Ac20 a where a.aac001=:aac001 and a.aae140='10'");
/*  86 */     query_2.setLong("aac001", dto.getAac001().longValue());
/*  87 */     List<Ac20> ac20lst = query_2.list();
/*  88 */     if (ac20lst != null && !ac20lst.isEmpty()) {
/*  89 */       sess.delete(ac20lst.get(0));
/*     */     }
/*  91 */     sess.flush();
/*     */     
/*  93 */     Ac02 ac02 = new Ac02();
/*  94 */     Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/*  95 */     ac02.setAaz159(aaz159);
/*  96 */     ac02.setAaz308(aaz308);
/*  97 */     ac02.setEaz132("1");
/*  98 */     ac02.setAaa027("330400");
/*  99 */     ac02.setAac001(dto.getAac001());
/* 100 */     ac02.setAae140("10");
/* 101 */     ac02.setAae030(syscal.getOpym());
/* 102 */     ac02.setAic001(Long.valueOf(0L));
/* 103 */     ac02.setAac033(syscal.getOpym());
/* 104 */     ac02.setAae206(syscal.getOpym());
/* 105 */     ac02.setEac070("0");
/* 106 */     ac02.setAac008("1");
/* 107 */     ac02.setAab050(syscal.getOpym());
/* 108 */     ac02.setAae011(name);
/* 109 */     ac02.setAae036(HBUtil.getSysdate());
/* 110 */     ac02.setEac086("1");
/* 111 */     ac02.setAae002(syscal.getOpym());
/* 112 */     sess.save(ac02);
/* 113 */     sess.flush();
/*     */     
/* 115 */     Ac20 ac20 = new Ac20();
/* 116 */     ac20.setAaz157(Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 117 */     ac20.setAaz159(aaz159);
/* 118 */     ac20.setAaz308(aaz308);
/* 119 */     ac20.setEaz132("1");
/* 120 */     ac20.setAaa027("330400");
/* 121 */     ac20.setAaz001(Long.valueOf(12172L));
/* 122 */     ac20.setAac001(dto.getAac001());
/* 123 */     ac20.setAae140("10");
/* 124 */     ac20.setEac066("10");
/* 125 */     ac20.setAac013("2");
/* 126 */     ac20.setAaz289(Long.valueOf("1001"));
/* 127 */     ac20.setAab033("2");
/* 128 */     ac20.setAae030(syscal.getOpym());
/* 129 */     ac20.setAic020(Double.valueOf(370.37D));
/* 130 */     ac20.setAac031("3");
/* 131 */     ac20.setAae011(name);
/* 132 */     ac20.setAae036(HBUtil.getSysdate());
/* 133 */     ac20.setEzd001("00");
/* 134 */     ac20.setAae002(syscal.getOpym());
/* 135 */     sess.save(ac20);
/* 136 */     sess.flush();
/*     */     
/* 138 */     Ac28 ac28 = new Ac28();
/* 139 */     ac28.setAaz159(aaz159);
/* 140 */     ac28.setAae160("00");
/* 141 */     ac28.setAaz308(aaz308);
/* 142 */     ac28.setAae035(DateUtil.sysDateToNum());
/* 143 */     sess.save(ac28);
/*     */ 
/*     */     
/* 146 */     Ic03 ic03 = new Ic03();
/* 147 */     ic03.setAaz259(Long.valueOf(HBUtil.getSequence("SQ_AAZ259")));
/* 148 */     ic03.setAaz308(aaz308);
/* 149 */     ic03.setEad001(Long.valueOf(0L));
/* 150 */     ic03.setEac071("5");
/* 151 */     ic03.setAaz001(Long.valueOf(12172L));
/* 152 */     ic03.setAac001(dto.getAac001());
/* 153 */     ic03.setAaz002(dto.getAaz002());
/* 154 */     ic03.setAaz159(aaz159);
/* 155 */     ic03.setAae011(name);
/* 156 */     ic03.setAae036(HBUtil.getSysdate());
/* 157 */     ic03.setAic099(dto.getEac028());
/* 158 */     ic03.setAic334(dto.getAic334());
/* 159 */     sess.save(ic03);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 164 */     JSONArray jList = JSONArray.fromObject(dto.getAccountinData());
/* 165 */     for (int i = 0; i < jList.size(); i++) {
/* 166 */       JSONObject jObj = jList.getJSONObject(i);
/* 167 */       Long eaz097 = new Long(HBUtil.getSequence("SQ_EAZ097"));
/* 168 */       Ic54 ic54 = new Ic54();
/* 169 */       ic54.setEaz097(eaz097);
/* 170 */       ic54.setAae180(Double.valueOf(jObj.getDouble("aae180")));
/* 171 */       ic54.setAaz308(aaz308);
/*     */       
/* 173 */       ic54.setAae041(Long.valueOf(jObj.getLong("aae041")));
/* 174 */       ic54.setAae042(Long.valueOf(jObj.getLong("aae042")));
/* 175 */       ic54.setEae026(Double.valueOf(0.0D));
/* 176 */       ic54.setEic004(Double.valueOf(0.0D));
/* 177 */       ic54.setAae079(syscal.getOpym());
/* 178 */       ic54.setAaa027("330400");
/* 179 */       ic54.setEac003(Long.valueOf((DateUtil.monthsBetween_L(ic54.getAae042(), ic54.getAae041()) + 1)));
/* 180 */       String aab001 = jObj.getString("aab001");
/* 181 */       ic54.setAaz001(upbs.getUnitsId(aab001));
/* 182 */       sess.save(ic54);
/*     */     } 
/*     */ 
/*     */     
/* 186 */     return null;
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
/*     */   public void load(Long aaz308) throws AppException {
/* 198 */     HBSession sess = HBUtil.getHBSession();
/* 199 */     Query query = sess.createQuery("from Ic03 i where i.aaz308=:aaz308");
/* 200 */     query.setLong("aaz308", aaz308.longValue());
/* 201 */     List<Ic03> ic03Lst = query.list();
/* 202 */     if (ic03Lst.size() > 0) {
/* 203 */       this.ic03 = ic03Lst.get(0);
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
/*     */   public void audit(Long aaz308) throws AppException {
/* 217 */     HBSession sess = HBUtil.getHBSession();
/* 218 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 219 */     SysCal syscal = new SysCal();
/* 220 */     Long opym = (new SysCal()).getOpym();
/* 221 */     CallableStatement proc = null;
/*     */     try {
/* 223 */       proc = sess.connection().prepareCall("{ call Personcalculate.p_Oldtransfer(?,?,?,?) }");
/* 224 */       proc.setLong(1, aaz308.longValue());
/* 225 */       proc.setLong(2, opym.longValue());
/* 226 */       proc.registerOutParameter(3, 4);
/* 227 */       proc.registerOutParameter(4, 12);
/* 228 */       proc.execute();
/* 229 */       int ret = proc.getInt(3);
/* 230 */       String msg = proc.getString(4);
/* 231 */       if (ret == -1)
/* 232 */         throw new AppException(msg); 
/* 233 */     } catch (Exception e) {
/* 234 */       throw new AppException("", e);
/*     */     } finally {
/*     */       try {
/* 237 */         proc.close();
/*     */       }
/* 239 */       catch (SQLException e) {
/* 240 */         throw new AppException("", e);
/*     */       } 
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
/* 253 */     if (this.ic03 != null) {
/* 254 */       SysCal sysCal = new SysCal();
/* 255 */       OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/* 256 */       PersonPublicBS perBs = new PersonPublicBS();
/* 257 */       PersonPublicDTO perDto = perBs.findPersonInfo(this.ic03.getAac001());
/* 258 */       SaveOrgInsDTO orgDto = orgBs.getInfoByAaz001(this.ic03.getAaz001());
/* 259 */       AccountJsonObjectDTO dto = new AccountJsonObjectDTO();
/* 260 */       dto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(dto);
/* 261 */       Ae02 ae02 = (Ae02)sess.load(Ae02.class, this.ic03.getAaz002());
/* 262 */       mp.setAaa121(ae02.getAaa121());
/* 263 */       mp.setAac001(this.ic03.getAac001());
/* 264 */       mp.setAae002(sysCal.getOpym());
/* 265 */       mp.setAae008(this.ic03.getAac080());
/* 266 */       mp.setAae009(this.ic03.getEac073());
/* 267 */       mp.setAae010(this.ic03.getAac078());
/* 268 */       mp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 269 */       mp.setAae145("21");
/* 270 */       mp.setAaz001(this.ic03.getAaz001());
/* 271 */       mp.setAaz002(this.ic03.getAaz002());
/* 272 */       mp.setEad031(Double.valueOf(-(this.ic03.getAic099().doubleValue() + this.ic03.getAic334().doubleValue())));
/* 273 */       dto.getClass(); AccountJsonObjectDTO.FinancePara fp = new AccountJsonObjectDTO.FinancePara(dto);
/* 274 */       fp.setAaa157("100011");
/* 275 */       fp.setEad018(Double.valueOf(-(this.ic03.getAic099().doubleValue() + this.ic03.getAic334().doubleValue())));
/* 276 */       List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/* 277 */       fpLst.add(fp);
/* 278 */       dto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(dto);
/* 279 */       bp.setAac003(perDto.getAac003());
/* 280 */       bp.setAab004(orgDto.getAab004());
/* 281 */       bp.setAaz159(this.ic03.getAaz159());
/* 282 */       bp.setAab001(orgDto.getAab001());
/* 283 */       bp.setEac001(perDto.getEac001());
/* 284 */       bp.setAab019(orgDto.getAab019());
/* 285 */       dto.setBillOfDocumentPara(bp);
/* 286 */       dto.setFinanceParaLst(fpLst);
/* 287 */       dto.setMainInfoPara(mp);
/* 288 */       String backMsg = OldAgeAccountInterfaceBS.OldAgeAccountCollectApply(dto);
/* 289 */       JSONObject jObj = JSONObject.fromObject(backMsg);
/* 290 */       if (String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0")) {
/* 291 */         Long ead001 = Long.valueOf(jObj.getLong("ead001"));
/* 292 */         this.ic03.setEad001(ead001);
/* 293 */         sess.update(this.ic03);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 300 */         Ac38 ac38 = new Ac38();
/* 301 */         ac38.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ205")));
/* 302 */         ac38.setAaa121("A21004");
/* 303 */         ac38.setAac001(this.ic03.getAac001());
/* 304 */         ac38.setAae020(Double.valueOf(0.0D));
/* 305 */         ac38.setAae022(Double.valueOf(this.ic03.getAic099().doubleValue() + this.ic03.getAic334().doubleValue()));
/* 306 */         ac38.setEaz035(Long.valueOf(0L));
/* 307 */         ac38.setAaz001(this.ic03.getAaz001());
/* 308 */         ac38.setAae002(syscal.getOpym());
/* 309 */         ac38.setAae078("0");
/* 310 */         ac38.setAae011(name);
/* 311 */         ac38.setEad001(ead001);
/* 312 */         ac38.setAae036(HBUtil.getSysdate());
/* 313 */         sess.save(ac38);
/*     */       
/*     */       }
/*     */       else {
/*     */         
/* 318 */         throw new AppException("璋冪敤璐㈠姟鎺ュ彛鎶ラ敊锛? + jObj.getString("rv_msg"));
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
/*     */   public Long getEaz035(String aaa121, Long aaz308, Long aae002) throws AppException {
/* 331 */     Query query = HBUtil.getHBSession().createQuery(" from Ac43 a where a.aaa121 =:aaa121 and a.aaz308=:aaz308 and a.aae002=:aae002");
/* 332 */     query.setString("aaa121", aaa121);
/* 333 */     query.setLong("aaz308", aaz308.longValue());
/* 334 */     query.setLong("aae002", aae002.longValue());
/* 335 */     List<Ac43> ac43Lst = query.list();
/* 336 */     Long eaz035 = Long.valueOf(0L);
/* 337 */     if (ac43Lst != null && !ac43Lst.isEmpty()) {
/* 338 */       eaz035 = ((Ac43)ac43Lst.get(0)).getEaz035();
/*     */     }
/* 340 */     return eaz035;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insureretrieval\InsureRetrievalEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
