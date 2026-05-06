/*    */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.archivesalter.ArchivesalterCardfreezeDTO;
/*    */ import java.math.BigDecimal;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArchivesalterCardfreezeBS
/*    */   extends BSSupport
/*    */ {
/*    */   public ArchivesalterCardfreezeDTO checkMsg(Long aac001) throws AppException {
/* 20 */     ArchivesalterCardfreezeDTO a = new ArchivesalterCardfreezeDTO();
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     StringBuffer sql = new StringBuffer();
/* 23 */     sql.append(" select aae008,aae010,a.aac001, nvl( b.aae100,'1') aae100,a.aaz001 from ac60  a ,ae07 b where a.aae116='0' and a.eae003 in ('10','13','16')   and a.aac001=b.aac001(+) and a.aac001 = " + aac001);
/* 24 */     List<?> ac60List = sess.createSQLQuery(sql.toString()).list();
/* 25 */     if (ac60List.size() <= 0)
/* 26 */       throw new AppException("璇ヤ汉鍛樹笉鏄紒涓氬吇鑰佹甯稿彂鏀句汉鍛?"); 
/* 27 */     if (ac60List.size() > 1) {
/* 28 */       throw new AppException("瀛樺湪澶氭潯鍏昏€佸緟閬囦俊鎭?");
/*    */     }
/*    */ 
/*    */     
/* 32 */     Long aaz001 = Long.valueOf(((BigDecimal)((Object[])ac60List.get(0))[4]).longValue());
/* 33 */     if (!BenefitPublicBS.isUserArea(aaz001)) {
/* 34 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*    */     }
/*    */     
/* 37 */     a.setAac001(
/* 38 */         Long.valueOf(((BigDecimal)((Object[])ac60List.get(0))[2]).longValue()));
/*    */ 
/*    */     
/* 41 */     a.setAae008((String)((Object[])ac60List.get(0))[0]);
/* 42 */     a.setAae010((String)((Object[])ac60List.get(0))[1]);
/* 43 */     a.setAae100((String)((Object[])ac60List.get(0))[3]);
/* 44 */     return a;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\ArchivesalterCardfreezeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
