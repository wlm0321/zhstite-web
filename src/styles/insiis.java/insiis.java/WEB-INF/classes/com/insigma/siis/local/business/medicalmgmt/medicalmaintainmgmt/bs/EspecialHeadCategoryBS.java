/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Aa10;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.EspecialHeadCategoryDTO;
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
/*    */ public class EspecialHeadCategoryBS
/*    */   extends BSSupport
/*    */ {
/*    */   public EspecialHeadCategoryDTO query(EspecialHeadCategoryDTO ehDTO) throws AppException {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/* 25 */     EspecialHeadCategoryDTO ehcDTO = new EspecialHeadCategoryDTO();
/* 26 */     List<Aa10> queryList = sess.createQuery("from Aa10 a where a.aaa100='EKZ039' ").list();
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
/*    */   public void save(EspecialHeadCategoryDTO ehcDTO) throws AppException {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     if (ehcDTO.getAaz093() != null) {
/* 42 */       Aa10 aa10 = sess.createQuery("from Aa10 a where a.aaz093=:aaz093").setLong("aaz093", ehcDTO.getAaz093().longValue()).list().get(0);
/* 43 */       List<Aa10> queryList = sess.createQuery("from Aa10 a where a.aaa100='EKZ039' ").list();
/* 44 */       for (int i = 0; i < queryList.size(); i++) {
/* 45 */         if (ehcDTO.getAaa102().equals(((Aa10)queryList.get(i)).getAaa102()) && !((Aa10)queryList.get(i)).getAaa102().equals(aa10.getAaa102())) {
/* 46 */           throw new AppException("闈炲父瑙勫ぇ绫荤被鍒噸澶?);
/*    */         }
/* 48 */         if (ehcDTO.getAaa103().equals(((Aa10)queryList.get(i)).getAaa103()) && !((Aa10)queryList.get(i)).getAaa103().equals(aa10.getAaa103())) {
/* 49 */           throw new AppException("闈炲父瑙勫ぇ绫诲悕绉伴噸澶?);
/*    */         }
/*    */       } 
/* 52 */       aa10.setAaa102(ehcDTO.getAaa102());
/* 53 */       aa10.setAaa103(ehcDTO.getAaa103());
/* 54 */       aa10.setAae100(ehcDTO.getAae100());
/* 55 */       sess.update(aa10);
/*    */     } else {
/* 57 */       List<Aa10> queryList = sess.createQuery("from Aa10 a where a.aaa100='EKZ039' ").list();
/* 58 */       for (int i = 0; i < queryList.size(); i++) {
/* 59 */         if (ehcDTO.getAaa102().equals(((Aa10)queryList.get(i)).getAaa102())) {
/* 60 */           throw new AppException("闈炲父瑙勫ぇ绫荤被鍒噸澶?);
/*    */         }
/* 62 */         if (ehcDTO.getAaa103().equals(((Aa10)queryList.get(i)).getAaa103())) {
/* 63 */           throw new AppException("闈炲父瑙勫ぇ绫诲悕绉伴噸澶?);
/*    */         }
/*    */       } 
/* 66 */       Aa10 aa10 = new Aa10();
/* 67 */       aa10.setAaz093(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ093"))));
/* 68 */       aa10.setAaa100("EKZ039");
/* 69 */       aa10.setAaa105("1");
/* 70 */       aa10.setAaa104("1");
/* 71 */       aa10.setAaa102(ehcDTO.getAaa102());
/* 72 */       aa10.setAaa103(ehcDTO.getAaa103());
/* 73 */       aa10.setAae100(ehcDTO.getAae100());
/* 74 */       sess.save(aa10);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalmaintainmgmt\bs\EspecialHeadCategoryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
