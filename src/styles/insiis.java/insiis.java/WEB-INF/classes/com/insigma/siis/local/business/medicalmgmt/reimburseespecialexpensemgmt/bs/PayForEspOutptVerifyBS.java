/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.GetFinancialInterfaceBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.GetFinancialInterfaceDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspOutptVerifyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PayForEspOutptVerifyQueryDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kci9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcl9;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.HibernateException;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class PayForEspOutptVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public PayForEspOutptVerifyDTO queryEspVerify(PayForEspOutptVerifyQueryDTO pfeoDTO) throws HibernateException, AppException {
/*  37 */     HBSession session = HBUtil.getHBSession();
/*  38 */     StringBuffer sb = new StringBuffer();
/*  39 */     sb.append("from Kci9 a,Ac01 b where a.aac001=b.aac001 and a.aac001=:aac001 and a.aae016='0' ");
/*  40 */     Query query = session.createQuery(sb.toString());
/*  41 */     query.setLong("aac001", pfeoDTO.getAac001().longValue());
/*  42 */     List<?> kci9List = query.list();
/*  43 */     if (kci9List.isEmpty()) {
/*  44 */       throw new AppException("鎶辨瓑!鏈壘鍒拌褰?);
/*     */     }
/*  46 */     PayForEspOutptVerifyDTO pfeovDTO = new PayForEspOutptVerifyDTO();
/*  47 */     pfeovDTO.setKci9List(kci9List);
/*  48 */     return pfeovDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PayForEspOutptVerifyDTO queryItem(Long ekz006) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     List<Kc25> kc25List = sess.createQuery("from Kc24 a,Kc25 b where a.aaz216=b.aaz216 and b.ekz006=:ekz006 ").setLong("ekz006", ekz006.longValue()).list();
/*  60 */     if (kc25List.isEmpty()) {
/*  61 */       throw new AppException("鏈壘鍒扮粨绠楁槑缁嗕俊鎭?);
/*     */     }
/*  63 */     PayForEspOutptVerifyDTO ptDTO = new PayForEspOutptVerifyDTO();
/*  64 */     ptDTO.setKc25List(kc25List);
/*  65 */     return ptDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveInfo(PayForEspOutptVerifyDTO pvDTO) throws AppException {
/*  74 */     String jsonstr = pvDTO.getGridData();
/*  75 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     for (int i = 0; i < jsonArray.size(); i++) {
/*  78 */       JSONObject jObj = jsonArray.getJSONObject(i);
/*  79 */       boolean checked = jObj.getBoolean("check");
/*  80 */       if (checked) {
/*  81 */         Query query = sess.createQuery(" from Kci9 where aaz308=:aaz308 ");
/*  82 */         List<Kci9> kci9List = query.setLong("aaz308", jObj.getLong("aaz308")).list();
/*  83 */         Kci9 kci9 = kci9List.get(0);
/*  84 */         kci9.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  85 */         kci9.setAae015(HBUtil.getSysdate());
/*  86 */         if (pvDTO.getFlag().equals("1")) {
/*  87 */           kci9.setAae016("1");
/*     */         } else {
/*  89 */           kci9.setAae016("2");
/*     */         } 
/*  91 */         sess.update(kci9);
/*  92 */         if (pvDTO.getFlag().equals("1")) {
/*     */           
/*  94 */           Kcl9 kcl9 = new Kcl9();
/*  95 */           CopyIgnoreProperty.copy(kci9, kcl9);
/*  96 */           kcl9.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  97 */           kcl9.setAae036(HBUtil.getSysdate());
/*  98 */           kcl9.setAae016("0");
/*  99 */           sess.save(kcl9);
/* 100 */           if (kcl9.getElc007().doubleValue() != 0.0D) {
/*     */             
/* 102 */             OrgInfoPublicBS oipBS = new OrgInfoPublicBS();
/* 103 */             GetFinancialInterfaceDTO gfifDTO = new GetFinancialInterfaceDTO();
/* 104 */             gfifDTO.setAaa121("K10003");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 141 */             gfifDTO.setAae145("0");
/* 142 */             gfifDTO.setEad031(kci9.getElc007());
/* 143 */             gfifDTO.setAaz001(kci9.getAaz001());
/* 144 */             gfifDTO.setAae011(kci9.getAae011());
/* 145 */             HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */             try {
/* 147 */               tmp = MedicalCommonBS.getQualification(Long.valueOf(jObj.getLong("aac001")), HBUtil.getSysdate());
/* 148 */             } catch (Exception e) {
/* 149 */               e.printStackTrace();
/*     */             } 
/* 151 */             pvDTO.setEae020((String)tmp.get(Integer.valueOf(1)));
/* 152 */             PersonnelInsuranceBS piBS = new PersonnelInsuranceBS();
/* 153 */             gfifDTO.setAaz159(piBS.getPersonnelInsuranceOne(jObj.getLong("aac001"), pvDTO.getEae020()).getAaz159());
/*     */ 
/*     */             
/* 156 */             gfifDTO.setEac001(jObj.getString("eac001"));
/* 157 */             gfifDTO.setEad018(kci9.getElc007());
/* 158 */             GetFinancialInterfaceBS gfifBS = new GetFinancialInterfaceBS();
/* 159 */             GetFinancialInterfaceBS.getFinancialInterface3(gfifDTO);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\PayForEspOutptVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
