/*     */ package WEB.com.insigma.siis.local.business.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccountJsonObjectDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedicalAccountInterfaceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kcic;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.module.medicalmgmt.bloodfeereleasecalverify.BloodFeeReleasecalVerifyDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class BloodFeeReleasecalVerifyBS
/*     */ {
/*     */   public void auditpass(BloodFeeReleasecalVerifyDTO bfdto) throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     Query query = sess.createQuery("from Kcic a where a.aaz308=:aaz308");
/*  40 */     query.setLong("aaz308", bfdto.getAaz308().longValue());
/*  41 */     Long aac001 = bfdto.getAac001();
/*  42 */     List<Kcic> kcicLst = query.list();
/*  43 */     if (kcicLst.size() > 0) {
/*  44 */       Kcic kcic = kcicLst.get(0);
/*  45 */       if ("1".equals(kcic.getAae016())) {
/*  46 */         throw new AppException("鏁版嵁宸插鏍革紝鏃犻渶鍐嶆瀹℃牳锛?);
/*     */       }
/*  48 */       kcic.setAae016("1");
/*  49 */       kcic.setAae014(
/*  50 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  51 */       kcic.setAae015(HBUtil.getSysdate());
/*  52 */       sess.update(kcic);
/*     */       
/*  54 */       AccountJsonObjectDTO ajdto = new AccountJsonObjectDTO();
/*  55 */       ajdto.getClass(); AccountJsonObjectDTO.MainInfoPara mp = new AccountJsonObjectDTO.MainInfoPara(ajdto);
/*  56 */       mp.setAaa121(bfdto.getAaa121());
/*  57 */       mp.setAae002((new SysCal()).getOpym());
/*  58 */       mp.setAac001(aac001);
/*  59 */       mp.setAaz001(bfdto.getAaz001());
/*  60 */       mp.setAae145("11");
/*  61 */       mp.setEad031(bfdto.getEke083());
/*     */       
/*  63 */       if (kcic.getEke084().equals("2")) {
/*  64 */         StringBuffer sql = new StringBuffer();
/*  65 */         sql.append(" from Ac60 where eae003='10' and aac001=" + aac001 + 
/*  66 */             " and aae116='0'");
/*  67 */         Query query1 = sess.createQuery(sql.toString());
/*  68 */         if (query1.list().size() == 0) {
/*  69 */           throw new AppException("鎵句笉鍒拌浜哄憳鐨勯摱琛岃处鎴蜂俊鎭紒" + aac001);
/*     */         }
/*  71 */         Ac60 k = query1.list().get(0);
/*     */         
/*  73 */         if (k.getAae008() != null && !k.getAae008().trim().equals("")) {
/*  74 */           mp.setAae008(k.getAae008());
/*     */         } else {
/*  76 */           mp.setAae008(k.getEaz049());
/*     */         } 
/*  78 */         if (k.getAae009() != null && !k.getAae009().trim().equals("")) {
/*  79 */           mp.setAae009(k.getAae009());
/*     */         }
/*  81 */         else if (k.getEac014() != null && !k.getEac014().trim().equals("")) {
/*  82 */           mp.setAae009(k.getEac014());
/*     */         } else {
/*  84 */           StringBuffer sql1 = new StringBuffer();
/*  85 */           sql1.append(" from Ac01 where aac001=" + aac001);
/*  86 */           Query query2 = sess.createQuery(sql1.toString());
/*  87 */           Ac01 ac01 = query2.list().get(0);
/*  88 */           mp.setAae009(ac01.getAac003());
/*     */         } 
/*     */         
/*  91 */         mp.setAae010(k.getAae010());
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
/*     */       }
/*     */       else {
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
/* 122 */         StringBuffer sql = new StringBuffer();
/* 123 */         sql.append(" from Kc54 where aac001=" + aac001 + 
/* 124 */             " and aae100='1' order by eaz050 asc,eke100 desc");
/* 125 */         Query query1 = sess.createQuery(sql.toString());
/* 126 */         if (query1.list().size() == 0) {
/* 127 */           throw new AppException("鎵句笉鍒拌浜哄憳鐨勯摱琛岃处鎴蜂俊鎭紒" + aac001);
/*     */         }
/* 129 */         Kc54 k = query1.list().get(0);
/*     */         
/* 131 */         if (!k.getAae008().trim().equals("") && k.getAae008() != null) {
/* 132 */           mp.setAae008(k.getAae008());
/*     */         } else {
/* 134 */           mp.setAae008(k.getEaz049());
/*     */         } 
/* 136 */         if (!k.getAae009().trim().equals("") && k.getAae009() != null) {
/* 137 */           mp.setAae009(k.getAae009());
/*     */         } else {
/* 139 */           mp.setAae009(k.getEac014());
/*     */         } 
/* 141 */         mp.setAae010(k.getAae010());
/*     */       } 
/*     */       
/* 144 */       mp.setAae011(
/* 145 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */       
/* 147 */       List<AccountJsonObjectDTO.FinancePara> fpLst = new ArrayList<AccountJsonObjectDTO.FinancePara>();
/* 148 */       ajdto.getClass(); AccountJsonObjectDTO.FinancePara fp_bj = new AccountJsonObjectDTO.FinancePara(ajdto);
/* 149 */       if (bfdto.getAaa121().equals("K10016")) {
/* 150 */         fp_bj.setAaa157("200518");
/*     */       } else {
/* 152 */         fp_bj.setAaa157("200519");
/*     */       } 
/* 154 */       fp_bj.setEad018(bfdto.getEke083());
/* 155 */       fpLst.add(fp_bj);
/*     */       
/* 157 */       ajdto.getClass(); AccountJsonObjectDTO.BillOfDocumentPara bp = new AccountJsonObjectDTO.BillOfDocumentPara(ajdto);
/* 158 */       PersonPublicBS ppbs = new PersonPublicBS();
/* 159 */       OrgInfoPublicBS oipbs = new OrgInfoPublicBS();
/* 160 */       bp.setEac001(ppbs.findPersonInfo(kcic.getAac001()).getEac001());
/* 161 */       bp.setAac003(ppbs.findPersonInfo(kcic.getAac001()).getAac003());
/* 162 */       bp.setEae021(kcic.getAaz159().toString());
/* 163 */       bp.setAab001(
/* 164 */           oipbs.getInfoByAaz001(kcic.getAaz001()).getAab001());
/* 165 */       bp.setAab004(
/* 166 */           oipbs.getInfoByAaz001(kcic.getAaz001()).getAab004());
/* 167 */       bp.setAaa121(bfdto.getAaa121());
/* 168 */       bp.setAab019(
/* 169 */           oipbs.getInfoByAaz001(kcic.getAaz001()).getAab019());
/* 170 */       if (oipbs.getInfoByAaz001(kcic.getAaz001()).getAab019().equals(
/* 171 */           "00")) {
/* 172 */         bp.setAab019("10");
/*     */       }
/* 174 */       bp.setAab020(
/* 175 */           oipbs.getInfoByAaz001(kcic.getAaz001()).getAab020());
/*     */       
/* 177 */       ajdto.setMainInfoPara(mp);
/* 178 */       ajdto.setFinanceParaLst(fpLst);
/* 179 */       ajdto.setBillOfDocumentPara(bp);
/* 180 */       String backMsg = 
/* 181 */         MedicalAccountInterfaceBS.medicalAccountCollectApply(ajdto);
/* 182 */       JSONObject jObj = JSONObject.fromObject(backMsg);
/* 183 */       if (!String.valueOf(jObj.getInt("ri_ret")).equalsIgnoreCase("0"))
/*     */       {
/*     */         
/* 186 */         throw new AppException(jObj.getString("rv_msg"));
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
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void auditnopass(BloodFeeReleasecalVerifyDTO bfdto) throws AppException {
/* 203 */     HBSession sess = HBUtil.getHBSession();
/* 204 */     Query query = sess.createQuery("from Kcic a where a.aaz308=:aaz308");
/* 205 */     query.setLong("aaz308", bfdto.getAaz308().longValue());
/* 206 */     List<Kcic> kcicLst = query.list();
/* 207 */     if (kcicLst.size() > 0) {
/* 208 */       Kcic kcic = kcicLst.get(0);
/* 209 */       if ("1".equals(kcic.getAae016())) {
/* 210 */         throw new AppException("鏁版嵁宸插鏍革紝鏃犻渶鍐嶆瀹℃牳锛?);
/*     */       }
/* 212 */       kcic.setAae016("2");
/* 213 */       kcic.setAae014(
/* 214 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 215 */       kcic.setAae015(HBUtil.getSysdate());
/* 216 */       sess.update(kcic);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\BloodFeeReleasecalVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
