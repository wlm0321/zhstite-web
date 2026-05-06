/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbagricimport1;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBAgricImportBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.InsureBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn0;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbagricimport.JBAgricImportDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbagricimport1.LastInfoDTO;
/*    */ import com.insigma.siis.local.module.ruralmgmt.insurereg.InsureDTO;
/*    */ import com.insigma.siis.local.module.ruralmgmt.insurereg.InsureVS;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JBAgricImport1VS
/*    */   extends VSSupport
/*    */ {
/*    */   public LastInfoDTO getLastInfo(Long aac001) throws AppException {
/* 28 */     return (new InsureBS()).getLastInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Acn0 getErz001(Long aac001) {
/* 34 */     return (new InsureBS()).getErz001(aac001);
/*    */   }
/*    */   public Long searchperson(Long aac001) throws AppException {
/* 37 */     InsureBS bs = new InsureBS();
/* 38 */     bs.searchperson(aac001);
/* 39 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Ab01 sycheckaaz001(Long aaz001) throws AppException {
/* 48 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 49 */     return bs.checkaaz001(aaz001);
/*    */   }
/*    */   
/*    */   public JBAgricImportDTO Ac02Info(Long aac001) throws AppException {
/* 53 */     JBAgricImportBS bs = new JBAgricImportBS();
/* 54 */     return bs.getAc02Info(aac001);
/*    */   }
/*    */   public JBAgricImportDTO Ac20Info(Long aac001) throws AppException {
/* 57 */     JBAgricImportBS bs = new JBAgricImportBS();
/* 58 */     return bs.getAc20Info(aac001);
/*    */   }
/*    */   public void save(JBAgricImportDTO dto) throws AppException {
/* 61 */     JBAgricImportBS BS = new JBAgricImportBS();
/*    */     
/* 63 */     Long aaz002 = null;
/*    */     try {
/* 65 */       aaz002 = BusinessLogBS.initializeBusLog("T30026", "1");
/* 66 */     } catch (Exception e) {
/* 67 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/*    */     
/* 70 */     if (dto.getAaz001_1() == null) {
/* 71 */       dto.setAaz001_1((String)dto.getAaz001());
/*    */     }
/* 73 */     dto.setAaz002(aaz002);
/* 74 */     InsureVS ivs = new InsureVS();
/* 75 */     InsureDTO idto = new InsureDTO();
/* 76 */     CopyIgnoreProperty.copy(dto, idto);
/* 77 */     ivs.save(idto);
/* 78 */     HBSession sess = HBUtil.getHBSession();
/* 79 */     List<Ac02> li_ac02 = sess.createQuery("from Ac02 a where a.aae140 ='14' and a.aac001=" + dto.getAac001()).list();
/* 80 */     if (li_ac02.size() > 0) {
/* 81 */       dto.setAaz159(((Ac02)li_ac02.get(0)).getAaz159());
/*    */     }
/* 83 */     if (dto.getAaz159() == null) {
/* 84 */       List<Ac20> li_ac20 = sess.createQuery("from Ac20 a where a.aae140 ='14' and a.aac001=" + dto.getAac001()).list();
/* 85 */       if (li_ac02.size() > 0) {
/* 86 */         dto.setAaz159(((Ac02)li_ac02.get(0)).getAaz159());
/*    */       }
/*    */     } 
/* 89 */     BS.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbagricimport1\JBAgricImport1VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
