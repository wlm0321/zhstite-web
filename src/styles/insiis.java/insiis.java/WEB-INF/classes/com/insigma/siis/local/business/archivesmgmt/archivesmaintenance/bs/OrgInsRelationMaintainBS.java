/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ea01;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgInsRelationDTO;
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
/*    */ 
/*    */ public class OrgInsRelationMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<OrgInsRelationDTO> getOrgInsRelation(String aab019) throws AppException {
/* 28 */     Query query = HBUtil.getHBSession().createQuery("from Ea01 a where a.aab019=:aab019");
/* 29 */     query.setString("aab019", aab019);
/* 30 */     List<Ea01> ea01list = query.list();
/* 31 */     if (ea01list.size() <= 0) {
/* 32 */       throw new AppException("鏈壘鍒拌鍗曚綅鎬ц川鎵€瀵瑰簲鐨勯櫓绉嶄俊鎭?);
/*    */     }
/* 34 */     List<OrgInsRelationDTO> list = new ArrayList<OrgInsRelationDTO>();
/* 35 */     for (Ea01 i : ea01list) {
/* 36 */       OrgInsRelationDTO orginsrelDTO = new OrgInsRelationDTO();
/* 37 */       BeanUtil.propertyCopy(i, orginsrelDTO);
/* 38 */       list.add(orginsrelDTO);
/*    */     } 
/* 40 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(OrgInsRelationDTO orginsrelDTO) throws AppException {
/* 50 */     if (orginsrelDTO.getEaa017().longValue() == 0L) {
/* 51 */       Ea01 ea01in = new Ea01();
/* 52 */       BeanUtil.propertyCopy(orginsrelDTO, ea01in);
/* 53 */       ea01in.setEaa017(Long.valueOf(HBUtil.getSequence("SQ_EAA017")));
/* 54 */       HBUtil.getHBSession().save(ea01in);
/*    */     }
/*    */     else {
/*    */       
/* 58 */       Ea01 ea01update = (Ea01)HBUtil.getHBSession().load(Ea01.class, orginsrelDTO.getEaa017());
/* 59 */       BeanUtil.propertyCopy(orginsrelDTO, ea01update);
/* 60 */       HBUtil.getHBSession().update(ea01update);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\OrgInsRelationMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
