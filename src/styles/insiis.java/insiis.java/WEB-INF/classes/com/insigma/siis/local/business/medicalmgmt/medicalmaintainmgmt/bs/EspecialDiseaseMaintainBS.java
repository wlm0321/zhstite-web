/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.entity.Ka08;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.EspecialDiseaseMaintainDTO;
/*    */ import java.util.List;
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
/*    */ public class EspecialDiseaseMaintainBS
/*    */   extends BSSupport
/*    */ {
/*    */   public EspecialDiseaseMaintainDTO query(EspecialDiseaseMaintainDTO ehDTO) throws AppException {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/* 25 */     EspecialDiseaseMaintainDTO ehcDTO = new EspecialDiseaseMaintainDTO();
/* 26 */     List<Ka08> queryList = sess.createQuery("from Ka08 a").list();
/* 27 */     if (queryList.isEmpty()) {
/* 28 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*    */     }
/* 30 */     ehcDTO.setQueryList(queryList);
/* 31 */     return ehcDTO;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(EspecialDiseaseMaintainDTO ehcDTO) throws AppException {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     if (ehcDTO.getAaz149() != null) {
/* 42 */       Ka08 ka08 = sess.createQuery("from Ka08 a where a.aaz149=:aaz149").setLong("aaz149", ehcDTO.getAaz149().longValue()).list().get(0);
/* 43 */       ka08.setAae013(ehcDTO.getAae013());
/* 44 */       ka08.setAae100(ehcDTO.getAae100());
/* 45 */       ka08.setAka020(ehcDTO.getAka020());
/* 46 */       ka08.setAka021(ehcDTO.getAka021());
/* 47 */       ka08.setEke070(ehcDTO.getEke070());
/* 48 */       ka08.setEke071(ehcDTO.getEke071());
/* 49 */       ka08.setGah001(ehcDTO.getGah001());
/* 50 */       sess.update(ka08);
/*    */     } else {
/* 52 */       List<Ka08> queryList = sess.createQuery("from Ka08 a").list();
/* 53 */       for (int i = 0; i < queryList.size(); i++) {
/* 54 */         if (ehcDTO.getAka035().equals(((Ka08)queryList.get(i)).getAka035())) {
/* 55 */           throw new AppException("鐗规畩鐥呯缂栫爜閲嶅");
/*    */         }
/* 57 */         if (ehcDTO.getEke070().equals(((Ka08)queryList.get(i)).getEke070())) {
/* 58 */           throw new AppException("鐗规畩鐥呯鍚嶇О閲嶅");
/*    */         }
/*    */       } 
/* 61 */       Ka08 ka08 = new Ka08();
/* 62 */       ka08.setAaz149(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ149"))));
/* 63 */       ka08.setAae013(ehcDTO.getAae013());
/* 64 */       ka08.setAae100(ehcDTO.getAae100());
/* 65 */       ka08.setAka020(ehcDTO.getAka020());
/* 66 */       ka08.setAka021(ehcDTO.getAka021());
/* 67 */       ka08.setAka035(ehcDTO.getAka035());
/* 68 */       ka08.setEke070(ehcDTO.getEke070());
/* 69 */       ka08.setEke071(ehcDTO.getEke071());
/* 70 */       ka08.setGah001(ehcDTO.getGah001());
/* 71 */       sess.save(ka08);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalmaintainmgmt\bs\EspecialDiseaseMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
