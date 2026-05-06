/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ea05;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.IndRiskParaMaintainDTO;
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
/*    */ public class IndRiskParaMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<IndRiskParaMaintainDTO> getINdRiskInfo() throws AppException {
/* 29 */     HBSession session = HBUtil.getHBSession();
/* 30 */     Query ea05Query = session.createQuery("from Ea05");
/* 31 */     List<Ea05> ea05List = ea05Query.list();
/* 32 */     if (ea05List.size() <= 0) {
/* 33 */       throw new AppException("鏃犳墍灞炶涓氳涓氶闄╁搴斿弬鏁?);
/*    */     }
/* 35 */     List<IndRiskParaMaintainDTO> dtoList = new ArrayList<IndRiskParaMaintainDTO>();
/* 36 */     for (int i = 0; i < ea05List.size(); i++) {
/* 37 */       IndRiskParaMaintainDTO dto = new IndRiskParaMaintainDTO();
/* 38 */       CopyIgnoreProperty.copy(ea05List.get(i), dto);
/* 39 */       dtoList.add(dto);
/*    */     } 
/* 41 */     return dtoList;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(IndRiskParaMaintainDTO dto) throws AppException {
/* 51 */     if (dto.getEaz092().longValue() == 0L) {
/* 52 */       Ea05 ea05in = new Ea05();
/* 53 */       BeanUtil.propertyCopy(dto, ea05in);
/* 54 */       ea05in.setEaz092(Long.valueOf(HBUtil.getSequence("SQ_EAA017")));
/* 55 */       HBUtil.getHBSession().save(ea05in);
/*    */     }
/*    */     else {
/*    */       
/* 59 */       Query ea05Query = HBUtil.getHBSession().createQuery("from Ea05 a where a.eaz092=:eaz092");
/* 60 */       ea05Query.setLong("eaz092", dto.getEaz092().longValue());
/* 61 */       List<Ea05> ea05List = ea05Query.list();
/* 62 */       Ea05 ea05update = ea05List.get(0);
/* 63 */       BeanUtil.propertyCopy(dto, ea05update);
/* 64 */       HBUtil.getHBSession().update(ea05update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\IndRiskParaMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
