/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurereg;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelShuXingDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsuranceManangeBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsurancesDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelations;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.InsureRegSaveDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InsureRegVS
/*     */   extends VSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public void checkInsurance(Long aaz001, Long aac001, String ac01Data, String eac066) throws AppException {
/*  37 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*  38 */     List<PersonInsurancesDTO> list = new ArrayList<PersonInsurancesDTO>();
/*  39 */     for (int i = 0; i < ac01List.size(); i++) {
/*  40 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  41 */       boolean checked = jObj.getBoolean("check");
/*  42 */       if (checked) {
/*  43 */         PersonInsurancesDTO dto = new PersonInsurancesDTO();
/*  44 */         if (jObj.containsKey("aae140")) {
/*  45 */           dto.setAae140(jObj.getString("aae140"));
/*     */         }
/*  47 */         if (jObj.containsKey("ezd001")) {
/*  48 */           dto.setEzd001(jObj.getString("ezd001"));
/*     */         }
/*  50 */         if (jObj.containsKey("aaz289")) {
/*  51 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/*     */         }
/*  53 */         if (jObj.containsKey("aab033")) {
/*  54 */           dto.setAab033(jObj.getString("aab033"));
/*     */         }
/*  56 */         if (jObj.containsKey("eac086")) {
/*  57 */           dto.setEac086(jObj.getString("eac086"));
/*     */         }
/*  59 */         list.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/*  63 */     if (list != null && !list.isEmpty()) {
/*  64 */       (new InsuranceRelations()).Relation(aaz001, aac001, list, eac066);
/*     */     } else {
/*  66 */       throw new AppException("璇峰厛鍕鹃€夎鍙傚姞鐨勯櫓绉?);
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
/*     */   public List<PersonInsurancesDTO> getPersonInsurance(Long aaz001, String eac066) throws AppException {
/*  80 */     SysCal syscal = new SysCal();
/*  81 */     Long aae035 = syscal.getOpym();
/*  82 */     return (new InsuranceManangeBS()).getPersonInsurance(aaz001, eac066, aae035);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonnelShuXingDTO getPersonnelShuXingtwo(Long aac001) throws AppException {
/*  92 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  93 */     return bs.getPersonnelShuXing(aac001);
/*     */   }
/*     */   
/*     */   public boolean getInjury(Long aac001) throws AppException {
/*  97 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  98 */     return bs.getInjury(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInsuranceDTO> getPersonRegtwo(Long aac001) throws AppException {
/* 108 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 109 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 110 */     List<PersonInsuranceDTO> list = bs.getPeopleInsureInfo(aac001);
/* 111 */     if (list != null && !list.isEmpty()) {
/* 112 */       List<PersonInsuranceDTO> dtolist = new ArrayList<PersonInsuranceDTO>();
/* 113 */       for (int i = 0; i < list.size(); i++) {
/* 114 */         PersonInsuranceDTO dto = new PersonInsuranceDTO();
/* 115 */         CopyEventBeanExtends.copy(list.get(i), dto);
/* 116 */         dto.setLasttime(payBs.findlasttime(aac001, ((PersonInsuranceDTO)list.get(i)).getAae140()));
/* 117 */         dtolist.add(dto);
/*     */       } 
/* 119 */       return dtolist;
/*     */     } 
/* 121 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double setAic020Valuetwo() throws AppException {
/* 128 */     HBSession sess = HBUtil.getHBSession();
/* 129 */     Query query = sess.createQuery("from Aa02 a where a.eaa022=46");
/* 130 */     List<Aa02> aa02Lst = query.list();
/* 131 */     return ((Aa02)aa02Lst.get(aa02Lst.size() - 1)).getEaa023();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ab01 checkaaz001two(Long aaz001) throws AppException {
/* 142 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 143 */     return bs.checkaaz001(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<String, String>> findEac066two(String aac012) throws AppException {
/* 154 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/* 155 */     List<KeyAndValueDTO<String, String>> insureList = bs.getEac066(aac012);
/* 156 */     return insureList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public KeyAndValueDTO<Long, Long> checktimetwo(Long aac001, String aae140) throws AppException {
/* 166 */     UnitsPublicBS payBs = new UnitsPublicBS();
/* 167 */     Long lasttime = payBs.findlasttime(aac001, aae140);
/* 168 */     Long cuttime = payBs.findcuttime(aac001, aae140);
/* 169 */     KeyAndValueDTO<Long, Long> dto = new KeyAndValueDTO();
/* 170 */     dto.setKey(lasttime);
/* 171 */     dto.setValue(cuttime);
/* 172 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void resave(InsureRegSaveDTO savedto) throws AppException {
/* 181 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 182 */     logDto.setAaa121("A20002");
/* 183 */     Long aaz002 = null;
/*     */     try {
/* 185 */       aaz002 = BusinessLogBS.initializeBusLog("A20002", "1");
/* 186 */     } catch (Exception e) {
/* 187 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 189 */     savedto.setAaz002(aaz002);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurereg\InsureRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
