/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.insurereg3;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBAgricImportBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.InsureBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn0;
/*    */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbagricimport.JBAgricImportDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbagricimport1.LastInfoDTO;
/*    */ import com.insigma.siis.local.module.ruralmgmt.insurereg3.Insure3DTO;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InsureVS3
/*    */   extends VSSupport
/*    */ {
/*    */   public LastInfoDTO getLastInfo(Long aac001) throws AppException {
/* 38 */     return (new InsureBS()).getLastInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Acn0 getErz001(Long aac001) {
/* 44 */     return (new InsureBS()).getErz001(aac001);
/*    */   }
/*    */   public Long searchperson(Long aac001) throws AppException {
/* 47 */     InsureBS bs = new InsureBS();
/* 48 */     bs.searchperson(aac001);
/* 49 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Ab01 sycheckaaz001(Long aaz001) throws AppException {
/* 58 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 59 */     return bs.checkaaz001(aaz001);
/*    */   }
/*    */   
/*    */   public JBAgricImportDTO Ac02Info(Long aac001) throws AppException {
/* 63 */     JBAgricImportBS bs = new JBAgricImportBS();
/* 64 */     return bs.getAc02Info(aac001);
/*    */   }
/*    */   public JBAgricImportDTO Ac20Info(Long aac001) throws AppException {
/* 67 */     JBAgricImportBS bs = new JBAgricImportBS();
/* 68 */     return bs.getAc20Info(aac001);
/*    */   }
/*    */   public void save(Insure3DTO dto) throws Exception {
/* 71 */     JSONArray jList = JSONArray.fromObject(dto.getSaveData());
/* 72 */     HBSession sess = HBUtil.getHBSession();
/* 73 */     List<Acn0> li_acn0 = sess.createQuery("from Acn0 where aac001=" + dto.getAac001()).list();
/* 74 */     if (li_acn0.size() > 0) {
/* 75 */       ((Acn0)li_acn0.get(0)).setErz002(dto.getErz002());
/* 76 */       sess.update(li_acn0.get(0));
/*    */     } 
/* 78 */     for (int i = 0; i < jList.size(); i++) {
/* 79 */       JSONObject jObj = jList.getJSONObject(i);
/* 80 */       List<Acn1> li_acn1 = sess.createQuery("from Acn1 where aaz223=" + jObj.getString("aaz223")).list();
/* 81 */       if (li_acn1.size() > 0) {
/*    */         
/* 83 */         ((Acn1)li_acn1.get(0)).setAae022(Double.valueOf(jObj.getDouble("aae022")));
/* 84 */         if (jObj.containsKey("aae024")) {
/* 85 */           ((Acn1)li_acn1.get(0)).setAae024(Double.valueOf(jObj.getDouble("aae024")));
/*    */         }
/* 87 */         if (jObj.containsKey("aae058")) {
/* 88 */           ((Acn1)li_acn1.get(0)).setAae058(Double.valueOf(jObj.getDouble("aae058")));
/*    */         }
/*    */ 
/*    */ 
/*    */         
/* 93 */         ((Acn1)li_acn1.get(0)).setEae046(DateFactory.tranDate(jObj.getString("eae046")));
/* 94 */         ((Acn1)li_acn1.get(0)).setEnc110(jObj.getString("enc110"));
/* 95 */         sess.update(li_acn1.get(0));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\insurereg3\InsureVS3.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
