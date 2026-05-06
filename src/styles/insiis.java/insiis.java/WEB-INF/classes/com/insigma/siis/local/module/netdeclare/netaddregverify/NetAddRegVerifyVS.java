/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netaddregverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac23;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.ShuXingAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetAddRegDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetAddRegVerifyBS;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ public class NetAddRegVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getAddRegInfo(String aac001, String cae005) throws AppException {
/*  41 */     NetAddRegVerifyBS bs = new NetAddRegVerifyBS();
/*  42 */     return bs.getAddRegInfo(aac001, cae005);
/*     */   }
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/*  46 */     NetAddRegVerifyBS bs = new NetAddRegVerifyBS();
/*  47 */     return bs.getRegInfo(cae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(NetAddRegDTO dto) throws AppException {
/*  55 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  56 */     logDto.setAaa121("A40005");
/*  57 */     Long aaz002 = null;
/*     */     try {
/*  59 */       aaz002 = BusinessLogBS.initializeBusLog("A40005", "1");
/*  60 */     } catch (Exception e) {
/*  61 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/*  63 */     dto.setAaz002(aaz002);
/*  64 */     NetAddRegVerifyBS bs = new NetAddRegVerifyBS();
/*  65 */     bs.save(dto);
/*     */     
/*  67 */     audit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  71 */     HBSession session = HBUtil.getHBSession();
/*  72 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/*     */ 
/*     */     
/*  75 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/*     */     
/*  77 */     query.setLong("aaz002", aaz002.longValue());
/*  78 */     List<Aa50> listAa50 = query.list();
/*  79 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/*  80 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*  81 */     if (listAa50.size() <= 0) {
/*  82 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/*  84 */     for (int i = 0; i < listAa50.size(); i++) {
/*  85 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/*  87 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/*  88 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/*  89 */         Ac02DTO ac02 = new Ac02DTO();
/*  90 */         CopyEventBeanExtends.copy(ac21, ac02);
/*  91 */         ac02.setEaz132("1");
/*     */         
/*  93 */         ac02.setAac008("1");
/*  94 */         ac02.setAae031(ac21.getAae030());
/*  95 */         list_ac02.add(ac02);
/*     */       }
/*  97 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/*  98 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/*  99 */         Ac20DTO ac20 = new Ac20DTO();
/* 100 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 101 */         ac20.setEaz132("1");
/* 102 */         ac20.setAac031("1");
/* 103 */         ac20.setAae031(ac22.getAae030());
/* 104 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/*     */     
/* 108 */     bs.insuredRelationMaintain(list_ac02, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 109 */     bs.entrustRelationMaintain(list_ac20, ((Ac20DTO)list_ac20.get(0)).getEac066(), (InsuranceRelationInterFace)new InsuranceRelation());
/* 110 */     session.flush();
/*     */     
/* 112 */     SysCal syscal = new SysCal();
/* 113 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     try {
/* 115 */       CallableStatement proc = session.connection().prepareCall(
/* 116 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 117 */       proc.setLong(1, aaz002.longValue());
/* 118 */       proc.setLong(2, syscal.getOpym().longValue());
/* 119 */       proc.setString(3, "0");
/* 120 */       proc.setString(4, aae011);
/* 121 */       proc.registerOutParameter(5, 4);
/* 122 */       proc.registerOutParameter(6, 12);
/* 123 */       proc.execute();
/* 124 */       int return_ret = proc.getInt(5);
/* 125 */       String return_msg = proc.getString(6);
/* 126 */       proc.close();
/* 127 */       if (return_ret == -1) {
/* 128 */         throw new AppException(return_msg);
/*     */       }
/* 130 */     } catch (Exception e) {
/* 131 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/*     */     
/* 134 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 135 */     ShuXingAlterEventBS sxbs = new ShuXingAlterEventBS();
/* 136 */     int h = 0;
/* 137 */     for (int j = 0; j < list_ac20.size(); j++) {
/* 138 */       if (((Ac20DTO)list_ac20.get(j)).getAae140().substring(0, 1).equals("2")) {
/* 139 */         h = 1;
/*     */         break;
/*     */       } 
/*     */     } 
/* 143 */     if (h == 1) {
/* 144 */       Long time = Long.valueOf(String.valueOf(String.valueOf(syscal.getOpym())) + "01");
/* 145 */       List<Long> Lst = new ArrayList<Long>();
/* 146 */       for (int k = 0; k < list_ac20.size(); k++) {
/* 147 */         Long aac001 = ((Ac20DTO)list_ac20.get(k)).getAac001();
/* 148 */         if (Lst == null || Lst.isEmpty()) {
/* 149 */           Lst.add(aac001);
/* 150 */           PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 151 */           Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */           
/* 154 */           String eac070 = "0";
/* 155 */           Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 156 */           query_ac02.setLong("aac001", aac001.longValue());
/* 157 */           List<Ac02> ac02Lst = query_ac02.list();
/* 158 */           if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 159 */             Ac02 ac02 = ac02Lst.get(0);
/* 160 */             eac070 = ac02.getEac070();
/*     */           } 
/*     */           
/* 163 */           String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 164 */           if (!flag.equalsIgnoreCase("false")) {
/*     */             String akc021;
/* 166 */             Ac23 ac23 = new Ac23();
/* 167 */             ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 168 */             ac23.setAaz002(aaz002);
/* 169 */             ac23.setAac001(aac001);
/* 170 */             ac23.setEac159(Long.valueOf(flag));
/* 171 */             ac23.setEad164("0");
/* 172 */             ac23.setAae030(syscal.getOpym());
/* 173 */             session.save(ac23);
/*     */             try {
/* 175 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(1L));
/* 176 */             } catch (Exception e) {
/* 177 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 179 */             sxbs.audit3(aac001, akc021);
/*     */           } else {
/*     */             String akc021; try {
/* 182 */               akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 183 */             } catch (Exception e) {
/* 184 */               throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */             } 
/* 186 */             sxbs.audit3(aac001, akc021);
/*     */           } 
/*     */         } else {
/* 189 */           int m = 0;
/* 190 */           for (int n = 0; n < Lst.size(); n++) {
/* 191 */             if (((Long)Lst.get(n)).intValue() == aac001.intValue()) {
/* 192 */               m = 1;
/*     */               break;
/*     */             } 
/*     */           } 
/* 196 */           if (m == 0) {
/* 197 */             Lst.add(aac001);
/* 198 */             PeopertyDTO dto_old = ppbs.getPeopertyDTO(aac001);
/* 199 */             Date aae035 = DateUtil.compactStringToDate(String.valueOf(time));
/*     */ 
/*     */             
/* 202 */             String eac070 = "0";
/* 203 */             Query query_ac02 = session.createQuery(" from Ac02 a where a.aac001 =:aac001 and a.aae140='20' and a.aac008='1'");
/* 204 */             query_ac02.setLong("aac001", aac001.longValue());
/* 205 */             List<Ac02> ac02Lst = query_ac02.list();
/* 206 */             if (ac02Lst != null && !ac02Lst.isEmpty()) {
/* 207 */               Ac02 ac02 = ac02Lst.get(0);
/* 208 */               eac070 = ac02.getEac070();
/*     */             } 
/*     */             
/* 211 */             String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 212 */             if (!flag.equalsIgnoreCase("false")) {
/*     */               String akc021;
/* 214 */               Ac23 ac23 = new Ac23();
/* 215 */               ac23.setAaz308(Long.valueOf(HBUtil.getSequence("SQ_AAZ308")));
/* 216 */               ac23.setAaz002(aaz002);
/* 217 */               ac23.setAac001(aac001);
/* 218 */               ac23.setEac159(Long.valueOf(flag));
/* 219 */               ac23.setEad164("0");
/* 220 */               ac23.setAae030(syscal.getOpym());
/* 221 */               session.save(ac23);
/*     */               try {
/* 223 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 224 */               } catch (Exception e) {
/* 225 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 227 */               sxbs.audit3(aac001, akc021);
/*     */             } else {
/*     */               String akc021; try {
/* 230 */                 akc021 = MedicalCommonBS.getChangeQualification(String.valueOf(aac001), "1", dto_old.getEac076(), dto_old.getEac078(), dto_old.getEac077(), eac070, aae035, SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 231 */               } catch (Exception e) {
/* 232 */                 throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */               } 
/* 234 */               sxbs.audit3(aac001, akc021);
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetAddRegDTO dto) throws AppException {
/* 246 */     NetAddRegVerifyBS bs = new NetAddRegVerifyBS();
/* 247 */     bs.saveFail(dto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netaddregverify\NetAddRegVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
