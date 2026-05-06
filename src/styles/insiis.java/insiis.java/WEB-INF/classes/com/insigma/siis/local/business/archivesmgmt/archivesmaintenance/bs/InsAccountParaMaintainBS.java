/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Aa04;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsAccountParaDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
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
/*    */ public class InsAccountParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<InsAccountParaDTO> getInsAccPara() throws AppException {
/* 27 */     Query query = HBUtil.getHBSession().createQuery("from Aa04 a ");
/* 28 */     List<Aa04> aa04list = query.list();
/* 29 */     if (aa04list.size() <= 0) {
/* 30 */       throw new AppException("鏈彇鍒扮浉搴旂殑闄╃寤哄笎鍙傛暟");
/*    */     }
/* 32 */     List<InsAccountParaDTO> list = new ArrayList<InsAccountParaDTO>();
/* 33 */     for (int i = 0; i < aa04list.size(); i++) {
/* 34 */       InsAccountParaDTO iaDTO = new InsAccountParaDTO();
/* 35 */       CopyIgnoreProperty.copy(aa04list.get(i), iaDTO);
/* 36 */       list.add(iaDTO);
/*    */     } 
/* 38 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(InsAccountParaDTO iaDTO) throws AppException {
/* 47 */     Query query = HBUtil.getHBSession().createQuery("from Aa04 a where a.aae140=:aae140");
/* 48 */     query.setString("aae140", iaDTO.getAae140());
/* 49 */     List<Aa04> aa04list = query.list();
/*    */     
/* 51 */     if (aa04list.size() <= 0) {
/* 52 */       Aa04 aa04add = new Aa04();
/* 53 */       CopyIgnoreProperty.copy(iaDTO, aa04add);
/* 54 */       HBUtil.getHBSession().save(aa04add);
/*    */     } else {
/* 56 */       Aa04 aa04update = (Aa04)HBUtil.getHBSession().load(Aa04.class, iaDTO.getAae140());
/* 57 */       CopyIgnoreProperty.copy(iaDTO, aa04update);
/* 58 */       HBUtil.getHBSession().update(aa04update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\InsAccountParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
