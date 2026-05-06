/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.CommonAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BalanceBillBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SpecialrepayableDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterface;
/*     */ import com.insigma.siis.local.business.zerobalance.FinanceTradeInterfaceDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class SpecialrepayableBS
/*     */   extends BSSupport
/*     */ {
/*     */   private CommonAudit common;
/*     */   private List<CommonAudit> list;
/*     */   private SpecialrepayableDTO dto;
/*     */   
/*     */   public SpecialrepayableDTO getDto() {
/*  42 */     return this.dto;
/*     */   }
/*     */   
/*     */   public void setDto(SpecialrepayableDTO dto) {
/*  46 */     this.dto = dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public CommonAudit getCommon() {
/*  51 */     return this.common;
/*     */   }
/*     */   
/*     */   public void setCommon(CommonAudit common) {
/*  55 */     this.common = common;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save() throws AppException {
/*  64 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  65 */     eventDto.setAaz002(this.dto.getAaz002());
/*  66 */     eventDto.setAaz309("CAudit");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  71 */     Long aaz308 = null;
/*     */     try {
/*  73 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  74 */     } catch (Exception e) {
/*  75 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  79 */     this.common.setAaz308(aaz308);
/*  80 */     this.common.setAac001(this.dto.getAac001());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  87 */     sess.save(this.common);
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  99 */     HBSession sess = HBUtil.getHBSession();
/* 100 */     Query query = sess.createQuery("from CommonAudit b where b.aaz308 in (select a.aaz308 from Aa50 a where a.aaz002 =:aaz002 and a.aaz309='CAudit') order by b.aaz308 asc");
/*     */     
/* 102 */     query.setLong("aaz002", aaz002.longValue());
/* 103 */     List<CommonAudit> auditLst = query.list();
/* 104 */     String jsonchan = "";
/* 105 */     Long aaz308 = null;
/* 106 */     for (int i = 0; i < auditLst.size(); i++) {
/* 107 */       CommonAudit audit = auditLst.get(i);
/* 108 */       jsonchan = String.valueOf(jsonchan) + audit.getJsonchan();
/* 109 */       aaz308 = audit.getAaz308();
/*     */     } 
/* 111 */     JSONArray jList = JSONArray.fromObject(jsonchan);
/* 112 */     com.insigma.siis.local.business.fundcollect.bs.SpecialrepayableBS bs = new com.insigma.siis.local.business.fundcollect.bs.SpecialrepayableBS();
/* 113 */     Long eaz035 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAZ035")));
/* 114 */     List<Ac43> list_old = new ArrayList<Ac43>();
/* 115 */     List<Ac43> list_med = new ArrayList<Ac43>();
/* 116 */     for (int j = 0; j < jList.size(); j++) {
/* 117 */       JSONObject jObj = jList.getJSONObject(j);
/* 118 */       Ac43 ac43 = bs.saveSpecialrepayable(jObj, aaz308, eaz035);
/* 119 */       if (Integer.valueOf(ac43.getAae140()).intValue() < 20)
/* 120 */         list_old.add(ac43); 
/* 121 */       if (Integer.valueOf(ac43.getAae140()).intValue() > 19 && Integer.valueOf(ac43.getAae140()).intValue() < 30 && Integer.valueOf(ac43.getAae140()).intValue() != 21)
/* 122 */         list_med.add(ac43); 
/*     */     } 
/* 124 */     BalanceBillBS billBS = new BalanceBillBS();
/* 125 */     String aaa121 = "A20046";
/* 126 */     SysCal syscal = new SysCal();
/* 127 */     Long aae002 = syscal.getOpym();
/* 128 */     String eaz133 = jList.getJSONObject(0).getString("eaz133");
/* 129 */     String eaa035 = jList.getJSONObject(0).getString("eaa035");
/* 130 */     String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 131 */     billBS.creatBalanceBill(eaz035, aaa121, aae002, username, eaz133);
/* 132 */     if (eaa035.equals("2")) {
/* 133 */       billBS.atifycollectPeson(eaz035, eaz133, username);
/*     */     }
/*     */     
/* 136 */     FinanceTradeInterface ftce = new FinanceTradeInterface();
/* 137 */     List<FinanceTradeInterfaceDTO> ftdtolist = new ArrayList<FinanceTradeInterfaceDTO>();
/* 138 */     Long aac001 = Long.valueOf(0L);
/* 139 */     query = sess.createQuery("from Ab10 a where a.eaz035=:eaz035 and a.ead001<>0 and a.aab033='3'").setLong("eaz035", eaz035.longValue());
/* 140 */     List<Ab10> list = query.list();
/* 141 */     for (Ab10 ab10 : list) {
/* 142 */       FinanceTradeInterfaceDTO dto = new FinanceTradeInterfaceDTO();
/* 143 */       dto.setEad001(ab10.getEad001());
/* 144 */       dto.setFlag("0");
/* 145 */       ftdtolist.add(dto);
/* 146 */       aac001 = ab10.getAac001();
/*     */     } 
/* 148 */     if (list.size() >= 1) {
/* 149 */       ftce.FinanceCZ615Trade(aac001, Long.valueOf(0L), ftdtolist, "090001");
/*     */     }
/*     */     
/* 152 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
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
/*     */   public Ac43 saveSpecialrepayable(JSONObject jObj, Long aaz308, Long eaz035) throws AppException {
/* 183 */     HBSession sess = HBUtil.getHBSession();
/* 184 */     String aaa121 = "A20046";
/* 185 */     Long aaz223 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ223")));
/*     */     
/* 187 */     Ac43 ac43 = new Ac43();
/* 188 */     ac43.setAaz223(aaz223);
/* 189 */     ac43.setEaz035(eaz035);
/* 190 */     ac43.setAaa027("330400");
/* 191 */     ac43.setAaa115("8");
/* 192 */     ac43.setEaz137(jObj.getString("eaz137"));
/* 193 */     ac43.setAae140(jObj.getString("aae140"));
/* 194 */     ac43.setEac003(Long.valueOf(jObj.getLong("eac003")));
/* 195 */     ac43.setAic020(Double.valueOf(jObj.getDouble("aic020")));
/* 196 */     ac43.setAae020(Double.valueOf(jObj.getDouble("aae020")));
/* 197 */     ac43.setAae021(Double.valueOf(jObj.getDouble("aae021")));
/* 198 */     ac43.setAae022(Double.valueOf(jObj.getDouble("aae022")));
/* 199 */     ac43.setAae023(Double.valueOf(jObj.getDouble("aae023")));
/* 200 */     ac43.setAae024(Double.valueOf(jObj.getDouble("aae024")));
/* 201 */     ac43.setAae025(Double.valueOf(jObj.getDouble("aae025")));
/* 202 */     ac43.setAae026(Double.valueOf(jObj.getDouble("aae026")));
/* 203 */     ac43.setAae027(Double.valueOf(jObj.getDouble("aae027")));
/* 204 */     ac43.setAae028(Double.valueOf(jObj.getDouble("aae028")));
/* 205 */     ac43.setAae029(Double.valueOf(jObj.getDouble("aae029")));
/* 206 */     ac43.setAae058(Double.valueOf(jObj.getDouble("aae020") + jObj.getDouble("aae022") + jObj.getDouble("aae024") + jObj.getDouble("aae026") + jObj.getDouble("aae028")));
/* 207 */     ac43.setEaz058(new Long(0L));
/* 208 */     ac43.setAae003(Long.valueOf(jObj.getLong("aae003")));
/* 209 */     ac43.setAab033(jObj.getString("aab033"));
/* 210 */     ac43.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 211 */     ac43.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 212 */     ac43.setAaz157(Long.valueOf(jObj.getLong("aaz157")));
/* 213 */     ac43.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/* 214 */     ac43.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/* 215 */     ac43.setEac002("0");
/* 216 */     ac43.setAae017("0");
/* 217 */     ac43.setEzd001(jObj.getString("ezd001"));
/* 218 */     ac43.setAae078("0");
/* 219 */     ac43.setAaz308(aaz308);
/* 220 */     ac43.setAaa121(aaa121);
/* 221 */     SysCal syscal = new SysCal();
/* 222 */     Long aae002 = syscal.getOpym();
/*     */     
/* 224 */     ac43.setAae002(aae002);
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
/* 240 */     sess.save(ac43);
/* 241 */     sess.flush();
/*     */     
/* 243 */     return ac43;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SpecialrepayableDTO getEaz137(Long aac001) throws AppException {
/* 249 */     HBSession sess = HBUtil.getHBSession();
/* 250 */     SpecialrepayableDTO dto = new SpecialrepayableDTO();
/* 251 */     Query query = sess.createQuery("from Ac25 a where a.aac001=:aac001");
/* 252 */     query.setLong("aac001", aac001.longValue());
/* 253 */     List<Ac25> ac25Lst = query.list();
/*     */     
/* 255 */     Query queryAc20 = sess.createQuery("from Ac20 a where a.aac001=:aac001");
/* 256 */     queryAc20.setLong("aac001", aac001.longValue());
/* 257 */     List<Ac20> ac20Lst = queryAc20.list();
/* 258 */     if (ac25Lst.size() > 0) {
/* 259 */       Ac25 ac25 = ac25Lst.get(0);
/* 260 */       Ac20 ac20 = ac20Lst.get(0);
/* 261 */       String eaz137 = null;
/* 262 */       String aac031 = null;
/* 263 */       aac031 = ac25.getAac031();
/* 264 */       if (aac031 == "1") {
/* 265 */         eaz137 = "1";
/* 266 */         dto.setEaz137(eaz137);
/*     */       } else {
/* 268 */         dto.setEaz137("0");
/*     */       } 
/* 270 */     } else if (ac20Lst.size() > 0) {
/* 271 */       Ac20 ac20 = ac20Lst.get(0);
/* 272 */       String eaz137 = null;
/* 273 */       String aae140 = null;
/* 274 */       aae140 = ac20.getAae140();
/* 275 */       if (aae140 == "22" || aae140 == "23") {
/* 276 */         eaz137 = "1";
/* 277 */         dto.setEaz137(eaz137);
/*     */       } else {
/* 279 */         dto.setEaz137("0");
/*     */       } 
/*     */     } 
/* 282 */     return dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\SpecialrepayableBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
