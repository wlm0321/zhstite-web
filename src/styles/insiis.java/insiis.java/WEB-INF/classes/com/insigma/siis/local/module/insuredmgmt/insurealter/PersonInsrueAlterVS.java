/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurealter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsueAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealter.PersonInsrueAlterDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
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
/*     */ public class PersonInsrueAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Boolean checkPersonIsRetireOrNot(Long aac001) throws AppException {
/*  55 */     String hql = "from Ac02 a where a.eac070 in ('1','2') and a.aae140 not in ('12','13','14') and a.aac001=" + aac001;
/*  56 */     List<Ac02> ac02Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/*  57 */     if (ac02Lst.size() > 0) {
/*  58 */       return Boolean.valueOf(false);
/*     */     }
/*  60 */     return Boolean.valueOf(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getUnitsInfo(Long aac001) throws AppException {
/*  70 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  71 */     return bs.getUnitsInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac20DTO> findPersonInsureInfo(Long aac001, Long aaz001) throws AppException {
/*  82 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  83 */     return bs.findAlterInsure(aac001, aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsureDTO> checkUnitsInsureStatetwo(Long aaz001, String list1Data) throws AppException {
/*  94 */     JSONArray ac01List = JSONArray.fromObject(list1Data);
/*  95 */     List<InsureDTO> insuredto = new ArrayList<InsureDTO>();
/*  96 */     for (int i = 0; i < ac01List.size(); i++) {
/*  97 */       InsureDTO dto = new InsureDTO();
/*  98 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  99 */       boolean checked = jObj.getBoolean("check");
/* 100 */       if (checked) {
/* 101 */         if (jObj.containsKey("aae140")) {
/* 102 */           dto.setAae140(jObj.getString("aae140"));
/*     */         }
/* 104 */         if (jObj.containsKey("aaz289")) {
/* 105 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/*     */         }
/* 107 */         if (jObj.containsKey("ezd001")) {
/* 108 */           dto.setEzd001(jObj.getString("ezd001"));
/*     */         }
/* 110 */         insuredto.add(dto);
/*     */       } 
/*     */     } 
/* 113 */     List<InsureDTO> list = new ArrayList<InsureDTO>();
/* 114 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 115 */     if (insuredto != null && !insuredto.isEmpty()) {
/* 116 */       for (int j = 0; j < insuredto.size(); j++) {
/* 117 */         String aae140 = ((InsureDTO)insuredto.get(j)).getAae140();
/* 118 */         Long aaz289 = ((InsureDTO)insuredto.get(j)).getAaz289();
/* 119 */         String ezd001 = ((InsureDTO)insuredto.get(j)).getEzd001();
/* 120 */         List<InsureDTO> insurelist = bs.getUnitsInfo(aaz001, aae140, aaz289, ezd001);
/* 121 */         if (insurelist != null && !insurelist.isEmpty())
/* 122 */           list.addAll(insurelist); 
/*     */       } 
/*     */     } else {
/* 125 */       throw new AppException("娌℃湁瑕佸彉鏇寸殑闄╃");
/*     */     } 
/* 127 */     if (list != null && !list.isEmpty()) {
/* 128 */       return list;
/*     */     }
/* 130 */     throw new AppException("鍗曚綅鏃犲叾浠栭櫓绉嶇被鍨嬪湪淇濓紒");
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void AlterSave(PersonInsrueAlterDTO savedto) throws AppException {
/* 136 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 137 */     logDto.setAaa121("A90109");
/* 138 */     Long aaz002 = null;
/*     */     try {
/* 140 */       aaz002 = BusinessLogBS.initializeBusLog("A90109", "1");
/* 141 */     } catch (Exception e) {
/* 142 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 144 */     savedto.setAaz002(aaz002);
/* 145 */     PersonInsueAlterEventBS bs = new PersonInsueAlterEventBS();
/* 146 */     bs.save(savedto);
/* 147 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 163 */     HBSession session = HBUtil.getHBSession();
/* 164 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 165 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 166 */     SysCal syscal = new SysCal();
/* 167 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 168 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 169 */     PersonInsueAlterEventBS eventbs = new PersonInsueAlterEventBS();
/* 170 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 171 */     query.setLong("aaz002", aaz002.longValue());
/* 172 */     List<Aa50> listAa50 = query.list();
/* 173 */     if (listAa50.size() <= 0) {
/* 174 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 176 */     for (int i = 0; i < listAa50.size(); i++) {
/* 177 */       Aa50 aa50 = listAa50.get(i);
/* 178 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 179 */         eventbs.load(aa50.getAaz308());
/* 180 */       } else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 181 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 182 */         Ac02DTO ac02 = new Ac02DTO();
/* 183 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 184 */         ac02.setEaz132("1");
/* 185 */         ac02.setAac008("1");
/* 186 */         ac02.setAae031(ac21.getAae030());
/* 187 */         list_ac02.add(ac02);
/* 188 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 189 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 190 */         Ac20DTO ac20 = new Ac20DTO();
/* 191 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 192 */         ac20.setEaz132("1");
/* 193 */         ac20.setAac031("1");
/* 194 */         ac20.setAae031(ac22.getAae030());
/* 195 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 200 */     eventbs.audit(aaz002);
/* 201 */     session.flush();
/*     */     
/* 203 */     eventbs.audit(aaz002, list_ac02, list_ac20);
/*     */     
/* 205 */     session.flush();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 213 */       CallableStatement proc = session.connection().prepareCall(
/* 214 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 215 */       proc.setLong(1, aaz002.longValue());
/* 216 */       proc.setLong(2, syscal.getOpym().longValue());
/* 217 */       proc.setString(3, "0");
/* 218 */       proc.setString(4, aae011);
/* 219 */       proc.registerOutParameter(5, 4);
/* 220 */       proc.registerOutParameter(6, 12);
/* 221 */       proc.execute();
/* 222 */       int return_ret = proc.getInt(5);
/* 223 */       String return_msg = proc.getString(6);
/* 224 */       proc.close();
/* 225 */       if (return_ret == -1) {
/* 226 */         throw new AppException(return_msg);
/*     */       }
/* 228 */     } catch (Exception e) {
/* 229 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 232 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 233 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurealter\PersonInsrueAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
