/*     */ package WEB.com.insigma.siis.local.module.netdeclare.netnewaddregverifyDDGS;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.AloneInjuryBatchBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsueAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegDDGS2DTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegDDGSDTO;
/*     */ import com.insigma.siis.local.business.netdeclare.bs.NetNewAddRegVerifyDDGSBS;
/*     */ import com.insigma.siis.local.business.netdeclare.entity.NetAc22;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.netdeclare.netnewaddregverifyDDGS.CheckDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class NetNewAddRegverifyDDGSVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List getNewAddRegInfo(String aaz001, String cae005) throws AppException {
/*  67 */     NetNewAddRegVerifyDDGSBS bs = new NetNewAddRegVerifyDDGSBS();
/*  68 */     return bs.getNewAddRegInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List<NetAc22> getRegInfo(Long cae001) throws AppException {
/*  72 */     NetNewAddRegVerifyDDGSBS bs = new NetNewAddRegVerifyDDGSBS();
/*  73 */     return bs.getRegInfo(cae001);
/*     */   }
/*     */ 
/*     */   
/*     */   public List getOrganizationInfo(String aaz001, String cae005) throws AppException {
/*  78 */     NetNewAddRegVerifyDDGSBS bs = new NetNewAddRegVerifyDDGSBS();
/*  79 */     return bs.getOrganizationInfo(aaz001, cae005);
/*     */   }
/*     */   
/*     */   public List getCheck(String gridData) throws AppException {
/*  83 */     NetNewAddRegVerifyDDGSBS bs = new NetNewAddRegVerifyDDGSBS();
/*  84 */     IdCardManageBS idbs = new IdCardManageBS();
/*  85 */     PersonInsueAlterEventBS alertbs = new PersonInsueAlterEventBS();
/*  86 */     ShuXingAlterBS alert = new ShuXingAlterBS();
/*     */ 
/*     */     
/*  89 */     List<NetNewAddRegDDGSDTO> rtList = DateFactory.JsonOne(NetNewAddRegDDGSDTO.class, gridData, null);
/*  90 */     boolean bool = false;
/*  91 */     if (rtList != null && !rtList.isEmpty()) {
/*  92 */       for (int i = 0; i < rtList.size(); i++) {
/*     */         
/*  94 */         String aaz001 = null;
/*  95 */         String aae135 = null;
/*     */         
/*  97 */         bool = ((NetNewAddRegDDGSDTO)rtList.get(i)).isCheck();
/*  98 */         if (bool) {
/*  99 */           StringBuffer err = new StringBuffer();
/* 100 */           aaz001 = ((NetNewAddRegDDGSDTO)rtList.get(i)).getAaz001();
/* 101 */           aae135 = ((NetNewAddRegDDGSDTO)rtList.get(i)).getAac002();
/* 102 */           String idcard = idbs.checkIdCard(aae135);
/* 103 */           CheckDTO cdto = bs.checkBaseInfo(aae135, ((NetNewAddRegDDGSDTO)rtList.get(i)).getAac003());
/* 104 */           ((NetNewAddRegDDGSDTO)rtList.get(i)).setFlag("0");
/* 105 */           if (cdto != null && cdto.getErr() != null) {
/* 106 */             err.append(cdto.getErr());
/* 107 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setCheck(false);
/* 108 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setAac002(idcard);
/* 109 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setFlag("1");
/*     */           } 
/* 111 */           if (((NetNewAddRegDDGSDTO)rtList.get(i)).getAac013() == null || ((NetNewAddRegDDGSDTO)rtList.get(i)).getAac013().equals("")) {
/* 112 */             err.append("鐢ㄥ伐褰㈠紡涓嶈兘涓虹┖ ");
/* 113 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setCheck(false);
/* 114 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setFlag("1");
/*     */           } 
/* 116 */           if (((NetNewAddRegDDGSDTO)rtList.get(i)).getAac009() == null || ((NetNewAddRegDDGSDTO)rtList.get(i)).getAac013().equals("")) {
/* 117 */             err.append("鎴风睄涓嶈兘涓虹┖");
/* 118 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setCheck(false);
/* 119 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setFlag("1");
/*     */           } 
/*     */ 
/*     */           
/* 123 */           if (cdto != null && cdto.getAac001() != null) {
/* 124 */             AloneInjuryBatchBS aloneinjuryBS = new AloneInjuryBatchBS();
/* 125 */             Boolean flag = aloneinjuryBS.checkInsure(cdto.getAac001(), Long.valueOf(Long.parseLong(aaz001)));
/* 126 */             if (!flag.booleanValue()) {
/* 127 */               err.append("浜哄憳鍦ㄥ師鍗曚綅鍙傚姞杩囧吇鑰佹垨鍖荤枟!");
/* 128 */               ((NetNewAddRegDDGSDTO)rtList.get(i)).setCheck(false);
/* 129 */               ((NetNewAddRegDDGSDTO)rtList.get(i)).setFlag("1");
/*     */             } 
/* 131 */             flag = aloneinjuryBS.checkInjureInsure(cdto.getAac001(), Long.valueOf(Long.parseLong(aaz001)));
/* 132 */             if (!flag.booleanValue()) {
/* 133 */               err.append("浜哄憳鍦ㄨ鍗曚綅鏈夋甯稿弬淇濈殑宸ヤ激闄╃!");
/* 134 */               ((NetNewAddRegDDGSDTO)rtList.get(i)).setCheck(false);
/* 135 */               ((NetNewAddRegDDGSDTO)rtList.get(i)).setFlag("1");
/*     */             } 
/*     */           } 
/*     */           
/* 139 */           String sex = null;
/* 140 */           String birthday = null;
/* 141 */           Long age = null;
/*     */           
/* 143 */           if (cdto == null) {
/* 144 */             sex = String.valueOf(idbs.getSexFromIdCard(aae135));
/* 145 */             birthday = idbs.getBirthdayFromIdCard(aae135);
/* 146 */             Long sysdate = DateUtil.sysDateToNum();
/* 147 */             age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/*     */           } else {
/*     */             
/* 150 */             sex = cdto.getSex();
/* 151 */             age = cdto.getAge();
/*     */           } 
/* 153 */           if (age.longValue() < 160000L || (age.longValue() > 600000L && sex.equals("1"))) {
/* 154 */             err.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 155 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setCheck(false);
/* 156 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setFlag("1");
/*     */           } 
/* 158 */           if ((age.longValue() < 160000L || age.longValue() > 500000L) && sex.equals("2")) {
/* 159 */             err.append("骞撮緞涓嶅湪16锛?0鍛ㄥ瞾!");
/* 160 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setCheck(false);
/* 161 */             ((NetNewAddRegDDGSDTO)rtList.get(i)).setFlag("1");
/*     */           } 
/* 163 */           ((NetNewAddRegDDGSDTO)rtList.get(i)).setError(err.toString());
/* 164 */           ((NetNewAddRegDDGSDTO)rtList.get(i)).setCae009(err.toString());
/*     */         } 
/*     */       } 
/*     */     }
/* 168 */     return rtList;
/*     */   }
/*     */   public Boolean checkAac003(String aae135, String aac003) {
/* 171 */     HBSession sess = HBUtil.getHBSession();
/* 172 */     List<Ac01> li = sess.createQuery("from Ac01 where aae135='" + aae135 + "'").list();
/* 173 */     if (li.size() <= 0 || li.isEmpty()) {
/* 174 */       return Boolean.valueOf(false);
/*     */     }
/* 176 */     if (((Ac01)li.get(0)).getAac003() == null || !((Ac01)li.get(0)).getAac003().equals(aac003)) {
/* 177 */       return Boolean.valueOf(true);
/*     */     }
/* 179 */     return Boolean.valueOf(false);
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
/*     */   public void save(NetNewAddRegDDGS2DTO dto) throws AppException {
/* 191 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 192 */     logDto.setAaa121("A40003");
/* 193 */     Long aaz002 = null;
/*     */     try {
/* 195 */       aaz002 = BusinessLogBS.initializeBusLog("A40003", "1");
/* 196 */     } catch (Exception e) {
/* 197 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 199 */     dto.setAaz002(aaz002);
/* 200 */     NetNewAddRegVerifyDDGSBS bs = new NetNewAddRegVerifyDDGSBS();
/* 201 */     bs.save(dto);
/* 202 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 206 */     HBSession session = HBUtil.getHBSession();
/* 207 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 208 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 209 */     query.setLong("aaz002", aaz002.longValue());
/* 210 */     List<Aa50> listAa50 = query.list();
/* 211 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 212 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 213 */     if (listAa50.size() <= 0) {
/* 214 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 216 */     for (int i = 0; i < listAa50.size(); i++) {
/* 217 */       Aa50 aa50 = listAa50.get(i);
/* 218 */       if ("AC17".equalsIgnoreCase(aa50.getAaz309())) {
/* 219 */         NetNewAddRegVerifyDDGSBS verifybs = new NetNewAddRegVerifyDDGSBS();
/* 220 */         verifybs.load(aa50.getAaz308());
/* 221 */         verifybs.audit();
/*     */       
/*     */       }
/* 224 */       else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 225 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 226 */         Query query_ac02 = session.createQuery("from Ac02 where aac001=" + ac21.getAac001() + " and aae140='30'");
/*     */         
/* 228 */         if (query_ac02.list().size() > 0) {
/* 229 */           Ac02 ac02old = query_ac02.list().get(0);
/* 230 */           ac02old.setAac008("1");
/* 231 */           ac02old.setEaz132("2");
/* 232 */           ac02old.setEac070("0");
/* 233 */           ac02old.setAae036(new Date());
/*     */           
/* 235 */           session.flush();
/*     */         } else {
/* 237 */           Ac02 ac02 = new Ac02();
/* 238 */           CopyEventBeanExtends.copy(ac21, ac02);
/* 239 */           ac02.setEaz132("1");
/* 240 */           ac02.setEac070("0");
/* 241 */           ac02.setAac008("1");
/* 242 */           session.save(ac02);
/*     */         }
/*     */       
/* 245 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 246 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 247 */         Query query_ac20 = session.createQuery(" from Ac20 a where a.aaz159=:aaz159 and a.aac031<>'1' and a.aae140='30'");
/* 248 */         query_ac20.setLong("aaz159", ac22.getAaz159().longValue());
/* 249 */         List<Ac20> ac20Lst = query_ac20.list();
/* 250 */         String eaz132 = "2";
/* 251 */         if (ac20Lst != null && !ac20Lst.isEmpty()) {
/* 252 */           Ea31 ea31 = new Ea31();
/* 253 */           CopyEventBeanExtends.copy(ac20Lst.get(0), ea31);
/* 254 */           ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_Eac123")));
/* 255 */           ea31.setAae031(ac22.getAae030());
/* 256 */           eaz132 = "2";
/* 257 */           ea31.setEaz132(eaz132);
/* 258 */           ea31.setAac031("3");
/* 259 */           session.save(ea31);
/* 260 */           Ac20 ac20old = ac20Lst.get(0);
/* 261 */           session.delete(ac20old);
/* 262 */           session.flush();
/*     */         } 
/*     */         
/* 265 */         Ac20 ac20 = new Ac20();
/* 266 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 267 */         ac20.setEaz132(eaz132);
/* 268 */         ac20.setAac031("1");
/* 269 */         session.save(ac20);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void saveToNet(Long cae001) throws AppException {
/* 275 */     NetNewAddRegVerifyDDGSBS bs = new NetNewAddRegVerifyDDGSBS();
/* 276 */     bs.saveToNet(cae001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveFail(NetNewAddRegDDGS2DTO dto) throws AppException {
/* 285 */     NetNewAddRegVerifyDDGSBS bs = new NetNewAddRegVerifyDDGSBS();
/* 286 */     bs.saveFail(dto);
/*     */   }
/*     */   
/*     */   public String CheckInsurance(Long cae001) throws AppException {
/* 290 */     String temp1 = "";
/* 291 */     int temp2 = 0;
/* 292 */     if ((new NetNewAddRegVerifyDDGSBS()).CheckInsurance(cae001, "10").equals("1")) {
/* 293 */       temp1 = String.valueOf(temp1) + "浼佷笟鍏昏€?";
/* 294 */       temp2++;
/*     */     } 
/* 296 */     if ((new NetNewAddRegVerifyDDGSBS()).CheckInsurance(cae001, "20").equals("1")) {
/* 297 */       temp1 = String.valueOf(temp1) + "鑱屽伐鍖讳繚,";
/* 298 */       temp2++;
/*     */     } 
/* 300 */     if ((new NetNewAddRegVerifyDDGSBS()).CheckInsurance(cae001, "30").equals("1")) {
/* 301 */       temp1 = String.valueOf(temp1) + "宸ヤ激,";
/* 302 */       temp2++;
/*     */     } 
/* 304 */     if ((new NetNewAddRegVerifyDDGSBS()).CheckInsurance(cae001, "40").equals("1")) {
/* 305 */       temp1 = String.valueOf(temp1) + "鐢熻偛,";
/* 306 */       temp2++;
/*     */     } 
/* 308 */     if ((new NetNewAddRegVerifyDDGSBS()).CheckInsurance(cae001, "50").equals("1")) {
/* 309 */       temp1 = String.valueOf(temp1) + "澶变笟,";
/* 310 */       temp2++;
/*     */     } 
/* 312 */     if (temp2 > 0) {
/* 313 */       return temp1;
/*     */     }
/* 315 */     return "";
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\netdeclare\netnewaddregverifyDDGS\NetNewAddRegverifyDDGSVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
