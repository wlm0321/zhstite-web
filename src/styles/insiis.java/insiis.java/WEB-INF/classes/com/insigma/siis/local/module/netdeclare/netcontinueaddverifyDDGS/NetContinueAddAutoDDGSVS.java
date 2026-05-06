/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netcontinueaddverifyDDGS;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.AloneInjuryBatchBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetConAddRegDDGS2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetConAddRegDDGSDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetContinueAddDDGSBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyBS;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyDDGSBS;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.common.BatchOplog;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.netdeclare.netnewaddregverifyDDGS.CheckDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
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
/*     */ public class NetContinueAddAutoDDGSVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getConAddRegInfo(String aaz001, String cae005) throws AppException {
/*  65 */     NetContinueAddDDGSBS bs = new NetContinueAddDDGSBS();
/*  66 */     return bs.getConAddRegInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  70 */     NetContinueAddDDGSBS bs = new NetContinueAddDDGSBS();
/*  71 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List<NetConAddRegDDGS2DTO> checkBarMSG(String data) throws AppException {
/*  75 */     NetNewAddRegVerifyDDGSBS bs = new NetNewAddRegVerifyDDGSBS();
/*  76 */     IdCardManageBS idbs = new IdCardManageBS();
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     List<NetConAddRegDDGS2DTO> rtList = DateFactory.JsonOne(NetConAddRegDDGS2DTO.class, data, null);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  86 */     boolean bool = false;
/*  87 */     if (rtList != null && !rtList.isEmpty()) {
/*  88 */       for (int i = 0; i < rtList.size(); i++) {
/*     */         
/*  90 */         String aaz001 = null;
/*  91 */         String aae135 = null;
/*     */         
/*  93 */         bool = ((NetConAddRegDDGS2DTO)rtList.get(i)).isCheck();
/*  94 */         if (bool) {
/*  95 */           StringBuffer err = new StringBuffer();
/*  96 */           aaz001 = ((NetConAddRegDDGS2DTO)rtList.get(i)).getAaz001();
/*  97 */           aae135 = ((NetConAddRegDDGS2DTO)rtList.get(i)).getAac002();
/*  98 */           String idcard = idbs.checkIdCard(aae135);
/*  99 */           CheckDTO cdto = bs.checkBaseInfo(aae135, ((NetConAddRegDDGS2DTO)rtList.get(i)).getAac003());
/* 100 */           ((NetConAddRegDDGS2DTO)rtList.get(i)).setFlag("0");
/* 101 */           if (cdto != null && cdto.getErr() != null) {
/* 102 */             err.append(cdto.getErr());
/* 103 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setCheck(false);
/* 104 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setAac002(idcard);
/* 105 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setFlag("1");
/*     */           } 
/* 107 */           if (((NetConAddRegDDGS2DTO)rtList.get(i)).getAac013() == null || ((NetConAddRegDDGS2DTO)rtList.get(i)).getAac013().equals("")) {
/* 108 */             err.append("鐢ㄥ伐褰㈠紡涓嶈兘涓虹┖ ");
/* 109 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setCheck(false);
/* 110 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setFlag("1");
/*     */           } 
/* 112 */           if (((NetConAddRegDDGS2DTO)rtList.get(i)).getAac009() == null || ((NetConAddRegDDGS2DTO)rtList.get(i)).getAac013().equals("")) {
/* 113 */             err.append("鎴风睄涓嶈兘涓虹┖");
/* 114 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setCheck(false);
/* 115 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setFlag("1");
/*     */           } 
/*     */ 
/*     */           
/* 119 */           if (cdto != null && cdto.getAac001() != null) {
/* 120 */             AloneInjuryBatchBS aloneinjuryBS = new AloneInjuryBatchBS();
/* 121 */             Boolean flag = aloneinjuryBS.checkInsure(cdto.getAac001(), Long.valueOf(Long.parseLong(aaz001)));
/* 122 */             if (!flag.booleanValue()) {
/* 123 */               err.append("浜哄憳鍦ㄥ師鍗曚綅鍙傚姞杩囧吇鑰佹垨鍖荤枟!");
/* 124 */               ((NetConAddRegDDGS2DTO)rtList.get(i)).setCheck(false);
/* 125 */               ((NetConAddRegDDGS2DTO)rtList.get(i)).setFlag("1");
/*     */             } 
/* 127 */             flag = aloneinjuryBS.checkInjureInsure(cdto.getAac001(), Long.valueOf(Long.parseLong(aaz001)));
/* 128 */             if (!flag.booleanValue()) {
/* 129 */               err.append("浜哄憳鍦ㄨ鍗曚綅鏈夋甯稿弬淇濈殑宸ヤ激闄╃!");
/* 130 */               ((NetConAddRegDDGS2DTO)rtList.get(i)).setCheck(false);
/* 131 */               ((NetConAddRegDDGS2DTO)rtList.get(i)).setFlag("1");
/*     */             } 
/*     */           } 
/*     */           
/* 135 */           List<Ac20> Li_ac20_2 = sess.createQuery("from Ac20 where aac001=" + ((NetConAddRegDDGS2DTO)rtList.get(i)).getAac001() + " and aae140='30'" + 
/* 136 */               " and eac066='130' and aaz001=" + aaz001).list();
/* 137 */           if (Li_ac20_2.size() > 1) {
/* 138 */             throw new AppException("璇ヤ汉鍛樺湪璇ュ崟浣嶄笅瀛樺湪涓や釜鍗曠嫭宸ヤ激");
/*     */           }
/* 140 */           String sex = null;
/* 141 */           String birthday = null;
/* 142 */           Long age = null;
/*     */           
/* 144 */           if (cdto == null) {
/* 145 */             sex = String.valueOf(idbs.getSexFromIdCard(aae135));
/* 146 */             birthday = idbs.getBirthdayFromIdCard(aae135);
/* 147 */             Long sysdate = DateUtil.sysDateToNum();
/* 148 */             age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/*     */           } else {
/* 150 */             sex = cdto.getSex();
/* 151 */             age = cdto.getAge();
/*     */           } 
/* 153 */           if (age.longValue() < 160000L || (age.longValue() > 600000L && sex.equals("1"))) {
/* 154 */             err.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 155 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setCheck(false);
/* 156 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setFlag("1");
/*     */           } 
/* 158 */           if ((age.longValue() < 160000L || age.longValue() > 500000L) && sex.equals("2")) {
/* 159 */             err.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 160 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setCheck(false);
/* 161 */             ((NetConAddRegDDGS2DTO)rtList.get(i)).setFlag("1");
/*     */           } 
/* 163 */           ((NetConAddRegDDGS2DTO)rtList.get(i)).setMsg(err.toString());
/* 164 */           ((NetConAddRegDDGS2DTO)rtList.get(i)).setCae009(err.toString());
/*     */         } 
/*     */       } 
/*     */     }
/* 168 */     return rtList;
/*     */   }
/*     */   
/*     */   public void save(NetConAddRegDDGSDTO dto) throws AppException {
/* 172 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 173 */     logDto.setAaa121("A40008");
/* 174 */     Long aaz002 = null;
/*     */     try {
/* 176 */       aaz002 = BusinessLogBS.initializeBusLog("A40008", "1");
/* 177 */     } catch (Exception e) {
/* 178 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 180 */     dto.setAaz002(aaz002);
/* 181 */     NetContinueAddDDGSBS bs = new NetContinueAddDDGSBS();
/* 182 */     bs.save(dto);
/* 183 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 187 */     HBSession session = HBUtil.getHBSession();
/* 188 */     BatchOplog blog = new BatchOplog();
/* 189 */     SysCal syscal = new SysCal();
/* 190 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 191 */     Query query = session
/* 192 */       .createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 193 */     query.setLong("aaz002", aaz002.longValue());
/* 194 */     List<Aa50> listAa50 = query.list();
/* 195 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 196 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 197 */     Long aaz001 = null;
/* 198 */     Long aac001_1 = null;
/* 199 */     if (listAa50.size() <= 0) {
/* 200 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 202 */     for (int i = 0; i < listAa50.size(); i++) {
/* 203 */       Aa50 aa50 = listAa50.get(i);
/* 204 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 205 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 206 */         Query query_ac02 = session.createQuery("from Ac02 where aac001=" + ac21.getAac001() + " and aae140='30'");
/*     */         
/* 208 */         if (query_ac02.list().size() > 0) {
/* 209 */           Ac02 ac02old = query_ac02.list().get(0);
/* 210 */           ac02old.setAac008("1");
/* 211 */           ac02old.setEaz132("2");
/* 212 */           ac02old.setEac070("0");
/* 213 */           ac02old.setAae036(new Date());
/*     */           
/* 215 */           session.flush();
/*     */         } else {
/* 217 */           Ac02 ac02 = new Ac02();
/* 218 */           CopyEventBeanExtends.copy(ac21, ac02);
/* 219 */           ac02.setEaz132("1");
/* 220 */           ac02.setEac070("0");
/* 221 */           ac02.setAac008("1");
/* 222 */           session.save(ac02);
/*     */         } 
/* 224 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 225 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 226 */         Query query_ac20 = session.createQuery(" from Ac20 a where a.aaz159=:aaz159 and a.aac031<>'1' and a.aae140='30'");
/* 227 */         query_ac20.setLong("aaz159", ac22.getAaz159().longValue());
/* 228 */         List<Ac20> ac20Lst = query_ac20.list();
/* 229 */         String eaz132 = "2";
/* 230 */         if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 231 */           Ea31 ea31 = new Ea31();
/* 232 */           CopyEventBeanExtends.copy(ac20Lst.get(0), ea31);
/* 233 */           ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_Eac123")));
/* 234 */           ea31.setAae031(ac22.getAae030());
/* 235 */           eaz132 = "2";
/* 236 */           ea31.setEaz132(eaz132);
/* 237 */           ea31.setAac031("3");
/* 238 */           session.save(ea31);
/* 239 */           Ac20 ac20old = ac20Lst.get(0);
/* 240 */           session.delete(ac20old);
/* 241 */           session.flush();
/*     */         } 
/*     */         
/* 244 */         Ac20 ac20 = new Ac20();
/* 245 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 246 */         ac20.setEaz132(eaz132);
/* 247 */         ac20.setAac031("1");
/* 248 */         session.save(ac20);
/*     */       } 
/*     */     } 
/* 251 */     Operationaudit audit = (Operationaudit)session.createQuery("from Operationaudit o where o.seno=:seno").setLong("seno", aaz002.longValue()).uniqueResult();
/* 252 */     audit.setAuopseno(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveFail(NetConAddRegDDGSDTO dto) throws AppException {
/* 257 */     NetContinueAddDDGSBS bs = new NetContinueAddDDGSBS();
/* 258 */     bs.saveFail(dto);
/*     */   }
/*     */ 
/*     */   
/*     */   public String CheckInsurance(Long cae001) throws AppException {
/* 263 */     String temp1 = "";
/* 264 */     int temp2 = 0;
/* 265 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "10").equals("1")) {
/* 266 */       temp1 = String.valueOf(temp1) + "浼佷笟鍏昏€?";
/* 267 */       temp2++;
/*     */     } 
/* 269 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "20").equals("1")) {
/* 270 */       temp1 = String.valueOf(temp1) + "鑱屽伐鍖讳繚,";
/* 271 */       temp2++;
/*     */     } 
/* 273 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "30").equals("1")) {
/* 274 */       temp1 = String.valueOf(temp1) + "宸ヤ激,";
/* 275 */       temp2++;
/*     */     } 
/* 277 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "40").equals("1")) {
/* 278 */       temp1 = String.valueOf(temp1) + "鐢熻偛,";
/* 279 */       temp2++;
/*     */     } 
/* 281 */     if ((new NetNewAddRegVerifyBS()).CheckInsurance(cae001, "50").equals("1")) {
/* 282 */       temp1 = String.valueOf(temp1) + "澶变笟,";
/* 283 */       temp2++;
/*     */     } 
/* 285 */     if (temp2 > 0) {
/* 286 */       return temp1;
/*     */     }
/* 288 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netcontinueaddverifyDDGS\NetContinueAddAutoDDGSVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
