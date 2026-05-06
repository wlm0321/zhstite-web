/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryQueryDTO;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc02;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.math.BigDecimal;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ public class InjuryQueryBS extends BSSupport {
/*    */   public InjuryQueryDTO getIdto() {
/* 18 */     return this.idto;
/*    */   } private InjuryQueryDTO idto;
/*    */   public void setIdto(InjuryQueryDTO idto) {
/* 21 */     this.idto = idto;
/*    */   }
/*    */   public List<InjuryQueryDTO> getquery(String elc303, String elc306) throws AppException {
/* 24 */     HBSession session = HBUtil.getHBSession();
/* 25 */     String hql = "select a.elc308,a.elc303,a.elc304,a.elc305,a.elc306,a.elc307 from lc02 a where 1=1 ";
/* 26 */     if (elc303 != null && !elc303.equals("")) {
/* 27 */       hql = String.valueOf(hql) + " and a.elc303='" + elc303 + "' ";
/*    */     }
/* 29 */     if (elc306 != null && !elc306.equals("")) {
/* 30 */       hql = String.valueOf(hql) + " and a.elc306='" + elc306 + "' ";
/*    */     }
/* 32 */     SQLQuery sQLQuery = session.createSQLQuery(hql);
/* 33 */     List<?> list = sQLQuery.list();
/* 34 */     List<InjuryQueryDTO> dtos = new ArrayList<InjuryQueryDTO>();
/* 35 */     if (list.size() > 0) {
/* 36 */       for (int i = 0; i < list.size(); i++) {
/* 37 */         InjuryQueryDTO dto = new InjuryQueryDTO();
/* 38 */         CopyIgnoreProperty.copy(list.get(i), dto);
/* 39 */         dto.setElc308(Long.valueOf(((BigDecimal)((Object[])list.get(i))[0]).longValue()));
/* 40 */         dto.setElc303((String)((Object[])list.get(i))[1]);
/* 41 */         dto.setElc304(Long.valueOf(((BigDecimal)((Object[])list.get(i))[2]).longValue()));
/* 42 */         dto.setElc305(Long.valueOf(((BigDecimal)((Object[])list.get(i))[3]).longValue()));
/* 43 */         dto.setElc306((String)((Object[])list.get(i))[4]);
/* 44 */         dto.setElc307(Long.valueOf(((BigDecimal)((Object[])list.get(i))[3]).longValue()));
/* 45 */         dtos.add(dto);
/*    */       } 
/*    */     }
/* 48 */     return dtos;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<InjuryQueryDTO> selectLc02(String elc308) throws AppException {
/* 53 */     HBSession session = HBUtil.getHBSession();
/* 54 */     String hql = "from Lc02 a where a.elc308='" + elc308 + "'";
/* 55 */     Query query = session.createQuery(hql);
/* 56 */     List<?> list = query.list();
/* 57 */     List<InjuryQueryDTO> listlc02DTO = new ArrayList<InjuryQueryDTO>();
/* 58 */     if (list.size() > 0) {
/* 59 */       for (int i = 0; i < list.size(); i++) {
/* 60 */         InjuryQueryDTO dto = new InjuryQueryDTO();
/* 61 */         CopyIgnoreProperty.copy(list.get(i), dto);
/* 62 */         listlc02DTO.add(dto);
/*    */       } 
/*    */     }
/*    */     
/* 66 */     return listlc02DTO;
/*    */   }
/*    */ 
/*    */   
/*    */   public Object save(InjuryQueryDTO dto) throws AppException {
/* 71 */     HBSession sess = HBUtil.getHBSession();
/* 72 */     String hql = "from Lc02 a where a.elc303='" + dto.getElc303() + "' and a.elc306='" + dto.getElc306() + "' ";
/* 73 */     Query query = sess.createQuery(hql);
/* 74 */     List<?> list = query.list();
/* 75 */     if (list.size() > 0) {
/* 76 */       sess.delete(list.get(0));
/*    */     }
/* 78 */     Lc02 lc02 = new Lc02();
/* 79 */     CopyIgnoreProperty.copy(dto, lc02);
/* 80 */     sess.save(lc02);
/* 81 */     sess.flush();
/* 82 */     return dto;
/*    */   }
/*    */   
/*    */   public void audit() throws AppException {}
/*    */   
/*    */   public void load(Long aaz308) {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryQueryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
