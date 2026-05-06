/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka31;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.negotiationsdrugsitemmgmt.NegotiationsDrugsItemMgmtDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class NegotiationsDrugsItemMgmtBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<NegotiationsDrugsItemMgmtDTO> query(OrgInstitusectionDTO oiDTO) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     List<?> queryList = sess.createQuery("from Ka31 a where 1=1 order by aaz239").list();
/* 22 */     if (queryList.isEmpty()) {
/* 23 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*    */     }
/* 25 */     List<NegotiationsDrugsItemMgmtDTO> dtolst = new ArrayList<NegotiationsDrugsItemMgmtDTO>();
/*    */     
/* 27 */     for (int i = 0; i < queryList.size(); i++) {
/* 28 */       NegotiationsDrugsItemMgmtDTO ngimDTO = new NegotiationsDrugsItemMgmtDTO();
/* 29 */       CopyIgnoreProperty.copy(queryList.get(i), ngimDTO);
/* 30 */       dtolst.add(ngimDTO);
/*    */     } 
/* 32 */     return dtolst;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object save(NegotiationsDrugsItemMgmtDTO ngimDTO) throws AppException {
/* 37 */     HBSession sess = HBUtil.getHBSession();
/* 38 */     if (ngimDTO.getAaz254() != null) {
/* 39 */       List<Ka31> ka31List = sess.createQuery("from Ka31 where aaz254=:aaz254").setLong("aaz254", ngimDTO.getAaz254().longValue()).list();
/* 40 */       Ka31 ka31 = ka31List.get(0);
/* 41 */       CopyIgnoreProperty.copy(ngimDTO, ka31);
/* 42 */       sess.update(ka31);
/*    */     } else {
/* 44 */       List<Ka31> queryList = sess.createQuery("from Ka31 a where a.aaz239='" + ngimDTO.getAaz239() + "' and a.ake001='" + ngimDTO.getAke001() + "' ").list();
/* 45 */       if (queryList.size() > 0) {
/* 46 */         return "-1";
/*    */       }
/* 48 */       Ka31 ka31 = new Ka31();
/* 49 */       CopyIgnoreProperty.copy(ngimDTO, ka31);
/* 50 */       ka31.setAaz254(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ254"))));
/* 51 */       ka31.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 52 */       ka31.setAae036(HBUtil.getSysdate());
/* 53 */       sess.save(ka31);
/*    */     } 
/* 55 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\NegotiationsDrugsItemMgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
