/*    */ package WEB.com.insigma.siis.local.module.shortmessageplatform.businessnotice;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*    */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.shortmessageplatform.bs.ShortMessageBS;
/*    */ import com.insigma.siis.local.business.shortmessageplatform.bs.ShortMessageDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.HashMap;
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
/*    */ public class BusinessNoticeVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(ShortMessageDTO dto) throws AppException {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/* 33 */     ShortMessageBS bs = new ShortMessageBS();
/* 34 */     if (dto.getAac001() != null) {
/* 35 */       Query query = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='EAC101' ");
/* 36 */       query.setLong("aac001", dto.getAac001().longValue());
/*    */       
/* 38 */       List<Ac10> list = query.list();
/* 39 */       if (list.size() <= 0) {
/* 40 */         throw new AppException("鏈壘鍒拌浜哄憳鐨勬墜鏈哄彿鐮侊紒");
/*    */       }
/* 42 */       Ac10 ac10 = list.get(0);
/* 43 */       dto.setAae005(ac10.getAac156());
/*    */       
/* 45 */       dto.setSbtype("09");
/*    */       
/* 47 */       bs.saveSmdf1(dto);
/* 48 */     } else if ("".equals(dto.getAac008()) && "".equals(dto.getAae140()) && "".equals(dto.getEac070()) && "".equals(dto.getAac031())) {
/* 49 */       throw new AppException("璇疯緭鍏ユ绱㈡潯浠讹紒");
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 54 */     if (dto.getAac001() == null) {
/* 55 */       CommonQueryBS query = new CommonQueryBS();
/* 56 */       StringBuffer sql = new StringBuffer("select distinct a.aac001,b.aac156 from ac02 a,ac10 b,ac20 c where a.aac001=b.aac001 and a.aac001=c.aac001 and b.aac155='EAC101' ");
/*    */       
/* 58 */       if (dto.getAac008() != null && !"".equals(dto.getAac008())) {
/* 59 */         sql.append(" and a.aac008='").append(dto.getAac008()).append("'");
/*    */       }
/* 61 */       if (dto.getAae140() != null && !"".equals(dto.getAae140())) {
/* 62 */         sql.append(" and c.aae140='").append(dto.getAae140()).append("'");
/*    */       }
/* 64 */       if (dto.getEac070() != null && !"".equals(dto.getEac070())) {
/* 65 */         sql.append(" and a.eac070='").append(dto.getEac070()).append("'");
/*    */       }
/* 67 */       if (dto.getAac031() != null && !"".equals(dto.getAac031())) {
/* 68 */         sql.append(" and c.aac031='").append(dto.getAac031()).append("'");
/*    */       }
/* 70 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql.toString());
/* 71 */       for (int i = 0; i < hpLst.size(); i++) {
/* 72 */         HashMap hp = hpLst.get(i);
/* 73 */         ShortMessageDTO sm_dto = new ShortMessageDTO();
/* 74 */         CopyIgnoreProperty.copyHashMap(hp, sm_dto);
/*    */ 
/*    */         
/* 77 */         sm_dto.setContent(dto.getContent());
/* 78 */         sm_dto.setSourceaddr(dto.getSourceaddr());
/* 79 */         sm_dto.setSbtype("09");
/* 80 */         sm_dto.setAae005(sm_dto.getAac156());
/* 81 */         bs.saveSmdf1(sm_dto);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\shortmessageplatform\businessnotice\BusinessNoticeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
