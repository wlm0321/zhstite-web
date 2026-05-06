/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.deadpeoplemgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc58;
/*    */ import com.insigma.siis.local.module.medicalmgmt.deadpeoplemgmt.DeadpeoplemgmtDTO;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ public class DeadpeoplemgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List Query(String aac001) throws AppException {
/* 18 */     HBSession sess = HBUtil.getHBSession();
/* 19 */     StringBuffer buff = new StringBuffer("select akc058,aac001,aac003,aae135,aae030,aae031,aae100,aae011,to_char(aae036,'yyyy-mm-dd hh24:mi:ss') aae036,aae013 from kc58 where 1=1 ");
/* 20 */     if (aac001 != null && !"".equalsIgnoreCase(aac001)) {
/* 21 */       buff.append(" and aac001='" + aac001 + "'");
/*    */     }
/* 23 */     buff.append(" order by aae036 ");
/* 24 */     SQLQuery sQLQuery = sess.createSQLQuery(buff.toString());
/* 25 */     List list = sQLQuery.list();
/* 26 */     if (list.size() <= 0) {
/* 27 */       throw new AppException("娌℃湁绗﹀悎鏉′欢鐨勪俊鎭紒");
/*    */     }
/* 29 */     return list;
/*    */   }
/*    */   
/*    */   public void doUpdate(DeadpeoplemgmtDTO dto) throws AppException {
/* 33 */     HBSession sess = HBUtil.getHBSession();
/* 34 */     Kc58 kc58 = new Kc58();
/* 35 */     kc58 = (Kc58)sess.createQuery("from Kc58 a where a.akc058='" + dto.getAkc058() + "'").uniqueResult();
/* 36 */     if (kc58 == null) {
/* 37 */       throw new AppException("鏈壘鍒版暟鎹?鏃犳硶鏇存柊");
/*    */     }
/* 39 */     kc58.setAae030(dto.getAae030());
/* 40 */     kc58.setAae031(dto.getAae031());
/* 41 */     kc58.setAae013(dto.getAae013());
/* 42 */     kc58.setAae100(dto.getAae100());
/* 43 */     kc58.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 44 */     kc58.setAae036(HBUtil.getSysdate());
/* 45 */     sess.update(kc58);
/*    */   }
/*    */   
/*    */   public void doChexiao(DeadpeoplemgmtDTO dto) throws AppException {
/* 49 */     HBSession sess = HBUtil.getHBSession();
/* 50 */     Kc58 kc58 = new Kc58();
/* 51 */     kc58 = (Kc58)sess.createQuery("from Kc58 a where a.akc058='" + dto.getAkc058() + "'").uniqueResult();
/* 52 */     if (kc58 == null) {
/* 53 */       throw new AppException("鏈壘鍒版暟鎹?鏃犳硶鎾ら攢");
/*    */     }
/* 55 */     kc58.setAae100("0");
/* 56 */     kc58.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 57 */     kc58.setAae036(HBUtil.getSysdate());
/* 58 */     sess.update(kc58);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\deadpeoplemgmt\DeadpeoplemgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
