/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.comm.CodeManager;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Ae10;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryRegDTO;
/*    */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.ArrayList;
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
/*    */ 
/*    */ public class InjuryBenefitBS
/*    */ {
/*    */   public static List<InjuryRegDTO> retrieveInjuryRegInfo(Long aac001) throws AppException {
/* 28 */     List<InjuryRegDTO> list = new ArrayList<InjuryRegDTO>();
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     List<Lc31> lc31List = sess.createQuery("from Lc31 a where a.aac001=:aac001 order by a.alc020 desc").setLong("aac001", aac001.longValue()).list();
/* 31 */     for (int i = 0; i < lc31List.size(); i++) {
/* 32 */       Lc31 lc31 = lc31List.get(i);
/* 33 */       InjuryRegDTO dto = new InjuryRegDTO();
/* 34 */       BeanUtil.propertyCopy(lc31, dto);
/* 35 */       if (dto.getAlc020() != null) {
/* 36 */         dto.setAlc020s(DateUtil.formatDate(dto.getAlc020()));
/*    */       }
/* 38 */       if (dto.getAlc026() != null) {
/* 39 */         dto.setAlc026s(DateUtil.formatDate(dto.getAlc026()));
/*    */       }
/* 41 */       if (dto.getAlc019() != null) {
/* 42 */         dto.setAlc019s(DateUtil.formatDate(dto.getAlc019()));
/*    */       }
/* 44 */       if (dto.getAlc031() != null) {
/* 45 */         dto.setAlc031s(DateUtil.formatDate(dto.getAlc031()));
/*    */       }
/* 47 */       if (dto.getAlc034() != null) {
/* 48 */         dto.setAlc034s(DateUtil.formatDate(dto.getAlc034()));
/*    */       }
/* 50 */       if (dto.getElc013() != null) {
/* 51 */         dto.setElc013s(DateUtil.formatDate(dto.getElc013()));
/*    */       }
/* 53 */       if (dto.getAlc040() != null) {
/* 54 */         dto.setAlc040s(DateUtil.formatDate(dto.getAlc040()));
/*    */       }
/* 56 */       if (dto.getAlc027() != null) {
/* 57 */         dto.setAlc027Name(CodeManager.getValueByCode("ALC027", dto.getAlc027()));
/*    */       }
/* 59 */       if (dto.getAla040() != null) {
/* 60 */         dto.setAla040Name(CodeManager.getValueByCode("ALA040", dto.getAla040()));
/*    */       }
/* 62 */       if (dto.getAlc060() != null) {
/* 63 */         dto.setAlc060Name(CodeManager.getValueByCode("ALC060", dto.getAlc060()));
/*    */       }
/* 65 */       if (dto.getAlc021() != null) {
/* 66 */         dto.setAlc021Name(CodeManager.getValueByCode("ALC021", dto.getAlc021()));
/*    */       }
/* 68 */       Ae10 ae10 = (Ae10)sess.load(Ae10.class, dto.getAaz001());
/* 69 */       dto.setAab004(ae10.getAab004());
/* 70 */       list.add(dto);
/*    */     } 
/*    */     
/* 73 */     return list;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryBenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
